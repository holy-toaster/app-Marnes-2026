package com.gabriel.estante.ui.navigation

import android.content.res.Configuration
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp

/**
 * Decide se usamos o layout "largo" (menu lateral e Detalhes em duas colunas).
 *
 * Forma mais simples: olhar a configuração da janela. É largo quando o aparelho está
 * deitado (paisagem) OU quando a janela tem 600dp ou mais de largura (tablets).
 * Em pé, no celular, continua o layout de sempre.
 */
@Composable
fun usaLayoutLargo(): Boolean {
    val configuracao = LocalConfiguration.current
    return configuracao.orientation == Configuration.ORIENTATION_LANDSCAPE ||
        configuracao.screenWidthDp >= 600
}

/**
 * Centraliza o conteúdo e limita a largura a 600dp, para os cartões das listas
 * não esticarem em telas largas. Em telas estreitas (celular em pé) ocupa tudo, como antes.
 */
@Composable
fun ConteudoCentralizado(
    modifier: Modifier = Modifier,
    conteudo: @Composable ColumnScope.() -> Unit
) {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier.widthIn(max = 600.dp).fillMaxSize().then(modifier),
            content = conteudo
        )
    }
}
