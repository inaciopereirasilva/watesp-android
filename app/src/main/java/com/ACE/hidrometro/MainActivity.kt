package com.ACE.hidrometro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ACE.hidrometro.ui.HistoryRoute
import com.ACE.hidrometro.ui.HomeRoute
import com.ACE.hidrometro.ui.LoginRoute
import com.ACE.hidrometro.ui.MainViewModel
import com.ACE.hidrometro.ui.UserRoute
import com.ACE.hidrometro.ui.theme.FlowCtrlTheme

private enum class Tela { HOME, HISTORICO, PERFIL }

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val mainViewModel: MainViewModel = viewModel()
            val sessao by mainViewModel.sessao.collectAsStateWithLifecycle()
            var telaAtual by rememberSaveable { mutableStateOf(Tela.HOME) }
            BackHandler(enabled = sessao != null && telaAtual != Tela.HOME) {
                telaAtual = Tela.HOME
            }
            FlowCtrlTheme(darkTheme = sessao != null) {
                val identificacao = sessao
                if (identificacao == null) {
                    LoginRoute()
                } else {
                    when (telaAtual) {
                        Tela.HOME -> HomeRoute(
                            onSelecionarAba = { if (it == 1) telaAtual = Tela.HISTORICO },
                            onPerfilClick = { telaAtual = Tela.PERFIL }
                        )

                        Tela.HISTORICO -> HistoryRoute(
                            onSelecionarAba = { if (it == 0) telaAtual = Tela.HOME }
                        )

                        Tela.PERFIL -> UserRoute(
                            identificacao = identificacao,
                            onVoltar = { telaAtual = Tela.HOME },
                            onSair = {
                                telaAtual = Tela.HOME
                                mainViewModel.sair()
                            }
                        )

                    }
                }
            }
        }
    }
}