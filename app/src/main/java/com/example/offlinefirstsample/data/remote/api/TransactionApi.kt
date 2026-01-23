package com.example.offlinefirstsample.data.remote.api

import com.example.offlinefirstsample.data.remote.dto.TransactionDto
import retrofit2.http.GET

interface TransactionApi {
    @GET("transactions")
    suspend fun getTransactions(): List<TransactionDto>
}
