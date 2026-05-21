package com.example.nimmaguru.data

import com.example.nimmaguru.model.Booking
import com.google.firebase.database.FirebaseDatabase

object BookingRepository {

    private val database =
        FirebaseDatabase.getInstance()

    private val bookingRef =
        database.getReference("Bookings")

    private val bookings =
        mutableListOf<Booking>()

    fun addBooking(
        booking: Booking
    ) {

        val bookingId =
            bookingRef.push().key

        if (bookingId != null) {

            bookingRef
                .child(bookingId)
                .setValue(booking)
        }

        bookings.add(booking)
    }

    fun getBookings(): List<Booking> {

        return bookings
    }

    fun updateStatus(

        index: Int,

        status: String
    ) {

        bookings[index] =
            bookings[index].copy(
                status = status
            )
    }
}