package com.bitcot.chamberofcommerce.views

import android.os.Bundle
import android.view.View
import androidx.lifecycle.ViewModelProvider
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.adapters.CardListAdapter
import com.bitcot.chamberofcommerce.databinding.ActivityCheckoutBinding
import com.bitcot.chamberofcommerce.models.Card
import com.bitcot.chamberofcommerce.models.gson.PaymentListing
import com.bitcot.chamberofcommerce.viewmodel.MemberBenefitsViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.google.gson.JsonParser
import org.json.JSONObject


class CheckOutActivity : MyAppCompatActivity() , CardListAdapter.OnItemSelectedListener{
    private val binding by viewBinding(ActivityCheckoutBinding::inflate)
    private var cardListAdapter : CardListAdapter ?= null
    private var cardList: ArrayList<PaymentListing> = ArrayList()

    private val viewModel: MemberBenefitsViewModel by lazy {
        ViewModelProvider(this)[MemberBenefitsViewModel::class.java]
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setUpLoader(viewModel)
        initView()
    }

    override fun initObservers() {
        viewModel.addCardLiveData.observe(this) {
            val obj = JSONObject()
            obj.put("payment_method_id", it.body)
            val gsonParser = JsonParser()
            val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
            viewModel.addPaymentMethod(gsonObject)
        }

        viewModel.addPayMethodLiveData.observe(this) {
            finish()
        }

        viewModel.getPayMethodLiveData.observe(this) {
            if (it.listing.size > 0) {
                binding.rvSavedCard.visibility = View.VISIBLE
                binding.tvNoDetail.visibility = View.GONE

                cardList.addAll(it.listing)
                cardListAdapter?.updateList(it.listing)
                cardListAdapter?.notifyDataSetChanged()
            } else {
                binding.rvSavedCard.visibility = View.GONE
                binding.tvNoDetail.visibility = View.VISIBLE
            }
        }
    }

    override fun onErrorCalled(it: String?) {
    }

    override fun onResume() {
        super.onResume()
        viewModel.getPaymentMethod()
    }

    private fun initView() {
        binding.header.profileTV.text="CheckOut"

        cardListAdapter = CardListAdapter(cardList,this)
        cardListAdapter?.setOnItemSelectedListener(this)
        binding.rvSavedCard.adapter = cardListAdapter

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

    override fun onItemSelected(card: PaymentListing) {
    }

    override fun onItemDeselected(card: Card) {
    }
}