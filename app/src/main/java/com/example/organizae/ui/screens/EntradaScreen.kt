package com.example.organizae.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp
import com.example.organizae.R

// VERSAO PROVISORIA (Etapa 1). A Pessoa B troca o visual na Etapa 2.
// O importante agora é o parâmetro onContinuar, que não muda depois.

// onContinuar é um callback: a tela só "avisa" que o botão foi tocado, quem decide o que fazer é o AppNavigation

@Composable
fun EntradaScreen(onContinuar: () -> Unit) {

    // Box permite colocar elementos um sobre o outro
    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        Image(
            painter = painterResource(
                // adicionei uma imagem em app > main > res > drawable > fundo_app_tela1
                id = R.drawable.fundo_app_tela1
            ),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Text(
            text = "Organizaê",
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(start = 8.dp, top = 68.dp),
            color = Color.White,
            fontSize = 55.sp,
            fontFamily = FontFamily.Serif,
            fontStyle = FontStyle.Italic,
        )

        Button(
            onClick = onContinuar,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 8.dp, bottom = 32.dp)
                .width(125.dp)
                .height(48.dp),
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF242326)
            )
        ) {
            Text(text = "Continuar",
                color = Color.White,
                fontSize = 13.sp)
        }
    }
}
