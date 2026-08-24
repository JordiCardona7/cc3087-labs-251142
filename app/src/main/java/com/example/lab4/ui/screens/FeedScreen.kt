package com.example.lab4.ui.screens

/*
 * Laboratorio 7:
 * FeedScreen conserva el estado y FeedContent recibe valores y callbacks.
 *
 * Declaración: esta implementación fue completada con apoyo de IA (Codex).
 */

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab4.data.ArticleRepository
import com.example.lab4.model.Article
import com.example.lab4.ui.components.FeedDivider
import com.example.lab4.ui.components.FeedTabs
import com.example.lab4.ui.components.MediumArticle
import com.example.lab4.ui.components.PublicationHeader

private const val ALL_TAB = "Para ti"
private const val FOLLOWING_TAB = "Siguiendo"
private const val FEATURED_TAB = "Destacados"
private val feedTabs = listOf(ALL_TAB, FOLLOWING_TAB, FEATURED_TAB)

@Composable
fun FeedScreen(
    articles: List<Article>,
    modifier: Modifier = Modifier
) {
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var showShortReadsOnly by rememberSaveable { mutableStateOf(false) }
    var selectedTab by rememberSaveable { mutableStateOf(ALL_TAB) }
    var applauseCount by rememberSaveable { mutableStateOf(0) }

    val normalizedQuery = searchQuery.trim()
    val visibleArticles = articles.filter { article ->
        val matchesSearch = normalizedQuery.isBlank() ||
            article.title.contains(normalizedQuery, ignoreCase = true) ||
            article.author.contains(normalizedQuery, ignoreCase = true)
        val matchesDuration = !showShortReadsOnly || article.readingMinutes <= 5
        val matchesTab = when (selectedTab) {
            FOLLOWING_TAB -> article.isAuthorFollowed
            FEATURED_TAB -> article.isFeatured
            else -> true
        }

        matchesSearch && matchesDuration && matchesTab
    }

    FeedContent(
        visibleArticles = visibleArticles,
        searchQuery = searchQuery,
        onSearchQueryChange = { searchQuery = it },
        showShortReadsOnly = showShortReadsOnly,
        onShortReadsOnlyChange = { showShortReadsOnly = it },
        selectedTab = selectedTab,
        onTabSelected = { selectedTab = it },
        applauseCount = applauseCount,
        onApplaud = { applauseCount += 1 },
        modifier = modifier
    )
}

@Composable
fun FeedContent(
    visibleArticles: List<Article>,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    showShortReadsOnly: Boolean,
    onShortReadsOnlyChange: (Boolean) -> Unit,
    selectedTab: String,
    onTabSelected: (String) -> Unit,
    applauseCount: Int,
    onApplaud: () -> Unit,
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
            tabs = feedTabs,
            selectedTab = selectedTab,
            onTabSelected = onTabSelected
        )
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchQueryChange,
            label = { Text("Buscar por título o autor") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Switch(
                checked = showShortReadsOnly,
                onCheckedChange = onShortReadsOnlyChange
            )
            Text(
                text = "Solo lecturas cortas",
                fontSize = 14.sp,
                color = Color(0xFF555555)
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = visibleArticles.size.toString() + " resultados",
                fontWeight = FontWeight.Bold,
                color = Color(0xFF242424)
            )
            TextButton(onClick = onApplaud) {
                Text(
                    text = "Aplaudir · " + applauseCount,
                    color = Color(0xFF242424)
                )
            }
        }
        FeedDivider()
        if (visibleArticles.isEmpty()) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "No se encontraron artículos",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF242424)
                )
                Text(
                    text = "Cambia la pestaña, la búsqueda o el filtro.",
                    color = Color(0xFF666666)
                )
            }
        } else {
            visibleArticles.forEachIndexed { index, article ->
                MediumArticle(
                    article = article,
                    avatarColor = avatarColors[index % avatarColors.size],
                    thumbnailColor = thumbnailColors[index % thumbnailColors.size]
                )
                if (index < visibleArticles.lastIndex) {
                    FeedDivider()
                }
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
fun FeedContentWithResultsPreview() {
    com.example.lab4.ui.theme.Lab4Theme {
        FeedContent(
            visibleArticles = listOf(ArticleRepository.articles.first()),
            searchQuery = "María",
            onSearchQueryChange = {},
            showShortReadsOnly = false,
            onShortReadsOnlyChange = {},
            selectedTab = ALL_TAB,
            onTabSelected = {},
            applauseCount = 3,
            onApplaud = {}
        )
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun FeedContentEmptyPreview() {
    com.example.lab4.ui.theme.Lab4Theme {
        FeedContent(
            visibleArticles = emptyList(),
            searchQuery = "sin coincidencias",
            onSearchQueryChange = {},
            showShortReadsOnly = false,
            onShortReadsOnlyChange = {},
            selectedTab = ALL_TAB,
            onTabSelected = {},
            applauseCount = 3,
            onApplaud = {}
        )
    }
}
