package com.ACE.hidrometro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.ACE.hidrometro.ui.LoginScreen
import com.ACE.hidrometro.ui.theme.FlowCtrl

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FlowCtrl {
                var identificacao by remember { mutableStateOf("") }
                var senha by remember { mutableStateOf("") }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LoginScreen(
                        identificacao = identificacao,
                        senha = senha,
                        onIdentificacaoChange = { identificacao = it },
                        onSenhaChange = { senha = it },
                        onEntrarClick = { },
                        onEsqueceuAcessoClick = { },
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
        }
    }

