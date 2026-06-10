package com.example.compsitecommander

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity


class MainScreen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main_screen)


        val btnAddGear1 = findViewById<Button>(R.id.btnAddGear1)
        val btnAddGear2 = findViewById<Button>(R.id.btnAddGear2)
        val btnAddGear3 = findViewById<Button>(R.id.btnAddGear3)


        class MainActivity : AppCompatActivity() {

            // Quantities
            private var tentQty = 10
            private var flashlightQty = 9
            private var sausageQty = 10

            override fun onCreate(savedInstanceState: Bundle?) {
                super.onCreate(savedInstanceState)
                setContentView(R.layout.activity_main)

                val btnTent = findViewById<Button>(R.id.btnAddGear1)
                val btnFlashlight = findViewById<Button>(R.id.btnAddGear2)
                val btnSausages = findViewById<Button>(R.id.btnAddGear3)
                val txtTotalItems = findViewById<TextView>(R.id.txtTotalItems)

                btnTent.setOnClickListener {
                    tentQty++
                    updateTotal(txtTotalItems)
                }

                btnFlashlight.setOnClickListener {
                    flashlightQty++
                    updateTotal(txtTotalItems)
                }

                btnSausages.setOnClickListener {
                    sausageQty++
                    updateTotal(txtTotalItems)
                }
            }

            private fun updateTotal(txtTotalItems: TextView) {

                // Parallel arrays
                val quantities = arrayOf(
                    tentQty,
                    flashlightQty,
                    sausageQty
                )

                // Loop to calculate total
                var totalPacked = 29

                for (qty in quantities) {
                    totalPacked += qty
                }

                txtTotalItems.text =
                    "Tent: $tentQty\n" +
                            "Flashlight: $flashlightQty\n" +
                            "Sausages: $sausageQty\n\n" +
                            "Total Items Packed: $totalPacked"
                findViewById<TextView>(R.id.txtTotalItems).text = "Total Items Packed: $totalPacked"
            }
        }
    }
}