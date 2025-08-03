package com.example.flightinquiry.view.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.RecyclerView
import com.example.flightinquiry.databinding.ItemRvExchangeBinding
import com.example.flightinquiry.databinding.ItemRvFlightBinding
import com.example.flightinquiry.model.CurrencyRate
import com.example.flightinquiry.model.FlightInfo

class ExchangeAdapter(private val fragment: Fragment, private var list: ArrayList<CurrencyRate>?) : RecyclerView.Adapter<ExchangeAdapter.ViewHolder>() {

    private var onClickListener: OnClickListener? = null //為該程式增加監聽
    class ViewHolder(view: ItemRvExchangeBinding): RecyclerView.ViewHolder(view.root){
        val title = view.title
        val value = view.value
        val container = view.container
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding: ItemRvExchangeBinding = ItemRvExchangeBinding.inflate(LayoutInflater.from(fragment.context), parent, false)
        return ViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return list?.size ?: 0
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        list?.let {
            val info = list!![position]
            holder.title.text = info.title
            holder.value.text = info.value.toString()
            holder.container.setOnClickListener {
                if(onClickListener != null){
                    onClickListener!!.onClick(position, info)
                }
            }
        }
    }
    fun setExchangeList(currencyRateList: ArrayList<CurrencyRate>){
        list = currencyRateList
        notifyDataSetChanged()
    }

    interface OnClickListener{
        fun onClick(position: Int, currencyRate: CurrencyRate)
    }

    fun setOnClickListener(onClickListener: OnClickListener){
        this.onClickListener = onClickListener
    }

}