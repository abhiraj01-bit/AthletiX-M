package com.example.athletix.feature.tests

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.athletix.R

private val tests = listOf(
    R.string.test_vertical_jump,
    R.string.test_situps,
    R.string.test_pushups,
    R.string.test_pullups,
    R.string.test_shuttle,
    R.string.test_endurance,
    R.string.test_flexibility,
    R.string.test_agility_ladder,
    R.string.test_height_weight,
)

@Composable
fun TestInterfaceScreen(padding: PaddingValues, onPicked: (Int, Uri) -> Unit, onRecord: (Int) -> Unit = {}) {
    val selected = remember { mutableStateOf<Int?>(null) }

    val pickVideo = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument(),
        onResult = { uri ->
            val test = selected.value
            if (uri != null && test != null) onPicked(test, uri)
        }
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(16.dp)
    ) {
        Text(
            text = stringResource(R.string.title_tests),
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(12.dp))
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(tests) { resId ->
                val isSelected = selected.value == resId
                OutlinedCard(onClick = { selected.value = resId }) {
                    Column(Modifier.padding(16.dp)) {
                        Text(text = stringResource(resId), fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal)
                    }
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Button(
            onClick = { pickVideo.launch(arrayOf("video/*")) },
            enabled = selected.value != null,
            modifier = Modifier.fillMaxWidth()
        ) { Text(stringResource(R.string.action_upload_video)) }
        Spacer(Modifier.height(8.dp))
        FilledTonalButton(
            onClick = { selected.value?.let { onRecord(it) } },
            enabled = selected.value != null,
            modifier = Modifier.fillMaxWidth()
        ) { Text(stringResource(R.string.action_record_video)) }
        Spacer(Modifier.height(8.dp))
        // After pick, navigation occurs to analysis screen
    }
}
