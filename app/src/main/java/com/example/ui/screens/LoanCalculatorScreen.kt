package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.IndigoPrimary
import com.example.ui.theme.TealAccent
import kotlin.math.roundToInt

// NOTE: In production release, CreditNest operates under a licensed lending partner (RBI-registered NBFC/bank),
// complying strictly with Digital Lending Guidelines and transparent KYC/APR disclosures.

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoanCalculatorScreen(
  maxLimit: Int,
  onConfirmWithdraw: (Int, Int) -> Unit,
  onBackClick: () -> Unit
) {
  var amountSlider by remember { mutableFloatStateOf(25000f) }
  var tenureSlider by remember { mutableFloatStateOf(91f) }
  var reviewedCharges by remember { mutableStateOf(false) }

  val amount = amountSlider.roundToInt()
  val tenure = tenureSlider.roundToInt()
  val apr = 18.25
  val interest = amount * (apr / 100.0) * (tenure / 365.0)
  val processingFee = (amount * 0.01).coerceAtLeast(100.0)
  val totalRepayment = amount + interest + processingFee

  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text("Withdrawal Calculator") },
        navigationIcon = {
          IconButton(onClick = onBackClick) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
          }
        }
      )
    }
  ) { paddingValues ->
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(paddingValues)
        .padding(16.dp)
        .verticalScroll(rememberScrollState())
    ) {
      Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
      ) {
        Column(modifier = Modifier.padding(20.dp)) {
          Text("Select Withdrawal Amount", fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
          Text(
            text = "₹%,d".format(amount),
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = IndigoPrimary,
            modifier = Modifier.testTag("withdraw_amount_text")
          )

          Spacer(modifier = Modifier.height(8.dp))
          Slider(
            value = amountSlider,
            onValueChange = { amountSlider = it },
            valueRange = 5000f..maxLimit.toFloat(),
            steps = 29,
            modifier = Modifier.testTag("amount_slider")
          )
          Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("₹5,000", fontSize = 12.sp, color = Color.Gray)
            Text("₹%,d".format(maxLimit), fontSize = 12.sp, color = Color.Gray)
          }

          Spacer(modifier = Modifier.height(24.dp))

          Text("Select Tenure", fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
          Text(
            text = "$tenure Days",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = TealAccent
          )

          Spacer(modifier = Modifier.height(8.dp))
          Slider(
            value = tenureSlider,
            onValueChange = { tenureSlider = it },
            valueRange = 91f..365f,
            steps = 27,
            modifier = Modifier.testTag("tenure_slider")
          )
          Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("91 Days", fontSize = 12.sp, color = Color.Gray)
            Text("365 Days", fontSize = 12.sp, color = Color.Gray)
          }
        }
      }

      Spacer(modifier = Modifier.height(20.dp))

      // Live Breakdown Card
      OutlinedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
      ) {
        Column(modifier = Modifier.padding(16.dp)) {
          Text("Fee & Repayment Breakdown", fontSize = 16.sp, fontWeight = FontWeight.Bold)
          Spacer(modifier = Modifier.height(12.dp))

          BreakdownRow("Principal Amount", "₹%,d".format(amount))
          BreakdownRow("Interest (APR 18.25%)", "₹%.2f".format(interest))
          BreakdownRow("Processing Fee (1%)", "₹%.2f".format(processingFee))
          BreakdownRow("Total Repayment", "₹%.2f".format(totalRepayment), isBold = true, color = IndigoPrimary)
        }
      }

      Spacer(modifier = Modifier.height(20.dp))

      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
      ) {
        Checkbox(
          checked = reviewedCharges,
          onCheckedChange = { reviewedCharges = it },
          modifier = Modifier.testTag("review_charges_checkbox")
        )
        Text(
          text = "I have reviewed all charges, APR, and repayment terms.",
          fontSize = 13.sp,
          color = MaterialTheme.colorScheme.onBackground
        )
      }

      Spacer(modifier = Modifier.height(24.dp))

      Button(
        onClick = { onConfirmWithdraw(amount, tenure) },
        enabled = reviewedCharges,
        modifier = Modifier
          .fillMaxWidth()
          .height(52.dp)
          .testTag("confirm_withdraw_button"),
        shape = RoundedCornerShape(26.dp),
        colors = ButtonDefaults.buttonColors(containerColor = IndigoPrimary)
      ) {
        Text("Confirm & Disburse", fontSize = 16.sp, fontWeight = FontWeight.Bold)
      }
    }
  }
}

@Composable
fun BreakdownRow(label: String, value: String, isBold: Boolean = false, color: Color = Color.Unspecified) {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .padding(vertical = 4.dp),
    horizontalArrangement = Arrangement.SpaceBetween
  ) {
    Text(label, fontSize = 14.sp, color = if (isBold) color else Color.Gray)
    Text(
      text = value,
      fontSize = 14.sp,
      fontWeight = if (isBold) FontWeight.Bold else FontWeight.Medium,
      color = if (isBold) color else Color.Unspecified
    )
  }
}
