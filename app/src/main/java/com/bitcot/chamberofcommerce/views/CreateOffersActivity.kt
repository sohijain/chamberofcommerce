package com.bitcot.chamberofcommerce.views

import android.app.DatePickerDialog
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.TextView
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.databinding.ActivityCreateBuisnessBinding
import com.bitcot.chamberofcommerce.databinding.ActivityCreateOffersBinding
import java.util.Calendar

class CreateOffersActivity : AppCompatActivity() {
    private lateinit var datePickerTextView: TextView
    private var selectedYear = 0
    private var selectedMonth = 0
    private var selectedDay = 0
    val binding by viewBinding(ActivityCreateOffersBinding::inflate)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        binding.headerLL.tvTitle.setText("Create Offers")
        binding.headerLL.ivBack.setOnClickListener { finish() }

        binding.txtExpirydate.setOnClickListener {
            showDatePickerDialog()
        }
        binding.btnSaveContinue.setOnClickListener {
            isValidate()
        }

    }

    private fun showDatePickerDialog() {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(
            this,
            DatePickerDialog.OnDateSetListener { view, year, monthOfYear, dayOfMonth ->
                // Update the selected date
                selectedYear = year
                selectedMonth = monthOfYear
                selectedDay = dayOfMonth

                // Display the selected date
                val selectedDate = "$selectedDay/${selectedMonth + 1}/$selectedYear"
                datePickerTextView.text = selectedDate
            },
            year, month, day
        )

        // Show the Date Picker dialog
        datePickerDialog.show()
    }

    private fun isValidate(): Boolean {
        if (binding.edtOffertitle.text.toString().isEmpty()) {
            binding.offerTitleErrorTV.text = "Field is required"
            binding.offerTitleErrorTV.visibility = View.VISIBLE
            return false
        }
        else if (!isValidName(binding.edtOffertitle.text.toString())){
            binding.offerTitleErrorTV.text = "Invalid Field"
            binding.offerTitleErrorTV.visibility = View.VISIBLE
            return false
        }
        else if (binding.edtDescription.text.toString().isEmpty()) {
            binding.descriptionErrorTV.text = "Field is required"
            binding.descriptionErrorTV.visibility = View.VISIBLE
            binding.offerTitleErrorTV.visibility = View.GONE
            return false
        }
        else if (!isValidName(binding.edtDescription.text.toString())){
            binding.descriptionErrorTV.text = "Invalid Field"
            binding.descriptionErrorTV.visibility = View.VISIBLE
            binding.offerTitleErrorTV.visibility = View.GONE
            return false
        }
        else if (binding.edtTermsconditions.text.toString().isEmpty()) {
            binding.termsConditionErrorTV.text = "Field is required"
            binding.termsConditionErrorTV.visibility = View.VISIBLE
            binding.descriptionErrorTV.visibility = View.GONE
            binding.offerTitleErrorTV.visibility = View.GONE
            return false
        }
        else if (!isValidName(binding.edtTermsconditions.text.toString())){
            binding.termsConditionErrorTV.text = "Invalid Field"
            binding.termsConditionErrorTV.visibility = View.VISIBLE
            binding.descriptionErrorTV.visibility = View.GONE
            binding.offerTitleErrorTV.visibility = View.GONE
            return false
        }
   return true
    }
    private fun isValidName(name: String): Boolean {
        val regex = "^[A-Za-z\\s]{1,}[\\.]{0,1}[A-Za-z\\s]{0,}\$"
        return name.matches(Regex(regex))
    }
}