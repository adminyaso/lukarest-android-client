package com.lukasoft.lukarest.ui.components

import android.content.Context
import android.content.Intent
import androidx.core.content.FileProvider
import com.lukasoft.lukarest.data.api.ApiClient
import com.lukasoft.lukarest.data.api.TaskMediaDto
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

suspend fun openTaskProof(context: Context, taskId: String, proof: TaskMediaDto): String? {
    val response = ApiClient.tasksService.downloadTaskMedia(taskId, proof.id)
    val bytes = if (response.isSuccessful) response.body()?.let { body ->
        withContext(Dispatchers.IO) { body.bytes() }
    } else null
    if (!response.isSuccessful || bytes == null || bytes.isEmpty()) {
        return "Kanıt açılamadı (${response.code()})."
    }
    val isVideo = proof.mediaType.startsWith("video/")
    val file = withContext(Dispatchers.IO) {
        val dir = File(context.cacheDir, "task-proofs").apply { mkdirs() }
        File(dir, "${proof.id}.${if (isVideo) "mp4" else "jpg"}").apply { writeBytes(bytes) }
    }
    val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
    val view = Intent(Intent.ACTION_VIEW).setDataAndType(uri, proof.mediaType)
        .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    return try {
        context.startActivity(view)
        null
    } catch (_: Exception) {
        "Kanıt dosyası açılamadı."
    }
}
