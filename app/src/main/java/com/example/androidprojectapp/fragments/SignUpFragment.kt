package com.example.androidprojectapp.fragments

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.Navigation
import androidx.navigation.fragment.findNavController
import com.example.androidprojectapp.R
import com.google.firebase.auth.FirebaseAuth

class SignUpFragment : Fragment(R.layout.fragment_signup) {

    private lateinit var SignUpEditTextEmailAddress : EditText
    private lateinit var SignUpEditTextPassword : EditText
    private lateinit var SignUpEditTextConfirmPassword : EditText
    private lateinit var SignUpButton : TextView
    private lateinit var SignInPageLink : TextView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        SignUpEditTextEmailAddress = view.findViewById(R.id.SignUpEditTextEmailAddress)
        SignUpEditTextPassword = view.findViewById(R.id.SignUpEditTextPassword)
        SignUpEditTextConfirmPassword = view.findViewById(R.id.SignUpEditTextConfirmPassword)
        SignUpButton = view.findViewById(R.id.SignUpButton)
        SignInPageLink = view.findViewById(R.id.SignInPageLink)


        SignInPageLink.setOnClickListener {
            findNavController().navigate(R.id.signInFragment)
        }

        SignUpButton.setOnClickListener{
            val email = SignUpEditTextEmailAddress.text.toString()
            val password = SignUpEditTextPassword.text.toString()
            val confirmPassword = SignUpEditTextConfirmPassword.text.toString()

            if  (email.isEmpty()) {
                Toast.makeText(requireContext(), "Email is Empty", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(requireContext(), "Invalid Email address", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            } else if (password.isEmpty()) {
                Toast.makeText(requireContext(), "Password is Empty", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            } else if (password.length < 8) {
                Toast.makeText(requireContext(), "Password is too short", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            } else if (!ValidPassword(password)) {
                Toast.makeText(requireContext(), "Symbols and numbers are required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            } else if (password != confirmPassword) {
                Toast.makeText(requireContext(), "Passwords don't match", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            FirebaseAuth.getInstance().createUserWithEmailAndPassword(email,password)
                .addOnCompleteListener { task ->
                    if(task.isSuccessful){
                        findNavController().navigate(R.id.signInFragment)
                    }else{
                        Toast.makeText(requireContext(),"Something Went Wrong",Toast.LENGTH_SHORT).show()
                    }
                }

        }

    }



    fun ValidPassword(password: String?): Boolean {
        password?.let {
            val passwordPattern = "^(?=.*[0-9])(?=.*[@#$%^&+=])(?=\\S+$).{4,}$"
            val passwordMatcher = Regex(passwordPattern)

            return passwordMatcher.find(password) != null
        } ?: return false
    }
}