package fr.atelc.postflow.models

data class Post(
    val id: Int,
    val userId: Int,
    val title: String,
    val body: String,
    val isFavorite: Boolean = false
    ) {
     // Générée automatiquement depuis l'id
     val imageUrl: String get() = "https://picsum.photos/seed/$id/400/200"
    }
