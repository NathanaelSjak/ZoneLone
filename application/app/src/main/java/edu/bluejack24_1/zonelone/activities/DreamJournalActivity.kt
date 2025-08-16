package edu.bluejack24_1.zonelone.activities

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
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
import edu.bluejack24_1.zonelone.models.Dream
import edu.bluejack24_1.zonelone.viewmodels.DreamJournalViewModel

class DreamJournalActivity : ComponentActivity() {
    private val viewModel: DreamJournalViewModel by viewModels() // ViewModel for this activity

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ZoneLoneTheme {
                DreamJournalScreen(viewModel)
            }
        }
    }
}

@Composable
fun DreamJournalScreen(viewModel: DreamJournalViewModel) {
    var dreamText by remember { mutableStateOf("") }
    val pastDreams by viewModel.dreams.observeAsState(emptyList())
    val context = LocalContext.current
    val activity = context as? ComponentActivity

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        content = { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 28.dp, vertical = 18.dp)
            ) {
                // Header with back button and title
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(id = R.drawable.icons8_back_50),
                        contentDescription = "Back",
                        modifier = Modifier
                            .size(24.dp)
                            .clickable { activity?.finish() },
                        tint = Color.White
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = stringResource(R.string.your_dream),
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        modifier = Modifier.padding(vertical = 6.dp)
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                // Dream input box
                OutlinedTextField(
                    value = dreamText,
                    onValueChange = { dreamText = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                        .border(
                            width = 2.dp,
                            color = Color.White,
                            shape = RoundedCornerShape(10.dp)
                        ),
                    placeholder = { Text(text = stringResource(R.string.write_your_dream)) },
                    singleLine = false,
                    maxLines = 5,
                    shape = RoundedCornerShape(10.dp)
                )

                Spacer(modifier = Modifier.height(18.dp))

                // Save button
                Button(
                    onClick = {
                        viewModel.saveDream(dreamText)
                        dreamText = ""
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                ) {
                    Text(
                        text = stringResource(R.string.save),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.Black
                    )
                }

                // Past dreams section
                Text(
                    text = stringResource(R.string.your_past_dreams),
                    fontSize = 18.sp,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(vertical = 6.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                pastDreams.forEach { dream ->
                    DreamCard(dream = dream)
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }
    )
}

@Composable
fun DreamCard(dream: Dream) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = Color.White,
                shape = RoundedCornerShape(20.dp)
            )
            .padding(horizontal = 18.dp, vertical = 12.dp)
    ) {
        Column {
            Text(
                text = dream.date,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.padding(vertical = 6.dp)
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = dream.content,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.padding(vertical = 6.dp)
            )
        }
    }
}
