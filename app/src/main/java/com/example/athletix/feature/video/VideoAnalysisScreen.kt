package com.example.athletix.feature.video

import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.athletix.R

@Composable
fun VideoAnalysisScreen(padding: PaddingValues, testResId: Int?, videoUri: Uri?) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(16.dp)
    ) {
        Text(
            text = stringResource(R.string.title_analysis),
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(8.dp))
        Text(text = stringResource(R.string.label_selected_test, testResId?.let { stringResource(it) } ?: "—"))
        if (videoUri != null) {
            Spacer(Modifier.height(8.dp))
            Surface(tonalElevation = 2.dp, modifier = Modifier.fillMaxWidth()) {
                // Placeholder thumbnail container
                androidx.compose.foundation.Image(
                    painter = painterResource(id = R.drawable.ic_launcher_foreground),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                        .padding(24.dp),
                    contentScale = ContentScale.Fit
                )
            }
        }
        Spacer(Modifier.height(12.dp))
        Text(text = stringResource(R.string.section_metrics), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(8.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            MetricCard(title = stringResource(R.string.metric_form_score), value = "86", sub = "/ 100")
            MetricCard(title = stringResource(R.string.metric_reps), value = "25", sub = "reps")
        }
        Spacer(Modifier.height(12.dp))
        Text(text = stringResource(R.string.section_qualitative))
        Divider(Modifier.padding(vertical = 8.dp))
        Text(text = stringResource(R.string.copy_form_feedback))
        Spacer(Modifier.height(12.dp))
        Text(text = stringResource(R.string.section_recommendations), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(8.dp))
        RecommendationCard(headline = stringResource(R.string.rec_training_focus), body = stringResource(R.string.rec_training_body))
        RecommendationCard(headline = stringResource(R.string.rec_nutrition_focus), body = stringResource(R.string.rec_nutrition_body))
        RecommendationCard(headline = stringResource(R.string.rec_safety_focus), body = stringResource(R.string.rec_safety_body))
        Spacer(Modifier.height(16.dp))
        Text(text = stringResource(R.string.section_processing))
        Spacer(Modifier.height(6.dp))
        LinearProgressIndicator(progress = { 0.66f }, modifier = Modifier.fillMaxWidth())
    }
}

@Composable
private fun MetricCard(title: String, value: String, sub: String) {
    Card(colors = CardDefaults.cardColors(), modifier = Modifier.weight(1f)) {
        Column(Modifier.padding(16.dp)) {
            Text(text = title, style = MaterialTheme.typography.labelLarge)
            Spacer(Modifier.height(6.dp))
            Row(verticalAlignment = Alignment.Bottom) {
                Text(text = value, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Spacer(Modifier.width(6.dp))
                Text(text = sub, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

@Composable
private fun RecommendationCard(headline: String, body: String) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text(text = headline, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(6.dp))
            Text(text = body)
        }
    }
}
