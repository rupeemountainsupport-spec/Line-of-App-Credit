package com.example.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TermsScreen(onBackClick: () -> Unit) {
  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text("Terms of Service") },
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
      Text("Terms & Conditions", fontSize = 18.sp, fontWeight = FontWeight.Bold)
      Spacer(modifier = Modifier.height(8.dp))
      Text(
        text = "By accessing and using CreditNest, you agree to comply with and be bound by these Terms of Service.\n\n" +
          "1. Eligibility: You must be an Indian resident aged 18 or above with a valid PAN card and bank account.\n\n" +
          "2. Credit Facility: Credit lines are sanctioned subject to successful credit appraisal and KYC verification by our lending partners.\n\n" +
          "3. Repayment & Interest: Interest accrues daily at 0.05% per day (APR 18.25%). Timely repayment ensures a good credit score and higher limit upgrades.\n\n" +
          "4. Demo Mode Notice: This is a prototype application. No real money is lent or transferred.",
        fontSize = 14.sp
      )
    }
  }
}
