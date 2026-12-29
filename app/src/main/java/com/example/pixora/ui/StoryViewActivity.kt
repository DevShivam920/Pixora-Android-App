package com.example.pixora.ui

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.MotionEvent
import android.view.WindowManager
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.pixora.R
import com.google.firebase.firestore.FirebaseFirestore

class StoryViewActivity : AppCompatActivity() {

    private lateinit var storyImageView: ImageView
    private val handler = Handler(Looper.getMainLooper())
    private var stories = mutableListOf<String>()
    private var currentIndex = 0
    private val storyDuration = 5000L // 5 seconds per story

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.setFlags(
            WindowManager.LayoutParams.FLAG_FULLSCREEN,
            WindowManager.LayoutParams.FLAG_FULLSCREEN
        )
        setContentView(R.layout.activity_story_view)

        storyImageView = findViewById(R.id.storyImageView)

        val userId = intent.getStringExtra("userId") ?: return

        loadStories(userId)

        // Tap listener to move previous/next story
//        storyImageView.setOnTouchListener(object : android.view.View.OnTouchListener {
//            private var downX = 0f
//            override fun onTouch(v: android.view.View?, event: MotionEvent?): Boolean {
//                when (event?.action) {
//                    MotionEvent.ACTION_DOWN -> downX = event.x
//                    MotionEvent.ACTION_UP -> {
//                        val deltaX = event.x - downX
//                        if (deltaX < -50) nextStory() // swipe left → next
//                        else if (deltaX > 50) previousStory() // swipe right → previous
//                    }
//                }
//                return true
//            }
//        })
    }

    private fun loadStories(userId: String) {
        val db = FirebaseFirestore.getInstance()
        db.collection("Stories").document(userId)
            .collection("UserStories")
            .orderBy("timestamp")
            .get()
            .addOnSuccessListener { snapshot ->
                val currentTime = System.currentTimeMillis()
                stories = snapshot.documents.mapNotNull {
                    val url = it.getString("imageUrl") ?: return@mapNotNull null
                    val ts = it.getLong("timestamp") ?: currentTime
                    if (currentTime - ts <= 24 * 60 * 60 * 1000) url else null
                }.toMutableList()

                if (stories.isNotEmpty()) showStory(0)
                else finish() // No stories available
            }
    }

    private fun showStory(index: Int) {
        if (index >= stories.size) {
            finish() // All stories viewed
            return
        }

        currentIndex = index
        Glide.with(this).load(stories[index]).into(storyImageView)

        handler.removeCallbacksAndMessages(null)
        handler.postDelayed({ showStory(index + 1) }, storyDuration)
    }

    private fun nextStory() {
        if (currentIndex < stories.size - 1) showStory(currentIndex + 1)
        else finish()
    }

    private fun previousStory() {
        if (currentIndex > 0) showStory(currentIndex - 1)
        // else do nothing if already first story
    }

    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacksAndMessages(null)
    }
}