package com.sensibot.companion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF08090B)
private val Panel = Color(0xFF17191D)
private val Red = Color(0xFFE32620)
private val Muted = Color(0xFF9DA3AA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { SensiBotApp() }
    }
}

@Composable
fun SensiBotApp() {
    var tab by remember { mutableStateOf(0) }
    var general by remember { mutableFloatStateOf(85f) }
    var redDot by remember { mutableFloatStateOf(90f) }
    var scope2 by remember { mutableFloatStateOf(82f) }
    var scope4 by remember { mutableFloatStateOf(76f) }
    var awm by remember { mutableFloatStateOf(48f) }
    var profile by remember { mutableStateOf("Balanced") }
    var panelEnabled by remember { mutableStateOf(false) }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Bg, surface = Panel, primary = Red,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Scaffold(containerColor = Bg, bottomBar = {
            NavigationBar(containerColor = Color(0xFF101114)) {
                listOf(Icons.Default.Tune, Icons.Default.Bolt, Icons.Default.Games, Icons.Default.Info).forEachIndexed { i, icon ->
                    NavigationBarItem(
                        selected = tab == i, onClick = { tab = i },
                        icon = { Icon(icon, null) },
                        label = { Text(listOf("Sensi", "Boost", "HUD", "About")[i], fontSize = 10.sp) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color.White, indicatorColor = Red,
                            unselectedIconColor = Muted, selectedTextColor = Red,
                            unselectedTextColor = Muted
                        )
                    )
                }
            }
        }) { padding ->
            Column(Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(18.dp)) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(42.dp).background(Red, RoundedCornerShape(13.dp)), contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.GpsFixed, null, tint = Color.White)
                        }
                        Spacer(Modifier.width(11.dp))
                        Column {
                            Text("Sensi", fontSize = 21.sp, fontWeight = FontWeight.Bold)
                            Text("BOT  •  GAMING COMPANION", color = Red, fontSize = 9.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.4.sp)
                        }
                    }
                    Surface(color = Panel, shape = RoundedCornerShape(12.dp)) {
                        Text("●  READY", color = Color(0xFF70D99A), modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                }
                Spacer(Modifier.height(22.dp))
                when (tab) {
                    0 -> {
                        Header("SENSITIVITY LAB", "Create and tune a personal profile")
                        CardBlock {
                            Text("PLAY STYLE", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(8.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                listOf("Balanced", "Fast", "Control").forEach { p ->
                                    FilterChip(selected = profile == p, onClick = { profile = p },
                                        label = { Text(p) }, colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = Red, selectedLabelColor = Color.White
                                        ))
                                }
                            }
                            SensitivitySlider("General", general) { general = it }
                            SensitivitySlider("Red Dot", redDot) { redDot = it }
                            SensitivitySlider("2X Scope", scope2) { scope2 = it }
                            SensitivitySlider("4X Scope", scope4) { scope4 = it }
                            SensitivitySlider("AWM", awm) { awm = it }
                            Button(onClick = {
                                val factor = when(profile) { "Fast" -> 1.08f; "Control" -> .92f; else -> 1f }
                                general = (general * factor).coerceIn(0f, 200f)
                                redDot = (redDot * factor).coerceIn(0f, 200f)
                                scope2 = (scope2 * factor).coerceIn(0f, 200f)
                                scope4 = (scope4 * factor).coerceIn(0f, 200f)
                                awm = (awm * factor).coerceIn(0f, 200f)
                            }, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Red)) {
                                Icon(Icons.Default.AutoAwesome, null); Spacer(Modifier.width(8.dp)); Text("APPLY PROFILE")
                            }
                            Text("Values are practice recommendations. They are not written into Free Fire automatically.", color = Muted, fontSize = 10.sp)
                        }
                        Header("AIM PRACTICE", "Legitimate control tools")
                        FeatureCard(Icons.Default.CenterFocusStrong, "Aim Stabilizer", "Practice tips to reduce hand and mouse movement.")
                        FeatureCard(Icons.Default.GpsFixed, "HeadControl Guide", "Crosshair placement drills and training reminders.")
                        FeatureCard(Icons.Default.Layers, "2X Scope Tuning", "Tune 2X sensitivity using the profile above.")
                    }
                    1 -> {
                        Header("DEVICE BOOST", "Check settings that affect smoothness")
                        FeatureCard(Icons.Default.Speed, "Performance checklist", "Close unused apps, keep storage available, and use the phone's built-in game mode.")
                        FeatureCard(Icons.Default.Thermostat, "Heat awareness", "If the phone gets hot, pause and let it cool. Heat can reduce performance.")
                        FeatureCard(Icons.Default.DisplaySettings, "Display", "Use a refresh-rate option supported by your phone. A 120 Hz screen does not guarantee 120 FPS in-game.")
                        CardBlock {
                            Text("FLOATING PANEL", fontWeight = FontWeight.Bold)
                            Text("Local demo switch. This version does not draw over other apps.", color = Muted, fontSize = 11.sp)
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                Text("Panel preview")
                                Switch(checked = panelEnabled, onCheckedChange = { panelEnabled = it }, colors = SwitchDefaults.colors(checkedTrackColor = Red))
                            }
                            if (panelEnabled) Text("SensiBOT  •  Profile: $profile  •  Ready", color = Red, fontSize = 12.sp)
                        }
                    }
                    2 -> {
                        Header("HUD WORKSHOP", "Build a comfortable control layout")
                        FeatureCard(Icons.Default.TouchApp, "Button placement", "Keep frequently used controls within comfortable reach.")
                        FeatureCard(Icons.Default.Tune, "Size & opacity", "Adjust one control at a time, then test in training mode.")
                        FeatureCard(Icons.Default.Save, "Save a backup", "Take a screenshot of your HUD before making major changes.")
                    }
                    else -> {
                        Header("ABOUT SENSIBOT", "A safe Free Fire companion")
                        CardBlock {
                            Text("What this app does", fontWeight = FontWeight.Bold)
                            Text("Creates manual sensitivity recommendations, provides practice guidance, and shows device-optimization tips.", color = Muted)
                            Spacer(Modifier.height(12.dp))
                            Text("What this app does not do", fontWeight = FontWeight.Bold)
                            Text("No auto-headshots, target locking, recoil automation, game injection, or anti-cheat bypass. It cannot guarantee a specific FPS or ban-free status.", color = Muted)
                            Spacer(Modifier.height(12.dp))
                            Text("Version 1.0  •  Offline prototype", color = Red, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Header(title: String, subtitle: String) {
    Column(Modifier.padding(bottom = 12.dp)) {
        Text(title, color = Red, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
        Text(subtitle, color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun CardBlock(content: @Composable ColumnScope.() -> Unit) {
    Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth().padding(bottom = 18.dp)) {
        Column(Modifier.padding(16.dp), content = content)
    }
}

@Composable
fun SensitivitySlider(label: String, value: Float, onChange: (Float) -> Unit) {
    Column(Modifier.padding(top = 12.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, fontSize = 13.sp, color = Color.White)
            Text(value.toInt().toString(), color = Red, fontWeight = FontWeight.Bold)
        }
        Slider(value = value, onValueChange = onChange, valueRange = 0f..200f,
            colors = SliderDefaults.colors(thumbColor = Red, activeTrackColor = Red))
    }
}

@Composable
fun FeatureCard(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, body: String) {
    Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp)) {
        Row(Modifier.padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(42.dp).background(Color(0xFF33201F), RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
                Icon(icon, null, tint = Red)
            }
            Spacer(Modifier.width(13.dp))
            Column {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text(body, color = Muted, fontSize = 11.sp, lineHeight = 16.sp)
            }
        }
    }
}
