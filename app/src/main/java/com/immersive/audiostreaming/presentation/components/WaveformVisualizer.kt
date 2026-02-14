package com.immersive.audiostreaming.presentation.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import kotlin.math.sin
import kotlin.random.Random

/**
 * Custom waveform visualizer using Compose Canvas.
 * Animates when audio is playing.
 * 
 * Features:
 * - Smooth wave animation
 * - Responds to playback state
 * - Customizable colors
 * - Performance optimized
 */
@Composable
fun WaveformVisualizer(
    isPlaying: Boolean,
    modifier: Modifier = Modifier,
    color: Color = Color(0xFF6200EE),
    barCount: Int = 50
) {
    val infiniteTransition = rememberInfiniteTransition(label = "waveform")
    
    val animationProgress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "waveform_progress"
    )
    
    // Generate random amplitudes for bars
    val amplitudes = remember {
        List(barCount) { Random.nextFloat() * 0.5f + 0.5f }
    }
    
    Canvas(modifier = modifier.fillMaxSize()) {
        if (isPlaying) {
            drawAnimatedWaveform(
                progress = animationProgress,
                amplitudes = amplitudes,
                color = color,
                barCount = barCount
            )
        } else {
            drawStaticWaveform(
                color = color.copy(alpha = 0.3f),
                barCount = barCount
            )
        }
    }
}

private fun DrawScope.drawAnimatedWaveform(
    progress: Float,
    amplitudes: List<Float>,
    color: Color,
    barCount: Int
) {
    val width = size.width
    val height = size.height
    val barWidth = width / barCount
    val centerY = height / 2
    
    for (i in 0 until barCount) {
        val x = i * barWidth + barWidth / 2
        
        // Calculate bar height with animation
        val phase = (progress + i * 10) % 360
        val amplitude = amplitudes[i]
        val animatedHeight = (sin(Math.toRadians(phase.toDouble())) * amplitude * centerY).toFloat()
        
        // Draw bar
        drawLine(
            color = color,
            start = Offset(x, centerY - animatedHeight.coerceAtLeast(0f)),
            end = Offset(x, centerY + animatedHeight.coerceAtLeast(0f)),
            strokeWidth = barWidth * 0.6f
        )
    }
}

private fun DrawScope.drawStaticWaveform(
    color: Color,
    barCount: Int
) {
    val width = size.width
    val height = size.height
    val barWidth = width / barCount
    val centerY = height / 2
    val staticHeight = height * 0.1f
    
    for (i in 0 until barCount) {
        val x = i * barWidth + barWidth / 2
        
        drawLine(
            color = color,
            start = Offset(x, centerY - staticHeight),
            end = Offset(x, centerY + staticHeight),
            strokeWidth = barWidth * 0.6f
        )
    }
}

/**
 * Alternative waveform style using smooth curves.
 */
@Composable
fun SmoothWaveformVisualizer(
    isPlaying: Boolean,
    modifier: Modifier = Modifier,
    color: Color = Color(0xFF6200EE)
) {
    val infiniteTransition = rememberInfiniteTransition(label = "smooth_waveform")
    
    val phase1 by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "phase1"
    )
    
    val phase2 by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "phase2"
    )
    
    Canvas(modifier = modifier.fillMaxSize()) {
        if (isPlaying) {
            drawSmoothWave(phase1, color, amplitude = 0.3f)
            drawSmoothWave(phase2, color.copy(alpha = 0.5f), amplitude = 0.2f)
        }
    }
}

private fun DrawScope.drawSmoothWave(
    phase: Float,
    color: Color,
    amplitude: Float
) {
    val width = size.width
    val height = size.height
    val centerY = height / 2
    val points = 100
    
    val path = Path().apply {
        moveTo(0f, centerY)
        
        for (i in 0..points) {
            val x = (i.toFloat() / points) * width
            val normalizedX = (i.toFloat() / points) * 360
            val y = centerY + (sin(Math.toRadians((normalizedX + phase).toDouble())) * 
                    amplitude * height).toFloat()
            
            if (i == 0) {
                moveTo(x, y)
            } else {
                lineTo(x, y)
            }
        }
    }
    
    drawPath(
        path = path,
        color = color,
        style = Stroke(width = 4f)
    )
}
