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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.WalletIllustration

@Composable
fun LoginScreen(
  otpCountdown: Int,
  errorMessage: String?,
  successMessage: String?,
  onSendOtp: (String) -> Unit,
  onLogin: (String, String, Boolean) -> Unit,
  onNavigatePrivacy: () -> Unit,
  onNavigateTerms: () -> Unit
) {
  var phone by remember { mutableStateOf("") }
  var otp by remember { mutableStateOf("") }
  var acceptedTerms by remember { mutableStateOf(false) }

  Surface(
    modifier = Modifier.fillMaxSize(),
    color = MaterialTheme.colorScheme.background
  ) {
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(24.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.Center
    ) {
      WalletIllustration(size = 80.dp)
      Spacer(modifier = Modifier.height(16.dp))
      Text(
        text = "CreditNest",
        fontSize = 28.sp,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary
      )
      Text(
        text = "Welcome to CreditNest",
        fontSize = 16.sp,
        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
      )
      Spacer(modifier = Modifier.height(8.dp))
      Text(
        text = "Demo mode: no real money is lent",
        fontSize = 12.sp,
        color = MaterialTheme.colorScheme.tertiary,
        fontWeight = FontWeight.Medium
      )

      Spacer(modifier = Modifier.height(32.dp))

      // Phone Input Row
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
      ) {
        OutlinedTextField(
          value = "+91",
          onValueChange = {},
          readOnly = true,
          modifier = Modifier.width(80.dp),
          shape = RoundedCornerShape(12.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        OutlinedTextField(
          value = phone,
          onValueChange = { if (it.length <= 10 && it.all { ch -> ch.isDigit() }) phone = it },
          label = { Text("10-digit phone number") },
          singleLine = true,
          keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
          modifier = Modifier
            .weight(1f)
            .testTag("phone_input"),
          shape = RoundedCornerShape(12.dp)
        )
      }

      Spacer(modifier = Modifier.height(16.dp))

      // OTP Input Row
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
      ) {
        OutlinedTextField(
          value = otp,
          onValueChange = { if (it.length <= 6 && it.all { ch -> ch.isDigit() }) otp = it },
          label = { Text("6-digit OTP (123456)") },
          singleLine = true,
          keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
          modifier = Modifier
            .weight(1f)
            .testTag("otp_input"),
          shape = RoundedCornerShape(12.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Button(
          onClick = { onSendOtp(phone) },
          enabled = otpCountdown == 0 && phone.length == 10,
          modifier = Modifier
            .height(56.dp)
            .testTag("get_code_button"),
          shape = RoundedCornerShape(12.dp),
          colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
        ) {
          Text(if (otpCountdown > 0) "${otpCountdown}s" else "Get Code")
        }
      }

      Spacer(modifier = Modifier.height(16.dp))

      // Terms & Privacy Checkbox
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
      ) {
        Checkbox(
          checked = acceptedTerms,
          onCheckedChange = { acceptedTerms = it },
          modifier = Modifier.testTag("terms_checkbox")
        )
        Column {
          Text(
            text = "I accept the Terms and Privacy Policy",
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onBackground
          )
          Row {
            TextButton(onClick = onNavigateTerms) {
              Text("Terms", fontSize = 11.sp, color = MaterialTheme.colorScheme.primary)
            }
            Text(" & ", fontSize = 11.sp, modifier = Modifier.align(Alignment.CenterVertically))
            TextButton(onClick = onNavigatePrivacy) {
              Text("Privacy Policy", fontSize = 11.sp, color = MaterialTheme.colorScheme.primary)
            }
          }
        }
      }

      if (errorMessage != null) {
        Spacer(modifier = Modifier.height(8.dp))
        Text(
          text = errorMessage,
          color = MaterialTheme.colorScheme.error,
          fontSize = 14.sp,
          textAlign = TextAlign.Center
        )
      }

      if (successMessage != null) {
        Spacer(modifier = Modifier.height(8.dp))
        Text(
          text = successMessage,
          color = MaterialTheme.colorScheme.secondary,
          fontSize = 14.sp,
          textAlign = TextAlign.Center
        )
      }

      Spacer(modifier = Modifier.height(24.dp))

      Button(
        onClick = { onLogin(phone, otp, acceptedTerms) },
        modifier = Modifier
          .fillMaxWidth()
          .height(52.dp)
          .testTag("login_button"),
        shape = RoundedCornerShape(26.dp),
        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
      ) {
        Text("Log In", fontSize = 16.sp, fontWeight = FontWeight.Bold)
      }
    }
  }
}
