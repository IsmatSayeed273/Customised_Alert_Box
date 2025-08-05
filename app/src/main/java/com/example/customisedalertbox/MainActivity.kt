package com.example.customisedalertbox

import android.app.Dialog
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {
//creating a variable of type dialog
   private lateinit var dialog:Dialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        var buttonClick= findViewById<Button>(R.id.btnclick)

        dialog = Dialog(this)
        dialog.setContentView(R.layout.custom_layout)

        //creating variable for custom dialog_xml
        var buttonGood= dialog.findViewById<Button>(R.id.btngood)
        var buttonFeedback = dialog.findViewById<Button>(R.id.btnfeedback)

        buttonGood.setOnClickListener {
            dialog.dismiss()
        }
        buttonFeedback.setOnClickListener {
            Toast.makeText(this,"Clicked on feedback button",Toast.LENGTH_SHORT).show()
        }
        buttonClick.setOnClickListener {
            dialog.show()
        }
        }
    }
