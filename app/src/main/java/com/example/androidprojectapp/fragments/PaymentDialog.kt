package com.example.androidprojectapp.fragments

import android.app.Dialog
import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import com.example.androidprojectapp.R

class PaymentDialog(context: Context) : Dialog(context) {

    private lateinit var yesBtn : Button
    private lateinit var noBtn : TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.dialog)

        setCanceledOnTouchOutside(true)

        yesBtn = findViewById(R.id.yesBtn)
        noBtn = findViewById(R.id.noBtn)

        yesBtn.setOnClickListener {
            dismiss()
        }
        noBtn.setOnClickListener {
            dismiss()
        }
    }
}