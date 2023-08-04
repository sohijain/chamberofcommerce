package com.bitcot.chamberofcommerce.views

import android.os.Bundle
import androidx.activity.viewModels
import com.bitcot.chamberofcommerce.databinding.ActivityMainBinding
import com.bitcot.chamberofcommerce.viewmodel.MainViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.aquaspy.crophesy.helpers.degates.viewBinding



class MainActivity : MyAppCompatActivity() {


    private val binding: ActivityMainBinding by viewBinding(
        ActivityMainBinding::inflate
    )



    val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setUpLoader(viewModel)


    }

    override fun initObservers() {
    }

    override fun onErrorCalled(it: String?) {
    }


//    override fun initObservers() {
//
//    }
//
//    override fun onErrorCalled(it: String?) {
//        showSnackbar(it!!)
//    }
}