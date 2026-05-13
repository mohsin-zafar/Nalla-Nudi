package com.example.nallanudi.utils

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import java.util.Locale

class TTSHelper(context: Context) {
    private var tts: TextToSpeech? = null
    private var isReady = false

    init {
        tts = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                isReady = true
            }
        }
    }

    fun speak(englishWord: String, kannadaMeaning: String) {
        if (!isReady) return

        tts?.apply {
            setLanguage(Locale.US)
            speak(englishWord, TextToSpeech.QUEUE_FLUSH, null, "english")

            setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                override fun onStart(utteranceId: String?) {}
                override fun onDone(utteranceId: String?) {
                    if (utteranceId == "english") {
                        setLanguage(Locale("kn", "IN"))
                        speak(kannadaMeaning, TextToSpeech.QUEUE_ADD, null, "kannada")
                    }
                }
                override fun onError(utteranceId: String?) {}
            })
        }
    }

    fun speakExplanation(englishText: String, kannadaText: String) {
        if (!isReady) return

        tts?.apply {
            setLanguage(Locale.US)
            speak(englishText, TextToSpeech.QUEUE_FLUSH, null, "explanation_eng")

            setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                override fun onStart(utteranceId: String?) {}
                override fun onDone(utteranceId: String?) {
                    if (utteranceId == "explanation_eng") {
                        setLanguage(Locale("kn", "IN"))
                        speak(kannadaText, TextToSpeech.QUEUE_ADD, null, "explanation_kn")
                    }
                }
                override fun onError(utteranceId: String?) {}
            })
        }
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
    }
}
