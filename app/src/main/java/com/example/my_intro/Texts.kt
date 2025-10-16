package com.example.my_intro

import android.R.attr.font
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.ParagraphStyle
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Intro(modifier: Modifier= Modifier){
    Column(modifier){
        Text(
            text = "Chinmay Patil",
            modifier= Modifier.fillMaxWidth(),
            color = Color.Red,
            fontSize = 50.sp,
            textAlign = TextAlign.Center,
            fontFamily = FontFamily.Cursive,
            fontWeight = FontWeight.Bold,
            letterSpacing = 4.sp,
            textDecoration = TextDecoration.Underline,
            lineHeight = 100.sp,
            overflow = TextOverflow.Ellipsis,
            maxLines = 2,
        )
        Text(
            text="Chinmay Yashwant Patil is a passionate and ambitious B.Tech student in Information and Communication Technology at Pandit Deendayal Energy University, Gandhinagar (2022–2026). He has a strong foundation in Android development, full-stack engineering, and emerging technologies, with hands-on experience in projects that integrate AI, IoT, and real-time systems. Chinmay has interned at Reliance Industries, ElkDocs, and Namo Advisors, where he gained practical experience in software and Android development while honing his problem-solving and system design skills. \n",
            modifier = Modifier.fillMaxWidth(),
            color=Color.DarkGray,
            fontFamily = FontFamily.Monospace
        )
        Text(
            text="He is a published Play Store developer and an active open-source contributor, having participated in Hacktoberfest and HackSquad, where he collaborated with developers worldwide. His technical skill set spans Android (Jetpack Compose, Kotlin, Java), Angular, React, SQL, and Supabase, alongside growing expertise in backend and DevOps. Chinmay enjoys building end-to-end systems with minimal reliance on third-party tools, focusing instead on understanding the underlying technologies deeply.\n"
        )
    }
}