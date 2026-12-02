package com.kabo.a24_makany.ui.screens.sheets

import android.content.pm.PackageManager
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.kabo.a24_makany.data.local.PlaceEntity
import com.kabo.a24_makany.ui.components.AddressBox
import com.kabo.a24_makany.ui.components.CategoryChips
import com.kabo.a24_makany.ui.components.PlaceImagePicker
import com.kabo.a24_makany.ui.components.SheetTextField
import com.kabo.a24_makany.ui.components.SheetsButton
import com.kabo.a24_makany.ui.screens.places.PlaceSaveState
import com.kabo.a24_makany.ui.screens.places.PlacesViewModel
import com.kabo.a24_makany.utils.ImageStorageHelper
import org.koin.compose.viewmodel.koinViewModel


@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun PlaceEditorSheet(
    place: PlaceEntity? = null,
    latitude: Double?,
    longitude: Double?,
    address: String,
    onDismiss: () -> Unit,
) {

    val categories = listOf("Home", "Work", "Food", "Cafe", "Park", "Other")
    var isNameError by remember { mutableStateOf(false) }

    var placeName by remember(place) {
        mutableStateOf(place?.name ?: "")
    }

    var placeNotes by remember(place) {
        mutableStateOf(place?.notes ?: "")
    }

    var selectedCategory by remember(place) {
        mutableStateOf(place?.category ?: "Home")
    }

    var currentImagePath by remember(place) {
        mutableStateOf(place?.imageUri)
    }

    var selectedImageUri by remember { mutableStateOf<Uri?>(null) }
    val imagePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        selectedImageUri = uri
    }
    val context = LocalContext.current

    val cameraImageUri = remember {
        mutableStateOf<Uri?>(null)
    }

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) {
            selectedImageUri = cameraImageUri.value
        }
    }
    var pendingCamera by remember { mutableStateOf(false) }

    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->

        if (granted && pendingCamera) {
            pendingCamera = false

            val helper = ImageStorageHelper(context)
            val uri = helper.createCameraImageUri()

            cameraImageUri.value = uri
            cameraLauncher.launch(uri)
        }
    }

    val vm: PlacesViewModel = koinViewModel()
    val saveState by vm.saveState.collectAsState()
    val isSaving = saveState is PlaceSaveState.Saving
    val sheetState = rememberModalBottomSheetState(
        confirmValueChange = { saveState !is PlaceSaveState.Saving }
    )

    LaunchedEffect(Unit) {
        vm.resetSaveState()
    }
    LaunchedEffect(saveState) {
        if (saveState is PlaceSaveState.Saved) {
            vm.resetSaveState()
            onDismiss()
        }
    }

    fun dismissSheet() {
        if (!isSaving) {
            vm.resetSaveState()
            onDismiss()
        }
    }

    ModalBottomSheet(
        sheetState = sheetState,
        onDismissRequest = {
            if (!isSaving) dismissSheet()
        }
    ) {
        Column(
            modifier = Modifier.padding(top = 2.dp , bottom = 6.dp , start = 16.dp , end = 16.dp)

        ) {
            Text(
                if (place == null) "Add Place" else "Edit PLace",
                style = MaterialTheme.typography.titleLarge,
            )
            Spacer(modifier = Modifier.height(6.dp))
            PlaceImagePicker(
                selectedImageUri = selectedImageUri,
                currentImagePath = currentImagePath,
                onGalleryClick = { imagePicker.launch("image/*") },
                onCameraClick = {
                    if (ContextCompat.checkSelfPermission(
                            context, android.Manifest.permission.CAMERA
                        ) == PackageManager.PERMISSION_GRANTED
                    ) {

                        val helper = ImageStorageHelper(context)
                        val uri = helper.createCameraImageUri()

                        cameraImageUri.value = uri
                        cameraLauncher.launch(uri)

                    } else {

                        pendingCamera = true
                        cameraPermissionLauncher.launch(
                            android.Manifest.permission.CAMERA
                        )

                    }
                }
            )
            Spacer(modifier = Modifier.height(6.dp))
            val isDuplicateName = saveState is PlaceSaveState.DuplicateName
            SheetTextField(
                value = placeName,
                onValueChange = {
                    placeName = it
                    if (isNameError) isNameError = false
                    if (isDuplicateName) vm.resetSaveState()
                },
                labelText = "Place Name",
                placeHolderText = "e.g.Home, Work, Favorite Cafe",
                isError = isNameError || isDuplicateName,
                errorMessage = if (isDuplicateName) {
                    "A place with this name already exists"
                } else {
                    "This field cannot be empty"
                },
            )
            CategoryChips(
                categories = categories,
                selectedCategory = selectedCategory,
                onCategorySelect = { selectedCategory = it }
            )
            SheetTextField(
                value = placeNotes,
                onValueChange = { placeNotes = it },
                lines = 5,
                labelText = "Notes",
                placeHolderText = "Add some notes about this place...",
            )
            Spacer(modifier = Modifier.height(6.dp))
            AddressBox(address = address)
            if (saveState is PlaceSaveState.Failure) {
                Text(
                    text = "Couldn't save place. Please try again.",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
            Row(
                modifier = Modifier.padding(vertical = 12.dp),
            ) {
                SheetsButton(
                    if (place == null) "Save Place" else "Update PLace",
                    Icons.Rounded.BookmarkBorder,
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !isSaving,
                    isLoading = isSaving,
                    onClick = {
                        if (isSaving) return@SheetsButton
                        if (placeName.isBlank()) {
                            isNameError = true
                            return@SheetsButton
                        }

                        isNameError = false
                        val imageHelper = ImageStorageHelper(context)
                        val savedImagePath = if (selectedImageUri != null) {
                            imageHelper.saveImage(selectedImageUri!!)
                        } else {
                            currentImagePath
                        }
                        val placeToSave = if (place == null) {
                            PlaceEntity(
                                name = placeName.trim(),
                                notes = placeNotes,
                                category = selectedCategory,
                                latitude = latitude,
                                longitude = longitude,
                                address = address,
                                imageUri = savedImagePath
                            )
                        } else {
                            place.copy(
                                name = placeName.trim(),
                                notes = placeNotes,
                                category = selectedCategory,
                                imageUri = savedImagePath
                            )
                        }
                        vm.savePlace(placeToSave)
                    })
            }

        }

    }
}
