package com.example.dailerdemo.myincall.repository

import android.telecom.Call
import android.telecom.InCallService
import com.example.dailerdemo.myincall.ui.CallUiController
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class InCallServiceImpl : InCallService() {
    @Inject
    lateinit var callUiController: CallUiController

    override fun onCallAdded(call: Call) {
        super.onCallAdded(call)
        callUiController.onCallAdded(call)
    }

    override fun onCallRemoved(call: Call) {
        super.onCallRemoved(call)
        callUiController.onCallRemoved(call)
    }
}