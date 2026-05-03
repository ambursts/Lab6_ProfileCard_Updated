package com.example.profilecardupdated

//copied imports from lab 1, also kept the ones originally given here
//just deleted extra ones that grayed out as needed
import androidx.compose.foundation.Image
import androidx.compose.foundation.background

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth

import androidx.compose.material3.Text

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier



import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box

import androidx.compose.foundation.layout.Spacer

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme


import androidx.compose.runtime.Composable
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale

import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import org.jetbrains.compose.resources.painterResource
import profilecardupdated.composeapp.generated.resources.Res

import profilecardupdated.composeapp.generated.resources.profile

//copied code from my lab, only had to make 2 changes
//Used in-class activity week to make compatible with Compose
@Composable
fun App() {
    //tried to use my ProfileCardTheme but error occurred so i switched to default
    //not in multiplatform
    MaterialTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF1B2A4A)),
            contentAlignment = Alignment.Center
        ) {
            ProfileCard()
        }
    }
}

@Composable
fun ProfileCard() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            //used the original syntax just changed name to the location "profile" to get my picture
            painter = painterResource(Res.drawable.profile),
            contentDescription = "Profile picture",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Amber Boyd",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Hello, my name is Amber and I am currently in school working towards three Associate Degrees and a Masters. It is very difficult but I am very thankful for the support I get from my friends, family, and teachers.",
            fontSize = 15.sp,
            color = Color(0xFFB0BEC5),
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
        )
    }
}
//default syntax
//import profilecardupdated.composeapp.generated.resources.compose_multiplatform
//painter = painterResource(Res.drawable.compose_multiplatform),
