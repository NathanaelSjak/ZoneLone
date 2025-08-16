package edu.bluejack24_1.zonelone.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.firebase.database.FirebaseDatabase
import edu.bluejack24_1.zonelone.models.Story
import edu.bluejack24_1.zonelone.models.AmbienceMusic

class HomeViewModel : ViewModel() {

    private val database = FirebaseDatabase.getInstance().getReference("story")
    private val ambienceDatabase = FirebaseDatabase.getInstance().getReference("ambience_music")

    private val _dailyStories = MutableLiveData<List<Story>>()
    val dailyStories: LiveData<List<Story>> get() = _dailyStories

    private val _dailyAmbience = MutableLiveData<List<AmbienceMusic>>()
    val dailyAmbience: LiveData<List<AmbienceMusic>> get() = _dailyAmbience

    init {
        fetchRandomStoryAndAmbience()
    }

    private fun fetchRandomStoryAndAmbience() {
        database.get().addOnSuccessListener { snapshot ->
            val storyList = mutableListOf<Story>()
            for (storySnapshot in snapshot.children) {
                val story = storySnapshot.getValue(Story::class.java)
                story?.let { storyList.add(it) }
            }
            _dailyStories.value = storyList.shuffled().take(3)
        }

        // Fetch random ambience from Firebase
        ambienceDatabase.get().addOnSuccessListener { snapshot ->
            val ambienceList = mutableListOf<AmbienceMusic>()
            for (ambienceSnapshot in snapshot.children) {
                val ambience = ambienceSnapshot.getValue(AmbienceMusic::class.java)
                ambience?.let { ambienceList.add(it) }
            }
            _dailyAmbience.value = ambienceList.shuffled().take(2)
        }
    }
}
