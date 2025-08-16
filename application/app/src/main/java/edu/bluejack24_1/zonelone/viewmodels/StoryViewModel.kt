package edu.bluejack24_1.zonelone.viewmodels

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import edu.bluejack24_1.zonelone.models.Story

class StoryViewModel : ViewModel() {

    private val database = FirebaseDatabase.getInstance().getReference("story")

    private val _storyList = MutableLiveData<List<Story>>()
    val storyList: LiveData<List<Story>> = _storyList

    init {
        fetchStoriesFromFirebase()
    }

    private fun fetchStoriesFromFirebase() {
        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val stories = mutableListOf<Story>()
                for (storySnapshot in snapshot.children) {
                    val story = storySnapshot.getValue(Story::class.java)
                    story?.let { stories.add(it) }
                }
                _storyList.value = stories
            }

            override fun onCancelled(error: DatabaseError) {
                Log.e("AWAS ERRRORRRR: ", error.toString())
            }
        })
    }


}
