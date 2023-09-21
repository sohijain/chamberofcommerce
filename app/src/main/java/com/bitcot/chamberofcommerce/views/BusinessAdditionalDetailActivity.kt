package com.bitcot.chamberofcommerce.views


import android.app.AlertDialog
import android.app.TimePickerDialog
import android.content.ContentValues.TAG
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.content.res.Resources
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.os.Bundle
import android.provider.MediaStore
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.SelectedItemsAdapter
import com.bitcot.chamberofcommerce.adapters.UploadImageAdapter
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.databinding.ActivityBusinessAdditionalDetailBinding
import com.bitcot.chamberofcommerce.viewmodel.BusinessViewModel
import com.bitcot.chamberofcommerce.viewmodel.CategoryViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.bitcot.chamberofcommerce.views.fragments.MultipleSelectionBottomSheet
import com.flask.colorpicker.ColorPickerView
import com.flask.colorpicker.OnColorChangedListener
import com.flask.colorpicker.OnColorSelectedListener
import com.flask.colorpicker.builder.ColorPickerClickListener
import com.flask.colorpicker.builder.ColorPickerDialogBuilder
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.gson.JsonParser
import org.json.JSONArray
import org.json.JSONObject
import java.util.*


class BusinessAdditionalDetailActivity : MyAppCompatActivity(),
    MultipleSelectionBottomSheet.MultipleSelectionListener, OnColorSelectedListener {

    private lateinit var selectedImages: MutableList<Bitmap>
    private lateinit var imagesAdapter: UploadImageAdapter
    private val REQUEST_CAMERA = 1
    private val REQUEST_GALLERY = 2
    private val SELECT_VIDEO_REQUEST = 100
    private var selectedImageBitmap: Bitmap? = null
    private val TIME_PICKER_INTERVAL = 15
    var time: String? = ""
    var railwayFormat1: String? = ""
    var railwayFormat2: String? = ""
    lateinit var name: String
    lateinit var description: String
    lateinit var locationName: String
    lateinit var city: String
    lateinit var latitude: String
    lateinit var longitude: String
    lateinit var email: String
    lateinit var phone: String
    lateinit var zipcode: String
    lateinit var country: String
    lateinit var website: String
    val isAvailable = IntArray(7) { 0 }
    lateinit var listingId: String
//    private var isAvailable = 0
    private lateinit var operationHours: JSONObject
    var orderCounter = 0
    private var selectedDay: String = ""
    private val selectedTimesMap = mutableMapOf<String, Pair<String, String>>()




    val binding by viewBinding(ActivityBusinessAdditionalDetailBinding::inflate)

    val viewModel by lazy {
        ViewModelProvider(this).get(CategoryViewModel::class.java)
    }

    val createViewModel: BusinessViewModel by lazy {
        ViewModelProvider(this).get(BusinessViewModel::class.java)
    }


    private lateinit var selectedItemsAdapter: SelectedItemsAdapter
    private val selectedItemsList = mutableListOf<String>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setUpLoader(createViewModel)
        operationHours = JSONObject()
        locationName = intent.getStringExtra(KBConstants.BUSINESS_LOCATION).toString()
        city = intent.getStringExtra("city").toString()
        zipcode = intent.getStringExtra("zipcode").toString()
        country = intent.getStringExtra("country").toString()
        latitude = intent.getDoubleExtra("latitude", 0.0).toString()
        longitude = intent.getDoubleExtra("longitude", 0.0).toString()
        name = intent.getStringExtra(KBConstants.BUSINESS_NAME).toString()
        description = intent.getStringExtra(KBConstants.BUSINESS_DESCRIPTION).toString()
        email = intent.getStringExtra(KBConstants.BUSINESS_EMAIL).toString()
        phone = intent.getStringExtra(KBConstants.BUSINESS_PHONENUMBER).toString()
        website = intent.getStringExtra(KBConstants.BUSINESS_WEBSITE).toString()
        listingId = intent.getStringExtra(KBConstants.BUSINESS_TYPE_LISTING).toString()
        selectedImages = mutableListOf()
        imagesAdapter = UploadImageAdapter(this, selectedImages as ArrayList<Bitmap>)
        initUI()
        initButtonListener()
        binding.headerLL.ivBack.setOnClickListener { finish() }

        binding.headerLL.tvTitle.setText("Create a Business")
        binding.txtAddMore.setOnClickListener {
            showPopup(this)
        }
        binding.tvCategory.setOnClickListener {
            // showCustomDialog()
            val dialog = MultipleSelectionBottomSheet()
            dialog.show(supportFragmentManager, "multipleSelectionDialog")

        }

        binding.timePicker.setOnClickListener {
            viewModel.updateTime()
            setUpTime("StartOne")
            pickTime()
        }
        binding.timePickerTo.setOnClickListener {
            viewModel.updateTime()
            setUpTime("EndOne")
            pickTime()
        }


        binding.btnSaveSubmit.setOnClickListener {
            Log.d(TAG, "CreateNewBusinessLiveData: ${setupData()}")
            setupData()
            showCreatedDialog()
        }
        binding.edtBrandcolor.setOnClickListener() {
            showColorPickerDialog()
        }

        binding.recyclerview.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        selectedItemsAdapter = SelectedItemsAdapter(selectedItemsList)
        binding.recyclerview.adapter = selectedItemsAdapter



        binding.cardAddBusinessLogo.setOnClickListener {
            // Show a dialog with options: Camera and Photos
            val builder = androidx.appcompat.app.AlertDialog.Builder(this)
            builder.setTitle("Choose an option!")
            builder.setItems(arrayOf("Camera", "Photos")) { dialog, which ->
                when (which) {
                    0 -> captureImageFromCamera()
                    1 -> pickImageFromGallery()
                }
            }
            builder.show()
        }

        binding.cardAddVideo.setOnClickListener {
            showVideoSelectionDialog()
        }


        binding.btnMon.setOnClickListener {
            isAvailable[0] = if (binding.checkbox.isChecked) 1 else 0
            // Get the selected time from the time picker
            val startTime = binding.timePicker.text.toString()
            val endTime = binding.timePickerTo.text.toString()

            selectedTimesMap["Monday"] = Pair(startTime, endTime)
            // Check if data for Monday already exists in the list
            val existingData = dayTimeDataList.find { it.day == "Monday" }

            if (existingData != null) {
                // Monday data already exists, update it
                existingData.startTime = startTime
                existingData.endTime = endTime
            } else {
                // Monday data doesn't exist, create a new entry and assign the order
                val newMondayData = DayTimeData("Monday")
                newMondayData.startTime = startTime
                newMondayData.endTime = endTime
                dayTimeDataList.add(newMondayData)

                // Assign the order based on the orderCounter and increment it
                newMondayData.order = ++orderCounter

                // Reset the time picker values only when adding a new entry
                binding.timePicker.text = ""
                binding.timePickerTo.text = ""
            }
            selectedDay = "Monday"
            updateDayButtonColors()
        }

        binding.btnTue.setOnClickListener {
            isAvailable[0] = if (binding.checkbox.isChecked) 1 else 0
            // Get the selected time from the time picker
            val startTime = binding.timePicker.text.toString()
            val endTime = binding.timePickerTo.text.toString()

            selectedTimesMap["Tuesday"] = Pair(startTime, endTime)
            // Check if data for Tuesday already exists in the list
            val existingData = dayTimeDataList.find { it.day == "Tuesday" }

            if (existingData != null) {
                // Tuesday data already exists, update it
                existingData.startTime = startTime
                existingData.endTime = endTime
            } else {
                // Tuesday data doesn't exist, create a new entry and assign the order
                val newTuesdayData = DayTimeData("Tuesday")
                newTuesdayData.startTime = startTime
                newTuesdayData.endTime = endTime
                dayTimeDataList.add(newTuesdayData)

                // Assign the order based on the orderCounter and increment it
                newTuesdayData.order = ++orderCounter

                // Reset the time picker values only when adding a new entry
                binding.timePicker.text = ""
                binding.timePickerTo.text = ""
            }
            selectedDay = "Tuesday"
            updateDayButtonColors()
        }

        binding.btnWed.setOnClickListener {
            isAvailable[0] = if (binding.checkbox.isChecked) 1 else 0
            // Get the selected time from the time picker
            val startTime = binding.timePicker.text.toString()
            val endTime = binding.timePickerTo.text.toString()

            selectedTimesMap["Wednesday"] = Pair(startTime, endTime)
            // Check if data for Tuesday already exists in the list
            val existingData = dayTimeDataList.find { it.day == "Wednesday" }

            if (existingData != null) {
                existingData.startTime = startTime
                existingData.endTime = endTime
            } else {
                val newWednesdayData = DayTimeData("Wednesday")
                newWednesdayData.startTime = startTime
                newWednesdayData.endTime = endTime
                dayTimeDataList.add(newWednesdayData)

                // Assign the order based on the orderCounter and increment it
                newWednesdayData.order = ++orderCounter

                // Reset the time picker values only when adding a new entry
                binding.timePicker.text = ""
                binding.timePickerTo.text = ""
            }
            selectedDay = "Wednesday"
            updateDayButtonColors()
        }

        binding.btnThur.setOnClickListener {
            isAvailable[0] = if (binding.checkbox.isChecked) 1 else 0
            // Get the selected time from the time picker
            val startTime = binding.timePicker.text.toString()
            val endTime = binding.timePickerTo.text.toString()

            selectedTimesMap["Thursday"] = Pair(startTime, endTime)
            // Check if data for Tuesday already exists in the list
            val existingData = dayTimeDataList.find { it.day == "Thursday" }

            if (existingData != null) {
                existingData.startTime = startTime
                existingData.endTime = endTime
            } else {
                val newThursdayData = DayTimeData("Thursday")
                newThursdayData.startTime = startTime
                newThursdayData.endTime = endTime
                dayTimeDataList.add(newThursdayData)

                // Assign the order based on the orderCounter and increment it
                newThursdayData.order = ++orderCounter

                // Reset the time picker values only when adding a new entry
                binding.timePicker.text = ""
                binding.timePickerTo.text = ""
            }
            selectedDay = "Thursday"
            updateDayButtonColors()
        }

        binding.btnFri.setOnClickListener {
            isAvailable[0] = if (binding.checkbox.isChecked) 1 else 0
            // Get the selected time from the time picker
            val startTime = binding.timePicker.text.toString()
            val endTime = binding.timePickerTo.text.toString()

            selectedTimesMap["Friday"] = Pair(startTime, endTime)
            // Check if data for Tuesday already exists in the list
            val existingData = dayTimeDataList.find { it.day == "Friday" }

            if (existingData != null) {
                existingData.startTime = startTime
                existingData.endTime = endTime
            } else {
                val newFridayData = DayTimeData("Friday")
                newFridayData.startTime = startTime
                newFridayData.endTime = endTime
                dayTimeDataList.add(newFridayData)

                // Assign the order based on the orderCounter and increment it
                newFridayData.order = ++orderCounter

                // Reset the time picker values only when adding a new entry
                binding.timePicker.text = ""
                binding.timePickerTo.text = ""
            }
            selectedDay = "Friday"
            updateDayButtonColors()
        }

        binding.btnSat.setOnClickListener {
            isAvailable[0] = if (binding.checkbox.isChecked) 1 else 0
            // Get the selected time from the time picker
            val startTime = binding.timePicker.text.toString()
            val endTime = binding.timePickerTo.text.toString()

            selectedTimesMap["Saturday"] = Pair(startTime, endTime)
            // Check if data for Tuesday already exists in the list
            val existingData = dayTimeDataList.find { it.day == "Saturday" }

            if (existingData != null) {
                existingData.startTime = startTime
                existingData.endTime = endTime
            } else {
                val newSaturdayData = DayTimeData("Saturday")
                newSaturdayData.startTime = startTime
                newSaturdayData.endTime = endTime
                dayTimeDataList.add(newSaturdayData)

                // Assign the order based on the orderCounter and increment it
                newSaturdayData.order = ++orderCounter

                // Reset the time picker values only when adding a new entry
                binding.timePicker.text = ""
                binding.timePickerTo.text = ""
            }
            selectedDay = "Saturday"
            updateDayButtonColors()
        }

        binding.btnSun.setOnClickListener {
            isAvailable[0] = if (binding.checkbox.isChecked) 1 else 0
            // Get the selected time from the time picker
            val startTime = binding.timePicker.text.toString()
            val endTime = binding.timePickerTo.text.toString()

            selectedTimesMap["Sunday"] = Pair(startTime, endTime)
            // Check if data for Tuesday already exists in the list
            val existingData = dayTimeDataList.find { it.day == "Sunday" }

            if (existingData != null) {
                existingData.startTime = startTime
                existingData.endTime = endTime
            } else {
                val newSundayData = DayTimeData("Sunday")
                newSundayData.startTime = startTime
                newSundayData.endTime = endTime
                dayTimeDataList.add(newSundayData)

                // Assign the order based on the orderCounter and increment it
                newSundayData.order = ++orderCounter

                // Reset the time picker values only when adding a new entry
                binding.timePicker.text = ""
                binding.timePickerTo.text = ""
            }
            selectedDay = "Sunday"
            updateDayButtonColors()
        }


    }

    private fun updateDayButtonColors() {
        binding.btnMon.setBackgroundResource(R.drawable.btn_days_background)
        binding.btnTue.setBackgroundResource(R.drawable.btn_days_background)
        binding.btnWed.setBackgroundResource(R.drawable.btn_days_background)
        binding.btnThur.setBackgroundResource(R.drawable.btn_days_background)
        binding.btnFri.setBackgroundResource(R.drawable.btn_days_background)
        binding.btnSat.setBackgroundResource(R.drawable.btn_days_background)
        binding.btnSun.setBackgroundResource(R.drawable.btn_days_background)
        when (selectedDay) {
            "Monday" -> binding.btnMon.setBackgroundColor(resources.getColor(R.color.purple))
            "Tuesday" -> binding.btnTue.setBackgroundColor(resources.getColor(R.color.purple))
            "Wednesday" -> binding.btnWed.setBackgroundColor(resources.getColor(R.color.purple))
            "Thursday" -> binding.btnThur.setBackgroundColor(resources.getColor(R.color.purple))
            "Friday" -> binding.btnFri.setBackgroundColor(resources.getColor(R.color.purple))
            "Saturday" -> binding.btnSat.setBackgroundColor(resources.getColor(R.color.purple))
            "Sunday" -> binding.btnSun.setBackgroundColor(resources.getColor(R.color.purple))
        }
    }

    override fun initObservers() {
        createViewModel.CreateNewBusinessLiveData.observe(this, { createNewBusinessData ->
            Log.d(TAG, "CreateNewBusinessLiveData: ${setupData()}")
            // Handle the LiveData update here, e.g., update UI or show a dialog
            setupData()
        })
    }

    override fun onErrorCalled(it: String?) {
        showSnackbar(it)
    }

    fun setupData() {
        val UserId = sharedPrefManager.getPreference(KBConstants.USER_ID)
        val obj = JSONObject()
        obj.put("user_id", UserId)
        obj.put("business_type_id", listingId)
        obj.put("name", name)
        obj.put("email", email)
        obj.put("phone", phone)
        obj.put("website", website)
        obj.put("company_name", "company_name")
        obj.put("position", "position_name")
        obj.put("location", locationName)
        obj.put("city", city)
        obj.put("zipcode", zipcode)
        obj.put("country", country)
        obj.put("brand_color", binding.edtBrandcolor.text.toString())
        obj.put("latitude", latitude);
        obj.put("longitude", longitude);
        obj.put("announcement", "")
        obj.put("description", description)
        obj.put("about_company", "")

        val category = JSONObject()
        category.put("id", "3Ire9Ssl6EZ5zZ4wFkQW")
        category.put("name", "")

        val portfolio = JSONObject()
        portfolio.put("name", "")
        portfolio.put("url", "")
        portfolio.put("order", "")
        portfolio.put("type", "")

        val linkedIn = JSONObject()
        linkedIn.put("name", "LinkedIn")
        linkedIn.put("url", binding.edtLinkedin.text.toString())
        linkedIn.put("order", "1")
        val facebook = JSONObject()
        facebook.put("name", "Facebook")
        facebook.put("url", binding.edtFacebook.text.toString())
        facebook.put("order", "2")

        val twitter = JSONObject()
        twitter.put("name", "Twitter")
        twitter.put("url", binding.edtTwitter.text.toString())
        twitter.put("order", "3")
        val instagram = JSONObject()
        instagram.put("name", "Instagram")
        instagram.put("url", binding.edtTwitter.text.toString())
        instagram.put("order", "4")

        val operatingHoursarray = JSONArray()

        for (i in 0 until 7) {
            val dayTimeData = dayTimeDataList.find { it.day == getDayOfWeekName(i) }
            val operationHours = JSONObject()
            operationHours.put("day",getDayOfWeekName(i))
            operationHours.put("start_time", dayTimeData?.startTime ?: "")
            operationHours.put("end_time", dayTimeData?.endTime ?: "")
            operationHours.put("is_available", isAvailable[i])
            operationHours.put("order", dayTimeData?.order ?: 0)
            operatingHoursarray.put(operationHours)
        }

        val categoryarray = JSONArray()
        categoryarray.put(category)

        val portfolioarray = JSONArray()
        portfolioarray.put(portfolio)

        val socialMediaarray = JSONArray()
        socialMediaarray.put(linkedIn)
        socialMediaarray.put(facebook)
        socialMediaarray.put(twitter)
        socialMediaarray.put(instagram)


        obj.put("category", categoryarray)
        obj.put("portfolio", portfolioarray)
        obj.put("social_media_link", socialMediaarray)
        obj.put("operating_hours", operatingHoursarray)
        val gsonParser = JsonParser()
        val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
        createViewModel.CreateNewBusiness(gsonObject)
    }

    fun getDayOfWeekName(dayIndex: Int): String {
        val daysOfWeek = listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday")
        return daysOfWeek[dayIndex]
    }

    fun setUpTime(data: String) {
        this.time = data
    }

    data class DayTimeData(
        val day: String,
        var startTime: String = "",
        var endTime: String = "",
        var order: Int = 0
    )

    val dayTimeDataList = mutableListOf<DayTimeData>()

    private fun showVideoSelectionDialog() {
        val dialogBuilder = AlertDialog.Builder(this)
        dialogBuilder.setTitle("Select a Video")
        dialogBuilder.setItems(arrayOf("Gallery")) { dialog, which ->
            when (which) {
                0 -> openGallery()
            }
        }
        val dialog = dialogBuilder.create()
        dialog.show()
    }

    private fun openGallery() {
        val intent = Intent(Intent.ACTION_PICK, MediaStore.Video.Media.EXTERNAL_CONTENT_URI)
        startActivityForResult(intent, SELECT_VIDEO_REQUEST)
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

    fun showPopup(context: Context) {
        val inflater = LayoutInflater.from(context)
        val popupView: View = inflater.inflate(R.layout.dialog_addcategory, null)

        val alertDialogBuilder = androidx.appcompat.app.AlertDialog.Builder(context)
        alertDialogBuilder.setView(popupView)

        // You can customize the dialog further using alertDialogBuilder methods

        val alertDialog = alertDialogBuilder.create()
        alertDialog.show()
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

    }

    override fun onItemsSelected(selectedItems: MutableSet<String>) {
        selectedItemsList.clear()
        selectedItemsList.addAll(selectedItems)
        selectedItemsAdapter.notifyDataSetChanged()
        Log.i(application.javaClass.name, "selectedItems..." + selectedItems)
    }

    private fun initUI() {
        // Initialize the RecyclerView for selected images
        binding.addimgaesrecyclerview.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.addimgaesrecyclerview.adapter = imagesAdapter
        binding.addimgaesrecyclerview.visibility = View.VISIBLE
    }

    private fun initButtonListener() {
        // Set an onClickListener for the "Add Images" layout
        binding.addImagesLL.setOnClickListener {
            showImageSourceDialog()
        }
    }

    private fun showImageSourceDialog() {
        val options = arrayOf("Camera", "Photos")

        AlertDialog.Builder(this)
            .setTitle("Choose an option!")
            .setItems(options) { _, which ->
                when (which) {
                    0 -> captureImageFromCamera()
                    1 -> pickImageFromGallery()
                }
            }
            .show()
    }

    private fun captureImageFromCamera() {
        val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        if (intent.resolveActivity(packageManager) != null) {
            startActivityForResult(intent, REQUEST_CAMERA)
        }
    }

    private fun pickImageFromGallery() {
        val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
        intent.type = "image/*"
        startActivityForResult(intent, REQUEST_GALLERY)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (resultCode == RESULT_OK) {
            when (requestCode) {
                REQUEST_CAMERA -> {
                    val imageBitmap = data?.extras?.get("data") as Bitmap
                    selectedImages.add(imageBitmap)
                    imagesAdapter.notifyDataSetChanged()

                    val photo = data?.extras?.get("data") as Bitmap?
                    // Set this photo as the selected image
                    selectedImageBitmap = photo
                    // You can set this photo in your ImageView or upload it as needed.
                    binding.fullimageIV.setImageBitmap(photo)
                    binding.fullimageIV.visibility = View.VISIBLE
                    binding.imgBusinessLogo.visibility = View.GONE
                    binding.txtDragDrop3.visibility = View.GONE
                    binding.txtBrowseFilesHere.visibility = View.INVISIBLE
                }

                REQUEST_GALLERY -> {
                    val imageUri = data?.data
                    val imageBitmap = MediaStore.Images.Media.getBitmap(contentResolver, imageUri)
                    selectedImages.add(imageBitmap)
                    imagesAdapter.notifyDataSetChanged()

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
                        binding.imgBusinessLogo.visibility = View.GONE
                        binding.txtDragDrop3.visibility = View.GONE
                        binding.txtBrowseFilesHere.visibility = View.INVISIBLE
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
            }
        }

        if (requestCode == SELECT_VIDEO_REQUEST && resultCode == RESULT_OK && data != null) {
            val videoUri = data.data
            if (videoUri != null) {
                // Set the video URI to the VideoView

                binding.fullvideoIV.setVideoURI(videoUri)
                // Start playing the video
                binding.fullvideoIV.start()
                binding.fullvideoIV.visibility = View.VISIBLE
                binding.imgAddVideo.visibility = View.GONE
                binding.txtDragDrop2.visibility = View.GONE
                binding.txtBrowseFiles.visibility = View.GONE
            }
        }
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
                binding.timePicker.setText(formattedMsg)
                railwayFormat1 = railWayData
                Log.d(TAG, "abcd $railwayFormat1")
            } else if (it.equals("EndOne")) {
                // Remove extra spaces and quotation marks from the time string
                val formattedMsg = msg.trim()
                binding.timePickerTo.setText(formattedMsg)
                railwayFormat2 = railWayData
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

    private var currentBackgroundColor: Int = -0x1

    fun showColorPickerDialog() {
        val context: Context = this

        ColorPickerDialogBuilder
            .with(context)
            .setTitle("Select Color")
            .initialColor(currentBackgroundColor)
            .wheelType(ColorPickerView.WHEEL_TYPE.FLOWER)
            .density(12)
            .setOnColorChangedListener(OnColorChangedListener { selectedColor -> // Handle on color change
                Log.d("ColorPicker", "onColorChanged: 0x" + Integer.toHexString(selectedColor))
            })
            .setOnColorSelectedListener(OnColorSelectedListener { selectedColor ->

/*
                toast(
                    "onColorSelected: 0x" + Integer.toHexString(
                        selectedColor
                    )
                )
*/
            })
            .setPositiveButton("ok",
                ColorPickerClickListener { dialog, selectedColor, allColors ->
                    changeBackgroundColor(selectedColor)
                    if (allColors != null) {
                        var sb: StringBuilder? = null
                        for (color in allColors) {
                            if (color == null) continue
                            if (sb == null) sb = StringBuilder("Color List:")
                            sb.append(
                                """
                        
                        #${Integer.toHexString(color).uppercase(Locale.getDefault())}
                        """.trimIndent()
                            )
                            binding.edtBrandcolor.setText("#" + Integer.toHexString(color))

                        }

                        // if (sb != null)
                        /* Toast.makeText(
                            applicationContext,
                            sb.toString(),
                            Toast.LENGTH_SHORT
                        ).show()*/
                    }
                })
            .setNegativeButton("cancel", DialogInterface.OnClickListener { dialog, which -> })
            .showColorEdit(true)
            .setColorEditTextColor(
                ContextCompat.getColor(
                    this,
                    android.R.color.holo_blue_bright
                )
            )
            .build()
            .show()
    }

    override fun onColorSelected(selectedColor: Int) {
        //  colorPickerButton.setBackgroundColor(selectedColor)
    }

    private fun changeBackgroundColor(selectedColor: Int) {
        currentBackgroundColor = selectedColor
        //  root.setBackgroundColor(selectedColor)
    }


}