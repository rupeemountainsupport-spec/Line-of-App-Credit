package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ui.CreditViewModel
import com.example.ui.screens.ApplicationFlowScreen
import com.example.ui.screens.ContactUsScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LoanCalculatorScreen
import com.example.ui.screens.LoginScreen
import com.example.ui.screens.OrderDetailScreen
import com.example.ui.screens.OrdersScreen
import com.example.ui.screens.PrivacyPolicyScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.screens.TermsScreen
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
          CreditNestApp()
        }
      }
    }
  }
}

@Composable
fun CreditNestApp(viewModel: CreditViewModel = viewModel()) {
  val navController = rememberNavController()
  val user by viewModel.user.collectAsState()
  val orders by viewModel.orders.collectAsState()
  val otpCountdown by viewModel.otpCountdown.collectAsState()
  val errorMessage by viewModel.errorMessage.collectAsState()
  val successMessage by viewModel.successMessage.collectAsState()

  NavHost(navController = navController, startDestination = "splash") {
    composable("splash") {
      SplashScreen(
        isLoggedIn = user.isLoggedIn,
        onNavigateLogin = { navController.navigate("login") { popUpTo("splash") { inclusive = true } } },
        onNavigateHome = { navController.navigate("home") { popUpTo("splash") { inclusive = true } } }
      )
    }

    composable("login") {
      LoginScreen(
        otpCountdown = otpCountdown,
        errorMessage = errorMessage,
        successMessage = successMessage,
        onSendOtp = { phone -> viewModel.sendOtp(phone) },
        onLogin = { phone, otp, accepted ->
          if (!accepted) {
            // handle error or show message
          } else {
            val success = viewModel.verifyOtp(otp)
            if (success) {
              navController.navigate("home") { popUpTo("login") { inclusive = true } }
            }
          }
        },
        onNavigatePrivacy = { navController.navigate("privacy") },
        onNavigateTerms = { navController.navigate("terms") }
      )
    }

    composable("home") {
      HomeScreen(
        user = user,
        onApplyClick = { navController.navigate("application") },
        onWithdrawClick = { navController.navigate("calculator") },
        onNavigateHome = {},
        onNavigateOrders = { navController.navigate("orders") { launchSingleTop = true } },
        onNavigateProfile = { navController.navigate("profile") { launchSingleTop = true } },
        onNavigateContact = { navController.navigate("contact") }
      )
    }

    composable("application") {
      ApplicationFlowScreen(
        user = user,
        onSavePersonalInfo = { name, dob, address, emp, income, holder, ifsc, acc ->
          viewModel.savePersonalInfo(name, dob, address, emp, income, holder, ifsc, acc)
        },
        onSubmitKyc = { pan ->
          viewModel.submitKyc(pan)
        },
        onFinishApplication = {
          navController.navigate("home") { popUpTo("home") { inclusive = true } }
        },
        onBackClick = { navController.popBackStack() },
        onNavigateContact = { navController.navigate("contact") }
      )
    }

    composable("calculator") {
      LoanCalculatorScreen(
        maxLimit = user.approvedLimit,
        onConfirmWithdraw = { amount, tenure ->
          viewModel.withdrawLoan(amount, tenure)
          navController.navigate("orders") { popUpTo("home") }
        },
        onBackClick = { navController.popBackStack() }
      )
    }

    composable("orders") {
      OrdersScreen(
        orders = orders,
        onOrderClick = { order -> navController.navigate("order_detail/${order.id}") },
        onNavigateHome = { navController.navigate("home") { launchSingleTop = true } },
        onNavigateOrders = {},
        onNavigateProfile = { navController.navigate("profile") { launchSingleTop = true } }
      )
    }

    composable(
      route = "order_detail/{orderId}",
      arguments = listOf(navArgument("orderId") { type = NavType.StringType })
    ) { backStackEntry ->
      val orderId = backStackEntry.arguments?.getString("orderId")
      val order = orders.find { it.id == orderId } ?: orders.first()
      OrderDetailScreen(
        order = order,
        onRepayClick = { id ->
          viewModel.repayOrder(id)
          navController.popBackStack()
        },
        onBackClick = { navController.popBackStack() }
      )
    }

    composable("profile") {
      ProfileScreen(
        user = user,
        onNavigateHome = { navController.navigate("home") { launchSingleTop = true } },
        onNavigateOrders = { navController.navigate("orders") { launchSingleTop = true } },
        onNavigateProfile = {},
        onNavigatePersonalInfo = { navController.navigate("application") },
        onNavigatePrivacy = { navController.navigate("privacy") },
        onNavigateContact = { navController.navigate("contact") },
        onLogout = {
          viewModel.logout()
          navController.navigate("login") { popUpTo("home") { inclusive = true } }
        }
      )
    }

    composable("contact") {
      ContactUsScreen(onBackClick = { navController.popBackStack() })
    }

    composable("privacy") {
      PrivacyPolicyScreen(onBackClick = { navController.popBackStack() })
    }

    composable("terms") {
      TermsScreen(onBackClick = { navController.popBackStack() })
    }
  }
}
