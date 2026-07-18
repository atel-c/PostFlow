package fr.atelc.postflow.data.mappers

import fr.atelc.postflow.data.local.PostEntity
import fr.atelc.postflow.data.remote.PostDto
import fr.atelc.postflow.models.Post

// PostDto (API) → Post (domaine)
fun PostDto.toDomain(): Post {
        return Post(
                    id = id,
                    userId = userId,
                    title = title,
                    body = body,
                )
    }

// PostEntity (Room) → Post (domaine)
fun PostEntity.toDomain(): Post {
        return Post(
                    id = id,
                    userId = userId,
                    title = title,
                    body = body,
                    isFavorite = isFavorite
                )
    }

// Post (domaine) → PostEntity (Room)
fun Post.toEntity(): PostEntity {
        return PostEntity(
                    id = id,
                    userId = userId,
                    title = title,
                    body = body,
                    isFavorite = isFavorite
                )
}