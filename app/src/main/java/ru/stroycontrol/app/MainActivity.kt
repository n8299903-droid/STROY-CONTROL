package ru.stroycontrol.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF15191F)
private val Panel = Color(0xFF222832)
private val Gold = Color(0xFFE0A642)
private val Muted = Color(0xFF9CA6B4)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { StroyControlApp() }
    }
}

@Composable
fun StroyControlApp() {
    val sections = listOf(
        "Объекты" to "Строительные площадки и этапы",
        "Сотрудники" to "Команда и контакты",
        "Задачи" to "Поручения и сроки",
        "Финансы" to "Доходы и расходы",
        "Закупки" to "Материалы и поставщики",
        "Документы" to "Договоры, акты и сметы",
        "Фотоотчёты" to "Ход работ на объектах",
        "Аналитика" to "Показатели компании"
    )
    var selected by remember { mutableStateOf<String?>(null) }

    MaterialTheme(colorScheme = darkColorScheme(
        primary = Gold, background = Ink, surface = Panel,
        onPrimary = Ink, onBackground = Color.White, onSurface = Color.White
    )) {
        Surface(modifier = Modifier.fillMaxSize(), color = Ink) {
            Column(Modifier.fillMaxSize().padding(20.dp)) {
                Text("STROY CONTROL", color = Gold, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Text(selected ?: "Панель директора", fontSize = 28.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(6.dp))
                Text(
                    if (selected == null) "Управление компанией в одном месте" else "Раздел подготовлен к наполнению функциями",
                    color = Muted
                )
                Spacer(Modifier.height(22.dp))
                if (selected == null) {
                    Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(20.dp)) {
                        Column(Modifier.padding(18.dp)) {
                            Text("Рабочее пространство", color = Muted, fontSize = 13.sp)
                            Spacer(Modifier.height(8.dp))
                            Text("Всё под контролем", fontSize = 23.sp, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(6.dp))
                            Text("Добавляйте объекты, назначайте задачи и отслеживайте расходы.", color = Muted)
                        }
                    }
                    Spacer(Modifier.height(18.dp))
                    LazyVerticalGrid(columns = GridCells.Fixed(2), verticalArrangement = Arrangement.spacedBy(12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(sections) { (name, description) ->
                            Card(
                                onClick = { selected = name },
                                colors = CardDefaults.cardColors(containerColor = Panel),
                                shape = RoundedCornerShape(18.dp)
                            ) {
                                Column(Modifier.padding(16.dp).heightIn(min = 105.dp)) {
                                    Text(name, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                                    Spacer(Modifier.height(8.dp))
                                    Text(description, color = Muted, fontSize = 12.sp)
                                }
                            }
                        }
                    }
                } else {
                    Card(colors = CardDefaults.cardColors(containerColor = Panel)) {
                        Column(Modifier.padding(18.dp)) {
                            Text("Раздел «$selected»", fontWeight = FontWeight.Bold, fontSize = 19.sp)
                            Spacer(Modifier.height(8.dp))
                            Text("Следующий этап: локальная база данных, создание и редактирование записей, поиск и фильтры.", color = Muted)
                        }
                    }
                    Spacer(Modifier.height(16.dp))
                    TextButton(onClick = { selected = null }) { Text("← На главную", color = Gold) }
                }
            }
        }
    }
}
