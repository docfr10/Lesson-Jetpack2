package com.example.lesson_jetpack2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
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
                // Является "фундаметом" для дальнейшего построения интерфейса
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        modifier = // Задаем родительскому контейнеру отступ для всего его дочерних элементов
                            Modifier
                                .padding(innerPadding)
                                .background(Color.Blue)
                    ) {
                        Screen1()

                        Screen2()
                    }
                }
            }
        }
    }
}