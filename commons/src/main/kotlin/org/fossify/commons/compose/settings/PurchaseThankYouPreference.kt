package org.fossify.commons.compose.settings

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import org.fossify.commons.compose.extensions.MyDevices
import org.fossify.commons.compose.theme.AppThemeSurface

@Composable
@Suppress("UNUSED_PARAMETER")
fun PurchaseThankYouPreference(modifier: Modifier = Modifier) {
    return
}

@MyDevices
@Composable
@Suppress("UnusedPrivateMember")
private fun PurchaseThankYouPreferencePreview() {
    AppThemeSurface {
        PurchaseThankYouPreference()
    }
}
