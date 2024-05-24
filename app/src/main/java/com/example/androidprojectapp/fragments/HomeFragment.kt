package com.example.androidprojectapp.fragments

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.androidprojectapp.R
import com.google.firebase.database.*

class HomeFragment : Fragment(R.layout.fragment_home) {

    private lateinit var dbref : DatabaseReference
    private lateinit var itemRecyclerView: RecyclerView
    private lateinit var itemsArrayList : ArrayList<UserItems>

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        itemRecyclerView = view.findViewById(R.id.recyclerView)
        itemRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        itemRecyclerView.setHasFixedSize(true)

        itemsArrayList = arrayListOf<UserItems>()
        getItemsData()
    }

    private fun getItemsData() {
        dbref = FirebaseDatabase.getInstance().getReference("UsersItems")
        dbref.addValueEventListener(object : ValueEventListener{
            override fun onDataChange(snapshot: DataSnapshot) {

                if (snapshot.exists()){
                    for(itemSnapshot in snapshot.children){
                        val item = itemSnapshot.getValue(UserItems::class.java)
                        itemsArrayList.add(item!!)
                    }

                    itemRecyclerView.adapter = ItemAdapter(itemsArrayList)

                }

            }

            override fun onCancelled(error: DatabaseError) {
                TODO("Not yet implemented")
            }

        })
    }

}