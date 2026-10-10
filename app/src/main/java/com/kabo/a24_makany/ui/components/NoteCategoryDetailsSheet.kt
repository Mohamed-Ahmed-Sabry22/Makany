package com.kabo.a24_makany.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import com.kabo.a24_makany.ui.theme.Surface

@Composable
fun NoteCategoryDetailsSheet(note : String , category : String) {
    Text(
        text = "Note", style = MaterialTheme.typography.titleSmall
    )
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)

    ) {
        Box(
            modifier = Modifier
                .clip(Shape.small)
                .background(Surface)
                .padding(8.dp)
                .weight(1f),
        ) {
            Text(
                text = note, style = MaterialTheme.typography.bodyMedium
            )
        }
        Spacer(modifier = Modifier.width(6.dp))
        // Category
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .width(70.dp)
                .padding(vertical = 6.dp)
                .clip(Shape.small)
                .background(Color(0xFFE5E5E5)),

            contentAlignment = Alignment.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(8.dp)
            ) {
                Icon(
                    imageVector = when (category) {
                        "Home" -> Icons.Outlined.Home
                        "Work" -> Icons.Outlined.WorkOutline
                        "Food" -> Icons.Outlined.Restaurant
                        "Cafe" -> Icons.Outlined.LocalCafe
                        "Other" -> Icons.Outlined.AddHome
                        else -> Icons.Outlined.Park
                    }, contentDescription = null, modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = category, style = MaterialTheme.typography.bodyMedium
                )
            }
        }


    }
}