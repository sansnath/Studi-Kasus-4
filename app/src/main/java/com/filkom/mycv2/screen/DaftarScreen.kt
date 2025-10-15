package com.filkom.mycv2.screen


import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.filkom.mycv2.data.UserDataStore
import com.filkom.mycv2.screen.viewmodel.AuthViewModel
import kotlinx.coroutines.launch

@Composable
fun Daftar(
    onSimpan: (String, String, String, String) -> Unit,
    authViewModel: AuthViewModel = viewModel()
) {
    val context = LocalContext.current
    val userDataStore = remember { UserDataStore(context) }
    val scope = rememberCoroutineScope()

    var nim by remember { mutableStateOf("") }
    var nama by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var alamat by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "DAFTAR", style = MaterialTheme.typography.titleLarge)

        OutlinedTextField(
            value = nim,
            onValueChange = { nim = it },
            label = { Text("NIM") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
        )

        OutlinedTextField(
            value = nama,
            onValueChange = { nama = it },
            label = { Text("Nama") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
        )

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
        )

        OutlinedTextField(
            value = alamat,
            onValueChange = { alamat = it },
            label = { Text("Alamat") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
        )

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
        )

        if (errorMessage.isNotEmpty()) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        Button(
            onClick = {
                if (nim.isEmpty() || nama.isEmpty() || email.isEmpty() || password.isEmpty()) {
                    errorMessage = "Semua field wajib diisi"
                } else {
                    scope.launch {
                        userDataStore.saveUser(nim, nama, email, alamat, password)
                        onSimpan(nim, nama, email, alamat)
                    }
                }
            },
            modifier = Modifier
                .padding(top = 16.dp)
                .fillMaxWidth(0.5f)
        ) {
            Text("SIMPAN")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DaftarPreview() {
    Daftar(onSimpan = { _, _, _, _ -> })
}


@Preview(showBackground = true)
@Composable
fun DaftarPreviewContent() {
    var nim by remember { mutableStateOf("235150407111034") }
    var nama by remember { mutableStateOf("Samuel") }
    var email by remember { mutableStateOf("samuel@email.com") }
    var alamat by remember { mutableStateOf("Malang") }
    var password by remember { mutableStateOf("12345") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "DAFTAR (Preview)", style = MaterialTheme.typography.titleLarge)

        OutlinedTextField(value = nim, onValueChange = {}, label = { Text("NIM") }, modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp))
        OutlinedTextField(value = nama, onValueChange = {}, label = { Text("Nama") }, modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp))
        OutlinedTextField(value = email, onValueChange = {}, label = { Text("Email") }, modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp))
        OutlinedTextField(value = alamat, onValueChange = {}, label = { Text("Alamat") }, modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp))
        OutlinedTextField(value = password, onValueChange = {}, label = { Text("Password") }, modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp))

        Button(onClick = {}, modifier = Modifier.padding(top = 16.dp).fillMaxWidth(0.5f)) {
            Text("SIMPAN")
        }
    }
}
