package com.example.athletix.feature.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.stringResource
import com.example.athletix.R

@Composable
fun OnboardingScreen(onFinished: () -> Unit) {
    val page = remember { mutableIntStateOf(0) }
    val pages = listOf(
        PageData(title = R.string.onb_title_ai, body = R.string.onb_body_ai),
        PageData(title = R.string.onb_title_emg, body = R.string.onb_body_emg),
        PageData(title = R.string.onb_title_leaderboards, body = R.string.onb_body_leaderboards)
    )

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .clip(MaterialTheme.shapes.medium)
                    .background(
                        Brush.linearGradient(
                            listOf(
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.25f),
                                MaterialTheme.colorScheme.secondary.copy(alpha = 0.25f)
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                coil.compose.AsyncImage(
                    model = "https://cdn.builder.io/api/v1/image/assets%2F727c740a9aad43a689c45ca4f2faaa52%2Fac5501e105544a1c83104bfefd1d4504?format=webp&width=800",
                    contentDescription = null,
                    modifier = Modifier.fillMaxWidth().padding(24.dp),
                    contentScale = androidx.compose.ui.layout.ContentScale.Fit
                )
            }
            Spacer(Modifier.height(24.dp))
            Text(text = stringResource(id = pages[page.intValue].title), style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
            Spacer(Modifier.height(8.dp))
            Text(text = stringResource(id = pages[page.intValue].body), style = MaterialTheme.typography.bodyLarge, textAlign = TextAlign.Center)
            Spacer(Modifier.height(16.dp))
            Row(horizontalArrangement = Arrangement.Center, modifier = Modifier.fillMaxWidth()) {
                repeat(pages.size) { i ->
                    val active = i == page.intValue
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 4.dp)
                            .size(if (active) 10.dp else 8.dp)
                            .clip(CircleShape)
                            .background(if (active) MaterialTheme.colorScheme.primary else Color.Gray.copy(alpha = 0.4f))
                    )
                }
            }
            Spacer(Modifier.weight(1f))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                FilledTonalButton(onClick = onFinished, modifier = Modifier.weight(1f)) { Text(text = stringResource(id = R.string.onb_skip)) }
                Button(onClick = {
                    if (page.intValue < pages.lastIndex) page.intValue++ else onFinished()
                }, modifier = Modifier.weight(1f)) { Text(text = if (page.intValue < pages.lastIndex) stringResource(id = R.string.onb_next) else stringResource(id = R.string.onb_get_started)) }
            }
        }
    }
}

data class PageData(val title: Int, val body: Int)
