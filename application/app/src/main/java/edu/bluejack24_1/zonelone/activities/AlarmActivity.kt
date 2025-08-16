package edu.bluejack24_1.zonelone.activities

import AlarmViewModel
import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import edu.bluejack24_1.zonelone.R
import edu.bluejack24_1.zonelone.activities.ui.theme.ZoneLoneTheme

class AlarmActivity : ComponentActivity() {
    private val alarmViewModel: AlarmViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ZoneLoneTheme {
                AlarmScreen(alarmViewModel)
            }
        }
    }
}

@Composable
fun AlarmScreen(viewModel: AlarmViewModel) {
    val context = LocalContext.current
    val activity = context as? ComponentActivity
    val alarmTimes by viewModel.alarmTimes.observeAsState(emptyList())

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        content = { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 28.dp, vertical = 18.dp)
            ) {
                // Row with Back button and Alarm title (DO NOT REMOVE)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(id = R.drawable.icons8_back_50),
                        contentDescription = "Back",
                        modifier = Modifier
                            .size(24.dp)
                            .clickable {
                                activity?.finish()
                            },
                        tint = Color.White
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = stringResource(R.string.your_alarms),
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        modifier = Modifier.padding(vertical = 6.dp)
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                alarmTimes.forEach { time ->
                    AlarmCard(
                        alarmTime = time,
                        onSetAlarmClick = { /* Optional additional action */ },
                        onDeleteClick = { viewModel.deleteAlarm(context, time) },
                        viewModel = viewModel
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        viewModel.showTimePickerDialog(context) { hour, minute ->
                            viewModel.setAlarm(context, hour, minute)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = stringResource(R.string.set_your_alarm),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.Black
                    )
                }
            }
        }
    )
}

@SuppressLint("DefaultLocale")
@Composable
fun AlarmCard(
    alarmTime: String,
    onSetAlarmClick: () -> Unit,
    onDeleteClick: () -> Unit,
    viewModel: AlarmViewModel
) {
    var isChecked by remember { mutableStateOf(true) }

    Box(modifier = Modifier
        .fillMaxWidth()
        .padding(vertical = 8.dp)) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = Color.White,
                    shape = RoundedCornerShape(20.dp)
                )
                .padding(horizontal = 18.dp, vertical = 12.dp),
        ) {
            Text(
                text = stringResource(R.string.wake_up_alarm),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.padding(vertical = 6.dp)
            )

            Spacer(modifier = Modifier.height(18.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = Color.White,
                        shape = RoundedCornerShape(20.dp)
                    )
                    .padding(horizontal = 18.dp, vertical = 12.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = alarmTime,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black,
                        modifier = Modifier.padding(vertical = 6.dp)
                    )
                    Spacer(modifier = Modifier.weight(1f))

                    Switch(
                        checked = isChecked,
                        onCheckedChange = {
                            isChecked = it
                        },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.White,
                            checkedTrackColor = Color.Green
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Delete Button (can replace with delete icon if needed)
            Button(
                onClick = { onDeleteClick() },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                modifier = Modifier.align(Alignment.End)
            ) {
                Text(
                    text = stringResource(R.string.delete),
                    color = Color.White
                )
            }
        }
    }
}
