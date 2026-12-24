/*
 * SPDX-FileCopyrightText: HiruOS
 * SPDX-License-Identifier: Apache-2.0
 */

package org.evolution.updater.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.android.settingslib.spa.debug.UiModePreviews
import com.android.settingslib.spa.framework.theme.SettingsTheme

/** HiruOS wordmark with the holographic gradient, replacing the Evolution X logo. */
@Composable
fun EvolutionLogoGlow(
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .semantics { contentDescription?.let { this.contentDescription = it } },
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = "HiruOS",
            textAlign = TextAlign.Center,
            style = TextStyle(
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color(0xFFFF2E9A),
                        Color(0xFF8B5CF6),
                        Color(0xFF22D3EE),
                    ),
                ),
                fontSize = 44.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 1.sp,
            ),
        )
    }
}

@UiModePreviews
@Composable
private fun EvolutionLogoGlowPreview() {
    SettingsTheme {
        EvolutionLogoGlow()
    }
}
