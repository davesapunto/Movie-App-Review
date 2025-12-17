package com.example.zinc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.zinc.ui.theme.Zinc400
import com.example.zinc.ui.theme.Zinc600
import com.example.zinc.ui.theme.Zinc700
import com.example.zinc.ui.theme.Zinc900

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Home()
        }
    }
}

@Composable
fun Home(){
    Screen()
}

@Composable
fun Screen(){
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Zinc900),
        contentAlignment = Alignment.Center

    ){
        login_components()
    }

}

@Composable
private fun login_components(){
    Box(
        modifier = Modifier
            .size(600.dp),
        contentAlignment = Alignment.TopCenter

    ){
        Column(
            modifier = Modifier
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally

        ){
            Zinc_Logo()
            Zinc_Title()
            Zinc_Input()
        }
    }
}


@Composable
fun Zinc_Logo(){
    Box(
        modifier = Modifier
            .size(size = 70.dp)
            .clip(RoundedCornerShape(5.dp))
            .background(color = Zinc600),

        contentAlignment = Alignment.Center
    ){
        Box(
            modifier = Modifier
                .size(size = 40.dp)
                .clip(RoundedCornerShape(50.dp))
                .background(color = Zinc900)
        )
    }
}
@Composable
private fun Zinc_Title(){
    Box(
        modifier = Modifier
            .size(width = 200.dp, height = 85.dp),
    ){
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()){
            Text(
                text = "ZINC",
                fontSize = 30.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.White,
                textAlign = TextAlign.Center,
                fontFamily = FontFamily.Monospace
            )
            Text(
                text = "Welcome back, Film Lover",
                color = Zinc400,
                textAlign = TextAlign.Center,
                fontFamily = FontFamily.Monospace
            )
        }

    }
}

@Composable
private fun Zinc_Input(){
    Column(
        verticalArrangement = Arrangement.spacedBy(5.dp, Alignment.CenterVertically),
        modifier = Modifier
            .size(300.dp, 500.dp)
            .padding(top = 100.dp)

    ){
        Text(
            text="Email: ",
            color = Color.White
        )
        Box(
            modifier = Modifier
                .padding(bottom = 20.dp)
                .border(1.dp, Color.White)
                .size(300.dp, 35.dp)
        )
        Text(
            text="Password: ",
            color = Color.White,
        )
        Box(
            modifier = Modifier

                .border(1.dp, Color.White)
                .size(300.dp, 35.dp)
        )
        Box(
            modifier = Modifier
                .padding(top = 50.dp)
                .border(1.dp, Color.White)
                .size(150.dp, 35.dp)
                .align(Alignment.CenterHorizontally),
            contentAlignment = Alignment.Center

        ){
            Text(
                text="Google",
                color = Color.White
            )
        }
    }
}

