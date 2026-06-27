package com.example.dailerdemo.myincall.ui

import android.telecom.Call
import com.example.dailerdemo.myincall.domain.CallRepository
import javax.inject.Inject

class CallUiController @Inject constructor(
    private val callRepository : CallRepository
) {
    fun onCallAdded(call: Call) {
        callRepository.updateCallState(call)
        // Launch your call UI Activity or Compose screen
    }

    fun onCallRemoved(call: Call) {
        callRepository.clearCall(call)
    }
}