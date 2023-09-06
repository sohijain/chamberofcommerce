package com.bitcot.chamberofcommerce.views


import android.app.AlertDialog
import android.app.TimePickerDialog
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.*
import androidx.recyclerview.widget.LinearLayoutManager
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.SelectedItemsAdapter
import com.bitcot.chamberofcommerce.databinding.ActivityBusinessAdditionalDetailBinding
import com.bitcot.chamberofcommerce.views.fragments.MultipleSelectionBottomSheet
import java.util.Calendar


class BusinessAdditionalDetailActivity : AppCompatActivity(), MultipleSelectionBottomSheet.MultipleSelectionListener {


    val binding by viewBinding(ActivityBusinessAdditionalDetailBinding::inflate)

    private lateinit var selectedItemsAdapter: SelectedItemsAdapter
    private val selectedItemsList = mutableListOf<String>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        binding.headerLL.ivBack.setOnClickListener { finish() }

        /*val spinner = findViewById<Spinner>(R.id.spinner_select_category)
        val adapter = SpinnerAdapter(this, R.layout.spinner_hint_item, listing)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter*/
        binding.headerLL.tvTitle.setText("Create a Business")
        binding.headerLL.ivAdd.visibility = View.GONE
        binding.txtAddMore.setOnClickListener {
            showCustomDialog()
        }
        binding.tvCategory.setOnClickListener {
            // showCustomDialog()
            val dialog = MultipleSelectionBottomSheet()
            dialog.show(supportFragmentManager, "multipleSelectionDialog")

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

        binding.recyclerview.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        selectedItemsAdapter = SelectedItemsAdapter(selectedItemsList)
        binding.recyclerview.adapter = selectedItemsAdapter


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
        val builder = AlertDialog.Builder(this, R.style.CustomAlertDialog)
            .create()
        val view = layoutInflater.inflate(R.layout.dialog_addcategory, null)
        val button = view.findViewById<Button>(R.id.btn_saveUpdate)
        val cancelButton = view.findViewById<TextView>(R.id.tvCancel)
        builder.setView(view)
        button.setOnClickListener {
            builder.dismiss()
        }
        cancelButton.setOnClickListener {
            builder.dismiss()
        }
        builder.setCanceledOnTouchOutside(false)
        builder.show()
    }

    private fun showCreatedDialog() {
        val builder = AlertDialog.Builder(this, R.style.CustomAlertDialog)
            .create()
        val view = layoutInflater.inflate(R.layout.dialog_businesscreated, null)
        val button = view.findViewById<Button>(R.id.btn_ok)
        builder.setView(view)
        button.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            builder.dismiss()
        }
        builder.setCanceledOnTouchOutside(false)
        builder.show()
        /*  val dialog = Dialog(this)
          val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_businesscreated, null)
          dialog.setContentView(dialogView)
          val okBtn = dialogView.findViewById<Button>(R.id.btn_ok)

          okBtn.setOnClickListener {
              val intent = Intent(this, MainActivity::class.java)
              startActivity(intent)
              dialog.dismiss()
          }
          dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
          *//*
                dialog.window?.setLayout(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                )
        *//*

        val window = dialog.window
        val layoutParams = window?.attributes
        layoutParams?.gravity = Gravity.TOP

        layoutParams?.y = resources.getDimensionPixelSize(R.dimen.dialog_top_margin)

        window?.attributes = layoutParams

        dialog.show()*/

    }

    override fun onItemsSelected(selectedItems: MutableSet<String>) {
        selectedItemsList.clear()
        selectedItemsList.addAll(selectedItems)
        selectedItemsAdapter.notifyDataSetChanged()
        Log.i(application.javaClass.name,"selectedItems..."+selectedItems)
    }

}