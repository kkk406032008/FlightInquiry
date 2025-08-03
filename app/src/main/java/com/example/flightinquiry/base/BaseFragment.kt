package com.example.flightinquiry.base

import android.app.Dialog
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.flightinquiry.R
import com.example.flightinquiry.viewModel.ExchangeViewModel

open class BaseFragment<VM: BaseViewModel>: Fragment() {

    private lateinit var customProgressDialog: Dialog //當資料讀取時所跳出的Dialog
    protected lateinit var viewModel: VM
    /**
     * 顯示讀取中的Dialog
     */

    fun bindViewModel(vm: VM) {
        this.viewModel = vm
        viewModelObserver()
    }
     private fun showProgressDialog(){
         if (!::customProgressDialog.isInitialized) {
             customProgressDialog = Dialog(requireActivity())
             customProgressDialog.setContentView(R.layout.dialog_progress)
             customProgressDialog.setCancelable(false)
         }

         if (!customProgressDialog.isShowing) {
             customProgressDialog.show()
         }
    }

    /**
     * 取消Dialog
     */
    private fun cancelProgressDialog(){
        if (::customProgressDialog.isInitialized && customProgressDialog.isShowing) {
            customProgressDialog.dismiss()
        }
    }

    private fun viewModelObserver() {
        viewModel.loading.observe(viewLifecycleOwner) {
                loading -> if(loading) {
            showProgressDialog()
        } else {
            cancelProgressDialog()
        }
        }
    }
}