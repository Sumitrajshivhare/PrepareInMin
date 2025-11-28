package com.sumsumsumit.prepareinmin.ui

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.view.GestureDetector
import android.view.MotionEvent
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.sumsumsumit.prepareinmin.R
import org.json.JSONObject
import kotlin.math.abs

class FlashCardActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_TOPIC = "topic"

        fun start(context: Context, topic: String) {
            val intent = Intent(context, FlashCardActivity::class.java)
            intent.putExtra(EXTRA_TOPIC, topic)
            context.startActivity(intent)
        }
    }

    private lateinit var questionView: TextView
    private lateinit var answerView: TextView
    private lateinit var timerView: TextView
    private lateinit var nextBtn: Button
    private lateinit var prevBtn: Button

    private var flashcards = listOf<JSONObject>()
    private var currentIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_flashcard)

        questionView = findViewById(R.id.question)
        answerView = findViewById(R.id.answer)
        timerView = findViewById(R.id.timer)
        nextBtn = findViewById(R.id.next)
        prevBtn = findViewById(R.id.prev)

        val topic = intent.getStringExtra(EXTRA_TOPIC) ?: ""
        loadFlashcards(topic)

        showCard(currentIndex)
        startTimer(3 * 60 * 1000)

        nextBtn.setOnClickListener { showNext() }
        prevBtn.setOnClickListener { showPrev() }

        setupSwipe()
    }

    private fun loadFlashcards(topic: String) {
        try {
            val json = assets.open("data.json").bufferedReader().use { it.readText() }
            val obj = JSONObject(json)
            val arr = obj.getJSONArray(topic)

            flashcards = List(arr.length()) { arr.getJSONObject(it) }

        } catch (e: Exception) {
            questionView.text = "Error loading: ${e.message}"
            answerView.text = ""
        }
    }

    private fun showCard(index: Int) {
        if (flashcards.isEmpty()) return
        val card = flashcards[index]
        questionView.text = card.getString("question")
        answerView.text = card.getString("answer")
    }

    private fun showNext() {
        if (flashcards.isEmpty()) return
        currentIndex = (currentIndex + 1) % flashcards.size
        showCard(currentIndex)
    }

    private fun showPrev() {
        if (flashcards.isEmpty()) return
        currentIndex = if (currentIndex == 0) flashcards.size - 1 else currentIndex - 1
        showCard(currentIndex)
    }

    private fun startTimer(duration: Long) {
        object : CountDownTimer(duration, 1000) {
            override fun onTick(ms: Long) {
                timerView.text = "Left: ${ms / 1000}s"
            }

            override fun onFinish() {
                timerView.text = "Done!"
            }
        }.start()
    }

    private fun setupSwipe() {

        val gestureDetector = GestureDetector(
            this,
            object : GestureDetector.SimpleOnGestureListener() {

                private val SWIPE_THRESHOLD = 100
                private val SWIPE_VELOCITY_THRESHOLD = 100

                override fun onFling(
                    e1: MotionEvent?,
                    e2: MotionEvent,
                    velocityX: Float,
                    velocityY: Float
                ): Boolean {

                    if (e1 == null || e2 == null) return false

                    val diffX = e2.x - e1.x

                    if (abs(diffX) > SWIPE_THRESHOLD &&
                        abs(velocityX) > SWIPE_VELOCITY_THRESHOLD
                    ) {
                        if (diffX > 0) {
                            showPrev()
                        } else {
                            showNext()
                        }
                        return true
                    }
                    return false
                }
            }
        )

        findViewById<View>(R.id.rootContainer).setOnTouchListener { _, event ->
            gestureDetector.onTouchEvent(event)
            true
        }
    }

}

