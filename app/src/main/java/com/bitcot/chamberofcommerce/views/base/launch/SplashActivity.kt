package com.bitcot.chamberofcommerce.views.base.launch

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.WindowManager
import com.bitcot.chamberofcommerce.databinding.ActivitySplashBinding
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.views.MainActivity
import com.bitcot.chamberofcommerce.views.SignInActivity
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.stripe.android.PaymentConfiguration


class SplashActivity : MyAppCompatActivity() {


    val binding by viewBinding(ActivitySplashBinding::inflate)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(binding.root)
        initViews()

        PaymentConfiguration.init(
            applicationContext,
            getString(R.string.stripe_key)
        )
    }

    fun initViews() {
        Handler().postDelayed(Runnable {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
//            overridePendingTransition(R.anim.slide_in_left, R.anim.fade_out)
        }, WAIT_TIME)

    }

    override fun initObservers() {

    }

    override fun onErrorCalled(it: String?) {
       showSnackbar(it)
    }
}