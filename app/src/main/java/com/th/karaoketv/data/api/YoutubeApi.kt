package com.th.karaoketv.data.api

import com.th.karaoketv.data.model.SearchResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface YoutubeApi {

    @GET("search")
    suspend fun searchVideos(

        @Query("part")
        part: String = "snippet",

        @Query("maxResults")
        maxResults: Int = 20,

        @Query("type")
        type: String = "video",

        @Query("q")
        query: String,

        @Query("key")
        apiKey: String

    ): Response<SearchResponse>
}