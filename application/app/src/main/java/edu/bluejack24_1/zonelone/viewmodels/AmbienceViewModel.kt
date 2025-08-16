package edu.bluejack24_1.zonelone.viewmodels

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import edu.bluejack24_1.zonelone.models.AmbienceMusic

class AmbienceViewModel : ViewModel() {

    private val _ambienceMusicList = MutableLiveData<List<AmbienceMusic>>()
    val ambienceMusicList: LiveData<List<AmbienceMusic>> = _ambienceMusicList

    private val database = FirebaseDatabase.getInstance("https://zone-lone-default-rtdb.asia-southeast1.firebasedatabase.app")
        .getReference("ambience_music")
    init {
        fetchAmbienceMusic()
    }

    private fun fetchAmbienceMusic() {
        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val musicList = mutableListOf<AmbienceMusic>()
                for (dataSnapshot in snapshot.children) {
                    val music = dataSnapshot.getValue(AmbienceMusic::class.java)
                    music?.let { musicList.add(it) }
                }
                _ambienceMusicList.value = musicList
                Log.d("AmbienceViewModel", "Retrieved music list: $musicList")
            }

            override fun onCancelled(error: DatabaseError) {
                Log.e("AmbienceViewModel", "Error fetching data", error.toException())
            }
        })
    }

}
