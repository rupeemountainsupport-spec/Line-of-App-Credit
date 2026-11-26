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
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.AmberHighlight
import com.example.ui.theme.IndigoPrimary
import com.example.ui.theme.TealAccent

@Composable
fun WalletIllustration(modifier: Modifier = Modifier, size: Dp = 64.dp) {
  Box(modifier = modifier.size(size), contentAlignment = Alignment.Center) {
    Canvas(modifier = Modifier.size(size)) {
      val w = size.toPx()
      val h = size.toPx()

      // Wallet body
      drawRoundRect(
        brush = Brush.linearGradient(listOf(IndigoPrimary, Color(0xFF5A58D7))),
        topLeft = Offset(w * 0.1f, h * 0.3f),
        size = Size(w * 0.8f, h * 0.6f),
        cornerRadius = CornerRadius(16f, 16f)
      )

      // Wallet flap
      drawRoundRect(
        brush = Brush.linearGradient(listOf(TealAccent, Color(0xFF0D9488))),
        topLeft = Offset(w * 0.1f, h * 0.2f),
        size = Size(w * 0.8f, h * 0.25f),
        cornerRadius = CornerRadius(12f, 12f)
      )

      // Gold clasp button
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
        brush = Brush.linearGradient(listOf(TealAccent, IndigoPrimary))
      )

      // Checkmark inside shield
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

      // Rocket body
      val bodyPath = Path().apply {
        moveTo(w * 0.5f, h * 0.1f)
        quadraticTo(w * 0.7f, h * 0.4f, w * 0.6f, h * 0.7f)
        lineTo(w * 0.4f, h * 0.7f)
        quadraticTo(w * 0.3f, h * 0.4f, w * 0.5f, h * 0.1f)
        close()
      }
      drawPath(bodyPath, brush = Brush.linearGradient(listOf(AmberHighlight, Color(0xFFEA580C))))

      // Fin left
      val leftFin = Path().apply {
        moveTo(w * 0.4f, h * 0.5f)
        lineTo(w * 0.2f, h * 0.75f)
        lineTo(w * 0.4f, h * 0.7f)
        close()
      }
      drawPath(leftFin, color = IndigoPrimary)

      // Fin right
      val rightFin = Path().apply {
        moveTo(w * 0.6f, h * 0.5f)
        lineTo(w * 0.8f, h * 0.75f)
        lineTo(w * 0.6f, h * 0.7f)
        close()
      }
      drawPath(rightFin, color = IndigoPrimary)

      // Window
      drawCircle(
        color = Color.White,
        radius = w * 0.08f,
        center = Offset(w * 0.5f, h * 0.35f)
      )
    }
  }
}
