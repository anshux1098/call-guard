package com.callguard.app

import android.content.Context
import android.provider.ContactsContract

object ContactsHelper {
    fun isContact(context: Context, phoneNumber: String): Boolean {
        if (phoneNumber.isBlank()) return false
        val uri = android.net.Uri.withAppendedPath(
            ContactsContract.PhoneLookup.CONTENT_FILTER_URI,
            android.net.Uri.encode(phoneNumber)
        )
        val cursor = context.contentResolver.query(
            uri,
            arrayOf(ContactsContract.PhoneLookup._ID),
            null, null, null
        )
        val found = (cursor?.count ?: 0) > 0
        cursor?.close()
        return found
    }
}