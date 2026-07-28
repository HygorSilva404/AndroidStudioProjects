package com.example.cartaovisita

import android.annotation.SuppressLint
import android.icu.text.CaseMap
import android.media.Image
import android.os.Bundle
import androidx.compose.foundation.Image
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cartaovisita.ui.theme.CartaoVisitaTheme
import java.nio.file.WatchEvent

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CartaoVisitaTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) { }
            }
        }
    }
}

@SuppressLint("InvalidColorHexValue")
@Composable
fun mainApp(modifier: Modifier = Modifier){
    Column(
        modifier = Modifier
            .background(Color(0xffbbebba))
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceAround
    ){
        headerApp(
            image = R.drawable.logo_icon,
            fullName = "Hygor Santos",
            title = "Android Developer Extraordinary",
            color = Color(0xff6fad6d)
        )
        footerApp(
            "++55 (62) 98136 2959", "@Hyg0r_442", "hygorsantos141@gmail.com", R.drawable.baseline_email_24, R.drawable.baseline_call_24,R.drawable.share_24px
        )
    }
}

@Composable
fun headerApp(
    image: Int,
    fullName: String,
    title: String,
    color: Color,
    modifier: Modifier = Modifier
){
    Column(
        modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceAround,
    ){
        Image(
            painter = painterResource(id = image),
            contentDescription = null
            )
        Text(
            text = fullName,
            fontSize = 38.sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 2.sp,
            modifier = Modifier
                .padding(15.dp)
        )
        Text(
            text = title,
            fontWeight = FontWeight.SemiBold,
            color = color
        )
    }
}

@Composable
fun footerApp(
    contato: String,
    perfil: String,
    email: String,
    iconEmail: Int,
    iconPhone: Int,
    iconComp: Int,
    modifier: Modifier = Modifier
){
    Column{
        Row(
            modifier
                .padding(bottom = 20.dp)
        ) {
            Icon(
                painter = painterResource(id = iconPhone),
                contentDescription = null,
                modifier
                    .padding(end = 30.dp)
            )
            Text(
                text = contato,
                fontSize = 16.sp
            )
        }
        Row(
            modifier
                .padding(bottom = 20.dp)
        ){
            Icon(
                painter = painterResource(id = iconComp),
                contentDescription = null,
                modifier
                    .padding(end = 30.dp)
            )
            Text(
                text = perfil,
                fontSize = 16.sp
            )
        }
        Row(
            modifier
        ){
            Icon(
                painter = painterResource(id = iconEmail),
                contentDescription = null,
                modifier
                    .padding(end = 30.dp)
            )
            Text(
                text = email,
                fontSize = 16.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CartaoVisitaTheme {
        mainApp()
    }
}