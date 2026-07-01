package com.thirfir.feature.deal.main.screen

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.thirfir.core.model.Deal

@Composable
fun DealScreen(
    modifier: Modifier = Modifier,
    deal: Deal,
    onExternalBrowserOpened: () -> Unit = {}
) {
    val context = LocalContext.current

    LaunchedEffect(deal.link) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(deal.link))

        runCatching {
            context.startActivity(intent)
        }.onSuccess {
            onExternalBrowserOpened()
        }
    }

    Box(modifier = modifier)
}
