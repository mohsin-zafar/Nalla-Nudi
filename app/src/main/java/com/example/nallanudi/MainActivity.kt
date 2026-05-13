package com.example.nallanudi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.nallanudi.data.local.AppDatabase
import com.example.nallanudi.data.repository.TermRepository
import com.example.nallanudi.ui.MainScreen
import com.example.nallanudi.ui.SavedScreen
import com.example.nallanudi.ui.theme.NallaNudiTheme
import com.example.nallanudi.utils.TTSHelper
import com.example.nallanudi.viewmodel.MainViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private val database by lazy { AppDatabase.getDatabase(applicationContext, lifecycleScope) }
    private val repository by lazy { TermRepository(database.termDao(), database.savedWordDao()) }
    private val viewModel: MainViewModel by viewModels {
        MainViewModel.Factory(repository)
    }

    private var ttsHelper: TTSHelper? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        lifecycleScope.launch(Dispatchers.Default) {
            ttsHelper = TTSHelper(this@MainActivity)
        }

        setContent {
            NallaNudiTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    
                    NavHost(navController = navController, startDestination = "main") {
                        composable("main") {
                            MainScreen(
                                viewModel = viewModel,
                                onSpeak = { eng, kn -> ttsHelper?.speak(eng, kn) },
                                onExplain = { engExp, knExp -> ttsHelper?.speakExplanation(engExp, knExp) },
                                onNavigateToSaved = { navController.navigate("saved") }
                            )
                        }
                        composable("saved") {
                            SavedScreen(
                                viewModel = viewModel,
                                onNavigateBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        ttsHelper?.shutdown()
    }
}
