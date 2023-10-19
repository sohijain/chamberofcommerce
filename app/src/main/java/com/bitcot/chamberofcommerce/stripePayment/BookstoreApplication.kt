package com.bitcot.chamberofcommerce.stripePayment

import android.app.Application
import com.bitcot.chamberofcommerce.BuildConfig
import com.stripe.android.PaymentConfiguration

class BookstoreApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        PaymentConfiguration.init(applicationContext, "")
    }
}