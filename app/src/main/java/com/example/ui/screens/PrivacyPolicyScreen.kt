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
fun PrivacyPolicyScreen(onBackClick: () -> Unit) {
  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text("Privacy Policy & Terms") },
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
      Text("Privacy Policy", fontSize = 18.sp, fontWeight = FontWeight.Bold)
      Spacer(modifier = Modifier.height(8.dp))
      Text(
        text = "CreditNest (\"App\", \"we\", \"us\") is committed to protecting your personal information and privacy in accordance with applicable data protection laws. When you use CreditNest, we collect necessary information for credit risk assessment, KYC verification, and account security.\n\n" +
          "1. Information We Collect:\n" +
          "- Personal Identity Info: Name, DOB, PAN, address.\n" +
          "- Financial Info: Monthly income, bank account details.\n" +
          "- Device & Camera: Used strictly for KYC selfie verification.\n\n" +
          "2. Data Security:\n" +
          "All data is encrypted using industry-standard SSL/TLS protocols during transmission and stored on secure servers with robust end-to-end encryption.\n\n" +
          "3. Lending Partner Disclosure:\n" +
          "CreditNest partners with RBI-registered NBFCs and scheduled commercial banks to disburse credit lines. Grievance Officer: support@creditnest.net.",
        fontSize = 14.sp
      )
    }
  }
}
