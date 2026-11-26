package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.Order
import com.example.data.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CreditViewModel : ViewModel() {

  private val _user = MutableStateFlow(User())
  val user: StateFlow<User> = _user.asStateFlow()

  private val _orders = MutableStateFlow<List<Order>>(
    listOf(
      Order(
        id = "ORD-98214",
        amount = 25000,
        tenureDays = 91,
        apr = 18.25,
        interest = 1137.5,
        processingFee = 250,
        totalRepayment = 26387.5,
        status = "Active",
        date = "2026-11-01",
        dueDate = "2027-01-30"
      )
    )
  )
  val orders: StateFlow<List<Order>> = _orders.asStateFlow()

  private val _otpCountdown = MutableStateFlow(0)
  val otpCountdown: StateFlow<Int> = _otpCountdown.asStateFlow()

  private val _errorMessage = MutableStateFlow<String?>(null)
  val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

  private val _successMessage = MutableStateFlow<String?>(null)
  val successMessage: StateFlow<String?> = _successMessage.asStateFlow()

  fun sendOtp(phone: String) {
    if (phone.length != 10) {
      _errorMessage.value = "Please enter a valid 10-digit phone number"
      return
    }
    _user.update { it.copy(phone = phone) }
    _successMessage.value = "OTP sent successfully! (Mock OTP: 123456)"
    startCountdown()
  }

  private fun startCountdown() {
    viewModelScope.launch {
      _otpCountdown.value = 60
      while (_otpCountdown.value > 0) {
        kotlinx.coroutines.delay(1000)
        _otpCountdown.update { it - 1 }
      }
    }
  }

  fun verifyOtp(otp: String): Boolean {
    if (otp != "123456") {
      _errorMessage.value = "Invalid OTP. Use mock OTP: 123456"
      return false
    }
    _user.update { it.copy(isLoggedIn = true) }
    _successMessage.value = "Successfully logged in!"
    return true
  }

  fun savePersonalInfo(name: String, dob: String, address: String, empType: String, income: String, holder: String, ifsc: String, accNum: String) {
    _user.update {
      it.copy(
        fullName = name,
        dob = dob,
        address = address,
        employmentType = empType,
        monthlyIncome = income,
        bankAccountHolder = holder,
        ifscCode = ifsc,
        accountNumber = accNum,
        kycStep = maxOf(it.kycStep, 1)
      )
    }
    _successMessage.value = "Personal & Bank Info saved successfully!"
  }

  fun submitKyc(pan: String) {
    if (pan.length < 10) {
      _errorMessage.value = "Please enter a valid PAN number"
      return
    }
    _user.update {
      it.copy(
        panNumber = pan,
        kycStep = 3, // Approved
        approvedLimit = 150000
      )
    }
    _successMessage.value = "KYC verified! Credit limit approved: ₹1,50,000"
  }

  fun withdrawLoan(amount: Int, tenureDays: Int): Boolean {
    val interest = amount * (18.25 / 100.0) * (tenureDays / 365.0)
    val fee = (amount * 0.01).toInt().coerceAtLeast(100)
    val total = amount + interest + fee

    val newOrder = Order(
      id = "ORD-${(10000..99999).random()}",
      amount = amount,
      tenureDays = tenureDays,
      apr = 18.25,
      interest = interest,
      processingFee = fee,
      totalRepayment = total,
      status = "Active",
      date = "2026-11-26",
      dueDate = "2027-02-25"
    )

    _orders.update { listOf(newOrder) + it }
    _successMessage.value = "Loan successfully disbursed to your bank account!"
    return true
  }

  fun repayOrder(orderId: String) {
    _orders.update { list ->
      list.map { if (it.id == orderId) it.copy(status = "Repaid") else it }
    }
    _successMessage.value = "Repayment successful! Thank you."
  }

  fun logout() {
    _user.update { User() }
    _successMessage.value = "Logged out successfully"
  }

  fun clearMessages() {
    _errorMessage.value = null
    _successMessage.value = null
  }
}
