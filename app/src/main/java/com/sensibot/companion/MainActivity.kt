package com.sensibot.companion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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

private val bg=Color(0xFF08090B); private val panel=Color(0xFF17191D)
private val red=Color(0xFFE32620); private val muted=Color(0xFF9DA3AA)

class MainActivity:ComponentActivity(){
 override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);setContent{SensiBot()}}
}
@Composable fun SensiBot(){
 var page by remember{mutableIntStateOf(0)}
 var g by remember{mutableFloatStateOf(85f)}; var r by remember{mutableFloatStateOf(90f)}
 var x2 by remember{mutableFloatStateOf(82f)}; var x4 by remember{mutableFloatStateOf(76f)}
 var awm by remember{mutableFloatStateOf(48f)}; var style by remember{mutableStateOf("Balanced")}
 MaterialTheme(colorScheme=darkColorScheme(primary=red,background=bg,surface=panel)){
 Scaffold(containerColor=bg,bottomBar={NavigationBar(containerColor=Color(0xFF101114)){
  val icons=listOf(Icons.Default.Tune,Icons.Default.Bolt,Icons.Default.TouchApp,Icons.Default.Info)
  val names=listOf("Sensi","Boost","HUD","About")
  icons.forEachIndexed{i,ic->NavigationBarItem(selected=page==i,onClick={page=i},icon={Icon(ic,null)},label={Text(names[i],fontSize=10.sp)})}
 }}){pad->Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(18.dp)){
  Row(verticalAlignment=Alignment.CenterVertically){
   Box(Modifier.size(44.dp).background(red,RoundedCornerShape(13.dp)),contentAlignment=Alignment.Center){Icon(Icons.Default.GpsFixed,null,tint=Color.White)}
   Spacer(Modifier.width(12.dp));Column{Text("SensiBOT",fontSize=23.sp,fontWeight=FontWeight.ExtraBold,color=Color.White);Text("GAMING COMPANION",color=red,fontSize=10.sp,fontWeight=FontWeight.Bold,letterSpacing=1.5.sp)}
  }
  Spacer(Modifier.height(24.dp))
  when(page){
   0->{heading("SENSITIVITY LAB","Build a manual sensitivity profile");card{
    Text("PLAY STYLE",color=muted,fontSize=11.sp,fontWeight=FontWeight.Bold)
    Row(horizontalArrangement=Arrangement.spacedBy(5.dp)){listOf("Balanced","Fast","Control").forEach{FilterChip(selected=style==it,onClick={style=it},label={Text(it)})}}
    slider("General",g){g=it};slider("Red Dot",r){r=it};slider("2X Scope",x2){x2=it};slider("4X Scope",x4){x4=it};slider("AWM",awm){awm=it}
    Button(onClick={val f=when(style){"Fast"->1.06f;"Control"->.94f;else->1f};g=(g*f).coerceIn(0f,200f);r=(r*f).coerceIn(0f,200f);x2=(x2*f).coerceIn(0f,200f);x4=(x4*f).coerceIn(0f,200f);awm=(awm*f).coerceIn(0f,200f)},modifier=Modifier.fillMaxWidth(),colors=ButtonDefaults.buttonColors(containerColor=red)){Icon(Icons.Default.AutoAwesome,null);Spacer(Modifier.width(8.dp));Text("APPLY PROFILE")}
    Text("Enter recommendations manually in game settings.",color=muted,fontSize=10.sp)
   }
   heading("AIM PRACTICE","Training guidance, not game automation");feature("Aim Stabilizer","Practice tips for steadier mouse movement.");feature("HeadControl Guide","Crosshair placement and training drills.");feature("2X Scope Tuning","Tune 2X sensitivity with the slider above.")}
   1->{heading("DEVICE BOOST","Smoothness and device health");feature("Performance checklist","Close unused apps and use your phone's built-in game mode.");feature("Heat awareness","Let your phone cool if it becomes hot.");feature("Refresh rate","120 Hz display does not guarantee 120 FPS in-game.")}
   2->{heading("HUD WORKSHOP","Comfortable manual layout");feature("Button placement","Keep important controls within comfortable reach.");feature("Size & opacity","Adjust one control at a time and test in training mode.");feature("Backup","Take a screenshot before changing your HUD.")}
   else->{heading("ABOUT SENSIBOT","Offline companion prototype");card{Text("Creates manual sensitivity recommendations and provides practice and device tips.",color=Color.White);Spacer(Modifier.height(10.dp));Text("No game injection, target lock, automated aiming, anti-cheat bypass, or guaranteed FPS/ban safety.",color=muted);Spacer(Modifier.height(12.dp));Text("Version 1.0",color=red,fontWeight=FontWeight.Bold)}}
  }
 }}
 }
}
@Composable private fun heading(t:String,s:String){Column(Modifier.padding(bottom=12.dp)){Text(t,color=red,fontSize=11.sp,fontWeight=FontWeight.Bold,letterSpacing=1.4.sp);Text(s,color=Color.White,fontSize=19.sp,fontWeight=FontWeight.Bold)}}
@Composable private fun card(content:@Composable ColumnScope.()->Unit){Card(Modifier.fillMaxWidth().padding(bottom=18.dp),shape=RoundedCornerShape(18.dp),colors=CardDefaults.cardColors(containerColor=panel)){Column(Modifier.padding(16.dp),content=content)}}
@Composable private fun slider(n:String,v:Float,c:(Float)->Unit){Column(Modifier.padding(top=9.dp)){Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween){Text(n,color=Color.White);Text(v.toInt().toString(),color=red,fontWeight=FontWeight.Bold)};Slider(value=v,onValueChange=c,valueRange=0f..200f)}}
@Composable private fun feature(t:String,s:String){card{Text(t,color=Color.White,fontWeight=FontWeight.Bold);Text(s,color=muted,fontSize=12.sp)}}
