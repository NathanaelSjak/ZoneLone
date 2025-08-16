package edu.bluejack24_1.zonelone.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import edu.bluejack24_1.zonelone.models.Dream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class DreamJournalViewModel : ViewModel() {

    private val database = FirebaseDatabase.getInstance().getReference("dreams")

    private val _dreams = MutableLiveData<List<Dream>>()
    val dreams: LiveData<List<Dream>> = _dreams

    init {
        fetchDreamsFromDatabase()
    }

    fun saveDream(dreamContent: String) {
        val currentDate = SimpleDateFormat("dd MMMM yyyy", Locale.getDefault()).format(Date())
        val dream = Dream(date = currentDate, content = dreamContent)

        database.push().setValue(dream).addOnCompleteListener {
        }
    }

    private fun fetchDreamsFromDatabase() {
        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val dreamList = mutableListOf<Dream>()
                for (dreamSnapshot in snapshot.children) {
                    val dream = dreamSnapshot.getValue(Dream::class.java)
                    dream?.let { dreamList.add(it) }
                }
                _dreams.value = dreamList.reversed()
            }

            override fun onCancelled(error: DatabaseError) {
            }
        })
    }
}
