package com.example.androidprojectapp.fragments

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import com.example.androidprojectapp.R

class CartFragment : Fragment(R.layout.fragment_cart) {

    private lateinit var btnPurchase : Button
    private lateinit var btnPurchase1 : Button

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        btnPurchase = view.findViewById(R.id.btnpurchase)
        btnPurchase1 = view.findViewById(R.id.btnpurchase1)

        btnPurchase.setOnClickListener {
            PaymentDialog(requireContext()).show()
        }
    }
}