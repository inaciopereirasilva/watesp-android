package com.ACE.hidrometro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ACE.hidrometro.ui.theme.FlowCtrlTheme
import com.ACE.hidrometro.ui.HomeScreen
import com.ACE.hidrometro.ui.LoginScreen

import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            FlowCtrlTheme {
                var telaAtual by remember { mutableStateOf("login") }
                var identificacao by remember { mutableStateOf("") }
                var senha by remember { mutableStateOf("") }

                var isLoading by remember { mutableStateOf(false) }

                val coroutineScope = rememberCoroutineScope()

                when (telaAtual) {
                    "login" -> {
                        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                            if (isLoading) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(Color(0xFF2C254A)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {

                                        CircularProgressIndicator(
                                            color = Color.White
                                        )
                                        Spacer(modifier = Modifier.height(16.dp))
                                        Text(
                                            text = "Bem vindo...",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = Color.White,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            } else {
                                // Caso contrário, mostra a tela de login normal
                                LoginScreen(
                                    identificacao = identificacao,
                                    senha = senha,
                                    onIdentificacaoChange = { identificacao = it },
                                    onSenhaChange = { senha = it },
                                    onEntrarClick = {
                                        coroutineScope.launch {

                                            isLoading = true

                                            // Aguarda os 3 segundos
                                            delay(2000)

                                            // Desativa o carregamento e muda para a home
                                            isLoading = false
                                            telaAtual = "home"
                                        }
                                    },
                                    onEsqueceuAcessoClick = { },
                                    modifier = Modifier.padding(innerPadding)
                                )
                            }
                        }
                    }
                    "home" -> {
                        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                            HomeScreen(modifier = Modifier.padding(innerPadding))
                        }
                    }
                }
            }
        }
    }
}