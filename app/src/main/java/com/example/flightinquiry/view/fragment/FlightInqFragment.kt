package com.example.flightinquiry.view.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.flightinquiry.base.BaseFragment
import com.example.flightinquiry.databinding.FragmentFlightInqBinding
import com.example.flightinquiry.utils.Constants
import com.example.flightinquiry.view.adapter.FlightInqAdapter
import com.example.flightinquiry.viewModel.FlightInfoViewModel

class FlightInqFragment: BaseFragment<FlightInfoViewModel>() {
    private lateinit var mBinding:  FragmentFlightInqBinding//View的綁定
    private lateinit var mFlightInfoViewModel: FlightInfoViewModel
    private lateinit var mAdapter: FlightInqAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        mBinding = FragmentFlightInqBinding.inflate(inflater, container, false)
        return mBinding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setAdapter()
        mFlightInfoViewModel = ViewModelProvider(this)[FlightInfoViewModel::class.java]
        bindViewModel(mFlightInfoViewModel)
        //檢查網路有無開啟
        if(Constants.isNetworkAvailable(requireActivity())) {
            mFlightInfoViewModel.startPolling(requireActivity())
            viewModelObserver()
        } else{
            Toast.makeText(requireActivity(), "請開啟網路", Toast.LENGTH_LONG).show()
        }
    }

    override fun onPause() {
        super.onPause()
        mFlightInfoViewModel.stopPolling()
    }

    private fun viewModelObserver() {
        mFlightInfoViewModel.flightInfoList.observe(viewLifecycleOwner) {
            flightInfoList -> flightInfoList?.let {
                mAdapter.setFlightInfoList(flightInfoList)
        }
        }
    }
    private fun setAdapter() {
        mAdapter = FlightInqAdapter(this@FlightInqFragment, null)
        mBinding.rvList.adapter = mAdapter
        mBinding.rvList.layoutManager = LinearLayoutManager(requireActivity())

    }
}