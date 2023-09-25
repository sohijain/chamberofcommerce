package com.bitcot.chamberofcommerce.views

import android.app.DatePickerDialog
import android.content.Intent
import android.content.res.Resources
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.os.Bundle
import android.provider.MediaStore
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.DatePicker
import android.widget.NumberPicker
import android.widget.Spinner
import android.widget.TextView
import android.widget.TimePicker
import androidx.appcompat.app.AlertDialog
import androidx.lifecycle.ViewModelProvider
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.SpinnerEventAdapter
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.databinding.ActivityCreateEventBinding
import com.bitcot.chamberofcommerce.viewmodel.BusinessMarketingViewModel
import com.bitcot.chamberofcommerce.viewmodel.BusinessViewModel
import com.bitcot.chamberofcommerce.viewmodel.CategoryViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.gson.JsonParser
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.ArrayList
import java.util.Calendar
import java.util.Locale

class CreateEventActivity : MyAppCompatActivity() {
    private val calendar = Calendar.getInstance()
    private val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    private val CAMERA_REQUEST = 1
    private val GALLERY_REQUEST = 2
    private val TIME_PICKER_INTERVAL = 15
    var time: String? = ""
    var railwayFormat1: String? = ""

    val binding by viewBinding(ActivityCreateEventBinding::inflate)

    val viewModel by lazy {
        ViewModelProvider(this)[CategoryViewModel::class.java]
    }

    private val businessMarketingViewModel: BusinessMarketingViewModel by lazy {
        ViewModelProvider(this)[BusinessMarketingViewModel::class.java]
    }

    val listing =
        arrayOf(
            "Cultural and Arts Events",
            "Recreational and Sporting Events",
            "Educational and Workshops",
            "Community Service and Volunteering",
            "Social and Networking Events",
            "Health and Wellness Events",
            "Community Planning and Engagement",
            "Women Welfare Event"
        )

    // Variable to store the selected image
    private var selectedImageBitmap: Bitmap? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        updateDateInView()
        val spinner = findViewById<Spinner>(R.id.spinner_event)

        val adapter = SpinnerEventAdapter(this, R.layout.spinner_event, listing)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter
        spinner?.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onNothingSelected(parent: AdapterView<*>?) {
            }

            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                spinner.setSelection(position)
            }

        }
        initViews()

        binding.btnSaveContinue.setOnClickListener {
            if (isValidate()) {
                val obj = JSONObject()
                val userId = sharedPrefManager.getPreference(KBConstants.USER_ID)
                obj.put("title", binding.etEventName.text.toString().trim())
                obj.put("description", binding.edtDescription.text.toString().trim())
                obj.put("event_type", 1)
                obj.put("image", "")
                obj.put("start_date", "")
                obj.put("end_date", binding.tvFrequency.text.toString().trim())
                obj.put("user_id", userId)
                obj.put("business_id", "Zveqq76BiTelSpyauOBM")
                val gsonParser = JsonParser()
                val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
                businessMarketingViewModel.createNewBusinessMarketing(gsonObject)
            }
        }
        val dateTextView = findViewById<TextView>(R.id.tv_frequency)
        dateTextView.text = dateTextView.hint
        binding.tvFrequency.setOnClickListener {
            showDatePickerDialog()
        }

    }

    fun setUpTime(data: String) {
        this.time = data
    }

    fun pickTime() {
        val dialog = BottomSheetDialog(this)
        val view = layoutInflater.inflate(R.layout.item_bottom_time, null)
        val timePicker = view.findViewById<TimePicker>(R.id.timePicker)
        setTimePickerInterval(timePicker)
//        timePicker.currentMinute * TIME_PICKER_INTERVAL
//        timePicker.minute * TIME_PICKER_INTERVAL
        val done = view.findViewById<TextView>(R.id.done)
        dialog.setCancelable(false)
        dialog.setContentView(view)
        dialog.show()
        dialog.onBackPressed()
        timePicker.setOnTimeChangedListener { _, hour, minute ->
//           minute * TIME_PICKER_INTERVAL

            var hour = hour
            var am_pm = ""
            // AM_PM decider logic
//            when {
//                hour == 0 -> {
//                    hour += 12
//                    am_pm = "AM"
//                }
//
//                hour == 12 -> am_pm = "PM"
//                hour > 12 -> {
//                    hour -= 12
//                    am_pm = "PM"
//                }
//
//                else -> am_pm = "AM"
//            }

            val hours = if (hour < 10) "0" + hour else hour
            val min = if (minute < 1) "0" + minute * 15 else minute * 15

            // display format of time
            val msg = "$hours:$min $am_pm"
            val correctMsg = "$hours:$min"
            if (am_pm.contains("PM")) {
                val railwayHour = 12 + hour
                Log.d(TAG, "pickTime: $railwayHour")
            }
            val railwayHour =
                if (am_pm.contains("PM") && hour < 12) 12 + hour else if (am_pm.contains("AM") && hour == 12) "00" else hour

            Log.d(TAG, "24hr $railwayHour")
            val railwayData = "$railwayHour:$min"
            changeTime(msg, correctMsg)

        }
        done.setOnClickListener {
            dialog.dismiss()

        }

    }

    fun changeTime(msg: String, railWayData: String) {
        viewModel.timeLiveData.postValue(time)
        Log.d(TAG, "changeTime: $time")
        viewModel.timeLiveData.observe(this, {
            if (it.equals("StartOne")) {
                // Remove extra spaces and quotation marks from the time string
                val formattedMsg = msg.trim()
                binding.tvTime.setText(formattedMsg)
                railwayFormat1 = railWayData
                Log.d(TAG, "abcd $railwayFormat1")
            }
        })
    }

    private fun setTimePickerInterval(timePicker: TimePicker) {
        try {
            val minutePicker = timePicker.findViewById(
                Resources.getSystem().getIdentifier(
                    "minute", "id", "android"
                )
            ) as NumberPicker
            minutePicker.minValue = 0
            minutePicker.maxValue = 60 / TIME_PICKER_INTERVAL - 1
            val displayedValues: MutableList<String> = ArrayList()
            var i = 0
            while (i < 60) {
                displayedValues.add(String.format("%02d", i))
                i += TIME_PICKER_INTERVAL
            }
            minutePicker.displayedValues = displayedValues.toTypedArray()
        } catch (e: Exception) {
            Log.e(TAG, "Exception: $e")
        }
    }

    override fun initObservers() {
        // Implement your observers if needed
    }

    override fun onErrorCalled(it: String?) {
        // Handle errors if needed
    }

    fun initViews() {

        binding.tvTime.setOnClickListener {
            viewModel.updateTime()
            setUpTime("StartOne")
            pickTime()
        }

        binding.fullimageIV.setOnClickListener {
            val builder = AlertDialog.Builder(this)
            builder.setTitle("Choose an option!")
            builder.setItems(arrayOf("Camera", "Photos")) { dialog, which ->
                when (which) {
                    0 -> openCamera()
                    1 -> openGallery()
                }
            }
            builder.show()
        }

        binding.addImagesLL.setOnClickListener {
            // Show a dialog with options: Camera and Photos
            val builder = AlertDialog.Builder(this)
            builder.setTitle("Choose an option!")
            builder.setItems(arrayOf("Camera", "Photos")) { dialog, which ->
                when (which) {
                    0 -> openCamera()
                    1 -> openGallery()
                }
            }
            builder.show()
        }

    }

    private fun openCamera() {
        // Create an Intent to capture a photo
        val cameraIntent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        startActivityForResult(cameraIntent, CAMERA_REQUEST)
    }

    private fun openGallery() {
        // Create an Intent to pick an image from the gallery
        val galleryIntent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
        startActivityForResult(galleryIntent, GALLERY_REQUEST)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (resultCode == RESULT_OK) {
            if (requestCode == CAMERA_REQUEST) {
                // Photo was captured from the camera, and you can handle the captured image here.
                val photo = data?.extras?.get("data") as Bitmap?
                // Set this photo as the selected image
                selectedImageBitmap = photo
                // You can set this photo in your ImageView or upload it as needed.
                binding.fullimageIV.setImageBitmap(photo)
                binding.fullimageIV.visibility = View.VISIBLE
                binding.imageIV.visibility = View.GONE
                binding.dragTV.visibility = View.GONE
                binding.browerFileTV.visibility = View.INVISIBLE
            } else if (requestCode == GALLERY_REQUEST) {
                // Photo was selected from the gallery, and you can handle the selected image here.
                val selectedImageUri = data?.data
                val resolver = contentResolver
                try {
                    // Load the selected image as a bitmap
                    val inputStream = resolver.openInputStream(selectedImageUri!!)
                    val selectedImage = BitmapFactory.decodeStream(inputStream)
                    // Set this image as the selected image
                    selectedImageBitmap = selectedImage
                    // You can set this image in your ImageView or upload it as needed.
                    binding.fullimageIV.setImageBitmap(selectedImage)
                    binding.fullimageIV.visibility = View.VISIBLE
                    binding.imageIV.visibility = View.GONE
                    binding.dragTV.visibility = View.GONE
                    binding.browerFileTV.visibility = View.INVISIBLE
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }

    }

    private fun showDatePickerDialog() {
        val dateSetListener =
            DatePickerDialog.OnDateSetListener { _: DatePicker, year: Int, monthOfYear: Int, dayOfMonth: Int ->
                calendar.set(Calendar.YEAR, year)
                calendar.set(Calendar.MONTH, monthOfYear)
                calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth)
                updateDateInView()
            }

        val datePickerDialog = DatePickerDialog(
            this,
            dateSetListener,
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )
        datePickerDialog.show()
    }

    private fun updateDateInView() {
        val dateTextView = findViewById<TextView>(R.id.tv_frequency)
        dateTextView.text = dateFormat.format(calendar.time)
    }

    private fun isValidate(): Boolean {
        if (binding.etEventName.text.toString().isEmpty()) {
            binding.eventNameErrorTV.text = "Field is required"
            binding.eventNameErrorTV.visibility = View.VISIBLE
            return false
        } else if (!isValidName(binding.etEventName.text.toString())) {
            binding.eventNameErrorTV.text = "Invalid Field"
            binding.eventNameErrorTV.visibility = View.VISIBLE
            return false
        } else if (binding.edtDescription.text.toString().isEmpty()) {
            binding.descriptionErrorTV.text = "Field is required"
            binding.descriptionErrorTV.visibility = View.VISIBLE
            binding.eventNameErrorTV.visibility = View.GONE
            return false
        } else if (!isValidName(binding.edtDescription.text.toString())) {
            binding.descriptionErrorTV.text = "Invalid Field"
            binding.descriptionErrorTV.visibility = View.VISIBLE
            binding.eventNameErrorTV.visibility = View.GONE
            return false
        }
        return true
    }

    private fun isValidName(name: String): Boolean {
        val regex = "^[A-Za-z\\s]{1,}[\\.]{0,1}[A-Za-z\\s]{0,}\$"
        return name.matches(Regex(regex))
    }

}
