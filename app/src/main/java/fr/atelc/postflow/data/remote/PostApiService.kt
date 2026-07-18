package fr.atelc.postflow.data.remote

import retrofit2.http.GET
import retrofit2.http.Path

interface PostApiService {

    // Récupérer tous les posts
    @GET("posts")
    suspend fun getPosts(): List<PostDto>

    // Récupérer un post par son id
    @GET("posts/{id}")
    suspend fun getPostById(@Path("id") id: Int): PostDto
}
