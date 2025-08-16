package edu.bluejack24_1.zonelone.viewmodels

import android.content.Context
import android.media.MediaPlayer
import android.net.Uri
import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MediaPlayerViewModel : ViewModel() {

    private var mediaPlayer: MediaPlayer? = null

    private val _isPlaying = MutableLiveData<Boolean>()
    val isPlaying: LiveData<Boolean> = _isPlaying

    private val _currentTrack = MutableLiveData<String?>()
    val currentTrack: LiveData<String?> = _currentTrack

    private var currentAudioUrl: String? = null

    fun play(context: Context, audioUrl: String) {
        if (currentAudioUrl == audioUrl && _isPlaying.value == true) {
            pause()
        } else {
            stop()

            currentAudioUrl = audioUrl
            mediaPlayer = MediaPlayer().apply {
                try {
                    setDataSource(context, Uri.parse(audioUrl))
                    setOnPreparedListener {
                        start()
                        _isPlaying.value = true
                        _currentTrack.value = audioUrl
                        Log.d("MediaPlayer", "Playback started successfully.")
                    }
                    setOnErrorListener { mp, what, extra ->
                        Log.e("MediaPlayer", "Error occurred: what = $what, extra = $extra")
                        true
                    }
                    setOnCompletionListener {
                        _isPlaying.value = false
                        _currentTrack.value = null
                        release()
                    }
                    prepareAsync()
                    Log.d("MediaPlayer", "MediaPlayer is preparing asynchronously.")
                } catch (e: Exception) {
                    Log.e("MediaPlayer", "Error setting data source: ${e.message}", e)
                }
            }
        }
    }


    fun pause() {
        mediaPlayer?.pause()
        _isPlaying.value = false
        Log.d("MediaPlayer", "Playback paused.")
    }

    fun stop() {
        mediaPlayer?.stop()
        mediaPlayer?.release()
        mediaPlayer = null
        _isPlaying.value = false
        _currentTrack.value = null
        Log.d("MediaPlayer", "Playback stopped.")
    }

    override fun onCleared() {
        super.onCleared()
        stop()
    }
}
