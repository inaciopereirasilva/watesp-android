package com.ACE.hidrometro.ui


import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ACE.hidrometro.ui.theme.FlowCtrlTheme
import com.ACE.hidrometro.R
import com.ACE.hidrometro.model.ResumoConsumo
import java.time.YearMonth
import kotlin.math.abs
import kotlin.math.roundToInt
import com.ACE.hidrometro.ui.components.TelaErro
import com.ACE.hidrometro.ui.components.TelaCarregando


@Composable
private fun DashedDivider(
    thickness: androidx.compose.ui.unit.Dp = 1.dp,
    color: Color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f),
    dashWidth: Float = 10f,
    dashGap: Float = 10f,
    modifier: Modifier = Modifier
) {
    androidx.compose.foundation.Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(thickness)
    ) {
        val pathEffect = PathEffect.dashPathEffect(floatArrayOf(dashWidth, dashGap), 0f)
        drawLine(
            color = color,
            start = Offset(0f, 0f),
            end = Offset(size.width, 0f),
            strokeWidth = thickness.toPx(),
            pathEffect = pathEffect
        )
    }
}

@Composable
fun CartaoConsumo(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.45f))
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            content = content
        )
    }
}

@Composable
private fun CartaoHoje(
    litros: String,
    custoEstimado: String,
    modifier: Modifier = Modifier
) {
    CartaoConsumo(modifier) {
        Text(text = "Hoje", style = MaterialTheme.typography.titleMedium)
        Row(verticalAlignment = Alignment.Bottom) {
            Text(text = litros, style = MaterialTheme.typography.displayMedium)
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = "L",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }
        DashedDivider(
            modifier = Modifier.padding(vertical = 16.dp),
            color = MaterialTheme.colorScheme.onPrimary,
            dashWidth = 12f,
            dashGap = 8f
        )
        Row {
            Text(text = "Custo estimado: ", style = MaterialTheme.typography.bodyMedium)
            Text(
                text = custoEstimado,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun ValorComUnidade(
    valor: String,
    unidade: String,
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier, verticalAlignment = Alignment.Bottom) {
        Text(text = valor, style = MaterialTheme.typography.displayMedium)
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = unidade,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(bottom = 8.dp)
        )
    }
}

@Composable
fun LinhaRotuloValor(
    rotulo: String,
    valor: String,
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier) {
        Text(text = "$rotulo", style = MaterialTheme.typography.bodyMedium)
        Text(
            text = valor,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun CartaoAcumulado(
    volume: String,
    totalGasto: String,
    variacao: String,
    mesComparacao: String,
    aumentou: Boolean,
    modifier: Modifier = Modifier
) {
    val cor = if (aumentou) MaterialTheme.colorScheme.error else Color(0xFF2E7D32)
    val icone = if (aumentou) R.drawable.ic_arrow_upward else R.drawable.ic_arrow_downward
    CartaoConsumo(modifier) {
        Text(text = "Acumulado do mês", style = MaterialTheme.typography.titleMedium)
        ValorComUnidade(valor = volume, unidade = "m³")
        LinhaRotuloValor(rotulo = "Total até agora: ", valor = totalGasto)
        DashedDivider(
            modifier = Modifier.padding(vertical = 16.dp),
            color = MaterialTheme.colorScheme.onPrimary,
            dashWidth = 12f,
            dashGap = 8f
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Vs. $mesComparacao (mesmo período)",
                style = MaterialTheme.typography.bodyMedium
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter = painterResource(icone),
                    contentDescription = if (aumentou) "Aumento" else "Redução",
                    tint = cor,
                    modifier = Modifier.size(16.dp)
                )
                Text(
                    text = variacao,
                    style = MaterialTheme.typography.bodyMedium,
                    color = cor
                )
            }
        }
    }
}

@Composable
private fun CartaoMeta(
    consumido: String,
    meta: String,
    progresso: Float,
    mensagem: String,
    modifier: Modifier = Modifier
) {
    val progressoSeguro = progresso.coerceIn(0f, 1f)

    CartaoConsumo(modifier) {
        Text(
            text = "Meta do Mês",
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            Text(
                text = "$consumido de $meta m³",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "${(progresso * 100).roundToInt()}%",
                style = MaterialTheme.typography.bodySmall
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        LinearProgressIndicator(
            gapSize = -5.dp,
            drawStopIndicator = {},
            progress = { progressoSeguro },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(50)),
            color = MaterialTheme.colorScheme.primary,
            trackColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f)
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = mensagem,
            style = MaterialTheme.typography.bodySmall
        )
    }
}

@Composable
private fun HomeTopBar(
    onPerfilClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(Color(0xFF2C254A))
            .statusBarsPadding()

            .padding(horizontal = 24.dp, vertical = 14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)

        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_water_drop),
                    contentDescription = null,
                    modifier = Modifier.size(32.dp)
                )
            }
            Text(
                text = "Watesp",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
        IconButton(onClick = onPerfilClick) {
            Icon(
                painter = painterResource(R.drawable.ic_person),
                contentDescription = "Perfil",
                modifier = Modifier.size(32.dp)
            )
        }
    }
}

@Composable
fun BarraInferior(
    selecionado: Int,
    onSelecionar: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    NavigationBar(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.background,
        tonalElevation = 0.dp
    ) {
        NavigationBarItem(
            selected = selecionado == 0,
            onClick = { onSelecionar(0) },
            icon = { Icon(painterResource(R.drawable.ic_home), contentDescription = null) },
            label = { Text("Inicio") }

        )
        NavigationBarItem(
            selected = selecionado == 1,
            onClick = { onSelecionar(1) },
            icon = { Icon(painterResource(R.drawable.ic_show_chart), contentDescription = null) },
            label = { Text("Histórico") }
        )
    }
}

@Composable
fun HomeRoute(
    onSelecionarAba: (Int) -> Unit,
    onPerfilClick: () -> Unit,
    viewModel: HomeViewModel = viewModel()
) {
    val estado by viewModel.estado.collectAsStateWithLifecycle()
    HomeScreen(
        estado = estado,
        onTentarNovamente = viewModel::carregar,
        onSelecionarAba = onSelecionarAba,
        onPerfilClick = onPerfilClick
    )
}

@Composable
fun HomeScreen(
    estado: HomeUiState,
    onTentarNovamente: () -> Unit,
    onSelecionarAba: (Int) -> Unit,
    onPerfilClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier,
        topBar = { HomeTopBar(onPerfilClick = onPerfilClick) },
        bottomBar = { BarraInferior(selecionado = 0, onSelecionar = onSelecionarAba) }
    ) { innerPadding ->
        when (estado) {
            HomeUiState.Loading -> TelaCarregando(Modifier.padding(innerPadding))


            is HomeUiState.Error -> TelaErro(
                estado.mensagem,
                onTentarNovamente,
                Modifier.padding(innerPadding)
            )


            is HomeUiState.Success -> HomeConteudo(
                resumo = estado.resumo,
                meta = estado.meta,
                modifier = Modifier.padding(innerPadding)
            )
        }

    }
}

@Composable
private fun HomeConteudo(
    resumo: ResumoConsumo,
    meta: Double,
    modifier: Modifier = Modifier
) {
    val resumoMeta = calcularResumoMeta(resumo.volumeMesM3, meta)

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(text = "Seu consumo", style = MaterialTheme.typography.headlineSmall)
        CartaoHoje(
            litros = resumo.litrosHoje.toString(),
            custoEstimado = formatarReais(resumo.custoHojeCentavos)
        )
        CartaoAcumulado(
            volume = formatarM3(resumo.volumeMesM3),
            totalGasto = formatarReais(resumo.totalMesCentavos),
            variacao = "${abs(resumo.variacaoPercentual).roundToInt()}%",
            mesComparacao = nomeDoMes(resumo.mesComparacao).lowercase(),
            aumentou = resumo.variacaoPercentual > 0

        )
        CartaoMeta(
            consumido = formatarM3(resumo.volumeMesM3),
            meta = formatarM3(meta),
            progresso = resumoMeta.progresso,
            mensagem = resumoMeta.mensagem
        )
        Text(
            text = "Atualiza a cada 2 horas",
            style = MaterialTheme.typography.bodySmall,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun HomeScreenPreview() {
    FlowCtrlTheme(darkTheme = true) {
        HomeScreen(
            estado = HomeUiState.Success(
                resumo = ResumoConsumo(
                    litrosHoje = 304,
                    custoHojeCentavos = 320,
                    volumeMesM3 = 7.3,
                    totalMesCentavos = 6789,
                    variacaoPercentual = 10.0,
                    mesComparacao = YearMonth.of(2026, 10)
                ),
                meta = 10.0
            ),
            onTentarNovamente = {},
            onSelecionarAba = {},
            onPerfilClick = {}
        )
    }
}





