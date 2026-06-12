package com.example.callerid

import com.google.gson.Gson
import okhttp3.*
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.IOException

data class CallerResponse(val data: List<CallerData>?)
data class CallerData(
    val first_name: String?,
    val last_name: String?,
    val resourceType: String?,
    val username: String?,
    val city: String?
)

object ApiClient {
    private val client = OkHttpClient()
    private val gson = Gson()
    private const val BASE_URL = "https://shenas.vsrv.ir/api/callerId"

    fun fetchCallerInfo(mobile: String, callback: (String?) -> Unit) {
        val url = "$BASE_URL?mobile=$mobile"
        val json = "{\"mobile\": \"$mobile\"}"
        val body = json.toRequestBody("application/json".toMediaType())

        val request = Request.Builder()
            .url(url)
            .post(body)
            .addHeader("authorization", "Bearer 4818043|Wqh16dCz0ot5JhzwaF7Mk83vDi6kytr3sQCK3Hwh7153c192")
            .addHeader("x-api-key", "duudhdhs18q8hr83iek")
            .addHeader("content-type", "application/json")
            .addHeader("accept", "application/json")
            .build()

        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                callback(null)
            }

            override fun onResponse(call: Call, response: Response) {
                if (!response.isSuccessful) {
                    callback(null)
                    return
                }

                val responseBody = response.body?.string()
                if (responseBody != null) {
                    try {
                        val callerResponse = gson.fromJson(responseBody, CallerResponse::class.java)
                        val firstResult = callerResponse.data?.firstOrNull()
                        if (firstResult != null) {
                            val fullName = "${firstResult.first_name ?: ""} ${firstResult.last_name ?: ""}".trim()
                            callback(if (fullName.isEmpty()) "Unknown" else fullName)
                        } else {
                            callback("No name found")
                        }
                    } catch (e: Exception) {
                        callback("Parse Error")
                    }
                } else {
                    callback(null)
                }
            }
        })
    }
}
