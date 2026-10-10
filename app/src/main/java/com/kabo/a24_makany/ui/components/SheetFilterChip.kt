package com.kabo.a24_makany.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AddHome
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LocalCafe
import androidx.compose.material.icons.outlined.Park
import androidx.compose.material.icons.outlined.Restaurant
import androidx.compose.material.icons.outlined.WorkOutline
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.kabo.a24_makany.ui.theme.Primary
import com.kabo.a24_makany.ui.theme.Surface


@Composable
fun SheetFilterChip(
    selectedCategory : String,
    category: String,
    onClick: ()-> Unit
) {
    FilterChip(
        border = FilterChipDefaults.filterChipBorder(
            enabled = true,
            selected = selectedCategory == category,
            borderColor = Color.Transparent,
            selectedBorderColor = Color.Transparent
        ),
        selected = selectedCategory == category,
        onClick = onClick,
        label = {
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()

            ) {
                Icon(
                    imageVector = when (category) {
                        "Home" -> Icons.Outlined.Home
                        "Work" -> Icons.Outlined.WorkOutline
                        "Food" -> Icons.Outlined.Restaurant
                        "Cafe" -> Icons.Outlined.LocalCafe
                        "Other" -> Icons.Outlined.AddHome
                        else -> Icons.Outlined.Park
                    },
                    contentDescription = null,
                    Modifier.size(16.dp),
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    category,
                    style = MaterialTheme.typography.labelSmall,
                )
            }
        },
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = Primary,
            selectedLabelColor = Color.White,
            containerColor = Surface,
            labelColor = Color.Gray
        )
    )
}