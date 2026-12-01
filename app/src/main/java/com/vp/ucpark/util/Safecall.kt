package com.vp.ucpark.util

import kotlinx.coroutines.CancellationException
import retrofit2.HttpException
import java.io.IOException

// Hasil pemanggilan API: Success (ada data) atau Error (ada pesan).
sealed class ApiResult<out T> {
    data class Success<T>(val data: T) : ApiResult<T>()
    data class Error(val message: String) : ApiResult<Nothing>()
}

suspend fun <T> safeCall(block: suspend () -> T): ApiResult<T> {
    return try {
        ApiResult.Success(block())
    } catch (e: CancellationException) {
        throw e
    } catch (e: IOException) {
        ApiResult.Error("Tidak bisa terhubung ke server. Cek koneksi internet.")
    } catch (e: HttpException) {
        ApiResult.Error("Server bermasalah (kode ${e.code()})")
    } catch (e: Exception) {
        ApiResult.Error(e.message ?: "Terjadi kesalahan")
    }
}