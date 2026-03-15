package com.example.lxa9mars

import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lxa9mars.ui.theme.Läxa9marsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            Läxa9marsTheme {
                val navController = rememberNavController()

                NavHost(navController = navController, startDestination = "main") {
                    composable("main") {
                        MainScreen(navController)
                    }

                    composable("textscreen") {
                        TextScreen()
                    }
                }
            }
        }
    }
}

@Composable
fun MainScreen(navController: NavController) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color(0xFF87CEEB) // Himmelsblå
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 20.dp)
            ) {

                Box(
                    modifier = Modifier
                        .background(Color.Red)
                        .padding(horizontal = 90.dp, vertical = 35.dp)
                ) {
                    Text(
                        text = "RUBRIK",
                        color = Color.Black,
                        fontSize = 40.sp
                    )
                }

                Box(//vita rektangeln
                    modifier = Modifier
                        .padding(top = 60.dp)
                        .background(Color.White)
                        .padding(10.dp)
                        .size(width = 450.dp, height = 120.dp)
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        
                        Row(modifier = Modifier.padding(top = 10.dp)) {
                            Redbox("1")
                            Redbox("2")
                            Redbox("3")
                        }
                    }
                }
            }

            Button(
                onClick = {
                    navController.navigate("textscreen")
                },
                modifier = Modifier
                    .padding(bottom = 30.dp)
                    .align(Alignment.BottomCenter)
                    .size(width = 280.dp, height = 100.dp),
                shape = RectangleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Blue,
                    contentColor = Color.Black
                )
            ) {
                Text(text = "Läs mer", fontSize = 40.sp)
            }
        }
    }
}

@Composable
fun Redbox(nummer: String) {
    Box(
        modifier = Modifier
            .padding(10.dp)
            .background(Color.Red)
            .size(width = 80.dp, height = 80.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(text = nummer, color = Color.Black, fontSize = 40.sp)
    }
}

@Composable
fun TextScreen() {
  //Scaffold - bakgrundsfärg på nästa vy också
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color(0xFF87CEEB) // Samma blåa färg
    ) { innerPadding ->
        Text(
            text = "Läs mer",
            modifier = Modifier
                .padding(innerPadding)
                .padding(top = 60.dp, start = 20.dp),
            fontSize = 30.sp
        )
    }
}

@Preview(showBackground = true)
@Composable
fun BackgroundPreview() {
    Läxa9marsTheme {
        MainScreen(rememberNavController())
    }
}
