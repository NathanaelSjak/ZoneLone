package edu.bluejack24_1.zonelone.activities

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import coil.compose.rememberImagePainter
import edu.bluejack24_1.zonelone.viewmodels.AmbienceViewModel
import edu.bluejack24_1.zonelone.ui.theme.ZoneLoneTheme
import android.media.MediaPlayer
import androidx.compose.foundation.clickable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import com.google.firebase.storage.FirebaseStorage
import edu.bluejack24_1.zonelone.R
import edu.bluejack24_1.zonelone.viewmodels.MediaPlayerViewModel

@Composable
fun Ambience(viewModel: MediaPlayerViewModel = viewModel()) {
    val ambienceViewModel: AmbienceViewModel = viewModel()
    val ambienceMusicList by ambienceViewModel.ambienceMusicList.observeAsState(emptyList())

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .align(Alignment.Center)
                .padding(horizontal = 28.dp, vertical = 18.dp),
        ) {
            Text(
                text = stringResource(R.string.ambience),
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(vertical = 6.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            ambienceMusicList.forEach { music ->
                TrackListItem(
                    imageUrl = music.imageUrl,
                    trackName = music.title,
                    artistName = music.artist,
                    audioUrl = music.audioUrl,
                    viewModel = viewModel
                )
            }
        }
    }
}


@Composable
fun TrackListItem(imageUrl: String, trackName: String, artistName: String, audioUrl: String, viewModel: MediaPlayerViewModel) {
    val context = LocalContext.current
    val isPlaying by viewModel.isPlaying.observeAsState(false)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = rememberAsyncImagePainter(imageUrl),
            contentDescription = "Track Image",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(56.dp)
                .clip(RoundedCornerShape(8.dp))
        )

        Spacer(modifier = Modifier.width(20.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = trackName,
                fontSize = 18.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = artistName,
                fontSize = 14.sp,
                color = Color.Gray
            )
        }

        Icon(
            imageVector = Icons.Filled.PlayArrow,
            contentDescription = "Play",
            modifier = Modifier
                .size(24.dp)
                .clickable {
                    viewModel.play(context, audioUrl)
                }
        )
    }
}



@Preview
@Composable
fun PreviewAmbience(){
    ZoneLoneTheme {
        Ambience()
    }
}
