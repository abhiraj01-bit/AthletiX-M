package com.example.athletix.feature.camera

import android.content.ContentValues
import android.os.Build
import android.provider.MediaStore
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner
import androidx.camera.view.PreviewView
import androidx.camera.view.LifecycleCameraController
import androidx.camera.view.video.AudioConfig
import androidx.camera.video.MediaStoreOutputOptions
import androidx.camera.video.Recording
import androidx.camera.view.video.ExperimentalVideo
import androidx.camera.view.video.OutputFileResults
import androidx.camera.view.video.Quality
import androidx.camera.view.video.QualitySelector
import androidx.camera.view.video.VideoRecordEvent
import androidx.camera.view.video.VideoSpec
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.FilledTonalButton
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.Locale

@OptIn(ExperimentalVideo::class)
@Composable
fun CameraScreen(padding: PaddingValues, testResId: Int?, onComplete: (android.net.Uri) -> Unit) {
    val context = LocalContext.current
    val lifecycleOwner: LifecycleOwner = LocalLifecycleOwner.current

    val permissions = if (Build.VERSION.SDK_INT >= 33) arrayOf(
        android.Manifest.permission.CAMERA,
        android.Manifest.permission.RECORD_AUDIO
    ) else arrayOf(
        android.Manifest.permission.CAMERA,
        android.Manifest.permission.RECORD_AUDIO
    )

    var granted by remember { mutableStateOf(false) }
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { res ->
        granted = res.values.all { it }
    }

    LaunchedEffect(Unit) { launcher.launch(permissions) }

    val controller = remember {
        LifecycleCameraController(context).apply {
            setEnabledUseCases(
                LifecycleCameraController.IMAGE_CAPTURE or
                    LifecycleCameraController.VIDEO_CAPTURE or
                    LifecycleCameraController.PREVIEW
            )
            val qs = QualitySelector.from(Quality.FHD, Quality.HD)
            val vs = VideoSpec.builder().setQualitySelector(qs).build()
            videoCaptureQualitySelector = qs
            videoCaptureVideoSpec = vs
        }
    }

    LaunchedEffect(lifecycleOwner) {
        controller.bindToLifecycle(lifecycleOwner)
    }

    val recording: MutableState<Recording?> = remember { mutableStateOf(null) }

    Surface(modifier = Modifier.fillMaxSize().padding(padding), color = MaterialTheme.colorScheme.background) {
        if (!granted) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Button(onClick = { launcher.launch(permissions) }) { Text("Grant camera & microphone") }
            }
        } else {
            Box(Modifier.fillMaxSize()) {
                AndroidView(
                    factory = {
                        PreviewView(it).apply {
                            implementationMode = PreviewView.ImplementationMode.COMPATIBLE
                            controller.bindToLifecycle(lifecycleOwner)
                            this.controller = controller
                        }
                    },
                    modifier = Modifier.fillMaxSize()
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .align(Alignment.BottomCenter),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FilledTonalButton(
                        onClick = {
                            if (recording.value == null) {
                                val name = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(System.currentTimeMillis())
                                val contentValues = ContentValues().apply {
                                    put(MediaStore.MediaColumns.DISPLAY_NAME, "athletix_${name}")
                                    put(MediaStore.MediaColumns.MIME_TYPE, "video/mp4")
                                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                                        put(MediaStore.Video.Media.RELATIVE_PATH, "Movies/AthletiX")
                                    }
                                }
                                val outputOptions = MediaStoreOutputOptions.Builder(
                                    context.contentResolver,
                                    MediaStore.Video.Media.EXTERNAL_CONTENT_URI
                                ).setContentValues(contentValues).build()

                                val rec = controller.startRecording(
                                    outputOptions,
                                    AudioConfig.create(true),
                                    ContextCompat.getMainExecutor(context)
                                ) { event ->
                                    when (event) {
                                        is VideoRecordEvent.Finalize -> {
                                            event.outputResults.outputUri?.let { onComplete(it) }
                                            recording.value = null
                                        }
                                        is VideoRecordEvent.Start -> { /* started */ }
                                        else -> {}
                                    }
                                }
                                recording.value = rec
                            } else {
                                recording.value?.stop()
                            }
                        }
                    ) {
                        Text(if (recording.value == null) "Start Recording" else "Stop Recording")
                    }
                }
            }
        }
    }
}
