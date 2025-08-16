package edu.bluejack24_1.zonelone.viewmodels

import android.util.Log
import android.content.SharedPreferences
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.firebase.database.FirebaseDatabase
import edu.bluejack24_1.zonelone.models.Quote
import java.text.SimpleDateFormat
import java.util.*

class MoodTrackerViewModel(private val sharedPreferences: SharedPreferences) : ViewModel() {

    private val database = FirebaseDatabase.getInstance().getReference("quotes")

    private val _quote = MutableLiveData<Quote?>()
    val quote: LiveData<Quote?> = _quote

    private val _moodSaved = MutableLiveData<Boolean>()
    val moodSaved: LiveData<Boolean> = _moodSaved

    private var selectedMood: String? = null

    init {
        _moodSaved.value = hasSubmittedToday()
    }

    // Set the selected mood
    fun setMood(mood: String) {
        selectedMood = mood
        Log.d("MoodTrackerViewModel", "Mood set to: $mood")
    }

    // Fetch quote based on the selected mood
    fun fetchQuoteForMood() {
        selectedMood?.let { mood ->
            Log.d("MoodTrackerViewModel", "Fetching quotes for mood: $mood")
            database.orderByChild("mood").equalTo(mood).get().addOnSuccessListener { snapshot ->
                val quotes = mutableListOf<Quote>()
                for (quoteSnapshot in snapshot.children) {
                    val quote = quoteSnapshot.getValue(Quote::class.java)
                    quote?.let { quotes.add(it) }
                }
                _quote.value = quotes.randomOrNull()
                Log.d("MoodTrackerViewModel", "Quote fetched: ${_quote.value?.quote}")
            }.addOnFailureListener {
                Log.e("MoodTrackerViewModel", "Failed to fetch quotes", it)
            }
        }
    }

    // Save the mood submission for today
    fun saveMoodSubmission() {
        val editor = sharedPreferences.edit()
        val currentDate = getCurrentDate()
        editor.putString("moodSubmissionDate", currentDate)
        editor.apply()

        _moodSaved.value = true
        Log.d("MoodTrackerViewModel", "Mood saved for date: $currentDate")
    }

    private fun hasSubmittedToday(): Boolean {
        val lastSubmissionDate = sharedPreferences.getString("moodSubmissionDate", "")
        val currentDate = getCurrentDate()
        return lastSubmissionDate == currentDate
    }

    private fun getCurrentDate(): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        return sdf.format(Date())
    }
}
