package com.example.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.User
import com.example.ui.components.ShieldIllustration
import com.example.ui.theme.IndigoPrimary
import com.example.ui.theme.TealAccent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ApplicationFlowScreen(
  user: User,
  onSavePersonalInfo: (String, String, String, String, String, String, String, String) -> Unit,
  onSubmitKyc: (String) -> Unit,
  onFinishApplication: () -> Unit,
  onBackClick: () -> Unit
) {
  var currentStep by remember { mutableStateOf(if (user.kycStep == 0) 1 else if (user.kycStep == 1) 2 else 3) }

  // Form states
  var name by remember { mutableStateOf(user.fullName.ifEmpty { "Rahul Sharma" }) }
  var dob by remember { mutableStateOf(user.dob.ifEmpty { "1995-06-15" }) }
  var address by remember { mutableStateOf(user.address.ifEmpty { "MG Road, Bangalore" }) }
  var empType by remember { mutableStateOf(user.employmentType.ifEmpty { "Salaried" }) }
  var income by remember { mutableStateOf(user.monthlyIncome.ifEmpty { "50000" }) }
  var holderName by remember { mutableStateOf(user.bankAccountHolder.ifEmpty { "Rahul Sharma" }) }
  var ifsc by remember { mutableStateOf(user.ifscCode.ifEmpty { "PUNB023510" }) }
  var accNum by remember { mutableStateOf(user.accountNumber.ifEmpty { "02352191006858" }) }
  var pan by remember { mutableStateOf(user.panNumber.ifEmpty { "ABCDE1234F" }) }

  Scaffold(
    topBar = {
      TopAppBar(
        title = {
          Text(
            text = when (currentStep) {
              1 -> "Personal & Bank Info"
              2 -> "KYC Documents"
              else -> "Eligibility Result"
            }
          )
        },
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
        .verticalScroll(rememberScrollState()),
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      // Progress Bar
      val progress = when (currentStep) {
        1 -> 0.33f
        2 -> 0.66f
        else -> 1f
      }
      LinearProgressIndicator(
        progress = { progress },
        modifier = Modifier
          .fillMaxWidth()
          .height(8.dp)
          .clip(RoundedCornerShape(4.dp)),
        color = TealAccent,
      )

      Spacer(modifier = Modifier.height(16.dp))

      when (currentStep) {
        1 -> {
          Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
          ) {
            Column(modifier = Modifier.padding(16.dp)) {
              Text("Step 1: Fill In Your Details", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = IndigoPrimary)
              Spacer(modifier = Modifier.height(16.dp))

              OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Full Name (as per PAN)") },
                modifier = Modifier.fillMaxWidth().testTag("input_name"),
                shape = RoundedCornerShape(12.dp)
              )
              Spacer(modifier = Modifier.height(12.dp))

              OutlinedTextField(
                value = dob,
                onValueChange = { dob = it },
                label = { Text("Date of Birth (YYYY-MM-DD)") },
                modifier = Modifier.fillMaxWidth().testTag("input_dob"),
                shape = RoundedCornerShape(12.dp)
              )
              Spacer(modifier = Modifier.height(12.dp))

              OutlinedTextField(
                value = address,
                onValueChange = { address = it },
                label = { Text("Residential Address") },
                modifier = Modifier.fillMaxWidth().testTag("input_address"),
                shape = RoundedCornerShape(12.dp)
              )
              Spacer(modifier = Modifier.height(12.dp))

              OutlinedTextField(
                value = income,
                onValueChange = { income = it },
                label = { Text("Monthly Income (₹)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth().testTag("input_income"),
                shape = RoundedCornerShape(12.dp)
              )
              Spacer(modifier = Modifier.height(16.dp))

              Text("Bank Account Information", fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
              Spacer(modifier = Modifier.height(8.dp))

              OutlinedTextField(
                value = holderName,
                onValueChange = { holderName = it },
                label = { Text("Account Holder Name") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
              )
              Spacer(modifier = Modifier.height(12.dp))

              OutlinedTextField(
                value = ifsc,
                onValueChange = { ifsc = it },
                label = { Text("IFSC Code") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
              )
              Spacer(modifier = Modifier.height(12.dp))

              OutlinedTextField(
                value = accNum,
                onValueChange = { accNum = it },
                label = { Text("Bank Account Number") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
              )

              Spacer(modifier = Modifier.height(24.dp))

              Button(
                onClick = {
                  onSavePersonalInfo(name, dob, address, empType, income, holderName, ifsc, accNum)
                  currentStep = 2
                },
                modifier = Modifier.fillMaxWidth().height(52.dp).testTag("next_to_kyc_button"),
                shape = RoundedCornerShape(26.dp),
                colors = ButtonDefaults.buttonColors(containerColor = IndigoPrimary)
              ) {
                Text("Next: KYC Verification", fontSize = 16.sp, fontWeight = FontWeight.Bold)
              }
            }
          }
        }

        2 -> {
          Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
          ) {
            Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
              Text("Step 2: KYC Verification", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = IndigoPrimary)
              Spacer(modifier = Modifier.height(16.dp))

              OutlinedTextField(
                value = pan,
                onValueChange = { pan = it.uppercase() },
                label = { Text("PAN Card Number") },
                modifier = Modifier.fillMaxWidth().testTag("input_pan"),
                shape = RoundedCornerShape(12.dp)
              )

              Spacer(modifier = Modifier.height(16.dp))

              Text("Face Recognition & Selfie Capture", fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
              Text("No glasses, no hats, no masks", fontSize = 12.sp, color = Color.Gray)

              Spacer(modifier = Modifier.height(12.dp))

              Surface(
                modifier = Modifier.size(120.dp),
                shape = CircleShape,
                color = TealAccent.copy(alpha = 0.2f)
              ) {
                Box(contentAlignment = Alignment.Center) {
                  Icon(
                    Icons.Default.CheckCircle,
                    contentDescription = "Verified Selfie",
                    tint = TealAccent,
                    modifier = Modifier.size(64.dp)
                  )
                }
              }

              Spacer(modifier = Modifier.height(24.dp))

              Button(
                onClick = {
                  onSubmitKyc(pan)
                  currentStep = 3
                },
                modifier = Modifier.fillMaxWidth().height(52.dp).testTag("submit_kyc_button"),
                shape = RoundedCornerShape(26.dp),
                colors = ButtonDefaults.buttonColors(containerColor = IndigoPrimary)
              ) {
                Text("Submit KYC & Check Eligibility", fontSize = 16.sp, fontWeight = FontWeight.Bold)
              }
            }
          }
        }

        else -> {
          Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
          ) {
            Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
              ShieldIllustration(size = 80.dp)
              Spacer(modifier = Modifier.height(16.dp))
              Text("Congratulations!", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = TealAccent)
              Spacer(modifier = Modifier.height(8.dp))
              Text("Your credit limit has been approved.", fontSize = 14.sp, textAlign = TextAlign.Center)

              Spacer(modifier = Modifier.height(24.dp))

              Text(
                text = "₹1,50,000",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = IndigoPrimary,
                modifier = Modifier.testTag("approved_limit_result")
              )

              Spacer(modifier = Modifier.height(8.dp))
              Text("APR: 18.25% • Tenure: 365 Days", fontSize = 12.sp, color = Color.Gray)

              Spacer(modifier = Modifier.height(32.dp))

              Button(
                onClick = onFinishApplication,
                modifier = Modifier.fillMaxWidth().height(52.dp).testTag("finish_app_button"),
                shape = RoundedCornerShape(26.dp),
                colors = ButtonDefaults.buttonColors(containerColor = TealAccent)
              ) {
                Text("Go to Dashboard", fontSize = 16.sp, fontWeight = FontWeight.Bold)
              }
            }
          }
        }
      }
    }
  }
}
