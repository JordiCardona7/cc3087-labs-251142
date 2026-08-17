package com.example.lab4.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab4.model.Article

@Composable
fun MediumArticle(
    article: Article,
    avatarColor: Color,
    thumbnailColor: Color,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.Top
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .clip(CircleShape)
                        .background(avatarColor)
                )
                Text(
                    text = article.author,
                    fontSize = 12.sp,
                    color = Color(0xFF555555)
                )
            }
            Text(
                text = article.title,
                fontSize = 18.sp,
                lineHeight = 22.sp,
                color = Color(0xFF242424)
            )
            Text(
                text = article.excerpt,
                fontSize = 14.sp,
                lineHeight = 19.sp,
                color = Color(0xFF666666)
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = article.readingMinutes.toString() + " min de lectura",
                    fontSize = 12.sp,
                    color = Color(0xFF777777)
                )
                Text(
                    text = "·",
                    fontSize = 12.sp,
                    color = Color(0xFF777777)
                )
                Text(
                    text = article.date,
                    fontSize = 12.sp,
                    color = Color(0xFF777777)
                )
            }
        }
        Box(
            modifier = Modifier
                .size(80.dp)
                .background(thumbnailColor)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MediumArticlePreview() {
    MediumArticle(
        article = Article(
            author = "María Cifuentes",
            title = "El mapa mental detrás de una interfaz fluida",
            excerpt = "Cómo separar estado, datos y vista antes de que una pantalla crezca.",
            readingMinutes = 6,
            date = "8 ago",
            isAuthorFollowed = true,
            isFeatured = false
        ),
        avatarColor = Color(0xFFB86B77),
        thumbnailColor = Color(0xFFD9E8F5),
        modifier = Modifier.padding(16.dp)
    )
}
