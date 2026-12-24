package com.collegeassistant.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { CollegeAssistantApp() }
    }
}

@Composable
fun CollegeAssistantApp() {
    var tab by remember { mutableStateOf(0) }
    var semester by remember { mutableIntStateOf(1) }
    val bg = Color(0xFF10131B)
    val panel = Color(0xFF1B2230)
    val accent = Color(0xFF75D6C4)

    MaterialTheme(colorScheme = darkColorScheme(
        background = bg, surface = panel, primary = accent
    )) {
        Column(Modifier.fillMaxSize().background(bg).padding(18.dp)) {
            Text("College Assistant", color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.Bold)
            Text("Твой колледж — под рукой", color = Color.LightGray, fontSize = 14.sp)
            Spacer(Modifier.height(22.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Расписание", "Журнал").forEachIndexed { index, label ->
                    FilterChip(
                        selected = tab == index,
                        onClick = { tab = index },
                        label = { Text(label) }
                    )
                }
            }
            Spacer(Modifier.height(16.dp))
            if (tab == 0) {
                Text("Расписание", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(10.dp))
                Card(colors = CardDefaults.cardColors(containerColor = panel)) {
                    Column(Modifier.padding(16.dp)) {
                        Text("Здесь появятся занятия", color = Color.White, fontSize = 16.sp)
                        Text("Время, предмет, преподаватель и кабинет", color = Color.LightGray)
                    }
                }
            } else {
                Text("Журнал посещений", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    (1..2).forEach { value ->
                        FilterChip(
                            selected = semester == value,
                            onClick = { semester = value },
                            label = { Text("$value семестр") }
                        )
                    }
                }
                Spacer(Modifier.height(12.dp))
                Card(colors = CardDefaults.cardColors(containerColor = panel)) {
                    Column(Modifier.padding(16.dp)) {
                        Text(
                            if (semester == 1) "Данные журнала подключим следующим шагом"
                            else "Пока нет данных за 2 семестр",
                            color = Color.White
                        )
                    }
                }
            }
            Spacer(Modifier.weight(1f))
            Text("Пока это стартовый макет — синхронизация с порталом ещё не подключена.",
                color = Color.Gray, fontSize = 12.sp)
        }
    }
}
