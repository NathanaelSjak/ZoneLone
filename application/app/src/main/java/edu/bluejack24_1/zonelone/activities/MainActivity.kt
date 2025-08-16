package edu.bluejack24_1.zonelone.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.absoluteOffset
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import coil.compose.rememberAsyncImagePainter
import com.google.firebase.FirebaseApp
import edu.bluejack24_1.zonelone.R
import edu.bluejack24_1.zonelone.fragments.Home
import edu.bluejack24_1.zonelone.ui.theme.Purple40
import edu.bluejack24_1.zonelone.ui.theme.ZoneLoneTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        FirebaseApp.initializeApp(this)
        enableEdgeToEdge()
        setContent {
            ZoneLoneTheme {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    BottomNavBar()
                }
            }
        }
    }
}

@Composable
fun BottomNavBar() {
    val navigationController = rememberNavController()
    val selected = remember {
        mutableStateOf(Icons.Default.Home)
    }
    val backgroundPainter: Painter = painterResource(id = R.drawable.nav_bg_2)
    val context = LocalContext.current

    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Scaffold(
            bottomBar = {
                BottomAppBar(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(70.dp)
                        .paint(
                            painter = backgroundPainter,
                            contentScale = ContentScale.Crop
                        ),
                    containerColor = Color.Transparent
                ) {
                    IconButton(onClick = {
                        selected.value = Icons.Default.Home
                        navigationController.navigate(Screens.Home.screen) {
                            popUpTo(0)
                        }
                    },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.icons8_home_48),
                            contentDescription = null,
                            modifier = Modifier.size(32.dp),
                            tint = if (selected.value == Icons.Default.Home) Color.White else Color.DarkGray
                        )
                    }

                    IconButton(onClick = {
                        selected.value = Icons.Default.Create
                        navigationController.navigate(Screens.Story.screen) {
                            popUpTo(0)
                        }
                    }, modifier = Modifier.weight(1f))
                    {
                        Icon(painter = painterResource(id = R.drawable.icons8_book_48), contentDescription = null, modifier = Modifier.size(32.dp),
                            tint = if (selected.value == Icons.Default.Create) Color.White else Color.DarkGray)
                    }

                    Box(modifier = Modifier.weight(1.5f))

                    IconButton(onClick = {
                        selected.value = Icons.Rounded.PlayArrow
                        navigationController.navigate(Screens.Ambience.screen) {
                            popUpTo(0)
                        }
                    }, modifier = Modifier.weight(1f))
                    {
                        Icon(painter = painterResource(id = R.drawable.icons8_musical_note_48), contentDescription = null, modifier = Modifier.size(32.dp),
                            tint = if (selected.value == Icons.Rounded.PlayArrow) Color.White else Color.DarkGray)
                    }

                    IconButton(onClick = {
                        selected.value = Icons.Default.AccountCircle
                        navigationController.navigate(Screens.Profile.screen) {
                            popUpTo(0)
                        }
                    }, modifier = Modifier.weight(1f))
                    {
                        Icon(painter = painterResource(id = R.drawable.icons8_user_48), contentDescription = null, modifier = Modifier.size(32.dp),
                            tint = if (selected.value == Icons.Default.AccountCircle) Color.White else Color.DarkGray)
                    }
                }
            }
        ) { paddingValues ->
            NavHost(
                navController = navigationController,
                startDestination = Screens.Home.screen,
                modifier = Modifier.padding(paddingValues)
            ) {
                composable(Screens.Home.screen) { Home() }
                composable(Screens.Story.screen) { Story() }
                composable(Screens.Ambience.screen) { Ambience() }
                composable(Screens.Profile.screen) { Profile() }
            }
        }

        FloatingActionButton(
            onClick = {
                val intent = Intent(context, AlarmActivity::class.java)
                context.startActivity(intent)
            },
            modifier = Modifier
                .size(70.dp)
                .absoluteOffset(x = 0.dp, y = (-23).dp)
                .align(Alignment.BottomCenter)
                .paint(
                    painter = painterResource(id = R.drawable.button_bg),
                ),
            containerColor = Color.Transparent,
            shape = CircleShape
        ) {
            Icon(painter = painterResource(id = R.drawable.alarm), contentDescription = null, tint = Color.White, modifier = Modifier.size(26.dp))
        }
    }
}

@Preview
@Composable
fun Preview(){
    ZoneLoneTheme {
        BottomNavBar()
    }
}
