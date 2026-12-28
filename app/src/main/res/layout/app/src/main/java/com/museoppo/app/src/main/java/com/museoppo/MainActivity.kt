package com.museoppo

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var state = CompanionState()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val spriteView = findViewById<ImageView>(R.id.spriteView)
        val statusText = findViewById<TextView>(R.id.statusText)
        val btnFeed = findViewById<Button>(R.id.btnFeed)
        val btnPlay = findViewById<Button>(R.id.btnPlay)
        val pttButton = findViewById<Button>(R.id.pttButton)

        fun render() {
            statusText.text = state.status
            val resId = resources.getIdentifier("sprite_idle", "drawable", packageName)
            if (resId != 0) {
                spriteView.setImageResource(resId)
            }
        }

        btnFeed.setOnClickListener {
            state = state.copy(
                mood = CompanionMood.INTERACT,
                hunger = (state.hunger + 10).coerceAtMost(100),
                status = "Alimentado (${state.hunger.coerceAtMost(100)}%)"
            )
            render()
        }

        btnPlay.setOnClickListener {
            state = state.copy(
                mood = CompanionMood.INTERACT,
                happiness = (state.happiness + 10).coerceAtMost(100),
                status = "Feliz (${state.happiness.coerceAtMost(100)}%)"
            )
            render()
        }

        pttButton.setOnClickListener {
            state = state.copy(
                mood = CompanionMood.LISTENING,
                status = "A ouvir (Tasker)..."
            )
            render()
        }

        render()
    }
}
