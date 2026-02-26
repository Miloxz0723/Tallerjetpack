package com.example.miloxzp

import android.graphics.fonts.Font
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

//            ContentScreen()
//            PresentacionDos()
            PresentacionTres()
        }
    }
}


@Composable
fun ContentScreen() {

    Column (modifier = Modifier.background(color = Color.Gray)
        .padding(12.dp)
        .fillMaxSize(),
        verticalArrangement = Arrangement.Center
        ,
        horizontalAlignment = Alignment.CenterHorizontally

    ){
        Row(
//        horizontalArrangement = Arrangement.spacedBy(18.dp, Alignment.CenterHorizontally),
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.Magenta)
                .padding(18.dp)
        ) {
            Text(
                text = "Inicio",
                modifier = Modifier
                    .background(color = Color.Red)
                    .padding(8.dp)
            )
            Text(
                text = "Perfil",
                modifier = Modifier
                    .background(color = Color.Green)
                    .padding(8.dp)

            )
            Text(
                text = "Configuracion",
                modifier = Modifier
                    .background(color = Color.Yellow)
                    .padding(8.dp)
            )
        }

        Text(
            text = "Inicio",
            modifier = Modifier
                .background(color = Color.Blue).padding(8.dp)
        )
        Text(
            text = "Perfil",
            modifier = Modifier
                .background(color = Color.Cyan).padding(8.dp)

        )
        Text(
            text = "Configuracion",
            modifier = Modifier
                .background(color = Color.DarkGray).padding(8.dp)

        )


    }
}


@Composable
@Preview(showBackground = true, showSystemUi = true)
fun PresentacionTres(){
    Column(Modifier.fillMaxSize()) {

        Row(Modifier.weight(1f)) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .background(Color(0xFFEADDFF))
                    .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = "Text composable", fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 16.dp))
                Text(text = "Displays text and follows the recommended Material Design guidelines.", textAlign = TextAlign.Center)
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .background(Color(0xFFD0BCFF)) // Morado medio
                    .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = "Image composable", fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 16.dp))
                Text(text = "Creates a composable that lays out and draws a given Painter class object.", textAlign = TextAlign.Center)
            }
        }

        Row(Modifier.weight(1f)) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .background(Color(0xFFB69DF8)) // Morado oscuro
                    .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = "Row composable", fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 16.dp))
                Text(text = "A layout composable that places its children in a horizontal sequence.", textAlign = TextAlign.Center)
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .background(Color(0xFFF6EDFF))
                    .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = "Column composable", fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 16.dp))
                Text(text = "A layout composable that places its children in a vertical sequence.", textAlign = TextAlign.Center)
            }
        }
    }



}