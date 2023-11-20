package com.bitcot.chamberofcommerce.views

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import androidx.lifecycle.ViewModelProvider
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.adapters.CardListAdapter
import com.bitcot.chamberofcommerce.databinding.ActivityCheckoutBinding
import com.bitcot.chamberofcommerce.models.Card
import com.bitcot.chamberofcommerce.viewmodel.ContactUsViewModel
import com.bitcot.chamberofcommerce.viewmodel.MemberBenefitsViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.google.gson.JsonParser
import org.json.JSONObject


class CheckOutActivity : MyAppCompatActivity() , CardListAdapter.OnItemSelectedListener{
    private val binding by viewBinding(ActivityCheckoutBinding::inflate)
    private var cardListAdapter : CardListAdapter ?= null
    private var cardList: ArrayList<Card> = ArrayList()

    private val viewModel: MemberBenefitsViewModel by lazy {
        ViewModelProvider(this)[MemberBenefitsViewModel::class.java]
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        initView()
    }

    override fun initObservers() {
        viewModel.createPaymentPlanLiveData.observe(this) {
            Log.d(TAG, "initObservers: stripePaymentIntentId ::: ${it.stripePaymentIntentId}")
        }
    }

    override fun onErrorCalled(it: String?) {
        TODO("Not yet implemented")
    }

    private fun initView() {
        binding.header.profileTV.text="CheckOut"

        cardListAdapter = CardListAdapter(cardList,this)
        cardListAdapter?.setOnItemSelectedListener(this)
        binding.rvSavedCard.adapter = cardListAdapter

        binding.etExpiryDate.setOnClickListener {  }

        binding.btnAddCard.setOnClickListener {
            val obj = JSONObject()
            obj.put("card_number",binding.etCardNumber.text.toString())
            obj.put("month","12")
            obj.put("year","2028")
            obj.put("cvc",binding.etCVV.text.toString().trim())
            val gsonParser = JsonParser()
            val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
            viewModel.saveCard(gsonObject)
        }
    }

    override fun onItemSelected(card: Card) {
    }

    override fun onItemDeselected(card: Card) {
    }
}