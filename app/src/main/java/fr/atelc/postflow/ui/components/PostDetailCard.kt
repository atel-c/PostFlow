package fr.atelc.postflow.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import fr.atelc.postflow.R
import fr.atelc.postflow.models.Post
import fr.atelc.postflow.ui.theme.PostFlowTheme

@Composable
fun PostDetailCard(
    post: Post,
    onFavoriteClick: () -> Unit,
    modifier: Modifier = Modifier
    ) {

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.extraLarge,
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {

        Column(
            modifier = Modifier.padding(16.dp)
            ) {

            AsyncImage(
                model = post.imageUrl,
                contentDescription = post.title,
                modifier = Modifier
                .fillMaxWidth()
                .height(240.dp)
                .clip(MaterialTheme.shapes.large),
                contentScale = ContentScale.Crop,
                placeholder = painterResource(R.drawable.img_placeholder),
                error = painterResource(R.drawable.img_placeholder)
            )

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
                ) {

                Column(
                    modifier = Modifier.weight(1f)
                    ) {

                    Text(
                        text = post.title.replaceFirstChar { it.uppercase() },
                        style = MaterialTheme.typography.headlineSmall
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Auteur: ${post.userId}",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                        fontStyle = FontStyle.Italic,
                    )
                }

                FavoriteButton(
                    isFavorite = post.isFavorite,
                    onToggle = onFavoriteClick,
                    modifier = Modifier.align(Alignment.Top)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = post.body,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PostDetailCardPreview() {

    PostFlowTheme {

        PostDetailCard(
            post = Post(
                id = 1,
                userId = 5,
                title = "Créer une application Android moderne",
                body = "Jetpack Compose simplifie énormément la création d'interfaces. Dans cet écran de détail, nous affichons l'ensemble du contenu d'un article sans limitation du nombre de lignes afin d'améliorer l'expérience utilisateur.",
                isFavorite = true
                ),
            onFavoriteClick = {}
        )
    }
}
