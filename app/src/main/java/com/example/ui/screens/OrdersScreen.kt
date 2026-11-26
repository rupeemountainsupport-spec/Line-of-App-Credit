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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.Order
import com.example.ui.components.WalletIllustration
import com.example.ui.theme.AmberHighlight
import com.example.ui.theme.IndigoPrimary
import com.example.ui.theme.TealAccent

@Composable
fun OrdersScreen(
  orders: List<Order>,
  onOrderClick: (Order) -> Unit,
  onNavigateHome: () -> Unit,
  onNavigateOrders: () -> Unit,
  onNavigateProfile: () -> Unit
) {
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
          selected = true,
          onClick = onNavigateOrders,
          icon = { Icon(Icons.Default.ReceiptLong, contentDescription = "Orders") },
          label = { Text("Repay") },
          modifier = Modifier.testTag("nav_orders")
        )
        NavigationBarItem(
          selected = false,
          onClick = onNavigateProfile,
          icon = { Icon(Icons.Default.Person, contentDescription = "Me") },
          label = { Text("Me") }
        )
      }
    }
  ) { paddingValues ->
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(paddingValues)
        .padding(16.dp)
    ) {
      Text(
        text = "My Orders",
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        color = IndigoPrimary
      )
      Spacer(modifier = Modifier.height(16.dp))

      if (orders.isEmpty()) {
        Box(
          modifier = Modifier
            .fillMaxSize()
            .weight(1f),
          contentAlignment = Alignment.Center
        ) {
          Column(horizontalAlignment = Alignment.CenterHorizontally) {
            WalletIllustration(size = 80.dp)
            Spacer(modifier = Modifier.height(16.dp))
            Text(
              text = "There are currently no orders.",
              fontSize = 16.sp,
              color = Color.Gray,
              modifier = Modifier.testTag("empty_orders_text")
            )
          }
        }
      } else {
        LazyColumn(
          modifier = Modifier.fillMaxSize(),
          verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
          items(orders) { order ->
            OrderCard(order = order, onClick = { onOrderClick(order) })
          }
        }
      }
    }
  }
}

@Composable
fun OrderCard(order: Order, onClick: () -> Unit) {
  Card(
    modifier = Modifier
      .fillMaxWidth()
      .clickable(onClick = onClick)
      .testTag("order_card_${order.id}"),
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = Color.White),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
  ) {
    Column(modifier = Modifier.padding(16.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(
          text = order.id,
          fontWeight = FontWeight.Bold,
          fontSize = 16.sp,
          color = IndigoPrimary
        )
        Surface(
          shape = RoundedCornerShape(8.dp),
          color = when (order.status) {
            "Active" -> AmberHighlight.copy(alpha = 0.2f)
            "Repaid" -> TealAccent.copy(alpha = 0.2f)
            else -> Color.Red.copy(alpha = 0.2f)
          }
        ) {
          Text(
            text = order.status,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = when (order.status) {
              "Active" -> Color(0xFFB45309)
              "Repaid" -> TealAccent
              else -> Color.Red
            },
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
          )
        }
      }

      Spacer(modifier = Modifier.height(12.dp))

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
      ) {
        Column {
          Text("Amount", fontSize = 12.sp, color = Color.Gray)
          Text("₹%,d".format(order.amount), fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
        Column(horizontalAlignment = Alignment.End) {
          Text("Total Repayment", fontSize = 12.sp, color = Color.Gray)
          Text("₹%.2f".format(order.totalRepayment), fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
      }

      Spacer(modifier = Modifier.height(8.dp))
      Text("Due Date: ${order.dueDate}", fontSize = 12.sp, color = Color.Gray)
    }
  }
}
