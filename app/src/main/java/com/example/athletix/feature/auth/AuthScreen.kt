package com.example.athletix.feature.auth

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.athletix.R

@Composable
fun AuthScreen(padding: PaddingValues) {
    val email = remember { mutableStateOf("") }
    val password = remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(16.dp)
    ) {
        Text(text = stringResource(R.string.title_auth), style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(value = email.value, onValueChange = { email.value = it }, label = { Text(stringResource(R.string.auth_email)) }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = password.value, onValueChange = { password.value = it }, label = { Text(stringResource(R.string.auth_password)) }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(12.dp))
        Button(onClick = { /* no-op */ }, modifier = Modifier.fillMaxWidth()) { Text(stringResource(R.string.auth_sign_in)) }
        Spacer(Modifier.height(8.dp))
        Button(onClick = { /* no-op */ }, modifier = Modifier.fillMaxWidth()) { Text(stringResource(R.string.auth_sign_up)) }
        Spacer(Modifier.height(8.dp))
        Button(onClick = { /* no-op */ }, modifier = Modifier.fillMaxWidth()) { Text(stringResource(R.string.auth_google)) }
    }
}
