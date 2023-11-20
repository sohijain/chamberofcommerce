package com.bitcot.chamberofcommerce.views

import android.app.AlertDialog
import android.app.DatePickerDialog
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.DatePicker
import android.widget.NumberPicker
import android.widget.TextView
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModelProvider
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.CardListAdapter
import com.bitcot.chamberofcommerce.constants.Constants
import com.bitcot.chamberofcommerce.databinding.ActivityCheckoutBinding
import com.bitcot.chamberofcommerce.helpers.FormValidator
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.models.Card
import com.bitcot.chamberofcommerce.models.gson.PaymentListing
import com.bitcot.chamberofcommerce.viewmodel.MemberBenefitsViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.google.gson.JsonParser
import org.json.JSONObject
import java.util.*
import kotlin.collections.ArrayList


class CheckOutActivity : MyAppCompatActivity(), CardListAdapter.OnItemSelectedListener {
    private var planId: String? = ""
    private var expMonth: String = ""
    private var expYear: String = ""
    private val binding by viewBinding(ActivityCheckoutBinding::inflate)
    private var cardListAdapter: CardListAdapter? = null
    private var cardList: ArrayList<PaymentListing> = ArrayList()

    private val viewModel: MemberBenefitsViewModel by lazy {
        ViewModelProvider(this)[MemberBenefitsViewModel::class.java]
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setUpLoader(viewModel)
        getDataFromIntent()
        initView()
    }

    private fun getDataFromIntent() {
        if (intent != null) {
            planId = intent.getStringExtra("PlanId")
        }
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
            val obj = JSONObject()
            obj.put("membership_benefits_plan_id", planId)
            val gsonParser = JsonParser()
            val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
            viewModel.createPaymentPlan(gsonObject)
            //  finish()
        }

        viewModel.createPaymentPlanLiveData.observe(this) {
            SharedPrefManager.getInstance(this).setPreference(Constants.PLAN_PURCHASE, true)
            showSuccessDialog(this)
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
        viewModel.errorMediatorLiveData.observe(this) {
            showSnackbar(it)
        }
    }

    override fun onErrorCalled(it: String?) {
    }

    override fun onResume() {
        super.onResume()
        viewModel.getPaymentMethod()
    }

    private fun initView() {
        binding.header.profileTV.text = "CheckOut"

        cardListAdapter = CardListAdapter(cardList, this)
        cardListAdapter?.setOnItemSelectedListener(this)
        binding.rvSavedCard.adapter = cardListAdapter

        binding.btnAddCard.setOnClickListener {
            if(validateForm()){
                val obj = JSONObject()
                obj.put("card_number", binding.etCardNumber.text.toString())
                obj.put("month", expMonth)
                obj.put("year", expYear)
                obj.put("cvc", binding.etCVV.text.toString().trim())
                val gsonParser = JsonParser()
                val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
                viewModel.saveCard(gsonObject)
            }

        }
        binding.etExpiryDate.setOnClickListener() {
            showDatePickerDialog()
        }



/*
        binding.etCardNumber.addTextChangedListener(object : TextWatcher {
            private var currentLength = 0

            override fun beforeTextChanged(
                charSequence: CharSequence?,
                start: Int,
                count: Int,
                after: Int
            ) {
                // Not needed for this example
            }

            override fun onTextChanged(
                charSequence: CharSequence?,
                start: Int,
                before: Int,
                count: Int
            ) {
                // Not needed for this example
            }

            override fun afterTextChanged(editable: Editable?) {
                val newLength = editable?.length ?: 0

                // Check if a digit is added
                if (newLength > currentLength) {
                    if (newLength == 4 || newLength == 9 || newLength == 14) {
                        // Add a space after every 4 digits
                        editable?.append(" ")
                    }
                }

                // Update the current length
                currentLength = newLength
            }
        })
*/

        cardListAdapter?.onPayClicked =
            { id ->
                val obj = JSONObject()
                obj.put("membership_benefits_plan_id", planId)
                val gsonParser = JsonParser()
                val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
                viewModel.createPaymentPlan(gsonObject)
            }

    }

    override fun onItemSelected(card: PaymentListing) {
    }

    override fun onItemDeselected(card: Card) {
    }

    private fun showDatePickerDialog() {
        // Set an initial date
        val calendar = Calendar.getInstance()
        val initialYear = calendar.get(Calendar.YEAR)
        val initialMonth = calendar.get(Calendar.MONTH)

        val monthYearPickerDialog = MonthYearPickerDialog(
            this,
            object : MonthYearPickerDialog.OnDateSetListener {
                override fun onDateSet(year: Int, month: Int) {
                    // Handle the selected date (month and year)
                    val selectedDate = String.format("%02d/%d", month + 1, year)
                    expMonth = (month + 1).toString()
                    expYear = year.toString()
                    binding.etExpiryDate.text = "$selectedDate"
                }
            },
            initialYear,
            initialMonth
        )

        monthYearPickerDialog.show()
    }
    private var errormsg : String?=null

    fun validateForm(): Boolean {
        if (!FormValidator.requiredField(binding.etCardNumber.text.toString(), 1)) {
            Toast.makeText(this, "Please enter Card Number",Toast.LENGTH_SHORT).show()
            return false
        }
        if (!FormValidator.requiredField(binding.etExpiryDate.text.toString(), 1)) {
            Toast.makeText(this, "Please select Expiry Date",Toast.LENGTH_SHORT).show()
            return false
        }
        if (!FormValidator.requiredField(binding.etCVV.text.toString(), 1)) {
            Toast.makeText(this, "Please enter CVV",Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }


    private fun showSuccessDialog(context: Context) {
        val inflater = LayoutInflater.from(context)
        val popupView: View = inflater.inflate(R.layout.dilog_success, null)
        val alertDialogBuilder = androidx.appcompat.app.AlertDialog.Builder(context)
        alertDialogBuilder.setView(popupView)
        val textdesc = popupView.findViewById<TextView>(R.id.txt_loginDetail)
        val btnok = popupView.findViewById<Button>(R.id.btnOk)
        val alertDialog = alertDialogBuilder.create()

        btnok.setOnClickListener {
            alertDialog.dismiss()
            finish()
        }
        alertDialog.show()
    }

}

class MonthYearPickerDialog(
    context: Context,
    private val onDateSetListener: OnDateSetListener,
    private val initialYear: Int,
    private val initialMonth: Int
) : AlertDialog(context) {

    private lateinit var monthPicker: NumberPicker
    private lateinit var yearPicker: NumberPicker

    init {
        createDialog()
    }

    @RequiresApi(Build.VERSION_CODES.LOLLIPOP)
    private fun createDialog() {
        val contentView = layoutInflater.inflate(R.layout.dialog_date_picker, null)
        setView(contentView)

        monthPicker = contentView.findViewById(R.id.monthPicker)
        yearPicker = contentView.findViewById(R.id.yearPicker)

        val months = arrayOf(
            "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
        )

        monthPicker.minValue = 0
        monthPicker.maxValue = months.size - 1
        monthPicker.displayedValues = months
        monthPicker.value = initialMonth

        val currentYear = Calendar.getInstance().get(Calendar.YEAR)
        yearPicker.minValue = currentYear // 100 years ago
        yearPicker.maxValue = currentYear + 100 // 100 years in the future
        yearPicker.value = initialYear

        setButton(BUTTON_POSITIVE, "OK") { _, _ ->
            val selectedMonth = monthPicker.value
            val selectedYear = yearPicker.value
            onDateSetListener.onDateSet(selectedYear, selectedMonth)
        }

        setButton(BUTTON_NEGATIVE, "Cancel") { _, _ -> dismiss() }
    }

    interface OnDateSetListener {
        fun onDateSet(year: Int, month: Int)
    }
}