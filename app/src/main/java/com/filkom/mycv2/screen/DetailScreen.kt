package com.filkom.mycv2.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun detail(
    nim: String,
    nama: String,
    email: String,
    alamat: String,
    onDaftar: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "DETAIL",
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 20.dp)
        )

        Text(text = "NIM: $nim", fontSize = 16.sp, modifier = Modifier.padding(4.dp))
        Text(text = "Nama: $nama", fontSize = 16.sp, modifier = Modifier.padding(4.dp))
        Text(text = "Email: $email", fontSize = 16.sp, modifier = Modifier.padding(4.dp))
        Text(text = "Alamat: $alamat", fontSize = 16.sp, modifier = Modifier.padding(4.dp))

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onDaftar,
            modifier = Modifier.fillMaxWidth(0.5f)
        ) {
            Text("DAFTAR")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DetailPreview() {
    detail(
        nim = "235150407111034",
        nama = "Samuel",
        email = "samuel@email.com",
        alamat = "Malang",
        onDaftar = {}
    )
}
