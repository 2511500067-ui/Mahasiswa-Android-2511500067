package com.a2511500067.mahasiswa.util

import org.json.JSONObject
import retrofit2.Response

/**
 * Mengekstrak pesan error dari body JSON server atau fallback ke HTTP message.
 */
fun parseErrorMessage(response: Response<*>): String {
    return try {
        val raw = response.errorBody()?.string()
        if (raw.isNullOrEmpty()) return response.message()
        JSONObject(raw).optString("message", response.message())
    } catch (_: Exception) {
        response.message()
    }
}
