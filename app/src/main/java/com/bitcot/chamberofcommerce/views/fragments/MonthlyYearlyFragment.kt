package com.bitcot.chamberofcommerce.views.fragments

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import com.aquaspy.crophesy.helpers.degates.viewBinding
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.MemberBenefitsAdapter
import com.bitcot.chamberofcommerce.constants.Constants
import com.bitcot.chamberofcommerce.databinding.FragmentMonthlyYearlyBinding
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.models.gson.PlanPointsDataList
import com.bitcot.chamberofcommerce.viewmodel.MemberBenefitsViewModel
import com.bitcot.chamberofcommerce.views.CheckOutActivity
import com.bitcot.chamberofcommerce.views.EditProfileActivity
import com.bitcot.chamberofcommerce.views.base.MyBaseFragment
import com.stripe.android.ExperimentalPaymentSheetDecouplingApi
import com.stripe.android.Stripe
import com.stripe.android.paymentsheet.PaymentSheet
import com.stripe.android.paymentsheet.PaymentSheetResult
import com.stripe.android.paymentsheet.PaymentSheetResultCallback
import com.stripe.android.paymentsheet.addresselement.AddressDetails
import com.stripe.android.paymentsheet.model.PaymentOption

class MonthlyYearlyFragment : MyBaseFragment(R.layout.fragment_monthly_yearly) {

    private var planPoints: ArrayList<PlanPointsDataList> = ArrayList()
    var adapter: MemberBenefitsAdapter? = null
    private var mCtx: Context? = null

    private var planId : String ?= ""
    lateinit var paymentSheet : PaymentSheet

    override fun onAttach(context: Context) {
        super.onAttach(context)
        try {
            mCtx = context
//            initViews()
            paymentSheet = PaymentSheet(this
            ) { paymentSheetResult ->
                Log.d(TAG, "StripePayment ::: onPaymentSheetResult: ${paymentSheetResult.toString()}")
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private val binding by viewBinding(FragmentMonthlyYearlyBinding::bind)

    val viewModel: MemberBenefitsViewModel by lazy {
        ViewModelProvider(this)[MemberBenefitsViewModel::class.java]
    }

    override fun onErrorCalled(it: String?) {
        showSnackbar(it?:"")
    }

    override fun initObservers() {

        viewModel.memberBenefitsListingLiveData.observe(this) { memberBenefitsList ->
            for (i in 0 until memberBenefitsList.size) {
                if (memberBenefitsList[i].title == "Premium Business Advantage") {
                    planId = memberBenefitsList[i]._id
                    adapter?.updateBusinessList(memberBenefitsList[i].plan_points)
                }
            }
        }
        
        viewModel.createPaymentPlanLiveData.observe(this) {
            Log.d(TAG, "initObservers: create Payment")
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setUpLoader(viewModel)
        initViews()
    }

    fun initViews() {

        viewModel.getMemberBenefitsListing()

        adapter = MemberBenefitsAdapter(requireContext(), planPoints)
        binding.recyclerview.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
        binding.recyclerview.adapter = adapter

        /*PaymentConfiguration.init(mCtx!!, getString(R.string.stripe_key))
        val stripe = Stripe(mCtx!!, PaymentConfiguration.getInstance(mCtx!!).publishableKey)
        val cardInputContainer = binding.cardInputContainer
        val cardInputWidget = CardInputWidget(mCtx!!)
        cardInputWidget.setCardHint("Card Number")
        cardInputWidget.postalCodeRequired = false
        cardInputContainer.addView(cardInputWidget)*/

        val stripe = Stripe(mCtx!!, getString(R.string.stripe_key))
        val cardParams = binding.cardInputWidget.cardParams
        Log.d(TAG, "StripePayment : card:: initViews: ${cardParams.toString()}")
        if(SharedPrefManager.getInstance(requireActivity()).getBooleanPreference(Constants.PLAN_PURCHASE)){
            binding.tvReferral.text = "Enrolled"
        }
        else{
            binding.tvReferral.text = "Get Started"
        }

        binding.tvReferral.setOnClickListener {
            if(binding.tvReferral.text.equals("Get Started") && SharedPrefManager.getInstance(requireActivity()).getBooleanPreference(Constants.IS_LOGIN)){
                val intent = Intent(activity, CheckOutActivity::class.java)
                intent.putExtra("PlanId",planId)
                startActivity(intent)
            }
        }

        binding.btnStripeDone.setOnClickListener {
            paymentSheet.presentWithPaymentIntent(getString(R.string.stripe_key))
        }
    }

    val listener = object : PaymentSheet.FlowController {
           override var shippingDetails: AddressDetails?
            get() = TODO("Not yet implemented")
            set(value) {}

        @ExperimentalPaymentSheetDecouplingApi
        override fun configureWithIntentConfiguration(
            intentConfiguration: PaymentSheet.IntentConfiguration,
            configuration: PaymentSheet.Configuration?,
            callback: PaymentSheet.FlowController.ConfigCallback
        ) {
            TODO("Not yet implemented")
        }

        override fun configureWithPaymentIntent(
            paymentIntentClientSecret: String,
            configuration: PaymentSheet.Configuration?,
            callback: PaymentSheet.FlowController.ConfigCallback
        ) {
            TODO("Not yet implemented")
        }

        override fun configureWithSetupIntent(
            setupIntentClientSecret: String,
            configuration: PaymentSheet.Configuration?,
            callback: PaymentSheet.FlowController.ConfigCallback
        ) {
            TODO("Not yet implemented")
        }

        override fun confirm() {
            TODO("Not yet implemented")
        }

        override fun getPaymentOption(): PaymentOption? {
            TODO("Not yet implemented")
        }

        override fun presentPaymentOptions() {
            TODO("Not yet implemented")
        }
    }

    override fun onResume() {
        super.onResume()
        if(SharedPrefManager.getInstance(requireActivity()).getBooleanPreference(Constants.PLAN_PURCHASE)){
            binding.tvReferral.text = "Enrolled"
        }
        else{
            binding.tvReferral.text = "Get Started"
        }


    }
}