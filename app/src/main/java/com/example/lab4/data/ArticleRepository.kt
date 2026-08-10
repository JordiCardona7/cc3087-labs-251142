package com.example.lab4.data

import com.example.lab4.model.Article

object ArticleRepository {
    val articles: List<Article> = listOf(
        Article(
            author = "María Cifuentes",
            title = "El mapa mental detrás de una interfaz fluida",
            excerpt = "Cómo separar estado, datos y vista antes de que una pantalla crezca.",
            readTimeMinutes = 6,
            date = "8 ago"
        ),
        Article(
            author = "Nicolás Batz",
            title = "Cuando automatizar pruebas sí acelera al equipo",
            excerpt = "Una guía breve para elegir qué validar primero en un proyecto móvil.",
            readTimeMinutes = 7,
            date = "5 ago"
        ),
        Article(
            author = "Elena Quiroa",
            title = "La deuda técnica que cabe en una decisión pequeña",
            excerpt = "Por qué nombrar bien una pieza hoy evita horas de mantenimiento mañana.",
            readTimeMinutes = 4,
            date = "2 ago"
        )
    )
}
