package com.gameworld.app

import androidx.compose.ui.graphics.Color

/**
 * Одна игра.
 * isWeb = true  -> открывается внутри приложения (WebView).
 * isWeb = false -> открывается по ссылке (официальный сайт или Play Store).
 */
data class Game(
    val title: String,
    val url: String,
    val isWeb: Boolean = true,
    val emoji: String = "🎮"
)

/** Вагон поезда = категория игр. */
data class Category(
    val title: String,
    val emoji: String,
    val color: Color,
    val games: List<Game>
)

/**
 * Каталог проверенных официальных страниц.
 * Список ссылок и дата проверки: CATALOG_SOURCES.md.
 */
val categories = listOf(
    Category(
        title = "Головоломки",
        emoji = "🧩",
        color = Color(0xFF6FD3FF),
        games = listOf(
            Game("2048", "https://play2048.co/", emoji = "🔢"),
            Game("Sudoku.com", "https://sudoku.com/", emoji = "🔟"),
            Game("Jigsaw Planet", "https://www.jigsawplanet.com/", emoji = "🧩"),
            Game("Woodoku", "https://woodoku.com/", emoji = "🟫")
        )
    ),
    Category(
        title = "Аркады",
        emoji = "🕹️",
        color = Color(0xFFFF6FAE),
        games = listOf(
            Game("Quick, Draw!", "https://quickdraw.withgoogle.com/", emoji = "✏️"),
            Game("Google Doodle — мини-игры", "https://doodles.google/", emoji = "🎨")
        )
    ),
    Category(
        title = "Шахматы",
        emoji = "♟️",
        color = Color(0xFF9B8CFF),
        games = listOf(
            Game("Lichess", "https://lichess.org/", emoji = "♞"),
            Game("Chess.com — против компьютера", "https://www.chess.com/play/computer", emoji = "♟️")
        )
    ),
    Category(
        title = "Из магазина",
        emoji = "📱",
        color = Color(0xFF5CE1A0),
        games = listOf(
            Game(
                title = "Geometry Dash Lite",
                url = "https://play.google.com/store/apps/details?id=com.robtopx.geometryjumplite",
                isWeb = false,
                emoji = "🟩"
            ),
            Game(
                title = "Subway Surfers",
                url = "https://play.google.com/store/apps/details?id=com.kiloo.subwaysurf",
                isWeb = false,
                emoji = "🚆"
            ),
            Game(
                title = "Temple Run 2",
                url = "https://play.google.com/store/apps/details?id=com.imangi.templerun2",
                isWeb = false,
                emoji = "🏃"
            ),
            Game(
                title = "Minecraft (платная игра)",
                url = "https://play.google.com/store/apps/details?id=com.mojang.minecraftpe",
                isWeb = false,
                emoji = "⛏️"
            )
        )
    )
)
