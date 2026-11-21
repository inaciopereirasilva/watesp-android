package com.ACE.hidrometro.ui.theme

import androidx.compose.ui.graphics.Color


import androidx.compose.material3.darkColorScheme

val Purple80 = Color(0xFF3E3668)
val PurpleGrey80 = Color(0xFFFFFFFF)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF231D3B)
val Pink40 = Color(0xFF7D5260)
val FlowFundo = Color(0xFF2C254A)
val FlowCartao = Color(0xFF3E3668)
val FlowRoxo = Color(0xFF7C6EE6)
val FlowTexto = Color(0xFFFFFFFF)

 val FlowDarkColorScheme = darkColorScheme(
    primary = FlowRoxo,
    onPrimary = FlowTexto,

    onBackground = FlowTexto,
    surface = FlowFundo,
    onSurface = FlowTexto,
    surfaceVariant = FlowCartao,
    onSurfaceVariant = FlowTexto,
    outline = FlowRoxo.copy( alpha = 0.05f),
     background = FlowFundo

)