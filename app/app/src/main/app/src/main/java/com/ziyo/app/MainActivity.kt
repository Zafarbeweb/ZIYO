package com.ziyo.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Purple = Color(0xFF7054E8)
private val Ink = Color(0xFF29243D)
private val Paper = Color(0xFFF6F3FF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ZiyoApp() }
    }
}

@Composable
fun ZiyoApp() {
    var task by remember { mutableStateOf("") }
    val tasks = remember { mutableStateListOf("Matematika — 30 daqiqa", "Ingliz tili — 20 daqiqa") }

    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = Paper) {
            Column(
                modifier = Modifier.fillMaxSize().padding(24.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Text("Ziyo", fontSize = 32.sp, color = Purple)
                Text("O‘qish rejangiz, bir maromda", color = Ink)
                Spacer(Modifier.height(24.dp))
                Text("Bugungi reja", fontSize = 24.sp, color = Ink)
                Spacer(Modifier.height(12.dp))

                OutlinedTextField(
                    value = task,
                    onValueChange = { task = it },
                    label = { Text("Yangi dars yoki vazifa") },
                    modifier = Modifier.fillMaxWidth()
                )
                Button(
                    onClick = {
                        if (task.isNotBlank()) {
                            tasks.add(task.trim())
                            task = ""
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Purple),
                    modifier = Modifier.padding(top = 8.dp)
                ) {
                    Text("Rejaga qo‘shish")
                }

                Spacer(Modifier.height(16.dp))
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(tasks) { item ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Text(item, modifier = Modifier.padding(16.dp), color = Ink)
                        }
                    }
                }
            }
        }
    }
}
