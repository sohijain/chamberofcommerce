package com.bitcot.chamberofcommerce.views


import android.app.Dialog
import android.app.TimePickerDialog
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Button
import android.widget.Spinner
import android.widget.TextView
import android.widget.TimePicker
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.SpinnerAdapter
import com.bitcot.chamberofcommerce.databinding.ActivityBusinessAdditionalDetailBinding
import java.util.Calendar


class BusinessAdditionalDetailActivity : AppCompatActivity() {


    val binding by viewBinding(ActivityBusinessAdditionalDetailBinding::inflate)

    val speciality =
        arrayOf("Acupuncture", "Attorneys", "Dentist", "School & Colleges", "Civic Booster")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        val spinner = findViewById<Spinner>(R.id.spinner_select_category)
        val adapter = SpinnerAdapter(this, R.layout.spinner_hint_item, speciality)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        binding.txtAddMore.setOnClickListener {
            showCustomDialog()
        }


//        binding.edtBrandcolor.setOnClickListener {
//            showColorPicker()
//        }

        binding.timePicker.setOnClickListener {
            OnClickTime()
        }
        binding.timePickerTo.setOnClickListener {
            OnClickTime()
        }
        binding.btnSaveSubmit.setOnClickListener {
            showCreatedDialog()
        }

    }

    private fun OnClickTime() {
        val calendar = Calendar.getInstance()
        val currentHour = calendar.get(Calendar.HOUR_OF_DAY)
        val currentMinute = calendar.get(Calendar.MINUTE)

        val timePickerDialog = TimePickerDialog(
            this,
            R.style.DialogTheme,
            { _, hour, minute ->
                var hr = hour
                var am_pm = ""
                when {
                    hour == 0 -> {
                        hr += 12
                        am_pm = "AM"
                    }

                    hr == 12 -> am_pm = "PM"
                    hr > 12 -> {
                        hr -= 12
                        am_pm = "PM"
                    }

                    else -> am_pm = "AM"
                }
                val selectedTime = "$hr:$minute"
                binding.timePicker.text = selectedTime
            },
            currentHour,
            currentMinute,
            false
        )

        timePickerDialog.show()


    }


//    private fun showColorPicker() {
//        ColorPickerDialog.newBuilder()
//            .setDialogType(ColorPickerDialog.TYPE_PRESETS)
//            .setAllowCustom(true)
//            .setDialogId(0)
//            .setColor(Color.BLACK)
//            .setPresets(intArrayOf(Color.RED, Color.GREEN, Color.BLUE))
//            .setOnColorSelectedListener { color ->
//                val hexColor = String.format("#%06X", 0xFFFFFF and color)
//                binding.edtBrandcolor.setText(hexColor)
//            }
//            .show(this)
//    }

    private fun showCustomDialog() {
        val dialog = Dialog(this)
        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_addcategory, null)
        dialog.setContentView(dialogView)
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.window?.setLayout(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )

        val window = dialog.window
        val layoutParams = window?.attributes
        layoutParams?.gravity = Gravity.TOP

        layoutParams?.y = resources.getDimensionPixelSize(R.dimen.dialog_top_margin)

        window?.attributes = layoutParams

        dialog.show()
    }

    private fun showCreatedDialog() {
        val dialog = Dialog(this)
        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_businesscreated, null)
        dialog.setContentView(dialogView)
        val okBtn = dialogView.findViewById<Button>(R.id.btn_ok)

        okBtn.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            dialog.dismiss()
        }
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        /*
                dialog.window?.setLayout(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                )
        */

        val window = dialog.window
        val layoutParams = window?.attributes
        layoutParams?.gravity = Gravity.TOP

        layoutParams?.y = resources.getDimensionPixelSize(R.dimen.dialog_top_margin)

        window?.attributes = layoutParams

        dialog.show()

    }

}