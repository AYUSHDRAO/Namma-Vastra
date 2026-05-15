package com.nammavastra.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.nammavastra.app.ui.navigation.NammaVastraNavHost
import com.nammavastra.app.ui.theme.NammaVastraTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NammaVastraTheme {
                NammaVastraNavHost()
            }
        }
    }
}
