package com.gameworld.app

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView

private val AnimeColors = darkColorScheme(
    primary = Color(0xFFFF6FAE),
    secondary = Color(0xFF6FD3FF),
    background = Color(0xFF1B1030),
    surface = Color(0xFF2B1B4D),
    onBackground = Color.White,
    onSurface = Color.White
)

private val ClassicColors = lightColorScheme(
    primary = Color(0xFF2E5BFF),
    secondary = Color(0xFF00B894),
    background = Color(0xFFF4F6FB),
    surface = Color.White
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var anime by remember { mutableStateOf(true) }
            var openGame by remember { mutableStateOf<Game?>(null) }

            MaterialTheme(
                colorScheme = if (anime) AnimeColors else ClassicColors,
                shapes = Shapes(
                    medium = RoundedCornerShape(22.dp),
                    large = RoundedCornerShape(30.dp)
                )
            ) {
                val game = openGame
                if (game == null) {
                    TrainHome(
                        anime = anime,
                        onToggleStyle = { anime = !anime },
                        onOpen = { openGame = it }
                    )
                } else {
                    GameScreen(game = game, onBack = { openGame = null })
                }
            }
        }
    }
}

@Composable
fun TrainHome(anime: Boolean, onToggleStyle: () -> Unit, onOpen: (Game) -> Unit) {
    val cs = MaterialTheme.colorScheme
    val context = LocalContext.current
    var chosen by remember { mutableStateOf(categories[0]) }
    val bob by rememberInfiniteTransition(label = "train").animateFloat(
        initialValue = 0f,
        targetValue = -4f,
        animationSpec = infiniteRepeatable(tween(300), RepeatMode.Reverse),
        label = "bob"
    )

    Box(Modifier.fillMaxSize()) {
        TrainBackdrop(anime)

        Column(Modifier.fillMaxSize().padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "GameWorld",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Black,
                    color = cs.onBackground,
                    modifier = Modifier.weight(1f)
                )
                FilledTonalButton(onClick = onToggleStyle) {
                    Text(if (anime) "✨ Аниме" else "🎨 Обычная")
                }
            }

            LazyRow(
                contentPadding = PaddingValues(vertical = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.Bottom,
                modifier = Modifier.offset(y = bob.dp)
            ) {
                item { TrainCar("🚂", "Старт", cs.primary, selected = false, anime = anime) {} }
                items(categories) { cat ->
                    TrainCar(cat.emoji, cat.title, cat.color, selected = cat == chosen, anime = anime) {
                        chosen = cat
                    }
                }
            }
            RailTrack(anime)

            Spacer(Modifier.height(12.dp))
            Text(
                "${chosen.emoji} ${chosen.title}",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = cs.onBackground
            )
            Spacer(Modifier.height(10.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(chosen.games) { game ->
                    Surface(
                        onClick = {
                            if (game.isWeb) {
                                onOpen(game)
                            } else {
                                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(game.url)))
                            }
                        },
                        shape = MaterialTheme.shapes.medium,
                        color = cs.surface,
                        border = BorderStroke(if (anime) 3.dp else 1.dp, chosen.color),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(game.emoji, fontSize = 28.sp)
                            Spacer(Modifier.width(12.dp))
                            Text(
                                game.title,
                                fontWeight = FontWeight.SemiBold,
                                color = cs.onSurface,
                                modifier = Modifier.weight(1f)
                            )
                            Text(
                                if (game.isWeb) "▶" else "↗",
                                color = chosen.color,
                                fontWeight = FontWeight.Black
                            )
                        }
                    }
                }
            }
        }
    }
}

/** Фон: аниме — тёмный градиент со звёздами, обычная — светлый с мягкими облаками. */
@Composable
fun TrainBackdrop(anime: Boolean) {
    val cs = MaterialTheme.colorScheme
    Canvas(
        Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(cs.background, cs.surface)))
    ) {
        if (anime) {
            listOf(0.10f to 0.12f, 0.82f to 0.08f, 0.62f to 0.30f, 0.22f to 0.46f, 0.90f to 0.58f, 0.40f to 0.80f)
                .forEach { (x, y) ->
                    drawCircle(Color.White.copy(alpha = 0.7f), radius = 2.5.dp.toPx(), center = Offset(size.width * x, size.height * y))
                }
        } else {
            listOf(0.15f to 0.20f, 0.80f to 0.35f, 0.50f to 0.70f).forEach { (x, y) ->
                drawCircle(Color.White.copy(alpha = 0.55f), radius = 60.dp.toPx(), center = Offset(size.width * x, size.height * y))
            }
        }
    }
}

/** Рельсы со шпалами под поездом. */
@Composable
fun RailTrack(anime: Boolean) {
    val rail = if (anime) Color(0xFF6FD3FF) else Color(0xFF2B3A55)
    val sleeper = if (anime) Color(0xFFB07CFF) else Color(0xFF9FB4D6)
    Canvas(Modifier.fillMaxWidth().height(26.dp)) {
        val step = 16.dp.toPx()
        var x = 0f
        while (x < size.width) {
            drawRect(sleeper, topLeft = Offset(x, size.height * 0.35f), size = Size(8.dp.toPx(), size.height * 0.5f))
            x += step
        }
        drawRect(rail, topLeft = Offset(0f, size.height * 0.2f), size = Size(size.width, 3.dp.toPx()))
        drawRect(rail, topLeft = Offset(0f, size.height * 0.7f), size = Size(size.width, 3.dp.toPx()))
    }
}

/** Вагон: кузов с окном, табличка, колёса и рама. Толщина обводки зависит от темы. */
@Composable
fun TrainCar(emoji: String, label: String, color: Color, selected: Boolean, anime: Boolean, onClick: () -> Unit) {
    val ink = if (anime) Color(0xFF1B1030) else Color(0xFF2B3A55)
    val window = if (anime) Color.White else Color(0xFFEAF3FF)
    val borderWidth = when {
        selected && anime -> 5.dp
        selected -> 3.dp
        anime -> 3.dp
        else -> 1.dp
    }
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Surface(
            onClick = onClick,
            shape = RoundedCornerShape(if (anime) 22.dp else 16.dp),
            color = color,
            border = BorderStroke(borderWidth, ink),
            shadowElevation = if (selected) 10.dp else 2.dp,
            modifier = Modifier.size(width = 112.dp, height = 84.dp)
        ) {
            Column(
                Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Box(
                    Modifier
                        .size(width = 64.dp, height = 18.dp)
                        .clip(RoundedCornerShape(9.dp))
                        .background(window)
                )
                Spacer(Modifier.height(4.dp))
                Text(emoji, fontSize = 26.sp)
                Text(label, fontWeight = FontWeight.Bold, fontSize = 12.sp, color = ink)
            }
        }
        Canvas(Modifier.size(width = 112.dp, height = 24.dp)) {
            drawRect(ink, topLeft = Offset(size.width * 0.12f, size.height * 0.4f), size = Size(size.width * 0.76f, 4.dp.toPx()))
            listOf(0.22f, 0.78f).forEach { x ->
                drawCircle(ink, radius = 11.dp.toPx(), center = Offset(size.width * x, size.height / 2))
                drawCircle(Color(0xFFFFE066), radius = 4.dp.toPx(), center = Offset(size.width * x, size.height / 2))
            }
        }
    }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun GameScreen(game: Game, onBack: () -> Unit) {
    var web by remember { mutableStateOf<WebView?>(null) }

    BackHandler {
        val view = web
        if (view != null && view.canGoBack()) view.goBack() else onBack()
    }

    Column(Modifier.fillMaxSize().padding(8.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад")
            }
            Text(game.title, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
        }
        AndroidView(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp)),
            factory = { ctx ->
                WebView(ctx).apply {
                    settings.javaScriptEnabled = true
                    settings.domStorageEnabled = true
                    webViewClient = WebViewClient()
                    webChromeClient = WebChromeClient()
                    loadUrl(game.url)
                    web = this
                }
            }
        )
    }
}
