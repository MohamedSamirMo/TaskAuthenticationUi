package com.example.authapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.authapp.data.repo.AuthRepository
import com.example.authapp.presentation.screen.PhoneScreen
import com.example.authapp.presentation.viewmodel.AuthViewModel
import com.example.authapp.presentation.viewmodel.factories.AuthFactory
import com.example.authapp.ui.theme.AuthAppTheme

class MainActivity : ComponentActivity() {
    private val viewModel: AuthViewModel by viewModels {
        AuthFactory(AuthRepository())
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AuthAppTheme {
                PhoneScreen(viewModel)
            }
        }
    }
}
