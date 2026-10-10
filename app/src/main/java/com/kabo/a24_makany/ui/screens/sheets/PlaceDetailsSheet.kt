package com.kabo.a24_makany.ui.screens.sheets

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kabo.a24_makany.data.local.PlaceEntity
import com.kabo.a24_makany.ui.components.AddressContainerDetailsSheet
import com.kabo.a24_makany.ui.components.DeleteEditButtonsDetailsSheet
import com.kabo.a24_makany.ui.components.DetailsSheetButtonsRow
import com.kabo.a24_makany.ui.components.ImageDetailsSheet
import com.kabo.a24_makany.ui.components.NoteCategoryDetailsSheet


@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun PlaceDetailsSheet(
    place: PlaceEntity,
    onGoClick: () -> Unit,
    onShareClick: () -> Unit,
    onDismiss: () -> Unit,
    onDelete: () -> Unit,
    onEdit: () -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss
    ) {
        Column(
            modifier = Modifier.padding(top = 2.dp , bottom = 6.dp , start = 16.dp , end = 16.dp)
        ) {
            //place name
            Text(
                place.name,
                style = MaterialTheme.typography.titleLarge,
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .height(160.dp)
                    .fillMaxWidth()
            ) {
                ImageDetailsSheet(modifier = Modifier.weight(1f)
                    ,place.imageUri)
                Spacer(modifier = Modifier.width(6.dp))
                DeleteEditButtonsDetailsSheet(onEdit , onDelete)
            }
            Spacer(modifier = Modifier.height(6.dp))
            //note + category
            NoteCategoryDetailsSheet(place.notes ,place.category)
            Spacer(modifier = Modifier.height(12.dp))
            //address
            AddressContainerDetailsSheet(
                place.address
            )
            //buttons
            DetailsSheetButtonsRow(
                onGoClick = onGoClick,
                onShareClick = onShareClick
            )
        }
    }
}