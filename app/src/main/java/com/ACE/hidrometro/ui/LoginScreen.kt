package com.ACE.hidrometro.ui


import android.widget.Space
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Text
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withLink
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ACE.hidrometro.R


@Composable
fun LoginScreen(
    identificacao: String,
    senha: String,
    erro: String?,
    onIdentificacaoChange: (String) -> Unit,
    onSenhaChange: (String) -> Unit,
    onEntrarClick: () -> Unit,
    onEsqueceuAcessoClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var senhaVisivel by rememberSaveable { mutableStateOf(false) }
    val corFundoGeral = Color.White
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(corFundoGeral)
            .imePadding()
            .verticalScroll(rememberScrollState())
    ) {
        LoginHeader()
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 48.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Nº de identificação",
                style = MaterialTheme.typography.labelLarge,
                color = Color(0xFF2C254A)
            )
            OutlinedTextField(
                value = identificacao,
                onValueChange = onIdentificacaoChange,
                placeholder = {
                    Text(
                        text = "Ex.: MEUID023842842",
                        color = Color.Gray
                    )
                },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color(0xFF2C254A),
                    unfocusedTextColor = Color(0xFF2C254A),
                    focusedBorderColor = Color(0xFF6C5CE7),
                    unfocusedBorderColor = Color.Gray
                ),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Senha",
                style = MaterialTheme.typography.labelLarge,
                color = Color(0xFF2C254A)
            )
            OutlinedTextField(
                value = senha,
                onValueChange = onSenhaChange,
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                visualTransformation = if (senhaVisivel) {
                    VisualTransformation.None
                } else {
                    PasswordVisualTransformation()
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Done
                ),
                trailingIcon = {
                    IconButton(onClick = { senhaVisivel = !senhaVisivel }) {
                        Icon(
                            painter = painterResource(
                                if (senhaVisivel) R.drawable.ic_visibility_off
                                else R.drawable.ic_visibility
                            ),
                            contentDescription = if (senhaVisivel) "Ocultar senha" else "Mostrar senha",
                            tint = Color.Gray
                        )
                    }
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color(0xFF2C254A),
                    unfocusedTextColor = Color(0xFF2C254A),
                    focusedBorderColor = Color(0xFF6C5CE7),
                    unfocusedBorderColor = Color.Gray
                ),
                modifier = Modifier.fillMaxWidth()

            )
            if (erro != null){
                Text(
                    text = erro,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            Spacer(modifier = Modifier.height(55.dp))

            Button(
                onClick = onEntrarClick,
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF3E3668),
                    contentColor = Color.White
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                Text(
                    text = "Entrar",
                    style = MaterialTheme.typography.titleMedium,


                    )
            }
            Spacer(modifier = Modifier.height(24.dp))
            val textEsqueceuAcesso = buildAnnotatedString {
                append("Esqueceu o acesso? ")
                withLink(
                    LinkAnnotation.Clickable(
                        tag = "esqueceu_acesso",
                        styles = TextLinkStyles(
                            style = SpanStyle(color = Color(0xFF1E90FF))
                        ),
                        linkInteractionListener = { onEsqueceuAcessoClick() }
                    )
                ) {
                    append("Clique aqui.")
                }
            }
            Text(
                text = textEsqueceuAcesso,
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                color = Color(0xFF2C254A),
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun LoginHeader(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(418.dp)
            .background(
                color =  Color(0xFF2C254A),
                shape = RoundedCornerShape(bottomStart = 65.dp, bottomEnd = 65.dp)
            ),
        contentAlignment = Alignment.Center
    ) {

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .background(
                        color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.2f),
                        shape = RoundedCornerShape(16.dp)
                    ),
                contentAlignment = Alignment.Center

            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_home),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.size(40.dp)
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Watesp",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimary
            )
            Text(
                text = "Acesse com os dados da sua residência",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimary
            )

        }
    }

}
@Composable
fun LoginRoute(viewModel: LoginViewModel = viewModel()){
    val estado by viewModel.estado.collectAsStateWithLifecycle()
    if (estado.carregando){
        TelaBemVindo()
    }else{
        LoginScreen(
            identificacao = estado.identificacao,
            senha = estado.senha,
            erro = estado.erro,
            onIdentificacaoChange = viewModel::onIdentificacaoChange,
            onSenhaChange = viewModel::onSenhaChange,
            onEntrarClick = viewModel::entrar,
            onEsqueceuAcessoClick = {}
        )
    }
}
@Composable
private fun TelaBemVindo(){
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color(0xFF3E3668)),
        contentAlignment = Alignment.Center
    ){
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            CircularProgressIndicator(color = MaterialTheme.colorScheme.onPrimary)
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Bem vindo...",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onPrimary,
                fontWeight = FontWeight.Bold
            )
        }
    }
}