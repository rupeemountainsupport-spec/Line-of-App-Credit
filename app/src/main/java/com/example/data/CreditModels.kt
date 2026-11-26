package com.example.data

data class User(
  val phone: String = "",
  val isLoggedIn: Boolean = false,
  val kycStep: Int = 0, // 0: not started, 1: personal info done, 2: kyc doc done, 3: approved
  val approvedLimit: Int = 150000,
  val fullName: String = "",
  val dob: String = "",
  val address: String = "",
  val employmentType: String = "",
  val monthlyIncome: String = "",
  val bankAccountHolder: String = "",
  val ifscCode: String = "",
  val accountNumber: String = "",
  val panNumber: String = ""
)

data class Order(
  val id: String,
  val amount: Int,
  val tenureDays: Int,
  val apr: Double,
  val interest: Double,
  val processingFee: Int,
  val totalRepayment: Double,
  val status: String, // "Active", "Repaid", "Overdue"
  val date: String,
  val dueDate: String
)

data class FaqItem(
  val question: String,
  val answer: String
)
