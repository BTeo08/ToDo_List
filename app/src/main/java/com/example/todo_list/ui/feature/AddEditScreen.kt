package com.example.todo_list.ui.feature

import java.util.Locale
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.waitForUpOrCancellation
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column

import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import kotlinx.datetime.atStartOfDayIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccessTime

import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults

import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight

import java.time.ZoneId
import java.time.format.DateTimeFormatter
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Popup
import com.example.todo_list.ui.theme.LightBlue
import com.example.todo_list.ui.theme.ToDo_ListTheme
import com.example.todo_list.ui.theme.White
import com.example.todo_list.ui.theme.WhiteBlue
import kotlinx.datetime.Clock
import java.text.SimpleDateFormat
import java.util.Date
import kotlinx.datetime.Instant
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimeInput
import androidx.compose.material3.TimePickerState
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.todo_list.ui.viewmodel.AddEditUiState
import com.example.todo_list.ui.viewmodel.AddEditViewModel
import kotlinx.datetime.format.MonthNames
import kotlinx.datetime.format.char

@Composable
fun AddEditScreen(ownerId: String,
                  onBack: () -> Unit,
                  viewModel: AddEditViewModel = hiltViewModel()
) {
    var uiState by mutableStateOf(AddEditUiState())
    val state = viewModel.uiState

    AddEditContent(
        title = state.title,
        onTitleChange = { viewModel.uiState = state.copy(title = it) },
        description = state.description,
        onDescriptionChange = { viewModel.uiState = state.copy(description = it) },
        selectedDateMillis = state.dateMillis,
        onDateChange = { viewModel.onDateChange(it) },
        selectedTime = state.timeMillis?.let { millisToTimeString(it) } ?: "",
        onTimeChange = { timeStr ->
            // aqui, por enquanto só guarda string; depois convertemos para millis
            // se quiser já salvar como millis, adaptamos o TimeInputTextField
        },
        onSaveClick = {
            viewModel.onSave(ownerId)
            onBack()
        },
        onBackClick = onBack
    )
}

fun millisToTimeString(millis: Long): String {
    val instant = Instant.fromEpochMilliseconds(millis)
    val time = instant.toLocalDateTime(TimeZone.currentSystemDefault()).time
    return "%02d:%02d".format(time.hour, time.minute)
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditContent(
    title: String,
                   onTitleChange: (String) -> Unit,
                   description: String?,
                   onDescriptionChange: (String) -> Unit,
                   selectedDateMillis: Long?,
                   onDateChange: (Long?) -> Unit,
                   selectedTime: String,
                   onTimeChange: (String) -> Unit,
                   onSaveClick: () -> Unit,
                   onBackClick: () -> Unit,
                   modifier: Modifier = Modifier) {
    //var selectedDateMillis by remember { mutableStateOf<Long?>(null) }
    var showDatePicker by remember { mutableStateOf(false) }
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = WhiteBlue,
                    titleContentColor = Color.White,
                ),
                title = {
                    Text(
                        text = "Adicionar Tarefa",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.SansSerif
                    )
                },
                navigationIcon = {
                    IconButton(onClick = {}
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar",
                            tint = Color.White,
                            modifier = Modifier.height(40.dp)
                        )
                    }
                },
                actions = {
                    IconButton(onClick = {}
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Menu,
                            contentDescription = "Menu",
                            tint = Color.White,
                            modifier = Modifier.height(40.dp)
                        )
                    }
                }

            )
        },

        floatingActionButton = {
            FloatingActionButton(
                onClick = {},
                containerColor = WhiteBlue
            )
            {
                Icon(Icons.Filled.Check,
                    "Salvar",
                    tint = White
                )
            }
        }
    ){paddingValues ->
        Column(
            modifier = Modifier
                .consumeWindowInsets(paddingValues)
                .padding(paddingValues)
        )
        {
            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = White,
                    focusedBorderColor = LightBlue,
                    unfocusedBorderColor = LightBlue),
                value = title,
                onValueChange = onTitleChange,
                placeholder = {
                    Text(
                        text = "Título",
                        color = WhiteBlue
                    )
                }
            )
            if (description != null) {
                OutlinedTextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp, 0.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = White,
                        focusedBorderColor = LightBlue,
                        unfocusedBorderColor = LightBlue),
                    value = description,
                    onValueChange = onDescriptionChange,
                    placeholder = {
                        Text(
                            text = "Descrição",
                            color = WhiteBlue
                        )
                    }
                )
            }
            DatePickerTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                label = "Selecione a data",
                selectedDateMillis = selectedDateMillis,
                onDateChange = onDateChange,
                showDatePicker = showDatePicker,
                onShowDatePickerChange = { showDatePicker = it }
            )

           // var selectedTime by remember { mutableStateOf("") }

            TimeInputTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                label = "Selecione o horário",
                selectedTime = selectedTime,
                onTimeSelected = { hour, minute ->
                    onTimeChange ("%02d:%02d".format(hour, minute))
                }
            )

        }
    }
}

// Extensão para converter millis UTC para string formatada (local)
fun Long?.toLocalDateBr(): String {
    if (this == null) return ""
    val instant = Instant.fromEpochMilliseconds(this)
    val localDate = instant.toLocalDateTime(TimeZone.currentSystemDefault()).date
    return "%02d/%02d/%04d".format(
        localDate.dayOfMonth,
        localDate.monthNumber,
        localDate.year
    )
}


// Extensão para pegar o início do dia de hoje em millis
fun todayStartMillis(): Long {
    val today = Clock.System.now()
        .toLocalDateTime(TimeZone.currentSystemDefault())
        .date
    return today.atStartOfDayIn(TimeZone.currentSystemDefault())
        .toEpochMilliseconds()
}



// Composable do campo de data com DatePickerDialog
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DatePickerTextField(
    modifier: Modifier = Modifier,
    label: String,
    selectedDateMillis: Long?,
    onDateChange: (Long?) -> Unit,
    showDatePicker: Boolean,
    onShowDatePickerChange: (Boolean) -> Unit
) {
    // Usa a data selecionada ou hoje como inicial
    val initialMillis = selectedDateMillis ?: todayStartMillis()

    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = initialMillis
    )

    // Formata a data selecionada para exibir no TextField
    val formattedDate = selectedDateMillis.toLocalDateBr()

    OutlinedTextField(
        value = formattedDate,
        onValueChange = { },
        modifier = modifier
            .pointerInput(Unit) {
                awaitEachGesture {
                    awaitFirstDown(pass = PointerEventPass.Initial)
                    val up = waitForUpOrCancellation(pass = PointerEventPass.Initial)
                    if (up != null) {
                        onShowDatePickerChange(true)
                    }
                }
            },
        label = { Text(label, color = LightBlue) },
        readOnly = true,
        trailingIcon = {
            IconButton(onClick = { onShowDatePickerChange(true) }) {
                Icon(
                    imageVector = Icons.Default.DateRange,
                    contentDescription = "Selecionar data",
                    tint = LightBlue
                )
            }
        },
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedContainerColor = White,
            focusedBorderColor = LightBlue,
            unfocusedBorderColor = LightBlue
        )
    )

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { onShowDatePickerChange(false) },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDateChange(datePickerState.selectedDateMillis)
                        onShowDatePickerChange(false)
                    }
                ) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { onShowDatePickerChange(false) }) {
                    Text("Cancelar")
                }
            }
        ) {
            DatePicker(
                state = datePickerState,
                showModeToggle = false
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimeInputTextField(
    modifier: Modifier = Modifier,
    label: String,
    selectedTime: String,
    onTimeSelected: (Int, Int) -> Unit
) {
    var showDialog by remember { mutableStateOf(false)}

    val now = Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault())
    val timePickerState: TimePickerState
    timePickerState = rememberTimePickerState(
        initialHour = now.hour,
        initialMinute = now.minute,
        is24Hour = true,
    )

    OutlinedTextField(
            value = selectedTime,
            onValueChange = { },
            modifier = modifier
                .pointerInput(Unit) {
                    awaitEachGesture {
                        awaitFirstDown(pass = PointerEventPass.Initial)
                        val up = waitForUpOrCancellation(pass = PointerEventPass.Initial)
                        if(up != null)
                        {showDialog = true}
                    }
                },
            label = {
                Text(
                    text = label, color = LightBlue
                )
            },
            readOnly = true,
            trailingIcon = {
                IconButton(onClick = { showDialog = true }) {
                    Icon(
                        imageVector = Icons.Default.AccessTime,
                        contentDescription = "Selecionar Horário",
                        tint = LightBlue
                    )
                }
            },
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedContainerColor = White,
                focusedBorderColor = LightBlue,
                unfocusedBorderColor = LightBlue
            )
        )
    if(showDialog){
        AlertDialog(
            onDismissRequest = { showDialog = false},
            confirmButton = {
                TextButton(
                    onClick ={
                        onTimeSelected(timePickerState.hour, timePickerState.minute)
                        showDialog = false
                    }
                ){
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showDialog = false
                    }
                ) {
                    Text("Cancelar")
                }
            },
            text = {
                TimeInput(state = timePickerState)
            }
        )
    }

}





@Preview
@Composable
private fun AddEditContentPreview() {
    ToDo_ListTheme{
        AddEditContent(
            title = "",
            onTitleChange = {},
            description = "",
            onDescriptionChange = { },
            selectedDateMillis = null,
            onDateChange = { },
            selectedTime = "",
            onTimeChange = {},
            onSaveClick = {  },
            onBackClick = {}
        )
    }
}