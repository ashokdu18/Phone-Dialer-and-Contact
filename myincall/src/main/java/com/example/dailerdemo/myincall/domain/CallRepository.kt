package com.example.dailerdemo.myincall.domain

import android.telecom.Call
import kotlinx.coroutines.flow.Flow

interface CallRepository {
    fun updateCallState(call: Call)
    fun clearCall(call: Call)
    //fun observeCurrentCall(): Flow<CallState>
}