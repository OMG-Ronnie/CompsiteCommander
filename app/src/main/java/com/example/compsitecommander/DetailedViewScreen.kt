package com.example.compsitecommander

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat




@SuppressLint("MissingInflatedId")

class DetailedViewScreen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detailed_view_screen)




        class DetailedViewActivity : AppCompatActivity() {

            override fun onCreate(savedInstanceState: Bundle?) {
                super.onCreate(savedInstanceState)
                setContentView(R.layout.activity_detailed_view_screen)


                val btnDisplayGear = findViewById<Button>(R.id.btnDisplayGear)
                val btnBackToBase = findViewById<Button>(R.id.btnBackToBase)



                // Parallel Arrays
                val items = arrayOf("Tent", "Flashlight", "Sausages")
                val categories = arrayOf("Shelter", "Equipment", "Food")
                val quantities = arrayOf(10, 9, 10)

                btnDisplayGear.setOnClickListener {

                    var gearList = ""
                    btnDisplayGear.setOnClickListener {

                        val tableGear = null
                        if (tableGear.visibility == View.GONE) {
                            tableGear.visibility = View.VISIBLE
                            btnDisplayGear.text = "Display Gear List"
                        } else {
                            tableGear.visibility = View.GONE
                            btnDisplayGear.text = "Display Gear List"
                        }
                    }
                    // Loop through parallel arrays
                    for (i in items.indices) {
                        gearList += "Item: ${items[i]}\n"
                        gearList += "Category: ${categories[i]}\n"
                        gearList += "Quantity: ${quantities[i]}\n\n"
                    }

                    // Display the gear list

                }

                btnBackToBase.setOnClickListener {
                    startActivity(Intent(this, MainActivity::class.java))
                    finish()
                }
            }
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets

        }
    }
}




