package com.theme.iconstudio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF182235)
private val Purple = Color(0xFF5267C9)
private val Pink = Color(0xFF8B78C8)
private val Blue = Color(0xFF8CA7D8)
private val Muted = Color(0xFF667085)
private val Line = Color(0xFFE7EAF0)
private val pageBrush = Brush.verticalGradient(listOf(Color(0xFFF7F8FA), Color(0xFFF1F3F7)))

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ThemeApp() }
    }
}

private data class DesignStyle(val name: String, val colors: List<Color>, val icon: ImageVector)

@Composable
fun ThemeApp() {
    var tab by remember { mutableStateOf("Home") }
    var selectedStyle by remember { mutableStateOf("Glass") }
    val styles = listOf(
        DesignStyle("Glass", listOf(Color(0xFFB99BFA), Color(0xFF8CCDF8)), Icons.Default.WaterDrop),
        DesignStyle("Gradient", listOf(Color(0xFFFF9ACD), Color(0xFF8D83F5)), Icons.Default.Gradient),
        DesignStyle("Neon", listOf(Color(0xFF27215D), Color(0xFF00D8FF)), Icons.Default.Bolt),
        DesignStyle("Minimal", listOf(Color(0xFFE8E7F0), Color(0xFFB9B7C9)), Icons.Default.Circle),
        DesignStyle("3D", listOf(Color(0xFFF6B2E6), Color(0xFF9887F5)), Icons.Default.ViewInAr),
        DesignStyle("Metallic", listOf(Color(0xFF9CA8C7), Color(0xFFE6DDFB)), Icons.Default.AutoAwesome)
    )
    MaterialTheme(
        colorScheme = lightColorScheme(primary = Purple, secondary = Pink, background = Color(0xFFF7F8FA), surface = Color.White, onSurface = Ink)
    ) {
        Scaffold(
            containerColor = Color.Transparent,
            bottomBar = {
                NavigationBar(containerColor = Color.White.copy(alpha = .94f)) {
                    val items = listOf(
                        Triple("Home", Icons.Default.Home, "Home"),
                        Triple("Studio", Icons.Default.Edit, "Studio"),
                        Triple("Packs", Icons.Default.Apps, "Packs"),
                        Triple("Saved", Icons.Default.Favorite, "Saved")
                    )
                    items.forEach { (label, icon, route) ->
                        NavigationBarItem(
                            selected = tab == route,
                            onClick = { tab = route },
                            icon = { Icon(icon, contentDescription = label) },
                            label = { Text(label) }
                        )
                    }
                }
            }
        ) { padding ->
            Box(Modifier.fillMaxSize().background(pageBrush).padding(padding)) {
                when (tab) {
                    "Studio" -> StudioScreen(styles, selectedStyle) { selectedStyle = it }
                    "Packs" -> PacksScreen(styles)
                    "Saved" -> SimpleScreen("My Designs", "Your saved icon designs will appear here.")
                    else -> HomeScreen(onCreate = { tab = "Studio" }, onPacks = { tab = "Packs" })
                }
            }
        }
    }
}

@Composable
private fun Header(title: String, subtitle: String) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(title, fontSize = 27.sp, fontWeight = FontWeight.Bold, color = Ink)
        Text(subtitle, color = Muted, fontSize = 14.sp)
    }
}

@Composable
private fun HomeScreen(onCreate: () -> Unit, onPacks: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(18.dp)) {
        Header("Theme", "Icon Design Studio")
        Card(
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = Color.Transparent),
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                Modifier.background(Brush.linearGradient(listOf(Color(0xFF354A91), Color(0xFF5267C9), Color(0xFF8294D5))))
                    .padding(22.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Your icons. Your style.", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
                    Text("Create, customize and organize app icons.", color = Color.White.copy(alpha = .9f))
                    Button(onClick = onCreate, shape = RoundedCornerShape(12.dp), colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Purple)) {
                        Icon(Icons.Default.AutoAwesome, null)
                        Spacer(Modifier.width(8.dp))
                        Text("Create an icon")
                    }
                }
            }
        }
        Text("Quick actions", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Ink)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            ActionCard("Icon Studio", Icons.Default.Draw, Modifier.weight(1f), onCreate)
            ActionCard("Icon Packs", Icons.Default.GridView, Modifier.weight(1f), onPacks)
        }
        Text("Explore styles", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Ink)
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            listOf("3D Glass", "Minimal", "Neon").forEach { tag ->
                Surface(color = Color.White, shape = RoundedCornerShape(50), shadowElevation = 2.dp) {
                    Text(tag, Modifier.padding(horizontal = 14.dp, vertical = 10.dp), color = Purple, fontSize = 12.sp)
                }
            }
        }
        Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(18.dp), border = androidx.compose.foundation.BorderStroke(1.dp, Line)) {
            Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.AutoAwesome, null, tint = Purple)
                Spacer(Modifier.width(10.dp))
                Column {
                    Text("AI Icon Generator", fontWeight = FontWeight.Bold, color = Ink)
                    Text("AI generation connection will be added in the next development phase.", fontSize = 12.sp, color = Color.Gray)
                }
            }
        }
    }
}

@Composable
private fun ActionCard(title: String, icon: ImageVector, modifier: Modifier, onClick: () -> Unit) {
    Card(modifier.clickable { onClick() }, colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(18.dp), border = androidx.compose.foundation.BorderStroke(1.dp, Line), elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Icon(icon, null, tint = Purple, modifier = Modifier.size(28.dp))
            Text(title, fontWeight = FontWeight.SemiBold, color = Ink)
        }
    }
}

@Composable
private fun StudioScreen(styles: List<DesignStyle>, selected: String, onSelect: (String) -> Unit) {
    var title by remember { mutableStateOf("My Icon") }
    var shape by remember { mutableStateOf("Rounded") }
    val current = styles.first { it.name == selected }
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Header("Icon Studio", "Design an icon your way")
        Box(Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Box(
                    Modifier.size(176.dp).clip(RoundedCornerShape(if (shape == "Circle") 100.dp else 38.dp))
                        .background(Brush.linearGradient(current.colors))
                        .border(2.dp, Color.White.copy(alpha = .8f), RoundedCornerShape(if (shape == "Circle") 100.dp else 38.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.AutoAwesome, null, tint = Color.White, modifier = Modifier.size(76.dp))
                }
                Text(title, color = Ink, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text("Live preview", color = Color.Gray, fontSize = 12.sp)
            }
        }
        OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Design name") }, singleLine = true, modifier = Modifier.fillMaxWidth())
        Text("Choose a style", fontWeight = FontWeight.Bold, color = Ink)
        LazyVerticalGrid(columns = GridCells.Fixed(3), modifier = Modifier.height(150.dp), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(styles) { style ->
                val active = selected == style.name
                Column(
                    Modifier.clip(RoundedCornerShape(16.dp))
                        .background(if (active) Color(0xFFE9E0FF) else Color.White)
                        .border(if (active) 2.dp else 1.dp, if (active) Purple else Color(0xFFE9E5F1), RoundedCornerShape(16.dp))
                        .clickable { onSelect(style.name) }.padding(10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(Modifier.size(30.dp).clip(RoundedCornerShape(9.dp)).background(Brush.linearGradient(style.colors)))
                    Text(style.name, fontSize = 11.sp, color = Ink)
                }
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(selected = shape == "Rounded", onClick = { shape = "Rounded" }, label = { Text("Rounded") })
            FilterChip(selected = shape == "Circle", onClick = { shape = "Circle" }, label = { Text("Circle") })
        }
        Button(onClick = { /* PNG export is added in the next implementation step */ }, modifier = Modifier.fillMaxWidth()) {
            Icon(Icons.Default.SaveAlt, null)
            Spacer(Modifier.width(8.dp))
            Text("Save design (coming next)")
        }
    }
}

@Composable
private fun PacksScreen(styles: List<DesignStyle>) {
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Header("Icon Packs", "Browse styles and collections")
        LazyVerticalGrid(columns = GridCells.Fixed(2), verticalArrangement = Arrangement.spacedBy(12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(styles) { style ->
                Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(18.dp), border = androidx.compose.foundation.BorderStroke(1.dp, Line), elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)) {
                    Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Box(Modifier.fillMaxWidth().height(100.dp).clip(RoundedCornerShape(16.dp)).background(Brush.linearGradient(style.colors)), contentAlignment = Alignment.Center) {
                            Icon(style.icon, null, tint = Color.White, modifier = Modifier.size(42.dp))
                        }
                        Text("${style.name} Pack", fontWeight = FontWeight.Bold, color = Ink)
                        Text("Preview collection", color = Color.Gray, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}

@Composable
private fun SimpleScreen(title: String, message: String) {
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Header(title, "Your personal library")
        Text(message, color = Color.Gray)
    }
}
