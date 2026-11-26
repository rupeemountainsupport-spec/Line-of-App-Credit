package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.AmberHighlight
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.GreenAccent
import com.example.ui.theme.NavyPrimary

@Composable
fun GaugeIllustration(modifier: Modifier = Modifier, size: Dp = 64.dp) {
  Box(modifier = modifier.size(size), contentAlignment = Alignment.Center) {
    Canvas(modifier = Modifier.size(size)) {
      val w = size.toPx()
      val h = size.toPx()
      val radius = w * 0.4f

      // Draw gauge arc segments (Red, Amber, Green)
      drawArc(
        color = ErrorRed,
        startAngle = 180f,
        sweepAngle = 60f,
        useCenter = false,
        style = Stroke(width = w * 0.12f)
      )
      drawArc(
        color = AmberHighlight,
        startAngle = 240f,
        sweepAngle = 60f,
        useCenter = false,
        style = Stroke(width = w * 0.12f)
      )
      drawArc(
        color = GreenAccent,
        startAngle = 300f,
        sweepAngle = 60f,
        useCenter = false,
        style = Stroke(width = w * 0.12f)
      )

      // Needle pointing to green (excellent)
      drawLine(
        color = NavyPrimary,
        start = Offset(w * 0.5f, h * 0.6f),
        end = Offset(w * 0.75f, h * 0.35f),
        strokeWidth = 6f
      )
      drawCircle(
        color = NavyPrimary,
        radius = 8f,
        center = Offset(w * 0.5f, h * 0.6f)
      )
    }
  }
}

@Composable
fun WalletIllustration(modifier: Modifier = Modifier, size: Dp = 64.dp) {
  Box(modifier = modifier.size(size), contentAlignment = Alignment.Center) {
    Canvas(modifier = Modifier.size(size)) {
      val w = size.toPx()
      val h = size.toPx()

      drawRoundRect(
        brush = Brush.linearGradient(listOf(NavyPrimary, Color(0xFF3B82F6))),
        topLeft = Offset(w * 0.1f, h * 0.3f),
        size = Size(w * 0.8f, h * 0.6f),
        cornerRadius = CornerRadius(16f, 16f)
      )
      drawRoundRect(
        brush = Brush.linearGradient(listOf(GreenAccent, Color(0xFF10B981))),
        topLeft = Offset(w * 0.1f, h * 0.2f),
        size = Size(w * 0.8f, h * 0.25f),
        cornerRadius = CornerRadius(12f, 12f)
      )
      drawCircle(
        color = AmberHighlight,
        radius = w * 0.08f,
        center = Offset(w * 0.7f, h * 0.35f)
      )
    }
  }
}

@Composable
fun ShieldIllustration(modifier: Modifier = Modifier, size: Dp = 64.dp) {
  Box(modifier = modifier.size(size), contentAlignment = Alignment.Center) {
    Canvas(modifier = Modifier.size(size)) {
      val w = size.toPx()
      val h = size.toPx()

      val path = Path().apply {
        moveTo(w * 0.5f, h * 0.1f)
        lineTo(w * 0.85f, h * 0.25f)
        lineTo(w * 0.85f, h * 0.55f)
        quadraticTo(w * 0.85f, h * 0.85f, w * 0.5f, h * 0.95f)
        quadraticTo(w * 0.15f, h * 0.85f, w * 0.15f, h * 0.55f)
        lineTo(w * 0.15f, h * 0.25f)
        close()
      }

      drawPath(
        path = path,
        brush = Brush.linearGradient(listOf(GreenAccent, NavyPrimary))
      )

      val checkPath = Path().apply {
        moveTo(w * 0.35f, h * 0.5f)
        lineTo(w * 0.45f, h * 0.6f)
        lineTo(w * 0.68f, h * 0.38f)
      }
      drawPath(
        path = checkPath,
        color = Color.White,
        style = Stroke(width = 6f)
      )
    }
  }
}

@Composable
fun RocketIllustration(modifier: Modifier = Modifier, size: Dp = 64.dp) {
  Box(modifier = modifier.size(size), contentAlignment = Alignment.Center) {
    Canvas(modifier = Modifier.size(size)) {
      val w = size.toPx()
      val h = size.toPx()

      val bodyPath = Path().apply {
        moveTo(w * 0.5f, h * 0.1f)
        quadraticTo(w * 0.7f, h * 0.4f, w * 0.6f, h * 0.7f)
        lineTo(w * 0.4f, h * 0.7f)
        quadraticTo(w * 0.3f, h * 0.4f, w * 0.5f, h * 0.1f)
        close()
      }
      drawPath(bodyPath, brush = Brush.linearGradient(listOf(AmberHighlight, Color(0xFFEA580C))))

      drawCircle(
        color = Color.White,
        radius = w * 0.08f,
        center = Offset(w * 0.5f, h * 0.35f)
      )
    }
  }
}
