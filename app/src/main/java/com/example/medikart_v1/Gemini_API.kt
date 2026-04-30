//package com.example.medikart_v1
//
//import okhttp3.*
//import okhttp3.MediaType.Companion.toMediaType
//import okhttp3.RequestBody.Companion.toRequestBody
//import org.json.JSONObject
//import java.io.IOException
//
//object GeminiApi {
//
//    private val client = OkHttpClient.Builder()
//        .connectTimeout(30, java.util.concurrent.TimeUnit.SECONDS)
//        .writeTimeout(60, java.util.concurrent.TimeUnit.SECONDS)
//        .readTimeout(60, java.util.concurrent.TimeUnit.SECONDS)
//        .callTimeout(90, java.util.concurrent.TimeUnit.SECONDS)
//        .build()
//
//    private const val MODEL_NAME = "gemini-2.5-flash"
//
//    fun analyzeImage(
//        apiKey: String,
//        prompt: String,
//        base64Image: String,
//        callback: (String) -> Unit
//    ) {
//        val url =
//            "https://generativelanguage.googleapis.com/v1beta/models/$MODEL_NAME:generateContent?key=$apiKey"
//
//        val json = """
//        {
//          "contents": [{
//            "parts": [
//              { "text": "$prompt" },
//              {
//                "inline_data": {
//                  "mime_type": "image/jpeg",
//                  "data": "$base64Image"
//                }
//              }
//            ]
//          }]
//        }
//        """.trimIndent()
//
//        val body = json.toRequestBody("application/json".toMediaType())
//
//        val request = Request.Builder()
//            .url(url)
//            .post(body)
//            .build()
//
//        client.newCall(request).enqueue(object : Callback {
//            override fun onFailure(call: Call, e: IOException) {
//                callback("Error: ${e.message}")
//            }
//
//            override fun onResponse(call: Call, response: Response) {
//                val responseString = response.body?.string() ?: "No response"
//
//                try {
//                    // Parse the JSON
//                    val root = JSONObject(responseString)
//                    val candidates = root.optJSONArray("candidates")
//
//                    if (candidates == null || candidates.length() == 0) {
//                        callback("No response text found.")
//                        return
//                    }
//
//                    // Extract all "text" fields inside "parts"
//                    val candidate = candidates.getJSONObject(0)
//                    val content = candidate.optJSONObject("content")
//                    val parts = content?.optJSONArray("parts")
//
//                    if (parts == null || parts.length() == 0) {
//                        callback("No response text found.")
//                        return
//                    }
//
//                    val finalText = StringBuilder()
//
//                    for (i in 0 until parts.length()) {
//                        val part = parts.getJSONObject(i)
//                        val text = part.optString("text", "")
//                        if (text.isNotBlank()) {
//                            finalText.append(text).append("\n")
//                        }
//                    }
//
//                    if (finalText.isNotBlank()) {
//                        callback(finalText.toString().trim())
//                    } else {
//                        callback("No readable text in response.")
//                    }
//
//                } catch (e: Exception) {
//                    callback("Parsing error: ${e.message}\nRaw: $responseString")
//                }
//            }
//        })
//    }
//}
//

package com.example.medikart_v1

import okhttp3.*
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import java.io.IOException

object GeminiApi {

    private val client = OkHttpClient.Builder()
        .connectTimeout(30, java.util.concurrent.TimeUnit.SECONDS)
        .writeTimeout(60, java.util.concurrent.TimeUnit.SECONDS)
        .readTimeout(60, java.util.concurrent.TimeUnit.SECONDS)
        .callTimeout(90, java.util.concurrent.TimeUnit.SECONDS)
        .build()

    private const val MODEL_NAME = "gemini-2.5-flash"

    fun analyzeImage(
        apiKey: String,
        prompt: String,
        base64Image: String,
        callback: (String) -> Unit
    ) {
        val url =
            "https://generativelanguage.googleapis.com/v1beta/models/$MODEL_NAME:generateContent?key=$apiKey"

        val json = """
        {
          "contents": [{
            "parts": [
              { "text": "$prompt" },
              {
                "inline_data": {
                  "mime_type": "image/jpeg",
                  "data": "$base64Image"
                }
              }
            ]
          }]
        }
        """.trimIndent()

        val body = json.toRequestBody("application/json".toMediaType())

        val request = Request.Builder()
            .url(url)
            .post(body)
            .build()

        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                callback("Error: ${e.message}")
            }

            override fun onResponse(call: Call, response: Response) {
                val responseString = response.body?.string() ?: "No response"
                try {
                    val root = JSONObject(responseString)
                    val candidates = root.optJSONArray("candidates")
                    if (candidates == null || candidates.length() == 0) {
                        callback("No response text found.")
                        return
                    }
                    val candidate = candidates.getJSONObject(0)
                    val content = candidate.optJSONObject("content")
                    val parts = content?.optJSONArray("parts")
                    if (parts == null || parts.length() == 0) {
                        callback("No response text found.")
                        return
                    }
                    val finalText = StringBuilder()
                    for (i in 0 until parts.length()) {
                        val part = parts.getJSONObject(i)
                        val text = part.optString("text", "")
                        if (text.isNotBlank()) finalText.append(text).append("\n")
                    }
                    if (finalText.isNotBlank()) callback(finalText.toString().trim())
                    else callback("No readable text in response.")
                } catch (e: Exception) {
                    callback("Parsing error: ${e.message}\nRaw: $responseString")
                }
            }
        })
    }

    // ── TEXT ONLY — same structure, no inline_data part ───────────
    fun analyzeText(
        apiKey: String,
        prompt: String,
        callback: (String) -> Unit
    ) {
        val url =
            "https://generativelanguage.googleapis.com/v1beta/models/$MODEL_NAME:generateContent?key=$apiKey"

        val json = """
        {
          "contents": [{
            "parts": [
              { "text": "$prompt" }
            ]
          }]
        }
        """.trimIndent()

        val body = json.toRequestBody("application/json".toMediaType())

        val request = Request.Builder()
            .url(url)
            .post(body)
            .build()

        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                callback("Error: ${e.message}")
            }

            override fun onResponse(call: Call, response: Response) {
                val responseString = response.body?.string() ?: "No response"
                try {
                    val root = JSONObject(responseString)
                    val candidates = root.optJSONArray("candidates")
                    if (candidates == null || candidates.length() == 0) {
                        callback("No response text found.")
                        return
                    }
                    val candidate = candidates.getJSONObject(0)
                    val content = candidate.optJSONObject("content")
                    val parts = content?.optJSONArray("parts")
                    if (parts == null || parts.length() == 0) {
                        callback("No response text found.")
                        return
                    }
                    val finalText = StringBuilder()
                    for (i in 0 until parts.length()) {
                        val part = parts.getJSONObject(i)
                        val text = part.optString("text", "")
                        if (text.isNotBlank()) finalText.append(text).append("\n")
                    }
                    if (finalText.isNotBlank()) callback(finalText.toString().trim())
                    else callback("No readable text in response.")
                } catch (e: Exception) {
                    callback("Parsing error: ${e.message}\nRaw: $responseString")
                }
            }
        })
    }
}