package edu.bluejack24_1.zonelone.activities

import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import edu.bluejack24_1.zonelone.R
import edu.bluejack24_1.zonelone.activities.ui.theme.ZoneLoneTheme

class StoryDetailActivity : ComponentActivity() {
    private var mediaPlayer: MediaPlayer? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val title = intent.getStringExtra("storyTitle") ?: ""
        val content = intent.getStringExtra("storyContent") ?: ""
        val imageUrl = intent.getStringExtra("storyImageUrl") ?: ""
        val audioUrl = intent.getStringExtra("storyAudioUrl") ?: ""
        setContent {
            ZoneLoneTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Story(
                        title = title,
                        content = content,
                        imageUrl = imageUrl,
                        audioUrl = audioUrl,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer?.release()
        mediaPlayer = null
    }

    private fun playAudio(audioUrl: String) {
        if (mediaPlayer == null) {
            mediaPlayer = MediaPlayer().apply {
                setDataSource(audioUrl)
                prepareAsync()
                setOnPreparedListener { start() }
            }
        } else {
            mediaPlayer?.start()
        }
    }

    @Composable
    fun Story(
        title: String,
        content: String,
        imageUrl: String,
        audioUrl: String,
        modifier: Modifier = Modifier
    ) {
        var isPlaying by remember { mutableStateOf(false) }
        val context = LocalContext.current
        val activity = context as? ComponentActivity

        Box(modifier = Modifier.fillMaxSize()) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .align(Alignment.Center)
                    .padding(horizontal = 28.dp, vertical = 18.dp),
            ) {
                item {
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
                            text = "Story",
                            fontSize = 30.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            modifier = Modifier.padding(vertical = 6.dp)
                        )

                        Spacer(modifier = Modifier.weight(1f))

                        Icon(
                            painter = painterResource(id = R.drawable.icons8_headphone_50_on),
                            contentDescription = "Sound",
                            modifier = Modifier
                                .size(28.dp)
                                .clickable {
                                    if (isPlaying) {
                                        mediaPlayer?.pause()
                                    } else {
                                        playAudio(audioUrl)
                                    }
                                    isPlaying = !isPlaying
                                },
                            tint = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    Image(
                        painter = rememberAsyncImagePainter(model = imageUrl),
                        contentDescription = "Story Image",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(150.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color.Gray),
                        contentScale = ContentScale.Crop
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        text = title,
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Text(
                        text = content,
                        color = Color.White,
                    )
                }
            }
        }
    }

    @Preview(showBackground = true)
    @Composable
    fun StoryPreview() {
        ZoneLoneTheme {
            Story(
                title = "Sample Title",
                content = "Sample content...",
                imageUrl = "",
                audioUrl = ""
            )
        }
    }
}
