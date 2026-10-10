package com.kabo.a24_makany.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.kabo.a24_makany.ui.theme.Shape

@Composable
fun AddressContainerDetailsSheet(address : String) {
    Text(
        "Address",
        style = MaterialTheme.typography.titleSmall,
    )
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .clip(Shape.small)
            .background(Color(0xFFE5E5E5))
    ) {
        Row(
            verticalAlignment = Alignment.Top, modifier = Modifier.padding(12.dp)
        ) {
            Icon(
                imageVector = Icons.Outlined.Map,
                contentDescription = null,
                Modifier
                    .size(18.dp)
                    .padding(end = 4.dp)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                address, style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}