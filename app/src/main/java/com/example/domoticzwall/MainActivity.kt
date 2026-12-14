package com.example.domoticzwall

import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.example.domoticzwall.data.remote.DomoticzApi
import com.example.domoticzwall.data.repository.DomoticzRepositoryImpl
import com.example.domoticzwall.presentation.DashboardScreen
import com.example.domoticzwall.presentation.DashboardViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: DashboardViewModel by viewModels {
        val api = DomoticzApi.create(
            baseUrl = "http://192.168.1.100:8080/", // Podmień na lokalny IP swojego Domoticza
            username = "admin",                     // Login Basic Auth (lub pusty String)
            password = "haslo"                      // Hasło Basic Auth (lub pusty String)
        )
        val repository = DomoticzRepositoryImpl(api)
        DashboardViewModel.Factory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        enableImmersiveMode()

        setContent {
            DashboardScreen(viewModel = viewModel)
        }
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) {
            enableImmersiveMode()
        }
    }

    private fun enableImmersiveMode() {
        WindowCompat.setDecorFitsSystemWindows(window, false)
        val controller = WindowInsetsControllerCompat(window, window.decorView)
        controller.hide(WindowInsetsCompat.Type.systemBars())
        controller.systemBarsBehavior =
            WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
    }
}
