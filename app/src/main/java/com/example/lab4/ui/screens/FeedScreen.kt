package com.example.lab4.ui.screens

/*
 * Respuestas de la Ruta B:
 * Si quito el weight de la columna del artículo, la columna toma solo el espacio
 * que necesita y la miniatura puede quedar desplazada o el texto no se ajusta
 * correctamente al espacio restante. El weight hace que la columna ocupe el
 * espacio disponible y que la miniatura conserve su tamaño fijo.
 *
 * El artículo recibe un Modifier porque la pantalla que lo coloca debe decidir
 * su margen y separación. Así el mismo componente puede reutilizarse en otra
 * pantalla con espaciados diferentes sin tener que editar su implementación.
 *
 * Declaración: esta implementación fue completada con apoyo de IA (Codex).
 */

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import com.example.lab4.data.ArticleRepository
import com.example.lab4.model.Article
import com.example.lab4.ui.components.FeedDivider
import com.example.lab4.ui.components.FeedTabs
import com.example.lab4.ui.components.MediumArticle
import com.example.lab4.ui.components.PublicationHeader
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@Composable
fun FeedScreen(
    articles: List<Article>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFFFFCF8))
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        PublicationHeader(
            logoLetter = "N",
            publicationName = "Nexo",
            actionLabel = "Escribir"
        )
        FeedTabs(
            tabs = listOf("Para ti", "Siguiendo", "Destacados"),
            selectedTab = "Para ti"
        )
        FeedDivider()
        articles.forEachIndexed { index, article ->
            MediumArticle(
                article = article,
                avatarColor = avatarColors[index % avatarColors.size],
                thumbnailColor = thumbnailColors[index % thumbnailColors.size]
            )
            if (index < articles.lastIndex) {
                FeedDivider()
            }
        }
    }
}

private val avatarColors = listOf(
    Color(0xFFB86B77),
    Color(0xFF5C8D89),
    Color(0xFFD09A4A)
)

private val thumbnailColors = listOf(
    Color(0xFFD9E8F5),
    Color(0xFFE6D9F2),
    Color(0xFFF1E1C1)
)

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun FeedScreenPreview() {
    com.example.lab4.ui.theme.Lab4Theme {
        FeedScreen(articles = ArticleRepository.articles)
    }
}
