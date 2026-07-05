package com.example.appgreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appgreen.ui.theme.ForestDark
import com.example.appgreen.ui.theme.GreenDark
import com.example.appgreen.ui.theme.GreenPrimary

@Composable
fun HeaderSection() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
            .background(
                Brush.linearGradient(
                    listOf(ForestDark, GreenDark),
                    start = androidx.compose.ui.geometry.Offset(0f, 0f),
                    end = androidx.compose.ui.geometry.Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
                )
            )
    ) {
        // نقاط زخرفية شفافة
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            // نقاط دائرية زخرفية
            repeat(8) { i ->
                Box(
                    modifier = Modifier
                        .offset(
                            x = ((-50 + i * 30) % 200).dp,
                            y = ((-30 + i * 25) % 180).dp
                        )
                        .size((12 + i % 3 * 8).dp)
                        .background(Color.White.copy(alpha = 0.06f), CircleShape)
                )
            }
        }

        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                modifier = Modifier.size(60.dp).rotate(45f),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize().rotate(-45f),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Eco,
                        contentDescription = null,
                        tint = GreenDark,
                        modifier = Modifier.size(30.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text("Green Vision", color = Color.White,
                fontSize = 22.sp, fontWeight = FontWeight.Bold)

            Text("من أجل جزائر خضراء",
                color = Color.White.copy(alpha = 0.8f), fontSize = 13.sp)
        }
    }
}