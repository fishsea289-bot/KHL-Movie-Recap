package com.khl.movierecap

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(24, 24, 24, 24)
        layout.setBackgroundColor(Color.rgb(18, 18, 30))

        val title = TextView(this)
        title.text = "KHL MOVIE RECAP"
        title.textSize = 28f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER

        val subtitle = TextView(this)
        subtitle.text = "AI Songs • Audio Stories • Movie Recap"
        subtitle.textSize = 14f
        subtitle.setTextColor(Color.LTGRAY)
        subtitle.gravity = Gravity.CENTER

        layout.addView(title)
        layout.addView(subtitle)

        val buttons = listOf(
            "🎬 Movie Recap",
            "🎙️ AI Voice Generator",
            "📖 Audio Stories",
            "🎵 AI Songs",
            "📥 MP3 Downloads"
        )

        for (item in buttons) {
            val button = Button(this)
            button.text = item
            layout.addView(button)
        }

        setContentView(layout)
    }
}
