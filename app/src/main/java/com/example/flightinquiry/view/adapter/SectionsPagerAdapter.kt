package com.example.flightinquiry.view.adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.FragmentPagerAdapter
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.flightinquiry.view.fragment.ExchangeFragment
import com.example.flightinquiry.view.fragment.FlightInqFragment


/**
 * A [FragmentPagerAdapter] that returns a fragment corresponding to
 * one of the sections/tabs/pages.
 */
class SectionsPagerAdapter(
    activity: FragmentActivity,
) : FragmentStateAdapter(activity) {

    private val fragmentList: ArrayList<Fragment> =  arrayListOf(
        FlightInqFragment(),
        ExchangeFragment()
    )

    override fun getItemCount(): Int = fragmentList.size

    override fun createFragment(position: Int): Fragment = fragmentList[position]


}