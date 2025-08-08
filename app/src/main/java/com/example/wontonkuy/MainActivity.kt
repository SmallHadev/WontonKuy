package com.example.wontonkuy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.wontonkuy.data.local.AppDatabase
import com.example.wontonkuy.data.repository.BarangRepository
import com.example.wontonkuy.data.repository.UserRepository
import com.example.wontonkuy.ui.login.LoginScreen
import com.example.wontonkuy.ui.register.RegisterScreen
import com.example.wontonkuy.ui.role.RoleSelectionScreen
import com.example.wontonkuy.ui.role.admin.AdminScreen
import com.example.wontonkuy.ui.role.kasir.CartScreen
import com.example.wontonkuy.ui.role.kasir.KasirScreen
import com.example.wontonkuy.ui.role.kasir.StrukPembelianScreen
import com.example.wontonkuy.ui.theme.WontonKuyTheme
import com.example.wontonkuy.ui.viewmodel.AuthViewModel
import com.example.wontonkuy.ui.viewmodel.AuthViewModelFactory
import com.example.wontonkuy.ui.viewmodel.BarangViewModel
import com.example.wontonkuy.ui.viewmodel.BarangViewModelFactory
import com.example.wontonkuy.ui.viewmodel.CartViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WontonKuyTheme {
                MyApp()
            }
        }
    }
}

@Composable
fun MyApp() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val db = AppDatabase.getDatabase(context)

    val authViewModel: AuthViewModel = viewModel(
        factory = AuthViewModelFactory(UserRepository(db.userDao()))
    )
    val barangViewModel: BarangViewModel = viewModel(
        factory = BarangViewModelFactory(BarangRepository(db.barangDao()))
    )
    val cartViewModel: CartViewModel = viewModel()

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(
                viewModel = authViewModel,
                onLoginSuccess = { navController.navigate("role_selection") },
                onNavigateToRegister = { navController.navigate("register") }
            )
        }
        composable("register") {
            RegisterScreen(
                viewModel = authViewModel,
                onRegisterSuccess = { navController.popBackStack() },
                onNavigateToLogin = { navController.popBackStack() }
            )
        }
        composable("role_selection") {
            RoleSelectionScreen(
                onAdminClick = { navController.navigate("admin_screen") },
                onKasirClick = { navController.navigate("kasir_screen") }
            )
        }
        composable("admin_screen") {
            AdminScreen(barangViewModel = barangViewModel)
        }
        composable("kasir_screen") {
            KasirScreen(
                barangViewModel = barangViewModel,
                cartViewModel = cartViewModel,
                onNavigateToCart = { navController.navigate("cart_screen") },
                onNavigateToCheckout = { navController.navigate("checkout_screen") }
            )
        }
        composable("cart_screen") {
            CartScreen(
                cartViewModel = cartViewModel,
                onCheckoutClick = { navController.navigate("struk_pembelian_screen") },
                onBackClick = { navController.popBackStack() }
            )
        }
        composable("struk_pembelian_screen") {
            StrukPembelianScreen(
                cartViewModel = cartViewModel,
                onFinishTransaction = {
                    navController.popBackStack("kasir_screen", inclusive = false)
                }
            )
        }
    }
}