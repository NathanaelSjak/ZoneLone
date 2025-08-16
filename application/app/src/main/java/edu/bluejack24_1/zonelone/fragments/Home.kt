package edu.bluejack24_1.zonelone.fragments

import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import coil.compose.rememberAsyncImagePainter
import edu.bluejack24_1.zonelone.R
import edu.bluejack24_1.zonelone.activities.AlarmActivity
import edu.bluejack24_1.zonelone.activities.DreamJournalActivity
import edu.bluejack24_1.zonelone.models.Story
import edu.bluejack24_1.zonelone.models.AmbienceMusic
import edu.bluejack24_1.zonelone.ui.theme.ZoneLoneTheme
import edu.bluejack24_1.zonelone.viewmodels.StoryViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import edu.bluejack24_1.zonelone.activities.StoryDetailActivity
import edu.bluejack24_1.zonelone.viewmodels.HomeViewModel

@Composable
fun Home(viewModel: HomeViewModel = viewModel()){
    val dailyStories by viewModel.dailyStories.observeAsState(emptyList())
    val dailyAmbience by viewModel.dailyAmbience.observeAsState(emptyList())

    Box(modifier = Modifier.fillMaxSize()) {
        val context = LocalContext.current

        Column(
            modifier = Modifier
                .fillMaxSize()
                .align(Alignment.Center)
                .padding(horizontal = 28.dp, vertical = 18.dp),
        ) {
            Row {
                Button(
                    onClick = {
                        val intent = Intent(context, AlarmActivity::class.java)
                        context.startActivity(intent)
                    },
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                    modifier = Modifier
                        .height(50.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.alarm),
                            contentDescription = "Alarm Icon",
                            modifier = Modifier.size(24.dp),
                            tint = Color.Black
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = stringResource(R.string.set_alarm),
                            fontSize = 16.sp,
                            color = Color.Black,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }

//                Spacer(modifier = Modifier.weight(1f))
//
//                Box(
//                    modifier = Modifier
//                        .size(50.dp)
//                        .background(Color.White, shape = CircleShape)
//                        .clickable {
//                            val intent = Intent(context, MoodTrackerActivity::class.java)
//                            context.startActivity(intent)
//                        },
//                    contentAlignment = Alignment.Center
//                ) {
//                    Row(
//                        verticalAlignment = Alignment.CenterVertically,
//                        horizontalArrangement = Arrangement.Center
//                    ) {
//                        Icon(
//                            painter = painterResource(id = R.drawable.icons8_moon_50),
//                            contentDescription = "Mood Icon",
//                            modifier = Modifier.size(32.dp),
//                            tint = Color.Black
//                        )
//                    }
//                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = stringResource(R.string.daily_stories),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(vertical = 6.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(horizontal = 8.dp)
            ) {
                items(dailyStories) { story ->
                    StoryCard(
                        title = story.title,
                        description = story.content.take(100) + "...",
                        imageUrl = story.imageUrl,
                        onClick = {
                            val intent = Intent(context, StoryDetailActivity::class.java).apply {
                                putExtra("storyTitle", story.title)
                                putExtra("storyContent", story.content)
                                putExtra("storyImageUrl", story.imageUrl)
                                putExtra("storyAudioUrl", story.audioUrl)
                            }
                            context.startActivity(intent)
                        }
                    )
                }
            }
            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = stringResource(R.string.dream_journal),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(vertical = 6.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .background(Color.White, shape = RoundedCornerShape(16.dp))
                    .clickable {
                        val intent = Intent(context, DreamJournalActivity::class.java)
                        context.startActivity(intent)
                    },
                contentAlignment = Alignment.CenterStart
            ) {
                Image(
                    painter = painterResource(id = R.drawable.write_dream),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(16.dp))
                        .zIndex(-1f)
                )

                Text(
                    text = stringResource(R.string.write_your_dreams_here),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.padding(start = 16.dp)
                )
            }
            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = stringResource(R.string.recommended_ambience),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(vertical = 6.dp)
            )

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(horizontal = 8.dp)
            ) {
                items(dailyAmbience) { ambience ->
                    AmbienceCard(
                        title = ambience.title,
                        imageUrl = ambience.imageUrl
                    )
                }
            }
        }
    }
}

@Composable
fun StoryCard(title: String, description: String, imageUrl: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .width(300.dp)
            .height(200.dp)
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = rememberAsyncImagePainter(model = imageUrl),
                contentDescription = "Story Background",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.4f))
                    .padding(16.dp),
                verticalArrangement = Arrangement.Bottom
            ) {
                Text(
                    text = title,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = description,
                    fontSize = 14.sp,
                    color = Color.White
                )
            }
        }
    }
}

@Composable
fun AmbienceCard(title: String, imageUrl: String) {
    Card(
        modifier = Modifier
            .width(300.dp)
            .height(200.dp)
            .clip(RoundedCornerShape(20.dp)),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = rememberAsyncImagePainter(model = imageUrl),
                contentDescription = "Ambience Background",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.4f))
                    .padding(16.dp),
                verticalArrangement = Arrangement.Bottom
            ) {
                Text(
                    text = title,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}

@Preview
@Composable
fun PreviewHome(){
    ZoneLoneTheme {
        Home()
    }
}
