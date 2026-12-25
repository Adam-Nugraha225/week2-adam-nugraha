package com.example.week2

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.week2.ui.theme.Week2Theme

@Composable
fun IdentityPage(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
    ) {
        Image(
            painter = painterResource(id = R.drawable.foto_profil),
            contentDescription = "Foto Profil",
            modifier = Modifier.size(120.dp),
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Adam Nugraha",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Divisi Mobile Developer • NIM 103012400280",
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium,
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {},
            // Eksperimen Modifier Order:
            // Urutan aktif: background() dulu baru padding() -> area abu-abu membungkus ruang padding di dalam.
            // Alternatif (coba tukar): .padding(16.dp).background(Color.Gray) -> ruang kosong di luar, abu-abu rapat di belakang Button.
            modifier = Modifier
                .background(Color.Gray)
                .padding(16.dp),
        ) {
            Text("Say Hi!")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun IdentityPagePreview() {
    Week2Theme {
        IdentityPage()
    }
}
