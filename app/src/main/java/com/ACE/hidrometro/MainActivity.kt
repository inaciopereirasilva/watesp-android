package com.ACE.hidrometro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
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
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ACE.hidrometro.model.historicoDeExemplo
import com.ACE.hidrometro.ui.HistoricoScreen
import com.ACE.hidrometro.ui.HomeScreen
import com.ACE.hidrometro.ui.LoginScreen
import com.ACE.hidrometro.ui.PerfilScreen
import com.ACE.hidrometro.ui.theme.FlowCtrlTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private enum class Tela { LOGIN, HOME, HISTORICO, PERFIL }

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            FlowCtrlTheme {
                var telaAtual by rememberSaveable { mutableStateOf(Tela.LOGIN) }
                var identificacao by remember { mutableStateOf("") }
                var senha by remember { mutableStateOf("") }
                var isLoading by remember { mutableStateOf(false) }
                val coroutineScope = rememberCoroutineScope()
                var meta by rememberSaveable { mutableStateOf(10.0) }

                // Voltar no Histórico leva para a Home, em vez de fechar o app
                BackHandler(enabled = telaAtual == Tela.HISTORICO || telaAtual == Tela.PERFIL) {
                    telaAtual = Tela.HOME
                }

                when (telaAtual) {
                    Tela.LOGIN -> {
                        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                            if (isLoading) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(Color(0xFF2C254A)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        CircularProgressIndicator(color = Color.White)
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
                                LoginScreen(
                                    identificacao = identificacao,
                                    senha = senha,
                                    onIdentificacaoChange = { identificacao = it },
                                    onSenhaChange = { senha = it },
                                    onEntrarClick = {
                                        coroutineScope.launch {
                                            isLoading = true
                                            delay(1000)
                                            isLoading = false
                                            telaAtual = Tela.HOME
                                        }
                                    },
                                    onEsqueceuAcessoClick = { },
                                    modifier = Modifier.padding(innerPadding)
                                )
                            }
                        }
                    }

                    Tela.HOME -> HomeScreen(
                        metaM3 = meta,
                        onSelecionarAba = { indice ->
                            if (indice == 1) telaAtual = Tela.HISTORICO
                        },
                        onPerfilClick = { telaAtual = Tela.PERFIL }
                    )

                    Tela.PERFIL -> PerfilScreen(
                        identificacao = identificacao,
                        metaAtual = meta,
                        mediaRecente = "7,3",
                        onSalvarMeta = { meta = it },
                        onVoltar = { telaAtual = Tela.HOME },
                        onSair = {
                            senha = ""
                            identificacao = ""
                            telaAtual = Tela.LOGIN
                        }
                    )

                    Tela.HISTORICO -> HistoricoScreen(
                        dados = historicoDeExemplo,
                        onSelecionarAba = { indice ->
                            if (indice == 0) telaAtual = Tela.HOME
                        }
                    )
                }
            }
        }
    }
}