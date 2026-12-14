package com.medalhadomilhao.app

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.cos
import kotlin.math.sin

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MedalhaDoMilhaoApp() }
    }
}

@Composable
private fun MedalhaDoMilhaoApp() {
    val context = LocalContext.current
    var certificateVisible by remember { mutableStateOf(false) }
    var rotationYTouch by remember { mutableFloatStateOf(0f) }
    var rotationXTouch by remember { mutableFloatStateOf(0f) }

    val motion = rememberInfiniteTransition(label = "medal-motion")
    val tiltX by motion.animateFloat(
        initialValue = -8f, targetValue = 8f,
        animationSpec = infiniteRepeatable(
            animation = tween(3600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ), label = "tilt-x"
    )
    val tiltY by motion.animateFloat(
        initialValue = -18f, targetValue = 18f,
        animationSpec = infiniteRepeatable(
            animation = tween(4800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ), label = "tilt-y"
    )

    MaterialTheme(colorScheme = darkColorScheme(
        primary = Color(0xFFB77BEE),
        background = Color(0xFF100A18),
        surface = Color(0xFF24162E)
    )) {
        Box(
            modifier = Modifier.fillMaxSize().background(
                Brush.verticalGradient(
                    listOf(Color(0xFF10091B), Color(0xFF090711), Color(0xFF1B0D24))
                )
            )
        ) {
            BackgroundSparkles()
            Column(
                modifier = Modifier.fillMaxSize()
                    .statusBarsPadding().navigationBarsPadding()
                    .padding(horizontal = 22.dp, vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        "UMA PEQUENA AJUDA…",
                        color = Color(0xFFD7B8F3),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 3.sp
                    )
                    Spacer(Modifier.height(7.dp))
                    Text(
                        "…UM SONHO MILIONÁRIO",
                        color = Color.White,
                        fontSize = 21.sp,
                        fontWeight = FontWeight.Black,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(9.dp))
                    Text(
                        "Você não comprou só um app.\nComprou um lugar na história da minha futura fortuna. 😂",
                        color = Color(0xFFC8BED2),
                        fontSize = 13.sp,
                        textAlign = TextAlign.Center,
                        lineHeight = 19.sp
                    )
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier.size(300.dp)
                            .graphicsLayer {
                                rotationX = tiltX + rotationXTouch
                                rotationY = tiltY + rotationYTouch
                                cameraDistance = 18f * density
                            }
                            .pointerInput(Unit) {
                                detectDragGestures { change, drag ->
                                    change.consume()
                                    rotationYTouch += drag.x * 0.55f
                                    rotationXTouch -= drag.y * 0.55f
                                }
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            Modifier.size(290.dp).background(
                                Brush.radialGradient(
                                    listOf(Color(0x66C98AFF), Color.Transparent)
                                ), CircleShape
                            )
                        )
                        MedalCoin()
                    }
                    Text(
                        "ARRASTE PARA EXAMINAR • MEDALHA 3D",
                        color = Color(0xFFA88DBD),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.2.sp
                    )
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color(0xFF24152F),
                        shape = RoundedCornerShape(18.dp),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp, Color(0xFF68458A)
                        )
                    ) {
                        Column(
                            Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                if (certificateVisible) "🏆 CERTIFICADO DE CONTRIBUIÇÃO"
                                else "TÍTULO CONCEDIDO",
                                color = Color(0xFFFFD778),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 1.sp
                            )
                            Spacer(Modifier.height(6.dp))
                            Text(
                                if (certificateVisible) "Patrocinador(a) do futuro milionário"
                                else "BENFEITOR(A) DO FUTURO MILIONÁRIO",
                                color = Color.White,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            Spacer(Modifier.height(5.dp))
                            Text(
                                if (certificateVisible) "Contribuição simbólica: R$ 1,00 • Gratidão eterna!"
                                else "R$ 1,00 que ficará marcado para sempre.",
                                color = Color(0xFFC7B8D2),
                                fontSize = 11.sp,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                    Spacer(Modifier.height(13.dp))
                    Button(
                        onClick = { certificateVisible = !certificateVisible },
                        modifier = Modifier.fillMaxWidth().height(52.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF8C4BD6)
                        ),
                        shape = RoundedCornerShape(15.dp)
                    ) {
                        Text(
                            if (certificateVisible) "VOLTAR À MEDALHA"
                            else "VER MEU CERTIFICADO 🏅",
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                    Spacer(Modifier.height(9.dp))
                    OutlinedButton(
                        onClick = {
                            val message =
                                "🏅 Eu tenho a Medalha do Milhão! Uma contribuição simbólica de R$ 1,00 para apoiar o sonho de um futuro milionário. 😂"
                            val send = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_TEXT, message)
                            }
                            context.startActivity(
                                Intent.createChooser(send, "Compartilhar conquista")
                            )
                        },
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp, Color(0xFF8E70A8)
                        ),
                        shape = RoundedCornerShape(15.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = Color.White
                        )
                    ) {
                        Text(
                            "COMPARTILHAR MINHA CONQUISTA  ↗",
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                    }
                    Spacer(Modifier.height(10.dp))
                    Text(
                        "Obrigado por fazer parte dessa história. 💜",
                        color = Color(0xFF9E8EAA),
                        fontSize = 10.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

@Composable
private fun BackgroundSparkles() {
    Canvas(Modifier.fillMaxSize()) {
        val points = listOf(
            Offset(size.width * .12f, size.height * .15f),
            Offset(size.width * .86f, size.height * .21f),
            Offset(size.width * .20f, size.height * .72f),
            Offset(size.width * .82f, size.height * .78f),
            Offset(size.width * .50f, size.height * .10f),
            Offset(size.width * .92f, size.height * .55f)
        )
        points.forEachIndexed { index, point ->
            drawCircle(
                Color(0xFFFFD56A).copy(alpha = .32f + (index % 3) * .12f),
                radius = 2.5f + (index % 2) * 2f,
                center = point
            )
        }
    }
}

@Composable
private fun MedalCoin() {
    Box(
        Modifier.size(258.dp)
            .shadow(
                elevation = 24.dp,
                shape = CircleShape,
                ambientColor = Color(0xFFFFC34E),
                spotColor = Color(0xFFFFD66E)
            )
            .background(
                Brush.radialGradient(
                    listOf(Color(0xFFFFF1A8), Color(0xFFE5A72E), Color(0xFF8B4A12))
                ), CircleShape
            )
            .padding(8.dp)
            .background(
                Brush.linearGradient(
                    listOf(Color(0xFFFFECA0), Color(0xFFB96B19), Color(0xFFFFD65B))
                ), CircleShape
            )
            .padding(5.dp)
            .background(
                Brush.radialGradient(
                    listOf(Color(0xFF8E4B1D), Color(0xFF3B1A22), Color(0xFF170D1D))
                ), CircleShape
            )
            .padding(8.dp)
            .background(
                Brush.radialGradient(
                    listOf(Color(0xFFFFD978), Color(0xFFD18A22), Color(0xFF7B3B12))
                ), CircleShape
            )
            .padding(5.dp)
            .background(
                Brush.radialGradient(listOf(Color(0xFF3B2148), Color(0xFF170F23))),
                CircleShape
            ),
        contentAlignment = Alignment.Center
    ) {
        Canvas(Modifier.fillMaxSize()) {
            val center = this.center
            val radius = size.minDimension / 2f
            drawCircle(
                Color(0xFFFFE7A0),
                radius = radius * .94f,
                style = Stroke(width = 3.dp.toPx())
            )
            drawCircle(
                Color(0xFF8D4D16),
                radius = radius * .84f,
                style = Stroke(width = 2.dp.toPx())
            )
            drawCircle(
                Color(0xFFFFE7A0).copy(alpha = .8f),
                radius = radius * .75f,
                style = Stroke(width = 1.dp.toPx())
            )
            for (index in 0 until 36) {
                val angle = Math.toRadians(index * 10.0)
                val inner = radius * .80f
                val outer = radius * .88f
                drawLine(
                    Color(0xFFFFE9A3).copy(alpha = .65f),
                    Offset(
                        center.x + cos(angle).toFloat() * inner,
                        center.y + sin(angle).toFloat() * inner
                    ),
                    Offset(
                        center.x + cos(angle).toFloat() * outer,
                        center.y + sin(angle).toFloat() * outer
                    ),
                    strokeWidth = 1.5.dp.toPx()
                )
            }
            for (index in 0 until 12) {
                val angle = Math.toRadians(index * 30.0)
                val point = Offset(
                    center.x + cos(angle).toFloat() * radius * .69f,
                    center.y + sin(angle).toFloat() * radius * .69f
                )
                drawCircle(Color(0xFFFFF2B5), 2.8.dp.toPx(), point)
            }
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                "✦  MEDALHA  ✦",
                color = Color(0xFFFFF0B7),
                fontSize = 10.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 2.sp
            )
            Text(
                "1",
                fontSize = 112.sp,
                lineHeight = 116.sp,
                fontWeight = FontWeight.Black,
                color = Color(0xFFFFF0A8),
                style = androidx.compose.ui.text.TextStyle(
                    shadow = androidx.compose.ui.graphics.Shadow(
                        color = Color(0xFF5A2600),
                        offset = Offset(5f, 7f),
                        blurRadius = 9f
                    )
                )
            )
            Text(
                "APOIADOR",
                color = Color(0xFFFFF0B7),
                fontSize = 10.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 2.sp
            )
            Text(
                "FUNDADOR DO MILHÃO",
                color = Color(0xFF4C1F16),
                fontSize = 7.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 1.sp
            )
        }
    }
}
