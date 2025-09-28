package com.example.athletix.feature.emg

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.athletix.R

@Composable
fun EMGScreen(padding: PaddingValues, vm: EMGViewModel = viewModel()) {
    val samples by vm.samples.collectAsState()
    val running by vm.running.collectAsState(false)

    LaunchedEffect(Unit) { vm.start() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(16.dp)
    ) {
        Text(text = stringResource(id = R.string.title_emg), style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(12.dp))
        EMGChart(
            data = samples,
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
        )
        Spacer(Modifier.height(12.dp))
        Button(onClick = { if (running) vm.stop() else vm.start() }) {
            Text(text = if (running) stringResource(id = R.string.action_stop) else stringResource(id = R.string.action_start))
        }
    }
}

@Composable
private fun EMGChart(data: List<Float>, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val step = if (data.size > 1) w / (data.size - 1) else w
        val path = Path()
        data.forEachIndexed { i, v ->
            val x = i * step
            val y = h - v * h
            if (i == 0) path.moveTo(0f, y) else path.lineTo(x, y)
        }
        // Grid baseline
        drawLine(color = Color.LightGray, start = Offset(0f, h / 2), end = Offset(w, h / 2), strokeWidth = 2f)
        drawPath(path, color = MaterialTheme.colorScheme.primary, style = Stroke(width = 6f, cap = StrokeCap.Round))
    }
}
