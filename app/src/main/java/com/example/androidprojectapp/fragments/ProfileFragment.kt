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
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class ProfileFragment : Fragment(R.layout.fragment_profile) {

    private lateinit var LogOutBtn : Button
    private lateinit var ProfilePSChangeLink : Button
    private lateinit var UsernameEditText : EditText
    private lateinit var UsersNameView : TextView
    private lateinit var ChangeUsernameBtn : Button

    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseDatabase.getInstance().getReference("UserName")

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        LogOutBtn = view.findViewById(R.id.ProfileSignInPageLink)
        ProfilePSChangeLink = view.findViewById(R.id.ProfilePSChangeLink)
        UsernameEditText = view.findViewById(R.id.UsernameEditText)
        UsersNameView = view.findViewById(R.id.UsersName)
        ChangeUsernameBtn = view.findViewById(R.id.ChangeUsernameBtn)


        db.child(auth.currentUser?.uid!!).addValueEventListener(object  : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
               val Usersname = snapshot.getValue(UserName::class.java) ?: return

                UsersNameView.text = Usersname.name
            }

            override fun onCancelled(error: DatabaseError) {

            }

        })

        ChangeUsernameBtn.setOnClickListener {

            val name = UsernameEditText.text.toString()

            val UsersName = UserName(name)

            if(name.length > 20){
                Toast.makeText(requireContext(),"Username is too long", Toast.LENGTH_SHORT).show()
            }else if(name.length < 5){
                Toast.makeText(requireContext(),"Username is too short", Toast.LENGTH_SHORT).show()
            }else{
                db.child(auth.currentUser?.uid!!).setValue(UsersName)
            }
        }

        LogOutBtn.setOnClickListener {
            FirebaseAuth.getInstance().signOut()
            findNavController().navigate(R.id.signInFragment)
        }
        ProfilePSChangeLink.setOnClickListener {
            findNavController().navigate(R.id.changePasswordFragment)
        }

    }
}