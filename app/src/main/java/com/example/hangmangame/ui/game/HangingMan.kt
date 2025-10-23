package com.example.hangmangame.ui.game

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.dp

@Composable
fun HangmanPlatform(livesLeft: Int, gameOver: Boolean) {

    // Continuous swinging animation
    val infiniteRotation = rememberInfiniteTransition(label = "")
    val swingAngle by infiniteRotation.animateFloat(
        initialValue = -10f,
        targetValue = 10f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = ""
    )
    // Animate appearance for each part as lives drop
    val headProgress by animateFloatAsState(
        targetValue = if (livesLeft <= 5) 1f else 0f,
        animationSpec = tween(500), label = ""
    )
    val bodyProgress by animateFloatAsState(
        targetValue = if (livesLeft <= 4) 1f else 0f,
        animationSpec = tween(500), label = ""
    )
    val leftLegProgress by animateFloatAsState(
        targetValue = if (livesLeft <= 3) 1f else 0f,
        animationSpec = tween(500), label = ""
    )
    val rightLegProgress by animateFloatAsState(
        targetValue = if (livesLeft <= 2) 1f else 0f,
        animationSpec = tween(500), label = ""
    )
    val leftArmProgress by animateFloatAsState(
        targetValue = if (livesLeft <= 1) 1f else 0f,
        animationSpec = tween(500), label = ""
    )
    val rightArmProgress by animateFloatAsState(
        targetValue = if (livesLeft <= 0) 1f else 0f,
        animationSpec = tween(500), label = ""
    )
    Canvas(
        modifier = Modifier
            .size(200.dp)
            .padding(8.dp)
    ) {
        val w = size.width
        val h = size.height
        //Draw gallows
        // base
        drawLine(
            color = Color.Black,
            start = Offset(0f, h - 10f),
            end = Offset(w, h - 10f),
            strokeWidth = 8f
        )

        // vertical post
        drawLine(
            color = Color.Black,
            start = Offset(w * 0.25f, h - 10f),
            end = Offset(w * 0.25f, h * 0.1f),
            strokeWidth = 8f
        )

        // top beam
        drawLine(
            color = Color.Black,
            start = Offset(w * 0.25f, h * 0.1f),
            end = Offset(w * 0.75f, h * 0.1f),
            strokeWidth = 8f
        )

        // short rope section
        drawLine(
            color = Color.Black,
            start = Offset(w * 0.75f, h * 0.1f),
            end = Offset(w * 0.75f, h * 0.2f),
            strokeWidth = 6f
        )


        // body parts drawn progressively
        val cx = w * 0.75f
        val topY = h * 0.2f

        // head
        if (headProgress > 0f) {
            drawCircle(
                color = Color.Black,
                radius = 40f * headProgress,
                center = Offset(cx, topY + 40f),
                style = Stroke(width = 4f)
            )

            // eyes
            val eyeOffsetX = 15f
            val eyeOffsetY = 30f
            drawCircle(Color.Black, 6f, Offset(cx - eyeOffsetX, topY + eyeOffsetY))
            drawCircle(Color.Black, 6f, Offset(cx + eyeOffsetX, topY + eyeOffsetY))

            // mouth
            val mouthYOffset = if (!gameOver && livesLeft > 0 || gameOver && livesLeft > 0) 40f else 50f
            val mouthAngle = if (!gameOver && livesLeft > 0 || gameOver && livesLeft > 0) 20f else 200f
            drawArc(
                color = Color.Black,
                startAngle = mouthAngle,
                sweepAngle = 140f,
                useCenter = false,
                topLeft = Offset(cx - 15f, topY + mouthYOffset),
                size = Size(30f, 20f),
                style = Stroke(width = 3f)
            )
        }
        // body
        if (bodyProgress > 0f) {
            drawLine(
                Color.Black,
                start = Offset(cx, topY + 80f),
                end = Offset(cx, topY + 180f * bodyProgress),
                strokeWidth = 6f
            )
        }

        // legs
        if (leftLegProgress > 0f) {
            rotate(swingAngle, pivot = Offset(cx, topY + 180f)) {
                drawLine(
                    Color.Black,
                    start = Offset(cx, topY + 180f),
                    end = Offset(cx - 60f * leftLegProgress, topY + 280f),
                    strokeWidth = 6f
                )
            }
        }
        if (rightLegProgress > 0f) {
            rotate(-swingAngle, pivot = Offset(cx, topY + 180f)) {
                drawLine(
                    Color.Black,
                    start = Offset(cx, topY + 180f),
                    end = Offset(cx + 60f * rightLegProgress, topY + 280f),
                    strokeWidth = 6f
                )
            }
        }
        // arms
        if (leftArmProgress > 0f) {
            rotate(swingAngle, pivot = Offset(cx, topY + 80f)) {
                drawLine(
                    Color.Black,
                    start = Offset(cx, topY + 80f),
                    end = Offset(cx - 60f * leftArmProgress, topY + 160f),
                    strokeWidth = 6f
                )
            }
        }
        if (rightArmProgress > 0f) {
            rotate(-swingAngle, pivot = Offset(cx, topY + 80f)) {
                drawLine(
                    Color.Black,
                    start = Offset(cx, topY + 80f),
                    end = Offset(cx + 60f * rightArmProgress, topY + 160f),
                    strokeWidth = 6f
                )
            }
        }
    }
}