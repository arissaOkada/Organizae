package com.example.organizae

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.organizae.navigation.AppNavigation
import com.example.organizae.ui.theme.OrganizaeTheme

// MainActivity é a porta de entrada do app: o Android abre ela primeiro
// ": ComponentActivity()" quer dizer que ela é uma Activity que entende Compose
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // Aplica as cores e fontes do tema em tudo que tá dentro
            OrganizaeTheme {
                // Chama a navegação, que cuida do resto
                AppNavigation()
            }
        }
    }
}