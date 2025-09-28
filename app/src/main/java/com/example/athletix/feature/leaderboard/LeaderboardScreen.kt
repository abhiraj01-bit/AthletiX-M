package com.example.athletix.feature.leaderboard

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.athletix.R

private data class Entry(val rank: Int, val name: String, val score: Int, val region: String)

@Composable
fun LeaderboardScreen(padding: PaddingValues) {
    val levels = listOf(
        R.string.level_district,
        R.string.level_state,
        R.string.level_national
    )
    val selected = remember { mutableStateOf(levels.first()) }
    val items = remember(selected.value) {
        List(20) { i -> Entry(i + 1, "Athlete ${i + 1}", 1000 - i * 7, "${stringResource(selected.value)}") }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(16.dp)
    ) {
        Text(text = stringResource(R.string.title_leaderboard), style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)

        androidx.compose.foundation.layout.Row(modifier = Modifier.padding(top = 12.dp)) {
            levels.forEach { lvl ->
                AssistChip(
                    onClick = { selected.value = lvl },
                    label = { Text(stringResource(lvl)) },
                    colors = AssistChipDefaults.assistChipColors(),
                    modifier = Modifier.padding(end = 8.dp)
                )
            }
        }

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(items) { e ->
                androidx.compose.material3.ListItem(
                    headlineContent = { Text("#${e.rank} • ${e.name}") },
                    supportingContent = { Text("${e.region}") },
                    trailingContent = { Text(e.score.toString(), fontWeight = FontWeight.Bold) }
                )
            }
        }
    }
}
