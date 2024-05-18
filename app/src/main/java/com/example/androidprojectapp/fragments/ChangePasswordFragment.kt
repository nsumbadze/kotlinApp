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

class ChangePasswordFragment : Fragment(R.layout.fragment_change_password) {


    private lateinit var ChangePsEditTextPassword : EditText
    private lateinit var ChangePsEditTextConfirmPassword : EditText
    private lateinit var ChangeButton : Button
    private lateinit var PsChangeProfilePageLink : TextView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        ChangePsEditTextPassword = view.findViewById(R.id.ChangePsEditTextPassword)
        ChangePsEditTextConfirmPassword = view.findViewById(R.id.ChangePsEditTextConfirmPassword)
        ChangeButton = view.findViewById(R.id.ChangeButton)
        PsChangeProfilePageLink = view.findViewById(R.id.PsChangeProfilePageLink)


        PsChangeProfilePageLink.setOnClickListener {
            findNavController().navigate(R.id.mainFragment)
        }

        ChangeButton.setOnClickListener {
            val password = ChangePsEditTextPassword.text.toString()
            val confirmPassword = ChangePsEditTextConfirmPassword.text.toString()

            if (password.isEmpty()) {
                Toast.makeText(activity, "Password is Empty", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            } else if (password.length < 8) {
                Toast.makeText(activity, "Password is too short", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            } else if (!ValidPassword(password)) {
                Toast.makeText(activity, "Symbols and numbers are required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            } else if (password != confirmPassword) {
                Toast.makeText(activity, "Passwords don't match", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            FirebaseAuth.getInstance().currentUser?.updatePassword(confirmPassword)
                ?.addOnCompleteListener { task ->
                    if(task.isSuccessful){
                        Toast.makeText(requireContext(),"Password has been changed successfully",Toast.LENGTH_SHORT).show()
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