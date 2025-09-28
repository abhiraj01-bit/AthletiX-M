package com.example.athletix.feature.profile

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.athletix.R

@Composable
fun ProfileScreen(padding: PaddingValues, onOpenAuth: () -> Unit = {}) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(16.dp)
    ) {
        Text(
            text = stringResource(R.string.title_profile),
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(12.dp))
        Text(text = stringResource(R.string.section_account))
        Divider(Modifier.padding(vertical = 8.dp))
        androidx.compose.material3.ListItem(
            headlineContent = { Text(stringResource(R.string.item_name)) },
            supportingContent = { Text("Athlete") }
        )
        androidx.compose.material3.ListItem(
            headlineContent = { Text(stringResource(R.string.item_email)) },
            supportingContent = { Text("athlete@example.com") }
        )
        Spacer(Modifier.height(16.dp))
        Text(text = stringResource(R.string.section_preferences))
        Divider(Modifier.padding(vertical = 8.dp))
        androidx.compose.material3.ListItem(
            headlineContent = { Text(stringResource(R.string.item_language)) },
            supportingContent = { Text(stringResource(R.string.language_system_default)) }
        )
        androidx.compose.material3.ListItem(
            headlineContent = { Text(stringResource(id = R.string.action_sign_in)) },
            supportingContent = { Text(stringResource(id = R.string.action_open_auth_desc)) },
            modifier = Modifier
                .padding(top = 8.dp)
                .clickable { onOpenAuth() }
        )
    }
}
