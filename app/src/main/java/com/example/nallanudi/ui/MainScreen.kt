package com.example.nallanudi.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nallanudi.data.model.Term
import com.example.nallanudi.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    viewModel: MainViewModel,
    onSpeak: (String, String) -> Unit,
    onExplain: (String, String) -> Unit,
    onNavigateToSaved: () -> Unit
) {
    val searchQuery by viewModel.searchQuery.collectAsState()
    val termList by viewModel.termList.collectAsState()
    val savedWords by viewModel.savedWords.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("NallaNudi - Technical Dictionary") },
                actions = {
                    IconButton(onClick = onNavigateToSaved) {
                        Icon(Icons.Default.Favorite, contentDescription = "Saved Words")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { viewModel.onSearchQueryChange(it) },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Search English or Kannada...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(termList) { term ->
                    val isSaved = savedWords.any { it.termId == term.id }
                    TermCard(
                        term = term,
                        isSaved = isSaved,
                        onSpeak = { onSpeak(term.englishWord, term.kannadaMeaning) },
                        onExplain = { onExplain(term.explanation, term.kannadaExplanation) },
                        onToggleSave = { viewModel.toggleSaveTerm(term.id, isSaved) }
                    )
                }
            }
        }
    }
}

@Composable
fun TermCard(
    term: Term,
    isSaved: Boolean,
    onSpeak: () -> Unit,
    onExplain: () -> Unit,
    onToggleSave: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = term.englishWord,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onSpeak) {
                        Icon(Icons.Default.PlayArrow, contentDescription = "Speak Word")
                    }
                    TextButton(onClick = onExplain) {
                        Text("Explain", fontSize = 12.sp)
                    }
                    IconButton(onClick = onToggleSave) {
                        Icon(
                            imageVector = if (isSaved) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Save",
                            tint = if (isSaved) Color.Red else Color.Gray
                        )
                    }
                }
            }
            Text(
                text = term.kannadaMeaning,
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(top = 4.dp)
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = "Explanation:",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.secondary
            )
            Text(
                text = term.explanation,
                fontSize = 14.sp,
                lineHeight = 20.sp
            )
            
            Spacer(modifier = Modifier.height(4.dp))
            
            Text(
                text = term.kannadaExplanation,
                fontSize = 14.sp,
                lineHeight = 20.sp,
                color = Color.DarkGray
            )

            SuggestionChip(
                onClick = { },
                label = { Text(term.subject) },
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}
