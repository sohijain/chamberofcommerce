package com.bitcot.chamberofcommerce.views.fragments

import android.app.Application
import android.content.Context
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import com.aquaspy.crophesy.helpers.degates.viewBinding
import android.view.ViewGroup
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.databinding.FragmentMonthlyYearlyBinding
import com.bitcot.chamberofcommerce.views.base.MyBaseFragment
import com.stripe.stripeterminal.Terminal
import com.stripe.stripeterminal.TerminalApplicationDelegate
import com.stripe.stripeterminal.external.callable.ConnectionTokenCallback
import com.stripe.stripeterminal.external.callable.ConnectionTokenProvider
import com.stripe.stripeterminal.external.callable.TerminalListener
import com.stripe.stripeterminal.external.models.ConnectionTokenException
import com.stripe.stripeterminal.external.models.Reader
import com.stripe.stripeterminal.log.LogLevel

class MonthlyYearlyFragment : MyBaseFragment(R.layout.fragment_monthly_yearly) {

    val binding by viewBinding(FragmentMonthlyYearlyBinding::bind)
    private var mCtx: Context? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        try {
            mCtx = context
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun onErrorCalled(it: String?) {
    }

    override fun initObservers() {
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_monthly_yearly, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        init()
    }

    private fun init() {
        binding.tvReferral.setOnClickListener {
            val listener = object : TerminalListener {
                override fun onUnexpectedReaderDisconnect(reader: Reader) {
                    Log.d(TAG, "onUnexpectedReaderDisconnect: ${reader.toString()}")
                }
            }

            val logLevel = LogLevel.VERBOSE

            val tokenProvider = TokenProvider()

            if (!Terminal.isInitialized()) {
                Terminal.initTerminal(mCtx!!, logLevel, tokenProvider, listener)
            }

            Terminal.getInstance()
        }
    }

    class TokenProvider : ConnectionTokenProvider {
        override fun fetchConnectionToken(callback: ConnectionTokenCallback) {
            try {
                val secretToken = ""
                callback.onSuccess(secretToken)
            } catch (e: Exception) {
                e.printStackTrace()
                callback.onFailure(
                    ConnectionTokenException("Failed to fetch connection token", e)
                )
            }
        }
    }

    class StripeTerminalApplication : Application() {
        override fun onCreate() {
            super.onCreate()
            TerminalApplicationDelegate.onCreate(this)
        }
    }

}