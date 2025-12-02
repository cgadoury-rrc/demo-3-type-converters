package com.cgadoury.coopdemo3typeconverters.api

import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

/**
 * Purpose - Nhl Api - an object to communicate with the nhl api using moshi and retrofit
 */
object NhlApi {

    // base url - the base url used to make api calls to the nhl api
    private val BASE_URL = "https://api-web.nhle.com/"

    // moshi - used to serialize/ deserialize json objects from api calls
    private val moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    // retrofit - used to make api calls to the nhl api
    private val retrofit = Retrofit.Builder()
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .baseUrl(BASE_URL)
        .build()

    // retrofitService - used as a public accessor for making nhl api calls
    val retrofitService: NhlApiService by lazy {
        retrofit.create(NhlApiService::class.java)
    }
}