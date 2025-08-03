package com.example.flightinquiry.view.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.RecyclerView
import com.example.flightinquiry.databinding.ItemRvFlightBinding
import com.example.flightinquiry.model.FlightInfo

class FlightInqAdapter(private val fragment: Fragment, private var list: ArrayList<FlightInfo>?) : RecyclerView.Adapter<FlightInqAdapter.ViewHolder>() {
    class ViewHolder(view: ItemRvFlightBinding): RecyclerView.ViewHolder(view.root){
        val expectTime = view.expectTime
        val realTime = view.realTime
        val airLineCode =view.airLineCode
        val airBoardingGate = view.airBoardingGate
        val airFlyStatus = view.airFlyStatus
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding: ItemRvFlightBinding = ItemRvFlightBinding.inflate(LayoutInflater.from(fragment.context), parent, false)
        return ViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return list?.size ?: 0
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        list?.let {
            val info = list!![position]
            holder.expectTime.text = info.expectTime
            holder.realTime.text = info.realTime
            holder.airLineCode.text = info.airLineCode
            holder.airBoardingGate.text = info.airBoardingGate
            holder.airFlyStatus.text = info.airFlyStatus
        }
    }
    fun setFlightInfoList(flightInfoList: ArrayList<FlightInfo>){
        list = flightInfoList
        notifyDataSetChanged()
    }
}