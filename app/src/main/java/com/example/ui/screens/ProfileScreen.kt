package com.example.ui.screens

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.ContactSupport
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.SystemUpdate
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.User
import com.example.ui.components.WalletIllustration
import com.example.ui.theme.GreenAccent
import com.example.ui.theme.NavyPrimary

@Composable
fun ProfileScreen(
  user: User,
  onNavigateHome: () -> Unit,
  onNavigateOrders: () -> Unit,
  onNavigateProfile: () -> Unit,
  onNavigatePersonalInfo: () -> Unit,
  onNavigatePrivacy: () -> Unit,
  onNavigateContact: () -> Unit,
  onLogout: () -> Unit
) {
  var showLogoutDialog by remember { mutableStateOf(false) }
  var showUpdateDialog by remember { mutableStateOf(false) }

  if (showLogoutDialog) {
    AlertDialog(
      onDismissRequest = { showLogoutDialog = false },
      title = { Text("Log Out") },
      text = { Text("Are you sure you want to log out of Line of App Credit?") },
      confirmButton = {
        TextButton(
          onClick = {
            showLogoutDialog = false
            onLogout()
          },
          modifier = Modifier.testTag("confirm_logout_button")
        ) {
          Text("Log Out", color = Color.Red)
        }
      },
      dismissButton = {
        TextButton(onClick = { showLogoutDialog = false }) {
          Text("Cancel")
        }
      }
    )
  }

  if (showUpdateDialog) {
    AlertDialog(
      onDismissRequest = { showUpdateDialog = false },
      title = { Text("Check Update") },
      text = { Text("You are currently using the latest version of Line of App Credit (v1.0).") },
      confirmButton = {
        TextButton(onClick = { showUpdateDialog = false }) {
          Text("OK")
        }
      }
    )
  }

  Scaffold(
    bottomBar = {
      NavigationBar {
        NavigationBarItem(
          selected = false,
          onClick = onNavigateHome,
          icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
          label = { Text("Home") }
        )
        NavigationBarItem(
          selected = false,
          onClick = onNavigateOrders,
          icon = { Icon(Icons.Default.ReceiptLong, contentDescription = "Orders") },
          label = { Text("Orders") }
        )
        NavigationBarItem(
          selected = true,
          onClick = onNavigateProfile,
          icon = { Icon(Icons.Default.Person, contentDescription = "Me") },
          label = { Text("Me") },
          modifier = Modifier.testTag("nav_me")
        )
      }
    }
  ) { paddingValues ->
    LazyColumn(
      modifier = Modifier
        .fillMaxSize()
        .padding(paddingValues)
        .padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
      item {
        // User Header Card with round logo avatar, masked phone +91 232****434, and wallet illustration
        Card(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(20.dp),
          colors = CardDefaults.cardColors(containerColor = NavyPrimary)
        ) {
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Surface(
                modifier = Modifier.size(60.dp),
                shape = CircleShape,
                color = GreenAccent
              ) {
                Box(contentAlignment = Alignment.Center) {
                  Icon(Icons.Default.Person, contentDescription = "Avatar", tint = Color.White, modifier = Modifier.size(32.dp))
                }
              }
              Spacer(modifier = Modifier.width(16.dp))
              Column {
                Text(
                  text = user.fullName.ifEmpty { "Valued Customer" },
                  fontSize = 18.sp,
                  fontWeight = FontWeight.Bold,
                  color = Color.White
                )
                val maskedPhone = if (user.phone.length == 10) {
                  "+91 ${user.phone.take(3)}****${user.phone.takeLast(3)}"
                } else "+91 232****434"
                Text(
                  text = maskedPhone,
                  fontSize = 14.sp,
                  color = Color.White.copy(alpha = 0.8f)
                )
              }
            }
            WalletIllustration(size = 56.dp)
          }
        }
      }

      item {
        Spacer(modifier = Modifier.height(8.dp))
      }

      item {
        MenuItemRow(icon = Icons.Default.ReceiptLong, title = "My Order", subtitle = "Order details", onClick = onNavigateOrders, testTag = "menu_orders")
      }
      item {
        MenuItemRow(icon = Icons.Default.Info, title = "My Info", subtitle = "Profile info", onClick = onNavigatePersonalInfo, testTag = "menu_info")
      }
      item {
        MenuItemRow(icon = Icons.Default.CardGiftcard, title = "My Coupon", subtitle = "View my coupons", onClick = {}, testTag = "menu_coupons")
      }
      item {
        MenuItemRow(icon = Icons.Default.Lock, title = "Privacy Policy", subtitle = "Protecting your data", onClick = onNavigatePrivacy, testTag = "menu_privacy")
      }
      item {
        MenuItemRow(icon = Icons.Default.ContactSupport, title = "Contact Us", subtitle = "Get help & support", onClick = onNavigateContact, testTag = "menu_contact")
      }
      item {
        MenuItemRow(icon = Icons.Default.SystemUpdate, title = "Check Update", subtitle = "Check for the latest version", onClick = { showUpdateDialog = true }, testTag = "menu_update")
      }
      item {
        MenuItemRow(icon = Icons.Default.Logout, title = "Log out", subtitle = "Sign out of account", onClick = { showLogoutDialog = true }, testTag = "menu_logout", isRed = true)
      }
    }
  }
}

@Composable
fun MenuItemRow(
  icon: ImageVector,
  title: String,
  subtitle: String,
  onClick: () -> Unit,
  testTag: String,
  isRed: Boolean = false
) {
  Card(
    modifier = Modifier
      .fillMaxWidth()
      .clickable(onClick = onClick)
      .testTag(testTag),
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = Color.White),
    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      Surface(
        modifier = Modifier.size(40.dp),
        shape = CircleShape,
        color = if (isRed) Color.Red.copy(alpha = 0.1f) else NavyPrimary.copy(alpha = 0.1f)
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(icon, contentDescription = title, tint = if (isRed) Color.Red else NavyPrimary)
        }
      }
      Spacer(modifier = Modifier.width(16.dp))
      Column(modifier = Modifier.weight(1f)) {
        Text(title, fontWeight = FontWeight.SemiBold, fontSize = 16.sp, color = if (isRed) Color.Red else Color.Black)
        Text(subtitle, fontSize = 12.sp, color = Color.Gray)
      }
      Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = "Go", tint = Color.Gray)
    }
  }
}
