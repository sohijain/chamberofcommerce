package com.bitcot.chamberofcommerce.views

import android.app.DatePickerDialog
import android.content.Intent
import android.content.res.Resources
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.DatePicker
import android.widget.NumberPicker
import android.widget.TextView
import android.widget.TimePicker
import android.widget.Toast
import androidx.activity.result.ActivityResult
import androidx.activity.result.ActivityResultCallback
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.SpinnerEventAdapter
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.constants.Utils
import com.bitcot.chamberofcommerce.databinding.ActivityCreateEventBinding
import com.bitcot.chamberofcommerce.helpers.COCLog
import com.bitcot.chamberofcommerce.models.gson.CategoryListData
import com.bitcot.chamberofcommerce.viewmodel.BusinessMarketingViewModel
import com.bitcot.chamberofcommerce.viewmodel.BusinessViewModel
import com.bitcot.chamberofcommerce.viewmodel.CategoryViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.github.dhaval2404.imagepicker.ImagePicker
import com.google.android.libraries.places.api.model.Place
import com.google.android.libraries.places.widget.Autocomplete
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.gson.JsonParser
import org.json.JSONObject
import java.io.File
import java.net.URI
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import kotlin.collections.ArrayList

class CreateEventActivity : MyAppCompatActivity() {
    private val calendar = Calendar.getInstance()
    private val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    private val CAMERA_REQUEST = 1
    private val GALLERY_REQUEST = 2
    private val TIME_PICKER_INTERVAL = 15
    var time: String? = ""
    var railwayFormat1: String? = ""
    private var uploadedImageUrl: String? = ""
    private var uploadedImageUriPath: String? = ""
    private var location: String = ""
    private var selectedLat: Double = 0.0
    private var selectedLng: Double = 0.0
    private var selectedAddress: String = ""
    private var selectedCategoryId: String = ""

    private var arrCategoryList: ArrayList<CategoryListData> = ArrayList()
    private var categoryAdapter: SpinnerEventAdapter? = null

    val binding by viewBinding(ActivityCreateEventBinding::inflate)

    val viewModel by lazy {
        ViewModelProvider(this)[CategoryViewModel::class.java]
    }

    private val createViewModel: BusinessViewModel by lazy {
        ViewModelProvider(this).get(BusinessViewModel::class.java)
    }

    private val businessMarketingViewModel: BusinessMarketingViewModel by lazy {
        ViewModelProvider(this)[BusinessMarketingViewModel::class.java]
    }

    private var selectedImageBitmap: Bitmap? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setUpLoader(viewModel)
        setUpLoader(createViewModel)
        setUpLoader(businessMarketingViewModel)

        viewModel.getCategoryList("1")

        binding.spinnerEvent?.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onNothingSelected(parent: AdapterView<*>?) {
            }

            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                binding.spinnerEvent.setSelection(position)
                selectedCategoryId = arrCategoryList[position].Id.toString()
            }

        }
        initViews()

        binding.btnSaveContinue.setOnClickListener {
            if (isValidate()) {
                val obj = JSONObject()
                val userId = sharedPrefManager.getPreference(KBConstants.USER_ID)
                val businessId = sharedPrefManager.getPreference(KBConstants.BUSINESS_ID)
                obj.put("title", binding.etEventName.text.toString().trim())
                obj.put("description", binding.edtDescription.text.toString().trim())
                obj.put("event_type", 1)
                obj.put("category_id", selectedCategoryId)
                obj.put("image", uploadedImageUrl)
                obj.put("start_date", binding.tvFromDate.text.toString().trim())
                obj.put("end_date", binding.tvToDate.text.toString().trim())
                obj.put("time", binding.tvTime.text.toString())
                obj.put("address", selectedAddress)
                obj.put("latitude", selectedLat.toString())
                obj.put("longitude", selectedLng.toString())
                obj.put("user_id", userId)
                obj.put("business_id", businessId)
                obj.put("file_path", uploadedImageUriPath)
                val gsonParser = JsonParser()
                val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
                businessMarketingViewModel.createNewBusinessMarketing(gsonObject)
            }
        }

        binding.tvFromDate.setOnClickListener {
            showDatePickerDialog(binding.tvFromDate)
        }

        binding.tvToDate.setOnClickListener {
            showDatePickerDialog(binding.tvToDate)
        }

        binding.tvVenue.setOnClickListener {
            createViewModel.setLocation()
            startAutocompleteIntent((getString(R.string.location)))
        }

        viewModel.categoryListLiveData.observe(this) { categoryList ->
            if (categoryList != null) {
                arrCategoryList.clear()
                // Add a default "Select Category" item to the list
                arrCategoryList.add(CategoryListData("Select Category", 0))
                arrCategoryList.addAll(categoryList)

                categoryAdapter = SpinnerEventAdapter(this, R.layout.spinner_event, arrCategoryList)
                categoryAdapter?.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                binding.spinnerEvent.adapter = categoryAdapter
            }
        }

    }

    private fun startAutocompleteIntent(location: String) {
        val fields = listOf(
            Place.Field.ID,
            Place.Field.NAME,
            Place.Field.ADDRESS,
            Place.Field.LAT_LNG
        )
        this.location = location
        val intent =
            Autocomplete.IntentBuilder(AutocompleteActivityMode.FULLSCREEN, fields).build(this)
        startAutocomplete.launch(intent)
    }

    private val startAutocomplete: ActivityResultLauncher<Intent> = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult(),
        (ActivityResultCallback<ActivityResult> { result: ActivityResult ->
            val status = Autocomplete.getStatusFromIntent(result.data)
            COCLog.e(TAG, status.toString())
            if (result.resultCode === RESULT_OK) {
                val intent: Intent? = result.data
                if (intent != null) {
                    val place = Autocomplete.getPlaceFromIntent(intent)
                    setLocationName(place.address)
                    val locationName = place.address
                    val city = place.name
                    val zipcode = if (place.addressComponents?.asList()
                            ?.any { it.types.contains("postal_code") } == true
                    ) {
                        place.addressComponents?.asList()
                            ?.find { it.types.contains("postal_code") }?.name ?: ""
                    } else {
                        ""
                    }

                    val country = if (place.addressComponents?.asList()
                            ?.any { it.types.contains("country") } == true
                    ) {
                        place.addressComponents?.asList()
                            ?.find { it.types.contains("country") }?.name ?: ""
                    } else {
                        ""
                    }

                    selectedLat = place.latLng?.latitude ?: 0.0
                    selectedLng = place.latLng?.longitude ?: 0.0
                    selectedAddress = place.address?.toString() ?: ""

                    intent.putExtra("locationName", locationName)
                    intent.putExtra("city", city)
                    intent.putExtra("zipcode", zipcode)
                    intent.putExtra("country", country)
                    intent.putExtra("latitude", selectedLat)
                    intent.putExtra("longitude", selectedLng)

                    COCLog.d(TAG, "Place: " + place.address)
                    Log.d(TAG, "Place: " + place.toString())
                }
            } else if (result.getResultCode() === RESULT_CANCELED) {
                COCLog.i(TAG, "User canceled autocomplete")
            }
        } as ActivityResultCallback<ActivityResult>?)!!
    )

    private fun setLocationName(name: String?) {
        createViewModel.locationName.postValue(location)
        createViewModel.locationName.observe(this, Observer {
            if (it == getString(R.string.location)) {
                binding.tvVenue.setText(name)
            }
        })
    }

    fun setUpTime(data: String) {
        this.time = data
    }

    fun pickTime() {
        val dialog = BottomSheetDialog(this)
        val view = layoutInflater.inflate(R.layout.item_bottom_time, null)
        val timePicker = view.findViewById<TimePicker>(R.id.timePicker)
        // Set 12-hour mode for the time picker
        timePicker.setIs24HourView(false)

        // Find the NumberPicker for minutes and set its displayed values
        val minutePicker = timePicker.findViewById<NumberPicker>(Resources.getSystem().getIdentifier("minute", "id", "android"))
        val minuteValues = (0..59).toList().map { it.toString().padStart(2, '0') }.toTypedArray()
        minutePicker.displayedValues = minuteValues
        minutePicker.minValue = 0
        minutePicker.maxValue = minuteValues.size - 1

        // Set the interval for minutes to 1
        minutePicker.wrapSelectorWheel = false

        val done = view.findViewById<TextView>(R.id.done)
        dialog.setCancelable(false)
        dialog.setContentView(view)
        dialog.show()

        var timeUpdated = false

        done.setOnClickListener {
            if (!timeUpdated) {
                // If the time hasn't been updated, update it and dismiss the dialog
                val selectedHour = if (timePicker.hour > 12) timePicker.hour - 12 else timePicker.hour
                val selectedMinute = minutePicker.value // Use the custom minutePicker value
                val amPm = if (timePicker.hour >= 12) "PM" else "AM"

                // Format the selected time
                val hours = if (selectedHour < 10) "0$selectedHour" else selectedHour.toString()
                val min = if (selectedMinute < 10) "0$selectedMinute" else selectedMinute.toString()
                val msg = "$hours:$min $amPm"
                val correctMsg = "$hours:$min $amPm"
                val railwayHour = if (amPm == "PM" && selectedHour < 12) 12 + selectedHour else selectedHour
                val railwayData = "$railwayHour:$min"

                changeTime(msg, correctMsg, railwayData)
                timeUpdated = true
            }
            dialog.dismiss()
        }

        timePicker.setOnTimeChangedListener { _, hour, minute ->
            // Handle time changes if necessary
        }
    }

    fun changeTime(msg: String, correctMsg: String, railWayData: String) {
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
        viewModel.categoryListLiveData.observe(this) {
            if (it != null) {
                arrCategoryList.clear()
                arrCategoryList.addAll(it)
                categoryAdapter = SpinnerEventAdapter(this, R.layout.spinner_event, arrCategoryList)
                categoryAdapter?.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                binding.spinnerEvent.adapter = categoryAdapter
            }
        }
        businessMarketingViewModel.createNewBusinessMarketingLiveData.observe(this) {
            if (it != null) {
                Toast.makeText(this@CreateEventActivity, "Business event created successfully", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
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
        /*val cameraIntent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        startActivityForResult(cameraIntent, CAMERA_REQUEST)*/
        ImagePicker.with(this).cameraOnly()
            .crop()
            .start(CAMERA_REQUEST)
    }

    private fun openGallery() {
        /*val galleryIntent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
        startActivityForResult(galleryIntent, GALLERY_REQUEST)*/
        ImagePicker.with(this).galleryOnly()
            .crop()
            .start(GALLERY_REQUEST)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (resultCode == RESULT_OK) {
            if (requestCode == CAMERA_REQUEST) {
                val photo = data?.extras?.get("data") as Bitmap?
                val imageUri = data?.data
                if (imageUri != null) {

                    val file = File(URI(imageUri.toString()))
                    uploadedImageUriPath = file.absolutePath

                    val imageName = Utils.getFileNameFromUri(this@CreateEventActivity, imageUri)
                    if (imageName.isNotEmpty()) {
                        selectedImageBitmap = photo
                        binding.fullimageIV.setImageURI(imageUri)
                        binding.fullimageIV.visibility = View.VISIBLE
                        binding.imageIV.visibility = View.GONE
                        binding.dragTV.visibility = View.GONE
                        binding.browerFileTV.visibility = View.INVISIBLE
                        FirebaseStorageManager(this@CreateEventActivity,object : OnFireStoreImageUploadingListener {
                            override fun onSuccessListener(downloadUrl: String?) {
                                hideLoader()
                                uploadedImageUrl = downloadUrl
                            }

                            override fun onFailureListener(exceptionMessage: String?) {
                                hideLoader()
                                Log.d(
                                    TAG,
                                    "ImageUpload:::onFailureListener: exceptionMessage:::$exceptionMessage"
                                )
                            }

                        }).uploadBusinessEventImage(imageUri, imageName)
                        showLoader()
                    }
                }

            } else if (requestCode == GALLERY_REQUEST) {
                val selectedImageUri = data?.data
                val file = File(URI(selectedImageUri.toString()))
                uploadedImageUriPath = file.absolutePath
                val resolver = contentResolver
                try {
                    val imageName =
                        Utils.getFileNameFromUri(this@CreateEventActivity, selectedImageUri!!)
                    if (imageName.isNotEmpty()) {
                        val inputStream = resolver.openInputStream(selectedImageUri!!)
                        val selectedImage = BitmapFactory.decodeStream(inputStream)
                        selectedImageBitmap = selectedImage
                        binding.fullimageIV.setImageBitmap(selectedImage)
                        binding.fullimageIV.visibility = View.VISIBLE
                        binding.imageIV.visibility = View.GONE
                        binding.dragTV.visibility = View.GONE
                        binding.browerFileTV.visibility = View.INVISIBLE
                        FirebaseStorageManager(this@CreateEventActivity,object : OnFireStoreImageUploadingListener {
                            override fun onSuccessListener(downloadUrl: String?) {
                                hideLoader()
                                uploadedImageUrl = downloadUrl
                            }

                            override fun onFailureListener(exceptionMessage: String?) {
                                hideLoader()
                                Log.d(
                                    TAG,
                                    "ImageUpload:::onFailureListener: exceptionMessage:::$exceptionMessage"
                                )
                            }

                        }).uploadBusinessEventImage(selectedImageUri, imageName)
                        showLoader()

                    }

                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }

    }

    private fun showDatePickerDialog(textview: TextView) {
        val dateSetListener =
            DatePickerDialog.OnDateSetListener { _: DatePicker, year: Int, monthOfYear: Int, dayOfMonth: Int ->
                calendar.set(Calendar.YEAR, year)
                calendar.set(Calendar.MONTH, monthOfYear)
                calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth)
                updateDateInView(textview)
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

    private fun updateDateInView(textview: TextView) {
        textview.text = dateFormat.format(calendar.time)
    }

    private fun isValidate(): Boolean {
        if (binding.etEventName.text.toString().isEmpty()) {
            binding.eventNameErrorTV.text = "Field is required"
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
    private fun showLoader() {
        // Implement your logic to show the loader here
        // For example, you can show a ProgressBar or a loading dialog
        binding.profileProgressBar.visibility = View.VISIBLE
    }

    // Function to hide the loader
    private fun hideLoader() {
        // Implement your logic to hide the loader here
        binding.profileProgressBar.visibility = View.GONE
    }
}
