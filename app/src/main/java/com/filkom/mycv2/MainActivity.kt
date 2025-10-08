package com.filkom.mycv2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.filkom.mycv2.screen.Login
import com.filkom.mycv2.screen.Daftar
import com.filkom.mycv2.screen.detail
import com.filkom.mycv2.ui.theme.MyCV2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyCV2Theme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    val navController = rememberNavController()
                    NavHost(navController = navController, startDestination = "login") {

                        composable("login") {
                            Login(
                                onLogin = { email, password ->
                                    navController.navigate(
                                        "detail/235150407111034/Samuel/$email/Malang"
                                    )
                                },
                                onDaftar = {
                                    navController.navigate("daftar")
                                }
                            )
                        }

                        composable("daftar") {
                            Daftar { nim, nama, email, alamat ->
                                navController.navigate("detail/$nim/$nama/$email/$alamat")
                            }
                        }

                        composable(
                            route = "detail/{nim}/{nama}/{email}/{alamat}",
                            arguments = listOf(
                                navArgument("nim") { type = NavType.StringType },
                                navArgument("nama") { type = NavType.StringType },
                                navArgument("email") { type = NavType.StringType },
                                navArgument("alamat") { type = NavType.StringType },
                            )
                        ) { backStack ->
                            val nim = backStack.arguments?.getString("nim") ?: ""
                            val nama = backStack.arguments?.getString("nama") ?: ""
                            val email = backStack.arguments?.getString("email") ?: ""
                            val alamat = backStack.arguments?.getString("alamat") ?: ""

                            detail(
                                nim = nim,
                                nama = nama,
                                email = email,
                                alamat = alamat,
                                onDaftar = {
                                    navController.navigate("daftar")
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
