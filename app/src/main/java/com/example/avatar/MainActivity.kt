package com.example.avatar

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.view.View
import android.widget.CheckBox
import android.widget.ImageView

class MainActivity : AppCompatActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val checkBox = findViewById<CheckBox>(R.id.cbBrow)
        val checkBox2 = findViewById<CheckBox>(R.id.cbEyes)
        val checkBox3 = findViewById<CheckBox>(R.id.cbNose)
        val checkBox4 = findViewById<CheckBox>(R.id.cbMouth)

        val brow = findViewById<ImageView>(R.id.brow)
        val eyes = findViewById<ImageView>(R.id.eyes)
        val nose = findViewById<ImageView>(R.id.nose)
        val mouth = findViewById<ImageView>(R.id.mouth2)

        checkBox.setOnCheckedChangeListener { _, isChecked ->
            brow.visibility = if (isChecked) View.VISIBLE else View.INVISIBLE
        }

        // Eye checkbox toggle
        checkBox2.setOnCheckedChangeListener { _, isChecked ->
            eyes.visibility = if (isChecked) View.VISIBLE else View.INVISIBLE
        }

        // Nose checkbox toggle
        checkBox3.setOnCheckedChangeListener { _, isChecked ->
            nose.visibility = if (isChecked) View.VISIBLE else View.INVISIBLE
        }

        // Mouth checkbox toggle
        checkBox4.setOnCheckedChangeListener { _, isChecked ->
            mouth.visibility = if (isChecked) View.VISIBLE else View.INVISIBLE
        }
    }
}
