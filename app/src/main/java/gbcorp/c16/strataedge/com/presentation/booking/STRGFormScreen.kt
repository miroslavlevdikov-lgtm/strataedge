package gbcorp.c16.strataedge.com.presentation.booking

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusEvent
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import gbcorp.c16.strataedge.com.presentation.components.TVPrimaryButton
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun STRGFormScreen(
    viewModel: STRGViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit,
    onNavigateToConfirmation: (String) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val focusManager = LocalFocusManager.current

    var showDatePicker by remember { mutableStateOf(false) }
    var showTimePicker by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "SCHEDULE SESSION",
                        letterSpacing = 1.5.sp,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            )
        },
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp)
            ) {
                TVPrimaryButton(
                    text = "Confirm Session",
                    onClick = { viewModel.submitBooking(onSuccess = onNavigateToConfirmation) },
                    enabled = !uiState.isLoading
                )
            }
        }
    ) { innerPadding ->
        if (uiState.isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 20.dp),
                contentPadding = PaddingValues(top = 20.dp, bottom = 100.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Text(
                        text = "Engagement",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.secondary,
                        letterSpacing = 1.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = uiState.serviceTitle,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline)
                }

                item {
                    OutlinedTextField(
                        value = uiState.fullName,
                        onValueChange = { viewModel.onEvent(STRGFormEvent.FullNameChanged(it)) },
                        label = { Text("Full Name *") },
                        modifier = Modifier.fillMaxWidth(),
                        isError = uiState.nameError != null,
                        supportingText = { uiState.nameError?.let { Text(it) } },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp)
                    )
                }

                item {
                    OutlinedTextField(
                        value = uiState.phone,
                        onValueChange = { viewModel.onEvent(STRGFormEvent.PhoneChanged(it)) },
                        label = { Text("Phone Number *") },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        isError = uiState.phoneError != null,
                        supportingText = { uiState.phoneError?.let { Text(it) } },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp)
                    )
                }

                item {
                    OutlinedTextField(
                        value = uiState.email,
                        onValueChange = { viewModel.onEvent(STRGFormEvent.EmailChanged(it)) },
                        label = { Text("Business Email *") },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                        isError = uiState.emailError != null,
                        supportingText = { uiState.emailError?.let { Text(it) } },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp)
                    )
                }

                item {
                    OutlinedTextField(
                        value = uiState.companyName,
                        onValueChange = { viewModel.onEvent(STRGFormEvent.CompanyNameChanged(it)) },
                        label = { Text("Organization Name (Optional)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp)
                    )
                }

                item {
                    Text(
                        "Session Format *",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = uiState.format == "Online conference",
                            onClick = { viewModel.onEvent(STRGFormEvent.FormatChanged("Online conference")) },
                            colors = RadioButtonDefaults.colors(selectedColor = MaterialTheme.colorScheme.primary)
                        )
                        Text("Virtual meeting", modifier = Modifier.padding(start = 4.dp))
                        Spacer(modifier = Modifier.width(16.dp))
                        RadioButton(
                            selected = uiState.format == "Office visit",
                            onClick = { viewModel.onEvent(STRGFormEvent.FormatChanged("Office visit")) },
                            colors = RadioButtonDefaults.colors(selectedColor = MaterialTheme.colorScheme.primary)
                        )
                        Text("In-person", modifier = Modifier.padding(start = 4.dp))
                    }
                }

                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedTextField(
                            value = uiState.date,
                            onValueChange = {},
                            label = { Text("Date *") },
                            modifier = Modifier
                                .weight(1f)
                                .onFocusEvent {
                                    if (it.isFocused) {
                                        showDatePicker = true
                                        focusManager.clearFocus()
                                    }
                                },
                            isError = uiState.dateError != null,
                            supportingText = { uiState.dateError?.let { Text(it) } },
                            readOnly = true,
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp)
                        )
                        OutlinedTextField(
                            value = uiState.time,
                            onValueChange = {},
                            label = { Text("Time *") },
                            modifier = Modifier
                                .weight(1f)
                                .onFocusEvent {
                                    if (it.isFocused) {
                                        showTimePicker = true
                                        focusManager.clearFocus()
                                    }
                                },
                            isError = uiState.timeError != null,
                            supportingText = { uiState.timeError?.let { Text(it) } },
                            readOnly = true,
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp)
                        )
                    }
                }

                if (uiState.format == "Office visit") {
                    item {
                        OutlinedTextField(
                            value = uiState.addressNote,
                            onValueChange = { viewModel.onEvent(STRGFormEvent.AddressNoteChanged(it)) },
                            label = { Text("Location Note (Optional)") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp)
                        )
                    }
                }

                item {
                    OutlinedTextField(
                        value = uiState.comment,
                        onValueChange = { viewModel.onEvent(STRGFormEvent.CommentChanged(it)) },
                        label = { Text("Project Brief / Additional Context (Optional)") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp)
                    )
                }
            }

            if (showDatePicker) {
                val datePickerState = rememberDatePickerState()
                DatePickerDialog(
                    onDismissRequest = { showDatePicker = false },
                    confirmButton = {
                        FilledTonalButton(
                            onClick = {
                                datePickerState.selectedDateMillis?.let { millis ->
                                    val formatted = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date(millis))
                                    viewModel.onEvent(STRGFormEvent.DateChanged(formatted))
                                }
                                showDatePicker = false
                            },
                            colors = ButtonDefaults.filledTonalButtonColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary
                            )
                        ) { Text("Confirm") }
                    },
                    dismissButton = {
                        TextButton(onClick = { showDatePicker = false }) { Text("Cancel") }
                    },
                    shape = RoundedCornerShape(24.dp)
                ) {
                    DatePicker(state = datePickerState)
                }
            }

            if (showTimePicker) {
                val timePickerState = rememberTimePickerState()
                AlertDialog(
                    onDismissRequest = { showTimePicker = false },
                    confirmButton = {
                        FilledTonalButton(
                            onClick = {
                                val cal = java.util.Calendar.getInstance().apply {
                                    set(java.util.Calendar.HOUR_OF_DAY, timePickerState.hour)
                                    set(java.util.Calendar.MINUTE, timePickerState.minute)
                                }
                                val formatted = SimpleDateFormat("HH:mm", Locale.getDefault()).format(cal.time)
                                viewModel.onEvent(STRGFormEvent.TimeChanged(formatted))
                                showTimePicker = false
                            },
                            colors = ButtonDefaults.filledTonalButtonColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary
                            )
                        ) { Text("Confirm") }
                    },
                    dismissButton = {
                        TextButton(onClick = { showTimePicker = false }) { Text("Cancel") }
                    },
                    text = { TimePicker(state = timePickerState) },
                    shape = RoundedCornerShape(24.dp),
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            }
        }
    }
}
