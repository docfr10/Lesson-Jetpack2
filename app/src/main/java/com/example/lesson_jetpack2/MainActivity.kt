package com.example.lesson_jetpack2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import com.example.lesson_jetpack2.ui.theme.LessonJetpack2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Метод setContent запускает UI экрана
        setContent {
            // Вызов функции с настройками темы приложения
            LessonJetpack2Theme {
                // Контейнер Scaffold задает границы экрана телефона для элементов
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // Текстовый элемент
                    Text("Текстовый элемент")
                }
            }
        }
    }
}









