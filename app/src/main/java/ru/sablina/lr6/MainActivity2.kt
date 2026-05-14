package ru.sablina.lr6

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity2 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)
        showRandomNumber()
    }

    fun showRandomNumber() {
        val maxRange = Random.nextInt(10, 1001)
        val randomInt = Random.nextInt(0, maxRange + 1)

        val textViewRandom: TextView = findViewById(R.id.textView_random)
        val textViewLabel: TextView = findViewById(R.id.textView_label)

        textViewRandom.text = randomInt.toString()
        textViewLabel.text = getString(R.string.random_heading, maxRange)
    }
}