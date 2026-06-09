package com.th.karaoketv.data.repository

import com.th.karaoketv.data.api.RetrofitClient
import com.th.karaoketv.data.model.SearchResponse
import com.th.karaoketv.utils.Constants

class YoutubeRepository {

    suspend fun search(query: String): SearchResponse? {

        val response =
            RetrofitClient.api.searchVideos(
                query = query,
                apiKey = Constants.API_KEY
            )

        return if (response.isSuccessful) {
            response.body()
        } else {
            null
        }
    }
}