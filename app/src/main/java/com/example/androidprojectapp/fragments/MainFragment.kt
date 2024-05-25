package com.example.androidprojectapp.fragments

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.Navigation
import androidx.viewpager2.widget.ViewPager2
import com.example.androidprojectapp.R
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class MainFragment : Fragment(R.layout.fragment_main){

    private lateinit var viewPager : ViewPager2
    private lateinit var tabLayout : TabLayout

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewPager = view.findViewById(R.id.viewPager)
        tabLayout = view.findViewById(R.id.tabLayout)
        viewPager.adapter = ViewPagerFragmentAdapter(requireActivity())

        TabLayoutMediator(tabLayout,viewPager){tab, position ->
            if (position == 0){
                tab.text = "Profile"
            }else if(position == 1){
                tab.text = "Home"
            }else if(position == 2){
                tab.text = "Cart"
            }
        }.attach()


    }
}