package com.example.androidprojectapp.fragments

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.Navigation
import androidx.navigation.fragment.findNavController
import com.example.androidprojectapp.R
import com.google.firebase.auth.FirebaseAuth

class ResetPasswordFragment : Fragment(R.layout.fragment_reset_password) {


    private lateinit var ResetPSEditTextEmailAddress : EditText
    private lateinit var SendEmailButton : Button
    private lateinit var RsSignInPageLink : TextView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        ResetPSEditTextEmailAddress = view.findViewById(R.id.ResetPSEditTextEmailAddress)
        SendEmailButton = view.findViewById(R.id.SendEmailButton)
        RsSignInPageLink = view.findViewById(R.id.RsSignInPageLink)

        RsSignInPageLink.setOnClickListener {
            findNavController().navigate(R.id.signInFragment)

        }

        SendEmailButton.setOnClickListener {
            val email = ResetPSEditTextEmailAddress.text.toString()
            if(email.isEmpty()){
                Toast.makeText(requireContext(), "Email is Empty", Toast.LENGTH_SHORT).show()
                return@setOnClickListener

            }else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(requireContext(), "Invalid Email address", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            FirebaseAuth.getInstance().sendPasswordResetEmail(email)
                .addOnCompleteListener { task ->
                    if(task.isSuccessful){
                        Toast.makeText(requireContext(),"Check Your Email",Toast.LENGTH_SHORT).show()
                    }else{
                        Toast.makeText(requireContext(),"Something Went Wrong",Toast.LENGTH_SHORT).show()
                    }
                }
        }


    }
}