package com.example.lesson_jetpack2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview

@Composable
@Preview(showSystemUi = true, showBackground = true)
fun Screen1() {
    // Контейнер Column — располагает элементы вертикально снизу вверх
    Column(
        modifier = Modifier
            // Задание максимальной ширины
            .fillMaxWidth()
            .background(Color.Green)
    ) {
        // Переменная, которая хранит значение и автоматически обновляет его на UI
        // "Ленивая" инициализация
        var text by remember { mutableStateOf("") }
        // Обычная инциализация
        val textField = remember { mutableStateOf("") }

        // Текстовый элемент
        Text(text = text)

        // Кнопка
        Button(onClick = { text = "Какой-то текст" }) { Text("Нажми на меня") }

        // Поле для ввода текста устаревшее по дизайну
        TextField(
            label = { Text("Введите текст") },
            value = textField.value,
            onValueChange = { textField.value = it },
            // Настройка текстового поля
            keyboardOptions = KeyboardOptions(
                // Ввода пароля
                keyboardType = KeyboardType.Password,
                // Действие при нажатии на enter на клавиатуре
                imeAction = ImeAction.Next
            ),
            // Настройка поля для ввода пароля
            visualTransformation = PasswordVisualTransformation()
        )

        Text(textField.value)
    }
}