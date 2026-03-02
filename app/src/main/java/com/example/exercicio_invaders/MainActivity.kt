package com.example.exercicio_invaders

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.exercicio_invaders.ui.theme.Exercicio_InvadersTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Exercicio_InvadersTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(modifier = Modifier.padding(innerPadding))
//                    GameOverScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(top = 20.dp, bottom = 20.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
        ) {
            Row(

                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "SCORE: 0050",
                    fontSize = 18.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.weight(1f),
                    color = Color.White
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically

                ) {
                    Text(
                        text = "LIVES:",
                        fontSize = 18.sp,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )
                    AndroidHead(
                        modifier = Modifier
                            .size(15.dp),
                        color = Color.Green
                    )
                    AndroidHead(
                        modifier = Modifier
                            .size(15.dp),
                        color = Color.Green
                    )
                    AndroidHead(
                        modifier = Modifier
                            .size(15.dp),
                        color = Color.Green
                    )
                }
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                AndroidHead(
                    modifier = Modifier.size(50.dp),
                    color = Color.Green
                )
                AndroidHead(
                    modifier = Modifier.size(50.dp),
                    color = Color.Red
                )
                AndroidHead(
                    modifier = Modifier.size(50.dp),
                    color = Color.Blue
                )
                AndroidHead(
                    modifier = Modifier.size(50.dp),
                    color = Color.Yellow
                )
                AndroidHead(
                    modifier = Modifier.size(50.dp),
                    color = Color.Green
                )
            }
        }
        Column(
            modifier = Modifier
                .fillMaxWidth(),
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            PlayerPlane(
                modifier = Modifier
                    .size(50.dp)
                    .align(Alignment.CenterHorizontally)
            )
            Text(
                modifier = Modifier
                    .background(Color(208, 198, 198, 77))
                    .fillMaxWidth()
                    .padding(top = 10.dp, bottom = 10.dp),
                textAlign = TextAlign.Center,
                fontSize = 20.sp,
                color = Color.White,
                text = "PRESS START"
            )
        }
    }
}

@Composable
fun GameOverScreen(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ){
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            AndroidHead(
                modifier = Modifier
                    .size(60.dp),
                color = Color.Green
            )
            AndroidHead(
                modifier = Modifier
                    .size(60.dp),
                color = Color.Red
            )
            AndroidHead(
                modifier = Modifier
                    .size(60.dp),
                color = Color.Blue
            )
            AndroidHead(
                modifier = Modifier
                    .size(60.dp),
                color = Color.Yellow
            )
            AndroidHead(
                modifier = Modifier
                    .size(60.dp),
                color = Color.Green
            )
        }
        Text(
            text = "GAME OVER",
            color = Color.White,
            fontSize = 67.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun AndroidHead (modifier: Modifier = Modifier, color: Color) {
    Image(
        painter = painterResource(R.drawable.outline_android_24),
        contentDescription = "Android Head",
        modifier = modifier,
        colorFilter = ColorFilter.tint(color),
    )
}

@Composable
fun PlayerPlane(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(R.drawable.baseline_keyboard_arrow_up_24),
        contentDescription = "Android Head",
        modifier = modifier
    )
}