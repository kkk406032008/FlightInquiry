package com.example.flightinquiry.view.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.flightinquiry.base.BaseFragment
import com.example.flightinquiry.databinding.FragmentExchangeBinding
import com.example.flightinquiry.model.CurrencyRate
import com.example.flightinquiry.utils.Constants
import com.example.flightinquiry.view.adapter.ExchangeAdapter
import com.example.flightinquiry.viewModel.ExchangeViewModel

class ExchangeFragment: BaseFragment<ExchangeViewModel>() {
    private lateinit var mBinding:  FragmentExchangeBinding//View的綁定
    private lateinit var mAdapter: ExchangeAdapter
    private lateinit var mExchangeViewModel: ExchangeViewModel



    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        mBinding = FragmentExchangeBinding.inflate(inflater, container, false)
        return mBinding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setAdapter()
        mExchangeViewModel = ViewModelProvider(this)[ExchangeViewModel::class.java]
        bindViewModel(mExchangeViewModel)
        //檢查網路有無開啟
        if(Constants.isNetworkAvailable(requireActivity())) {
            mExchangeViewModel.startPolling(requireActivity())
            viewModelObserver()
        } else{
            Toast.makeText(requireActivity(), "請開啟網路", Toast.LENGTH_LONG).show()
        }
    }

    private fun setAdapter() {
        mAdapter = ExchangeAdapter(this@ExchangeFragment, null)
        mBinding.rvList.adapter = mAdapter
        mBinding.rvList.layoutManager = LinearLayoutManager(requireActivity())
        mAdapter.setOnClickListener(
            object : ExchangeAdapter.OnClickListener{
                override fun onClick(position: Int, currencyRate: CurrencyRate) {
                    Toast.makeText(requireActivity(), currencyRate.title, Toast.LENGTH_LONG).show()
                    CalculatorDialogFragment.newInstance(currencyRate)
                        .show(parentFragmentManager, "calculator")

                }

            }
        )
    }

    override fun onPause() {
        super.onPause()
        mExchangeViewModel.stopPolling()
    }

    private fun viewModelObserver() {
        mExchangeViewModel.currencyRateList.observe(viewLifecycleOwner) {
                currencyRateList -> currencyRateList?.let {
            mAdapter.setExchangeList(currencyRateList)
        }
        }
    }
}