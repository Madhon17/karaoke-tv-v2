package com.th.karaoketv.data.model

data class VideoItemResponse(
    val id: Id,
    val snippet: Snippet
)

data class Id(
    val videoId: String?
)

data class Snippet(
    val title: String,
    val thumbnails: Thumbnails
)

data class Thumbnails(
    val medium: Thumbnail
)

data class Thumbnail(
    val url: String
)