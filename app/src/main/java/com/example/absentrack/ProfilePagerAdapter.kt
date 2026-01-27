package com.example.absentrack

import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

class ProfilePagerAdapter(activity: AppCompatActivity) : FragmentStateAdapter(activity) {
    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> DataAkunFragment()
            1 -> DataPribadiFragment()
            2 -> AkunTerhubungFragment()
            else -> throw IllegalStateException("Invalid position")
        }
    }
}