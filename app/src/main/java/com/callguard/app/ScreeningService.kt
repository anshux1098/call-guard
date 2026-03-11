package com.callguard.app

import android.telecom.Call
import android.telecom.CallScreeningService

class ScreeningService : CallScreeningService() {
    override fun onScreenCall(callDetails: Call.Details) {
        val number = callDetails.handle?.schemeSpecificPart ?: ""
        val isKnown = ContactsHelper.isContact(this, number)

        val response = CallResponse.Builder()
            .setDisallowCall(!isKnown)
            .setRejectCall(!isKnown)
            .setSkipCallLog(false)
            .setSkipNotification(false)
            .build()

        respondToCall(callDetails, response)
    }
}