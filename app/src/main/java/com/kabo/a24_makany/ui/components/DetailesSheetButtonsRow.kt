package com.kabo.a24_makany.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Directions
import androidx.compose.material.icons.outlined.ShareLocation
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.kabo.a24_makany.ui.theme.Primary
import com.kabo.a24_makany.ui.theme.Shape
import com.kabo.a24_makany.ui.theme.Surface


@Composable
fun DetailsSheetButtonsRow(
    onGoClick : () -> Unit,
    onShareClick : () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
    ) {
        SheetsButton(
            "Go",
            Icons.Outlined.Directions,
            modifier = Modifier.weight(1f),
            onClick = onGoClick
        )
        Spacer(modifier = Modifier.width(6.dp))
        Box(
            modifier = Modifier
                .size(50.dp)
                .clip(Shape.medium)
                .background(Surface)
                .clickable { onShareClick() }, contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Outlined.ShareLocation,
                contentDescription = null,
                tint = Primary
            )
        }
    }
}