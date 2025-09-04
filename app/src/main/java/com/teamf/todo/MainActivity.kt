package com.teamf.todo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TodoApp()
        }
    }
}

@Preview
@Composable
fun SimpleComposablePreview() {
    TodoApp()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodoApp() {
    var todos by remember { mutableStateOf(listOf<String>()) }
    var text by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("오늘 할일") })
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            // 🔹 Todo 입력 Row
            TodoInputRow(
                text = text,
                onTextChange = { text = it },
                onAddClick = {
                    if (text.isNotBlank()) {
                        todos = todos + text
                        text = ""
                    }
                }
            )


            Spacer(modifier = Modifier.height(16.dp))

            // Todo 리스트
            LazyColumn {
                items(todos) { todo ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {
                        Text(
                            text = todo,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodoInputRow(
    text: String,
    onTextChange: (String) -> Unit,
    onAddClick: () -> Unit
) {
    val textFieldHeight = 56.dp // OutlinedTextField 기본 높이

    Row(
        verticalAlignment = Alignment.CenterVertically, // Row 내부 세로 중앙 정렬
        modifier = Modifier.fillMaxWidth()
    ) {
        OutlinedTextField(
            value = text,
            onValueChange = onTextChange,
            label = { Text("할 일 입력") },
            modifier = Modifier
                .weight(1f)
                .height(textFieldHeight)
        )

        Spacer(modifier = Modifier.width(8.dp))

        Box(
            modifier = Modifier
                .height(textFieldHeight)
                .aspectRatio(1f) // 정사각형
                .background(
                    color = MaterialTheme.colorScheme.primary,
                    shape = MaterialTheme.shapes.medium
                )
                .clickable { onAddClick() },
            contentAlignment = Alignment.Center // 아이콘 세로/가로 중앙 정렬
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "추가",
                tint = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}
