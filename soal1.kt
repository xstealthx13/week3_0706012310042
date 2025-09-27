package com.example.week3_0706012310042

import android.R.attr.onClick
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.modifier.modifierLocalMapOf
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.materialcore.currentTimeMillis
import kotlinx.coroutines.delay
import kotlinx.coroutines.selects.SelectInstance
import kotlin.random.Random
import kotlin.random.nextLong

enum class state{
    start,wait,ready,finish
}
class aktivitas: ComponentActivity(){
   override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
        setContent {
            soal1()
        }
    }
}
@Composable
@Preview(showBackground = true, showSystemUi = true)
fun soal1() {
    var game by remember { mutableStateOf(state.start) }
    var percobaan by remember { mutableStateOf(1) }
    var hasil = remember { mutableStateListOf<Long>() }
    var mulai by remember { mutableStateOf(0L) }
    var ratarata by remember { mutableStateOf(0L) }
    Column (Modifier.background(Color.Cyan).fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center){
        Button(onClick = {
            game = state.wait
        hasil.clear()
        percobaan = 1}) {}
        Text("reaction", color = Color.White,
            fontSize = 20.sp)
        Image(painter = painterResource(R.drawable.baseline_flash_on_24), contentDescription = "?")
        Text("test", color = Color.White,
            fontSize = 20.sp)
        Text("click to start", color = Color.White,
            fontSize = 20.sp)
    }
    when(game){
        state.start -> {}
        state.wait -> {
            Column (Modifier.background(Color.Gray).fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center){
                LaunchedEffect(percobaan) {
                    delay(Random.nextLong(500, 4500))
                    mulai = System.currentTimeMillis()
                    game = state.ready
                }
                Text("get ready", color = Color.White)
                Image(painter = painterResource(R.drawable.baseline_warning_24), contentDescription = "?")
                Text("wait for green light", color = Color.White)
                Text("dont click yet", color = Color.White)
            }
        }
        state.ready -> {
            Column (Modifier.background(Color.Green)){
                Text("go", color = Color.White)
                Image(painter = painterResource(R.drawable.baseline_directions_walk_24), contentDescription = "")
                Text("tap secepatnya", color = Color.White)
            }
        }
        state.finish -> {
            var waktu = ratarata/3
            if(ratarata < 180){
                Column (Modifier.background(Color.Green)){
                    Image(painter = painterResource(R.drawable._0250917_080739_2_removebg_preview), contentDescription = "?")
                    Text("dang you are so fast", color = Color.White)
                }
            }else if(ratarata < 280){
                Column (Modifier.background(color = Color.Blue)){
                    Image(painter = painterResource(R.drawable._0250917_080744_2_removebg_preview), contentDescription = "?")
                    Text("your reflex is good", color = Color.White)
                }
            }else if(ratarata < 450){
                Column (Modifier.background(Color.Cyan)){
                    Image(painter = painterResource(R.drawable._0250917_080749_2_removebg_preview), contentDescription = "?")
                    Text("meh like other person")
                }
            }else{
                Column (Modifier.background(Color.Red)){
                    Image(painter = painterResource(R.drawable._0250917_080754_2_removebg_preview), contentDescription = "?")
                    Text("you like a snail bro")
                }
            }
        }
    }
    }

