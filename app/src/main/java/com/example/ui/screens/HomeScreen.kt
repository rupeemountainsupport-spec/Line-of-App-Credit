package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.HeadsetMic
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.User
import com.example.ui.components.WalletIllustration
import com.example.ui.theme.AmberHighlight
import com.example.ui.theme.IndigoPrimary
import com.example.ui.theme.TealAccent

@Composable
fun HomeScreen(
  user: User,
  onApplyClick: () -> Unit,
  onWithdrawClick: () -> Unit,
  onNavigateHome: () -> Unit,
  onNavigateOrders: () -> Unit,
  onNavigateProfile: () -> Unit,
  onNavigateContact: () -> Unit
) {
  val bgCol = MaterialTheme.colorScheme.background
  Scaffold(
    bottomBar = {
      NavigationBar {
        NavigationBarItem(
          selected = true,
          onClick = onNavigateHome,
          icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
          label = { Text("Home") },
          modifier = Modifier.testTag("nav_home")
        )
        NavigationBarItem(
          selected = false,
          onClick = onNavigateOrders,
          icon = { Icon(Icons.Default.ReceiptLong, contentDescription = "Orders") },
          label = { Text("Repay") },
          modifier = Modifier.testTag("nav_orders")
        )
        NavigationBarItem(
          selected = false,
          onClick = onNavigateProfile,
          icon = { Icon(Icons.Default.Person, contentDescription = "Me") },
          label = { Text("Me") },
          modifier = Modifier.testTag("nav_me")
        )
      }
    }
  ) { paddingValues ->
    Column(
      modifier = Modifier
        .fillMaxSize()
        .background(
          Brush.verticalGradient(
            listOf(Color(0xFFE8F5E9), bgCol)
          )
        )
        .padding(paddingValues)
        .verticalScroll(rememberScrollState())
        .padding(16.dp)
    ) {
      // Top Greeting Row
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Column {
          Text(
            text = "Hello~ 👋",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
          )
          val maskedPhone = if (user.phone.length == 10) {
            "+91 ${user.phone.take(3)}****${user.phone.takeLast(2)}"
          } else "+91 8879290965"
          Text(
            text = maskedPhone,
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
          )
        }
        Surface(
          shape = CircleShape,
          color = MaterialTheme.colorScheme.surface,
          shadowElevation = 2.dp,
          modifier = Modifier
            .size(48.dp)
            .clickable(onClick = onNavigateContact)
            .testTag("support_button")
        ) {
          Box(contentAlignment = Alignment.Center) {
            Icon(
              Icons.Default.HeadsetMic,
              contentDescription = "Support",
              tint = IndigoPrimary
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(24.dp))

      // Main Credit Limit Card
      Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
      ) {
        Column(
          modifier = Modifier.padding(20.dp)
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Column {
              Text(
                text = "CreditNest",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = IndigoPrimary
              )
              Text(
                text = "Maximum credit limit",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
              )
            }
            WalletIllustration(size = 56.dp)
          }

          Spacer(modifier = Modifier.height(16.dp))

          val limitStr = "₹%,d".format(user.approvedLimit)
          Text(
            text = limitStr,
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.testTag("credit_limit_text")
          )

          Spacer(modifier = Modifier.height(16.dp))

          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            Column {
              Text("Low interest", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
              Text("0.05%/day", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = TealAccent)
            }
            Column {
              Text("Period", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
              Text("365 days", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onSurface)
            }
          }

          Spacer(modifier = Modifier.height(16.dp))

          // Honest status chip
          Surface(
            shape = RoundedCornerShape(8.dp),
            color = AmberHighlight.copy(alpha = 0.2f)
          ) {
            Text(
              text = "Subject to eligibility check",
              fontSize = 12.sp,
              fontWeight = FontWeight.Medium,
              color = Color(0xFFB45309),
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
            )
          }

          Spacer(modifier = Modifier.height(20.dp))

          Button(
            onClick = {
              if (user.kycStep >= 3) {
                onWithdrawClick()
              } else {
                onApplyClick()
              }
            },
            modifier = Modifier
              .fillMaxWidth()
              .height(52.dp)
              .testTag("apply_withdraw_button"),
            shape = RoundedCornerShape(26.dp),
            colors = ButtonDefaults.buttonColors(containerColor = IndigoPrimary)
          ) {
            Text(
              text = if (user.kycStep >= 3) "Withdraw Now" else "Apply Now",
              fontSize = 16.sp,
              fontWeight = FontWeight.Bold
            )
          }

          Spacer(modifier = Modifier.height(12.dp))

          Row(
            modifier = Modifier.align(Alignment.CenterHorizontally),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Icon(
              Icons.Default.Security,
              contentDescription = "Secure",
              tint = TealAccent,
              modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = "Safe . Secure . Trusted",
              fontSize = 12.sp,
              color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(24.dp))

      // Get Credit in 3 Steps Card
      Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
      ) {
        Column(
          modifier = Modifier.padding(16.dp)
        ) {
          Text(
            text = "Get Credit in 3 Steps",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
          )
          Spacer(modifier = Modifier.height(16.dp))
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
          ) {
            StepIndicator(stepNumber = "1", label = "Fill info", isDone = user.kycStep >= 1)
            Text("--->", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f))
            StepIndicator(stepNumber = "2", label = "Eligibility", isDone = user.kycStep >= 2)
            Text("--->", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f))
            StepIndicator(stepNumber = "3", label = "Get Credit", isDone = user.kycStep >= 3)
          }
        }
      }
    }
  }
}

@Composable
fun StepIndicator(stepNumber: String, label: String, isDone: Boolean) {
  Column(horizontalAlignment = Alignment.CenterHorizontally) {
    Box(
      modifier = Modifier
        .size(36.dp)
        .clip(CircleShape)
        .background(if (isDone) TealAccent else IndigoPrimary.copy(alpha = 0.2f)),
      contentAlignment = Alignment.Center
    ) {
      Text(
        text = stepNumber,
        color = if (isDone) Color.White else IndigoPrimary,
        fontWeight = FontWeight.Bold
      )
    }
    Spacer(modifier = Modifier.height(4.dp))
    Text(
      text = label,
      fontSize = 12.sp,
      color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
    )
  }
}
