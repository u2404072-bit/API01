package com.example.api01.apiinterface

import com.example.api01.MyData
import retrofit2.Call
import retrofit2.http.GET

interface ApiInterface {

    @GET("products")
    fun getProductData() : Call<MyData>
}