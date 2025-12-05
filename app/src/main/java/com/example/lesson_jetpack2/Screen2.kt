package com.example.lesson_jetpack2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview

@Composable
@Preview(showSystemUi = true)
fun Screen2() {
    // Контейнер Row — располагает элементы горизонтально слева направо
    Row(
        modifier = Modifier
            // Задание максимальной высоты
            .fillMaxHeight()
            .background(Color.Gray)
    ) {
        Text("Текст 1")
        Text("Текст 2")
        Text("Текст 3")

        val textField = remember { mutableStateOf("") }

        // Новая по дизайну версия поля для ввода текста
        OutlinedTextField(
            label = { Text("Введите текст") },
            value = textField.value,
            onValueChange = { textField.value = it }
        )
    }
}