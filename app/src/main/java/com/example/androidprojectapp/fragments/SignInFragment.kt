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

class SignInFragment : Fragment(R.layout.fragment_signin) {

    private lateinit var SignInEditTextEmailAddress: EditText
    private lateinit var SignInEditTextPassword: EditText
    private lateinit var SignInButton: Button
    private lateinit var PSResetLink: TextView
    private lateinit var SignUpPageLink: TextView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        SignInEditTextEmailAddress = view.findViewById(R.id.SignInEditTextEmailAddress)
        SignInEditTextPassword = view.findViewById(R.id.SignInEditTextPassword)
        SignInButton = view.findViewById(R.id.SignInButton)
        PSResetLink = view.findViewById(R.id.PSResetLink)
        SignUpPageLink = view.findViewById(R.id.SignUpPageLink)

        SignUpPageLink.setOnClickListener {
            findNavController().navigate(R.id.signUpFragment)

        }

        PSResetLink.setOnClickListener {
           findNavController().navigate(R.id.resetPasswordFragment)
        }

        SignInButton.setOnClickListener {
            val email = SignInEditTextEmailAddress.text.toString()
            val password = SignInEditTextPassword.text.toString()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(requireContext(), "Empty!!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            FirebaseAuth.getInstance().signInWithEmailAndPassword(email,password)
                .addOnCompleteListener { task ->
                    if(task.isSuccessful){
                        findNavController().navigate(R.id.mainFragment)
                    }else{
                        Toast.makeText(requireContext(),"Something Went Wrong",Toast.LENGTH_SHORT).show()
                    }
                }
        }
    }
}