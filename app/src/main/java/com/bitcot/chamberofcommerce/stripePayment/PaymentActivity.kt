package com.bitcot.chamberofcommerce.stripePayment

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.bitcot.chamberofcommerce.R
import com.stripe.android.PaymentConfiguration
import com.stripe.android.Stripe

class PaymentActivity : AppCompatActivity() {

    private lateinit var stripe: Stripe


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        stripe = Stripe(this, PaymentConfiguration.getInstance(this).publishableKey)
    }
}