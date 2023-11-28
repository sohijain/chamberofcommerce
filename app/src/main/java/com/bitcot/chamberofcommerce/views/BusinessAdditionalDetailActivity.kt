package com.bitcot.chamberofcommerce.views


import android.annotation.SuppressLint
import android.app.AlertDialog
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.content.res.Resources
import android.database.Cursor
import android.graphics.Bitmap
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.widget.*
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import coil.load
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.SelectedItemsAdapter
import com.bitcot.chamberofcommerce.adapters.UploadImageAdapter
import com.bitcot.chamberofcommerce.constants.Constants
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.constants.Utils
import com.bitcot.chamberofcommerce.databinding.ActivityBusinessAdditionalDetailBinding
import com.bitcot.chamberofcommerce.helpers.COCLog
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.models.BusinessDetailData
import com.bitcot.chamberofcommerce.models.gson.CategoryListData
import com.bitcot.chamberofcommerce.models.gson.CreatedAt
import com.bitcot.chamberofcommerce.models.gson.PortfolioData
import com.bitcot.chamberofcommerce.models.gson.UpdatedAt
import com.bitcot.chamberofcommerce.viewmodel.BusinessListingViewModel
import com.bitcot.chamberofcommerce.viewmodel.BusinessViewModel
import com.bitcot.chamberofcommerce.viewmodel.CategoryViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.bitcot.chamberofcommerce.views.fragments.MultipleSelectionBottomSheet
import com.bumptech.glide.Glide
import com.flask.colorpicker.ColorPickerView
import com.flask.colorpicker.OnColorChangedListener
import com.flask.colorpicker.OnColorSelectedListener
import com.flask.colorpicker.builder.ColorPickerClickListener
import com.flask.colorpicker.builder.ColorPickerDialogBuilder
import com.github.dhaval2404.imagepicker.ImagePicker
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.gson.JsonParser
import org.json.JSONArray
import org.json.JSONObject
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*


class BusinessAdditionalDetailActivity : MyAppCompatActivity(),
    MultipleSelectionBottomSheet.MultipleSelectionListener, OnColorSelectedListener {

    private var dialogCat = MultipleSelectionBottomSheet(ArrayList())
    private val REQUEST_CAMERA = 1001
    private val REQUEST_GALLERY = 1002
    private val REQUEST_VIDEO = 1003
    private val REQUEST_GALLERY_MULTIPLE = 1004
    private val PICK_IMAGES_REQUEST = 1
    private val MAX_IMAGE_COUNT = 10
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
    private var LinkedInid: String? = ""
    private var Facebookid: String? = ""
    private var Twitterid: String? = ""
    private var Instagramid: String? = ""
    val isAvailable = IntArray(7) { 0 }
    lateinit var listingId: String
    var dialog: BottomSheetDialog? = null
    lateinit var _id: String
    var edit: Boolean = false
    private lateinit var operationHours: JSONObject
    var orderCounter = 0
    private var selectedDay: String = ""
    private var selectedImage = 0  // 1 -> add images , 2 -> add video , 3 -> business logo
    private var selectedPhotoUrl = ""
    private var selectedVideoUrl = ""
    private var selectedLogoUrl = ""
    private var selectedImageCount = 0
    private val selectedImageUrls = ArrayList<String>()
    private var arrPortfolio: ArrayList<PortfolioData> = ArrayList()
    var order: Int = 0
    private var businessDetailData: BusinessDetailData? = null

    val binding by viewBinding(ActivityBusinessAdditionalDetailBinding::inflate)

    val viewModel by lazy {
        ViewModelProvider(this).get(CategoryViewModel::class.java)
    }

    val createViewModel: BusinessViewModel by lazy {
        ViewModelProvider(this).get(BusinessViewModel::class.java)
    }

    val businessdetail: BusinessListingViewModel by lazy {
        ViewModelProvider(this).get(BusinessListingViewModel::class.java)
    }

    private var categoryListData = ArrayList<CategoryListData>()

    private lateinit var selectedItemsAdapter: SelectedItemsAdapter
    private val selectedItemsList = ArrayList<CategoryListData>()
    private var imageAdapter: UploadImageAdapter? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setUpLoader(createViewModel)
        setUpLoader(businessdetail)
        setUpLoader(viewModel)
        viewModel.getCategoryList()
        operationHours = JSONObject()
        edit = intent.getBooleanExtra("edit", false)
        _id = intent.getStringExtra("_id").toString()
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
        businessDetailData = intent.getParcelableExtra<BusinessDetailData>("allData")
//        imagesAdapter = UploadImageAdapter(this, imageList)
        binding.headerLL.ivBack.setOnClickListener { finish() }

//        val imageRecyclerView: RecyclerView = findViewById(R.id.addimgaesrecyclerview)
//        imageRecyclerView.visibility = View.VISIBLE
//        imageRecyclerView.layoutManager =
//            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
//        imageRecyclerView.adapter = imagesAdapter
        operatingHr()
        binding.headerLL.tvTitle.text = "Create a Business"
        binding.txtAddMore.setOnClickListener {
            showAddCategoryDialog(this)
        }
        binding.tvCategory.setOnClickListener {
            if (dialogCat != null)
                dialogCat.show(supportFragmentManager, "multipleSelectionDialog")
         /*   val listView = dialogCat.findViewById<ListView>(R.id.listView)
            listView.setSelection(0)*/
        }

        binding.timePicker.setOnClickListener {
            viewModel.updateTime()
            setUpTime("StartOne")
            pickTime("From")
        }
        binding.timePickerTo.setOnClickListener {
            viewModel.updateTime()
            setUpTime("EndOne")
            pickTime("To")
        }

        binding.btnSaveSubmit.setOnClickListener {
            if (isValidate()) {
                if (edit) {
                    editBusinessData()
                } else {
                    setupData()
                }
            }
        }

        imageAdapter =
            UploadImageAdapter(selectedImageUrls, object : UploadImageAdapter.OnItemClickListener {
                override fun onRemoveItem(position: Int) {
                    if (position in 0 until selectedImageUrls.size) {
                        selectedImageUrls.removeAt(position)
                        imageAdapter?.notifyItemRemoved(position)
                    }
                }
            })



        selectedItemsAdapter = SelectedItemsAdapter(selectedItemsList,
            object : SelectedItemsAdapter.onItemRemoveClickListener {
                override fun onRemove(data: CategoryListData) {
                    for (category in categoryListData) {
                        if (category.Id == data.Id) {
                            category.isSelected = false
                            break
                        }
                    }
                    // Remove the item from the selectedItemsList if needed
                    selectedItemsList.remove(data)
                    selectedItemsAdapter.notifyDataSetChanged() // Notify the adapter of the change
                }
            })


        if (businessDetailData != null) {
            if (businessDetailData?.category != null) {
                for (i in 0 until businessDetailData?.category?.size!!) {
                    selectedItemsList.add(
                        CategoryListData(
                            businessDetailData?.category?.get(i)?._id,
                            0,
                            UpdatedAt(0, 0),
                            businessDetailData?.category?.get(i)?.name,
                            0,
                            CreatedAt(0, 0),
                            "",
                            0,
                            0,
                            true
                        )
                    )
                    selectedItemsAdapter.notifyDataSetChanged()
                }
            }

            if (businessDetailData?.social != null) {
                for (i in 0 until businessDetailData?.social?.size!!) {
                    //linkedIn
                    if (businessDetailData?.social?.get(i)?.order.equals("1")) {
                        binding.edtLinkedin.setText(businessDetailData?.social?.get(i)?.url)
                    }
                    // facebook
                    else if (businessDetailData?.social?.get(i)?.order.equals("2")) {
                        binding.edtFacebook.setText(businessDetailData?.social?.get(i)?.url)
                    }
                    //twitter
                    else if (businessDetailData?.social?.get(i)?.order.equals("3")) {
                        binding.edtTwitter.setText(businessDetailData?.social?.get(i)?.url)
                    }
                    //instagram
                    else if (businessDetailData?.social?.get(i)?.order.equals("4")) {
                        binding.edtInstagram.setText(businessDetailData?.social?.get(i)?.url)
                    }
                }
            }

            if (businessDetailData?.portfolio != null) {
                for (i in 0 until businessDetailData?.portfolio?.size!!) {
                    if (businessDetailData?.portfolio?.get(i)?.order?.equals("1") == true) {
                        selectedImageUrls.add(businessDetailData?.portfolio?.get(i)?.url ?: "")
                        binding.addimgaesrecyclerview.visibility = View.VISIBLE
                        binding.addimgaesrecyclerview.adapter = imageAdapter
                    } else if (businessDetailData?.portfolio?.get(i)?.order?.equals("2") == true) {
                        binding.fullvideoIV.setVideoPath(businessDetailData?.portfolio?.get(i)?.url)
                        binding.fullvideoIV.visibility = View.VISIBLE
                        binding.closeIV.visibility = View.VISIBLE
                        binding.fullvideoIV.start()
                    } else if (businessDetailData?.portfolio?.get(i)?.order?.equals("3") == true) {
                        Glide.with(this@BusinessAdditionalDetailActivity)
                            .load(businessDetailData?.portfolio?.get(i)?.url)
                            .placeholder(R.drawable.place_holder_image)
                            .error(R.drawable.place_holder_image)
                            .into(binding.fullimageIV)
                        binding.imgBusinessLogo.visibility = View.GONE
                        binding.txtDragDrop3.visibility = View.GONE
                        binding.txtBrowseFilesHere.visibility = View.GONE
                        binding.fullimageIV.visibility = View.VISIBLE
                    }
                }
            }
        }


        if (edit) {
            businessdetail.getBusinessdetail(_id)
            binding.btnSaveSubmit.text = "Update"
            binding.headerLL.tvTitle.text = "Edit Business"

            // categoryadapter = SelectedItemsAdapter(selectedItemsList)

            binding.recyclerview.adapter = selectedItemsAdapter
            binding.recyclerview.layoutManager =
                LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)

        }

        binding.edtBrandcolor.setOnClickListener() {
            showColorPickerDialog()
        }

        //binding.recyclerview.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.recyclerview.adapter = selectedItemsAdapter
        val data = DayTimeData()

        binding.checkbox.setOnCheckedChangeListener { buttonView, isChecked ->

            binding.timePicker.isEnabled = isChecked
            binding.timePickerTo.isEnabled = isChecked
            if (isChecked) {
                updateScheduleAvailability(dayTimeDataList, selectedDay, 1)
            } else {
                updateScheduleAvailability(dayTimeDataList, selectedDay, 0)

            }
/*
            when (selectedDay) {

                "Monday" -> {
                    updateScheduleAvailability(dayTimeDataList, "Monday", 1)

                  //  updateSchedule(dayTimeDataList, "Monday", "12:00", "18:00")

               */
/*     data.day = "Monday"
                    data.is_available=1
                    // Check if data for Monday already exists in the list
                    val existingData = dayTimeDataList.find { it.day == "Monday" }
                    if (existingData == null)
                        dayTimeDataList.add(data)*//*

                }

                "Tuesday" -> {

                    data.day = "Tuesday"
                    val existingData = dayTimeDataList.find { it.day == "Tuesday" }
                    if (existingData == null)
                        dayTimeDataList.add(data)
                }

                "Wednesday" -> {
                    data.day = "Wednesday"
                    val existingData = dayTimeDataList.find { it.day == "Wednesday" }
                    if (existingData == null)
                        dayTimeDataList.add(data)
                }

                "Thursday" -> {
                    data.day = "Thursday"
                    val existingData = dayTimeDataList.find { it.day == "Thursday" }
                    if (existingData == null)
                        dayTimeDataList.add(data)
                }

                "Friday" -> {
                    data.day = "Friday"
                    val existingData = dayTimeDataList.find { it.day == "Friday" }
                    if (existingData == null)
                        dayTimeDataList.add(data)
                }

                "Saturday" -> {
                    data.day = "Saturday"
                    val existingData = dayTimeDataList.find { it.day == "Saturday" }
                    if (existingData == null)
                        dayTimeDataList.add(data)
                }

                "Sunday" -> {
                    data.day = "Sunday"
                    val existingData = dayTimeDataList.find { it.day == "Sunday" }
                    if (existingData == null)
                        dayTimeDataList.add(data)
                }
            }
*/

            // Set the color of the TimePicker and TimePickerTo based on the checkbox state
//            if (isChecked) {
//                binding.timePicker.setBackgroundResource(R.drawable.edittext)
//                binding.timePickerTo.setBackgroundResource(R.drawable.edittext)
//            } else {
//                binding.timePicker.setBackgroundResource(R.drawable.timeedittext)
//                binding.timePickerTo.setBackgroundResource(R.drawable.timeedittext)
//            }

            /* if (isChecked) {
                 setSelectedTime(railwayFormat1!!, railwayFormat2!!)

             } else {
             }*/
            COCLog.d(TAG, "dayTimeDataList.." + dayTimeDataList.toString())
        }

        binding.btnMon.setOnClickListener {
            selectedDay = "Monday"
            updateDayButtonColors()
        }

        binding.btnTue.setOnClickListener {
            selectedDay = "Tuesday"
            updateDayButtonColors()
        }

        binding.btnWed.setOnClickListener {
            selectedDay = "Wednesday"
            updateDayButtonColors()
        }

        binding.btnThur.setOnClickListener {
            selectedDay = "Thursday"
            updateDayButtonColors()
        }

        binding.btnFri.setOnClickListener {
            selectedDay = "Friday"
            updateDayButtonColors()
        }

        binding.btnSat.setOnClickListener {
            selectedDay = "Saturday"
            updateDayButtonColors()
        }

        binding.btnSun.setOnClickListener {
            selectedDay = "Sunday"
            updateDayButtonColors()
        }

        binding.businessLogoCC.setOnClickListener {
            if (binding.fullimageIV.visibility == View.GONE) {
                selectedImage = 3
                dialog = BottomSheetDialog(this)
                val view = layoutInflater.inflate(R.layout.item_media, null)
                val camera = view.findViewById<TextView>(R.id.mediaTV)
                val photo = view.findViewById<TextView>(R.id.noTv)
                val cancel = view.findViewById<TextView>(R.id.cancelTv)
                dialog?.setCancelable(true)
                dialog?.setContentView(view)

                if (!isFinishing) {
                    dialog?.show()
                }

                photo.setOnClickListener {
                    pickImageFromGallery()
                    dialog?.dismiss()
                }

                camera.setOnClickListener {
                    captureImageFromCamera()
                    dialog?.dismiss()
                }

                cancel.setOnClickListener {
                    dialog?.dismiss()
                    dialog?.dismiss()
                }
            }
        }

        binding.addImagesLL.setOnClickListener {
            if (binding.ivFullImagePortfolio.visibility == View.GONE) {
                selectedImage = 1
                dialog = BottomSheetDialog(this)
                val view = layoutInflater.inflate(R.layout.item_media, null)
                val camera = view.findViewById<TextView>(R.id.mediaTV)
                val viewone = view.findViewById<View>(R.id.viewone)
                val photo = view.findViewById<TextView>(R.id.noTv)
                val cancel = view.findViewById<TextView>(R.id.cancelTv)
                dialog?.setCancelable(true)
                dialog?.setContentView(view)

                if (!isFinishing) {
                    dialog?.show()
                }

                photo.setOnClickListener {
                    takeMultipleImage()
                    dialog?.dismiss()
                }

                viewone.visibility = View.GONE
                camera.visibility = View.GONE

                cancel.setOnClickListener {
                    dialog?.dismiss()
                    dialog?.dismiss()
                }
            }
        }


        binding.clAddVideo.setOnClickListener {
            if (binding.fullvideoIV.visibility == View.GONE) {
                selectedImage = 2
                dialog = BottomSheetDialog(this)
                val view = layoutInflater.inflate(R.layout.item_media, null)
                val camera = view.findViewById<TextView>(R.id.mediaTV)
                val photo = view.findViewById<TextView>(R.id.noTv)
                val cancel = view.findViewById<TextView>(R.id.cancelTv)
                photo.text = getString(R.string.title_gallery)
                dialog?.setCancelable(true)
                dialog?.setContentView(view)

                if (!isFinishing) {
                    dialog?.show()
                }

                photo.setOnClickListener {
                    takeVideoFromGallery()
                    dialog?.dismiss()
                }

                camera.setOnClickListener {
                    takeVideoFromCamera()
                    dialog?.dismiss()
                }

                cancel.setOnClickListener {
                    dialog?.dismiss()
                    dialog?.dismiss()
                }
            }
        }
    }

    private fun setSelectedTime() {
        /*  val data = DayTimeData()
          val startTime = binding.timePicker.text.toString()
          val endTime = binding.timePickerTo.text.toString()
          data.startTime = startTime
          data.endTime = endTime*/
        updateSchedule(
            dayTimeDataList,
            selectedDay,
            binding.timePicker.text.toString(),
            binding.timePickerTo.text.toString()
        )
/*
        when (selectedDay) {
            "Monday" -> {
                data.day = "Monday"
                // Check if data for Monday already exists in the list
                val existingData = dayTimeDataList.find { it.day == "Monday" }
                if (existingData == null)
                    dayTimeDataList.add(data)
            }

            "Tuesday" -> {
                data.day = "Tuesday"
                val existingData = dayTimeDataList.find { it.day == "Tuesday" }
                if (existingData == null)
                    dayTimeDataList.add(data)
            }

            "Wednesday" -> {
                data.day = "Wednesday"
                val existingData = dayTimeDataList.find { it.day == "Wednesday" }
                if (existingData == null)
                    dayTimeDataList.add(data)
            }

            "Thursday" -> {
                data.day = "Thursday"
                val existingData = dayTimeDataList.find { it.day == "Thursday" }
                if (existingData == null)
                    dayTimeDataList.add(data)
            }

            "Friday" -> {
                data.day = "Friday"
                val existingData = dayTimeDataList.find { it.day == "Friday" }
                if (existingData == null)
                    dayTimeDataList.add(data)
            }

            "Saturday" -> {
                data.day = "Saturday"
                val existingData = dayTimeDataList.find { it.day == "Saturday" }
                if (existingData == null)
                    dayTimeDataList.add(data)
            }

            "Sunday" -> {
                data.day = "Sunday"
                val existingData = dayTimeDataList.find { it.day == "Sunday" }
                if (existingData == null)
                    dayTimeDataList.add(data)
            }
        }
*/
    }

    private fun isValidate(): Boolean {
        when {
            selectedItemsList.size == 0 -> {
                Toast.makeText(
                    this@BusinessAdditionalDetailActivity,
                    "Please select categories",
                    Toast.LENGTH_SHORT
                ).show()
                return false
            }
            binding.edtBrandcolor.text.toString().trim().isEmpty() -> {
                Toast.makeText(
                    this@BusinessAdditionalDetailActivity,
                    "Please enter BrandColor",
                    Toast.LENGTH_SHORT
                ).show()
                return false
            }
            selectedImageUrls.size == 0 -> {
                Toast.makeText(
                    this@BusinessAdditionalDetailActivity,
                    "Please select any image",
                    Toast.LENGTH_SHORT
                ).show()
                return false
            }
            binding.fullvideoIV.visibility != View.VISIBLE -> {
                Toast.makeText(
                    this@BusinessAdditionalDetailActivity,
                    "Please select any video",
                    Toast.LENGTH_SHORT
                ).show()
                return false
            }
            binding.fullimageIV.visibility != View.VISIBLE -> {
                Toast.makeText(
                    this@BusinessAdditionalDetailActivity,
                    "Please select Business Logo",
                    Toast.LENGTH_SHORT
                ).show()
                return false
            }
            else -> return true
        }
    }

    private fun takeMultipleImage() {
        val intent = Intent(Intent.ACTION_GET_CONTENT)
        intent.type = "image/*"
        intent.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true)
//        startActivityForResult(Intent.createChooser(intent, "Select Images"), REQUEST_GALLERY)
        startActivityForResult(intent, REQUEST_GALLERY_MULTIPLE)
    }


    private fun takeVideoFromCamera() {
        val intent = Intent(MediaStore.ACTION_VIDEO_CAPTURE)
        intent.putExtra(MediaStore.EXTRA_VIDEO_QUALITY, 1)
        startActivityForResult(intent, REQUEST_VIDEO)
    }

    private fun takeVideoFromGallery() {
        val intent = Intent()
        intent.type = "video/*"
        intent.action = Intent.ACTION_GET_CONTENT
        startActivityForResult(Intent.createChooser(intent, "Select Video"), REQUEST_VIDEO)
    }

    private fun updateDayButtonColors() {
        binding.checkbox.isChecked = false
        //   binding.timePicker.text = ""
        //   binding.timePickerTo.text = ""
        /* binding.timePicker.text = "10:00"
         binding.timePickerTo.text = "06:00"*/
        when (selectedDay) {
            "Monday" -> {

                if (getButtonBackgroundColor(binding.btnMon) == getColor(R.color.purple)) {
                    binding.btnMon.background = getDrawable(R.drawable.btn_days_background)
/*                    val existingData = dayTimeDataList.find { it.day == "Monday" }
                    if (existingData != null) {
                        dayTimeDataList.remove(existingData)
                    }*/
                } else {
                    binding.btnMon.setBackgroundColor(resources.getColor(R.color.purple))
                }
            }

            "Tuesday" -> {
                if (getButtonBackgroundColor(binding.btnTue) == getColor(R.color.purple)) {
                    binding.btnTue.background = getDrawable(R.drawable.btn_days_background)
                    /*  val existingData = dayTimeDataList.find { it.day == "Tuesday" }
                      if (existingData != null) {
                          dayTimeDataList.remove(existingData)
                      }*/
                } else {
                    binding.btnTue.setBackgroundColor(resources.getColor(R.color.purple))
                }
            }

            "Wednesday" -> {
                if (getButtonBackgroundColor(binding.btnWed) == getColor(R.color.purple)) {
                    binding.btnWed.background = getDrawable(R.drawable.btn_days_background)
                    /* val existingData = dayTimeDataList.find { it.day == "Wednesday" }
                     if (existingData != null) {
                         dayTimeDataList.remove(existingData)
                     }*/
                } else {
                    binding.btnWed.setBackgroundColor(resources.getColor(R.color.purple))
                }
            }

            "Thursday" -> {
                if (getButtonBackgroundColor(binding.btnThur) == getColor(R.color.purple)) {
                    binding.btnThur.background = getDrawable(R.drawable.btn_days_background)
                    /*val existingData = dayTimeDataList.find { it.day == "Thursday" }
                    if (existingData != null) {
                        dayTimeDataList.remove(existingData)
                    }*/
                } else {
                    binding.btnThur.setBackgroundColor(resources.getColor(R.color.purple))
                }
            }

            "Friday" -> {
                if (getButtonBackgroundColor(binding.btnFri) == getColor(R.color.purple)) {
                    binding.btnFri.background = getDrawable(R.drawable.btn_days_background)
                    /*val existingData = dayTimeDataList.find { it.day == "Friday" }
                    if (existingData != null) {
                        dayTimeDataList.remove(existingData)
                    }*/
                } else {
                    binding.btnFri.setBackgroundColor(resources.getColor(R.color.purple))
                }
            }

            "Saturday" -> {
                if (getButtonBackgroundColor(binding.btnSat) == getColor(R.color.purple)) {
                    binding.btnSat.background = getDrawable(R.drawable.btn_days_background)
                    /*  val existingData = dayTimeDataList.find { it.day == "Saturday" }
                      if (existingData != null) {
                          dayTimeDataList.remove(existingData)
                      }*/
                } else {
                    binding.btnSat.setBackgroundColor(resources.getColor(R.color.purple))
                }
            }

            "Sunday" -> {
                if (getButtonBackgroundColor(binding.btnSun) == getColor(R.color.purple)) {
                    binding.btnSun.background = getDrawable(R.drawable.btn_days_background)
                    /*val existingData = dayTimeDataList.find { it.day == "Sunday" }
                    if (existingData != null) {
                        dayTimeDataList.remove(existingData)
                    }*/
                } else {
                    binding.btnSun.setBackgroundColor(resources.getColor(R.color.purple))
                }
            }
        }
    }

    private fun getButtonBackgroundColor(btn: Button): Int {
        btn.isDrawingCacheEnabled = true
        btn.buildDrawingCache(true)
        val drawingCache: Bitmap = Bitmap.createBitmap(btn.drawingCache)
        btn.isDrawingCacheEnabled = false

        return drawingCache.getPixel(0, 0)
    }

    override fun initObservers() {
        createViewModel.CreateNewBusinessLiveData.observe(this) {
            SharedPrefManager.getInstance(this).setPreference(KBConstants.BUSINESS_ID, it!!._id)
            SharedPrefManager.getInstance(getApplication())
                .setPreference(Constants.HAS_OWN_BUSINESS, true)

            showCreatedDialog()
        }

        viewModel.categoryListLiveData.observe(this) {
            if (it != null)
                setUpCategoryList(it)
        }

        viewModel.addCategoryLiveData.observe(this) {
            Toast.makeText(this, "Category added successfully", Toast.LENGTH_SHORT).show()
            viewModel.getCategoryList()
        }

        createViewModel.EditBusinessLiveData.observe(this) {

            SharedPrefManager.getInstance(this).setPreference(KBConstants.BUSINESS_ID, it!!._id)
            SharedPrefManager.getInstance(getApplication())
                .setPreference(Constants.HAS_OWN_BUSINESS, true)
            showCreatedDialog()
        }

        businessdetail.businessdetailLiveData.observe(this) {

            if (it.social.isNotEmpty()) {
                LinkedInid = it.social[0]._id!!
                Facebookid = it.social[1]._id!!
                Twitterid = it.social[2]._id!!
                Instagramid = it.social[3]._id!!
            }
            setUpBusiness(it)
        }
    }

    private fun setUpCategoryList(categoryListData1: ArrayList<CategoryListData>) {
        categoryListData.clear()
        categoryListData.addAll(categoryListData1)
        dialogCat = MultipleSelectionBottomSheet(categoryListData)
        dialogCat.updateList(categoryListData1)
    }

    override fun onErrorCalled(it: String?) {
        showSnackbar(it)
    }


    fun setupData() {
        val userId = sharedPrefManager.getPreference(KBConstants.USER_ID)
        val obj = JSONObject()
        obj.put("user_id", userId)
        obj.put("business_type_id", listingId)
        obj.put("name", name)
        obj.put("email", email)
        obj.put("phone", phone)
        obj.put("website", website)
        obj.put("company_name", name)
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

        val categoryArray = JSONArray()
        for (i in 0 until selectedItemsList.size) {
            val category = JSONObject()
            category.put("id", selectedItemsList[i].Id)
            category.put("name", selectedItemsList[i].name)
            categoryArray.put(category)
        }

        val portfolioArray = JSONArray()
        for (i in 0 until arrPortfolio.size) {
            val portfolio = JSONObject()
            portfolio.put("name", arrPortfolio[i].name)
            portfolio.put("url", arrPortfolio[i].url)
            portfolio.put("order", arrPortfolio[i].order)
            portfolio.put("type", arrPortfolio[i].type)
            portfolio.put("file_path", arrPortfolio[i].filePath)
            portfolioArray.put(portfolio)
        }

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

        for (i in 0 until dayTimeDataList.size) {
            val dayTimeData = dayTimeDataList.find { it.day == getDayOfWeekName(i) }
            val operationHours = JSONObject()
            operationHours.put("day", getDayOfWeekName(i))
            operationHours.put("start_time", "10.00")
            operationHours.put("end_time", "12.00")
//            operationHours.put(
//                "start_time",
//                Utils.convertTimeTo24HourFormat(dayTimeData?.startTime ?: "")
//            )
//            operationHours.put(
//                "end_time",
//                Utils.convertTimeTo24HourFormat(dayTimeData?.endTime ?: "")
//            )
            operationHours.put("is_available", isAvailable[i])
            operationHours.put("order", dayTimeData?.order ?: 0)
            operatingHoursarray.put(operationHours)
        }

        val socialMediaArray = JSONArray()
        socialMediaArray.put(linkedIn)
        socialMediaArray.put(facebook)
        socialMediaArray.put(twitter)
        socialMediaArray.put(instagram)

        obj.put("category", categoryArray)
        obj.put("portfolio", portfolioArray)
        obj.put("social_media_link", socialMediaArray)
        obj.put("operating_hours", createOperatingHoursJson(dayTimeDataList))
        val gsonParser = JsonParser()
        val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
//        if (edit) createViewModel.vieweditbusiness(_id,gsonObject)
        createViewModel.CreateNewBusiness(gsonObject)
    }

    fun createOperatingHoursJson(dayTimeDataList: List<DayTimeData>): JSONArray {
        val jsonArray = JSONArray()

        for (dayTimeData in dayTimeDataList) {
            val jsonObject = JSONObject()
            jsonObject.put("day", dayTimeData.day)
            jsonObject.put("start_time", dayTimeData.startTime)
            jsonObject.put("end_time", dayTimeData.endTime)
//            jsonObject.put("start_time", Utils.convertTimeTo24HourFormat(dayTimeData.startTime))
//            jsonObject.put("end_time", Utils.convertTimeTo24HourFormat(dayTimeData.endTime))
            jsonObject.put(
                "is_available",
                dayTimeData.is_available
            ) // Set your desired default value for is_available
            jsonObject.put("order", dayTimeData.order)

            jsonArray.put(jsonObject)
        }

        return jsonArray
    }

    fun getDayOfWeekName(dayIndex: Int): String {
        val daysOfWeek =
            listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday")
        return daysOfWeek[dayIndex]
    }

    fun setUpTime(data: String) {
        this.time = data
    }

    data class DayTimeData(
        var day: String = "",
        var startTime: String = "",
        var endTime: String = "",
        var order: Int = 0,
        var is_available: Int = 0
    )

    var dayTimeDataList = mutableListOf<DayTimeData>()

    fun showAddCategoryDialog(context: Context) {
        val inflater = LayoutInflater.from(context)
        val popupView: View = inflater.inflate(R.layout.dialog_addcategory, null)
        val btnSaveUpdate = popupView.findViewById<Button>(R.id.btn_saveUpdate)
        val tvCancel = popupView.findViewById<TextView>(R.id.tvCancel)
        val tvCategory = popupView.findViewById<EditText>(R.id.edt_Category)

        val alertDialogBuilder = androidx.appcompat.app.AlertDialog.Builder(context)
        alertDialogBuilder.setCancelable(false)
        alertDialogBuilder.setView(popupView)

        val alertDialog = alertDialogBuilder.create()

        btnSaveUpdate.setOnClickListener {
            if (tvCategory.text.toString().isEmpty()) {
                Toast.makeText(
                    this@BusinessAdditionalDetailActivity,
                    "Enter Category Name",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                val obj = JSONObject()
                obj.put("name", tvCategory.text.toString().trim())
                obj.put("category_id", "")
                val gsonParser = JsonParser()
                val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
                viewModel.viewaddCategory(gsonObject)
                alertDialog.dismiss()
            }
        }

        tvCancel.setOnClickListener { alertDialog.dismiss() }
        alertDialog.show()
    }

    private fun showCreatedDialog() {

        val builder = AlertDialog.Builder(this, R.style.CustomAlertDialog)
            .create()
        val view = layoutInflater.inflate(R.layout.dialog_businesscreated, null)
        val button = view.findViewById<Button>(R.id.btn_ok)
        val businesscreated = view.findViewById<TextView>(R.id.txt_businessCreated)

        if (edit) {
            businesscreated.text = "Business Updated Successfully"
        }
        builder.setView(view)
        button.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finishAffinity()
            builder.dismiss()
        }
        builder.setCanceledOnTouchOutside(false)
        builder.show()

    }

    @SuppressLint("NotifyDataSetChanged")
    override fun onItemsSelected(selectedItems: ArrayList<CategoryListData>) {
        /*selectedItemsList.clear()
        selectedItemsList.addAll(selectedItems)*/

        /* categoryListData.clear()
         categoryListData.addAll(selectedItems)*/

        Log.d(TAG, "onItemsSelected: ${selectedItems.toString()}")
        /*    for (i in 0 until categoryListData.size){
                for (j in 0 until selectedItems.size) {
                    if (selectedItems[j].Id == categoryListData[i].Id){
                        categoryListData.removeAt(i)
                        categoryListData.add(i, selectedItems[j])
                    }
                }
            }*/
        if (selectedItemsList.size > 0) {

            for (j in 0 until selectedItems.size) {
                if (isItemAlreadyPresent(selectedItems[j].name!!, selectedItemsList)) {
                    /*val itemToRemove = selectedItems[j]
                    selectedItemsList.remove(itemToRemove)*/
                } else {
                    selectedItemsList.add(selectedItems[j])
                }
            }

        } else
            selectedItemsList.addAll(selectedItems)



        selectedItemsAdapter.notifyDataSetChanged()
    }

    fun isItemAlreadyPresent(
        nameToCheck: String,
        categoryListData: List<CategoryListData>
    ): Boolean {
        // Use the any() function to check if any item in the list has the same name
        return categoryListData.any { it.name == nameToCheck }
    }

    fun isIDMatch(
        id: String,
        categoryListData: List<CategoryListData>
    ): Boolean {
        // Use the any() function to check if any item in the list has the same name
        return categoryListData.any { it.Id == id }
    }

    fun selectCategoryById(id: String, categoryListData: List<CategoryListData>) {
        for (category in categoryListData) {
            if (category.Id == id) {
                category.isSelected = true
                break
            }
        }
    }

    private fun captureImageFromCamera() {
        ImagePicker.with(this).cameraOnly()
            .crop()
            .start(REQUEST_CAMERA)
    }

    private fun pickImageFromGallery() {
        ImagePicker.with(this).galleryOnly()
            .crop()
            .start(REQUEST_GALLERY)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (resultCode == RESULT_OK) {
            when (requestCode) {
                REQUEST_CAMERA, REQUEST_GALLERY -> {
                    val imageUri = data?.data
                    if (imageUri != null) {
                        val imageName = Utils.getFileNameFromUri(
                            this@BusinessAdditionalDetailActivity,
                            imageUri
                        )
                        if (imageName.isNotEmpty()) {
                            when (selectedImage) {
                                3 -> {
                                    binding.imgBusinessLogo.visibility = View.GONE
                                    binding.txtDragDrop3.visibility = View.GONE
                                    binding.txtBrowseFilesHere.visibility = View.GONE
                                    binding.fullimageIV.visibility = View.VISIBLE

                                }
                            }
                            FirebaseStorageManager(this@BusinessAdditionalDetailActivity,
                                object : OnFireStoreImageUploadingListener {
                                    override fun onSuccessListener(downloadUrl: String?) {
//                                        hideLoader()
                                        when (selectedImage) {
                                            2 -> {
                                                selectedVideoUrl = downloadUrl ?: ""
                                            }

                                            3 -> {
                                                hideLoader()
                                                val fileUriPath = imageUri.path
                                                selectedLogoUrl = downloadUrl ?: ""
                                                binding.fullimageIV.setImageURI(imageUri)
                                                arrPortfolio.add(
                                                    PortfolioData(
                                                        "",
                                                        imageName,
                                                        selectedPhotoUrl,
                                                        "3",
                                                        "3", fileUriPath
                                                    )
                                                )
                                            }
                                        }
                                        Log.d(
                                            TAG,
                                            "ImageUpload:::onSuccessListener: downloadUrl:::$downloadUrl"
                                        )
                                    }

                                    override fun onFailureListener(exceptionMessage: String?) {
                                        hideLoader()
                                        Log.d(
                                            TAG,
                                            "ImageUpload:::onFailureListener: exceptionMessage:::$exceptionMessage"
                                        )
                                    }

                                }).uploadBusinessImage(imageUri, imageName)
                            showLoader()
                        } else {
                            Log.e("Image Upload", "Invalid Image Name")
                        }
                    } else {
                        // Handle the case where data.data is null
                        Log.e("Image Upload", "Image Uri is null")
                    }
                }

                REQUEST_GALLERY_MULTIPLE -> {
                    val clipData = data?.clipData
                    if (clipData != null) {

                        for (i in 0 until clipData.itemCount) {
//                            var fileUriPath : String ?= ""
                            val imageUri = clipData.getItemAt(i).uri
                            val imageName = Utils.getFileNameFromUri(this, imageUri)
                            val fileUriPath = imageUri.path
//                            fileUriPath = getImagePathFromUri(imageUri)
//                            Log.d("PK_TAG", "onActivityResult: 1 : fileUriPath :: $fileUriPath")
                            if (selectedImageCount < 10) {

                                selectedImageUrls.add(imageUri.toString())
                                Log.d(
                                    TAG,
                                    "onActivityResult: 1 selectedImageUrls.size ::: ${selectedImageUrls.size}"
                                )

                                binding.addimgaesrecyclerview.visibility = View.VISIBLE

                                //recyclerView.layoutManager = LinearLayoutManager(this)
                                binding.addimgaesrecyclerview.adapter = imageAdapter
                                imageAdapter?.notifyDataSetChanged()

                                selectedImageCount++
                            } else {
                                val imageUrlToRemove = imageUri.toString()
                                selectedImageUrls.remove(imageUrlToRemove)
                            }
                            FirebaseStorageManager(this@BusinessAdditionalDetailActivity,
                                object : OnFireStoreImageUploadingListener {
                                    override fun onSuccessListener(downloadUrl: String?) {
                                        selectedPhotoUrl = downloadUrl ?: ""
//                                        Log.d("PK_TAG", "onActivityResult: 2 : fileUriPath :: $fileUriPath")
//                                        val file = File(URI(imageUri.toString()))
                                        arrPortfolio.add(
                                            PortfolioData(
                                                "",
                                                imageName,
                                                selectedPhotoUrl,
                                                "1",
                                                "1", fileUriPath
                                            )
                                        )
                                    }

                                    override fun onFailureListener(exceptionMessage: String?) {
                                        Log.d(
                                            TAG,
                                            "ImageUpload:::onFailureListener: exceptionMessage:::$exceptionMessage"
                                        )
                                    }

                                }).uploadBusinessImage(imageUri, imageName)
                        }
                    }
                }

                REQUEST_VIDEO -> {
                    if (data != null) {
                        val videoUri: Uri = data.data!!
                        if (videoUri != null) {
                            val videoName = Utils.getFileNameFromUri(
                                this@BusinessAdditionalDetailActivity,
                                videoUri
                            )
                            binding.fullvideoIV.visibility = View.VISIBLE
                            binding.closeIV.visibility = View.VISIBLE
                            binding.fullvideoIV.setVideoURI(videoUri)
                            binding.fullvideoIV.start()

                            FirebaseStorageManager(this@BusinessAdditionalDetailActivity,
                                object : OnFireStoreImageUploadingListener {
                                    override fun onSuccessListener(downloadUrl: String?) {
                                        selectedVideoUrl = downloadUrl ?: ""
                                        val fileUriPath = videoUri.path
                                        arrPortfolio.add(
                                            PortfolioData(
                                                "",
                                                videoName,
                                                selectedVideoUrl,
                                                "2",
                                                "2", fileUriPath
                                            )
                                        )
                                    }

                                    override fun onFailureListener(exceptionMessage: String?) {
                                        Log.d(
                                            TAG,
                                            "ImageUpload:::onFailureListener: exceptionMessage:::$exceptionMessage"
                                        )
                                    }

                                }).uploadBusinessImage(videoUri, videoName)

                            binding.fullvideoIV.setOnClickListener {
                                // Start the full-screen video playback
                                startFullScreenVideo(videoUri)
                            }

                            binding.closeIV.setOnClickListener {
                                binding.fullvideoIV.stopPlayback()
                                binding.fullvideoIV.visibility = View.GONE
                                binding.closeIV.visibility = View.GONE

                                val videoNameToRemove = videoName
                                arrPortfolio.removeAll { it.name == videoNameToRemove }
                            }
                        }
                    }
                }
            }
        }
    }

    private fun getImagePathFromUri(uri: Uri): String? {
        val projection = arrayOf(MediaStore.Images.Media.DATA)
        val cursor = contentResolver.query(uri, projection, null, null, null)

        cursor?.use {
            if (it.moveToFirst()) {
                val columnIndex = it.getColumnIndexOrThrow(MediaStore.Images.Media.DATA)
                return it.getString(columnIndex)
            }
        }

        return null
    }

    private fun getImagePathFromUri(context: Context, uri: Uri): String? {
        var imagePath: String? = null

        val projection = arrayOf(MediaStore.Images.Media.DATA)
        val cursor: Cursor? = context.contentResolver.query(uri, projection, null, null, null)

        cursor?.use {
            if (it.moveToFirst()) {
                val columnIndex = it.getColumnIndexOrThrow(MediaStore.Images.Media.DATA)
                imagePath = it.getString(columnIndex)
            }
        }

        return imagePath
    }

    private fun startFullScreenVideo(videoUri: Uri) {
        val intent =
            Intent(this@BusinessAdditionalDetailActivity, FullScreenVideoActivity::class.java)
        intent.putExtra("videoUri", videoUri.toString())
        startActivity(intent)
    }

    fun pickTime(flag: String) {
        val dialog = BottomSheetDialog(this)
        val view = layoutInflater.inflate(R.layout.item_bottom_time, null)
        val timePicker = view.findViewById<TimePicker>(R.id.timePicker)
        // Set 12-hour mode for the time picker
        timePicker.setIs24HourView(false)
        if (flag.equals("From")) {
            setTimePickerDefault(timePicker, 10, 0)
        } else {
            setTimePickerDefault(timePicker, 6, 0)
        }


        // Find the NumberPicker for minutes and set its displayed values
        val minutePicker = timePicker.findViewById<NumberPicker>(
            Resources.getSystem().getIdentifier("minute", "id", "android")
        )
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
                val selectedHour =
                    if (timePicker.hour > 12) timePicker.hour - 12 else timePicker.hour
                val selectedMinute = minutePicker.value // Use the custom minutePicker value
                val amPm = if (timePicker.hour >= 12) "PM" else "AM"

                // Format the selected time
                val hours = if (selectedHour < 10) "0$selectedHour" else selectedHour.toString()
                val min = if (selectedMinute < 10) "0$selectedMinute" else selectedMinute.toString()
                val msg = "$hours:$min $amPm"
                val correctMsg = "$hours:$min $amPm"
                val railwayHour =
                    if (amPm == "PM" && selectedHour < 12) 12 + selectedHour else selectedHour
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

    private fun changeTime(msg: String, correctMsg: String, railWayData: String) {
        viewModel.timeLiveData.postValue(time)
        viewModel.timeLiveData.observe(this) {
            if (it.equals("StartOne")) {
                val formattedMsg = msg.trim()
                binding.timePicker.text = formattedMsg
                railwayFormat1 = railWayData
            } else if (it.equals("EndOne")) {
                val formattedMsg = msg.trim()
                binding.timePickerTo.text = formattedMsg
                railwayFormat2 = railWayData
            }
            setSelectedTime()
        }
    }

    private fun setTimePickerDefault(timePicker: TimePicker, hour: Int, minute: Int) {
        // Check if the API level is 23 or above to use the appropriate method
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.M) {
            timePicker.hour = hour
            timePicker.minute = minute
        } else {
            // For API levels below 23
            timePicker.currentHour = hour
            timePicker.currentMinute = minute
        }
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
        if (edit) {
            currentBackgroundColor = Color.parseColor(binding.edtBrandcolor.text.trim().toString())
        }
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

    fun editBusinessData() {
        val UserId = sharedPrefManager.getPreference(KBConstants.USER_ID)
        val obj = JSONObject()
        obj.put("user_id", UserId)
        obj.put("business_type_id", listingId)
        obj.put("name", name)
        obj.put("email", email)
        obj.put("phone", phone)
        obj.put("website", website)
        obj.put("company_name", name)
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

        val categoryArray = JSONArray()
        for (i in 0 until selectedItemsList.size) {
            val category = JSONObject()
            category.put("id", selectedItemsList[i].Id)
            category.put("name", selectedItemsList[i].name)
            categoryArray.put(category)
        }

        val portfolioArray = JSONArray()
        for (i in 0 until arrPortfolio.size) {
            val portfolio = JSONObject()
            portfolio.put("_id", "")
            portfolio.put("name", arrPortfolio[i].name)
            portfolio.put("url", arrPortfolio[i].url)
            portfolio.put("order", arrPortfolio[i].order)
            portfolio.put("type", arrPortfolio[i].type)
            portfolio.put("file_path", arrPortfolio[i].filePath)
            portfolioArray.put(portfolio)
        }

        val linkedIn = JSONObject()
        linkedIn.put("_id", LinkedInid)
        linkedIn.put("name", "LinkedIn")
        linkedIn.put("url", binding.edtLinkedin.text.toString())
        linkedIn.put("order", "1")
        val facebook = JSONObject()
        facebook.put("_id", Facebookid)
        facebook.put("name", "Facebook")
        facebook.put("url", binding.edtFacebook.text.toString())
        facebook.put("order", "2")
        val twitter = JSONObject()
        twitter.put("_id", Twitterid)
        twitter.put("name", "Twitter")
        twitter.put("url", binding.edtTwitter.text.toString())
        twitter.put("order", "3")
        val instagram = JSONObject()
        instagram.put("_id", Instagramid)
        instagram.put("name", "Instagram")
        instagram.put("url", binding.edtTwitter.text.toString())
        instagram.put("order", "4")

        val socialMediaarray = JSONArray()
        socialMediaarray.put(linkedIn)
        socialMediaarray.put(facebook)
        socialMediaarray.put(twitter)
        socialMediaarray.put(instagram)
        obj.put("category", categoryArray)
        obj.put("portfolio", portfolioArray)
        obj.put("social_media_link", socialMediaarray)
        obj.put("operating_hours", createOperatingHoursJson(dayTimeDataList))
        val gsonParser = JsonParser()
        val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
        Log.d(TAG, "geteditBusinessidd: $_id")
        createViewModel.vieweditbusiness(_id, gsonObject)
    }

    fun setUpBusiness(obj: BusinessDetailData) {

        for ((name1, url) in obj.social) {
            if (name1.equals("LinkedIn")) {
                binding.edtLinkedin.setText(url)
            } else if (name1.equals("Facebook")) {
                binding.edtFacebook.setText(url)
            } else if (name1.equals("Twitter")) {
                binding.edtTwitter.setText(url)
            } else if (name1.equals("Instagram")) {
                binding.edtInstagram.setText(url)
            }
        }

        if (obj.brandColor != null && obj.brandColor != "") {
            binding.edtBrandcolor.setText(obj.brandColor)
        }
        if (obj.portfolio != null) {
            obj.portfolio.let {
                it.forEach {
                    binding.fullimageIV.visibility = View.VISIBLE
                    binding.fullimageIV.load(it.url)
                }
            }
        }

    }

    private fun showLoader() {
        // Implement your logic to show the loader here
        // For example, you can show a ProgressBar or a loading dialog
        binding.profileProgressBarTwo.visibility = View.VISIBLE
    }

    private fun hideLoader() {
        // Implement your logic to hide the loader here
        binding.profileProgressBarTwo.visibility = View.GONE
    }

    fun operatingHr() {
        // Your initial list of schedules
        dayTimeDataList = mutableListOf(
            DayTimeData("Monday", "10:00", "18:00", 1, 0),
            DayTimeData("Tuesday", "10:00", "18:00", 2, 0),
            DayTimeData("Wednesday", "10:00", "18:00", 3, 0),
            DayTimeData("Thursday", "10:00", "18:00", 4, 0),
            DayTimeData("Friday", "10:00", "18:00", 5, 0),
            DayTimeData("Saturday", "10:00", "18:00", 6, 0),
            DayTimeData("Sunday", "10:00", "18:00", 7, 0)
        )

        // Update time or availability for a particular day
        // updateSchedule(schedules, "Wednesday", "12:00", "18:00", 1)

        // Print the updated schedules
        dayTimeDataList.forEach { println(it) }
    }

    fun updateSchedule(
        schedules: MutableList<DayTimeData>,
        day: String,
        startTime: String,
        endTime: String
    ) {
        val scheduleToUpdate = schedules.find { it.day == day }
        if (scheduleToUpdate != null) {
            scheduleToUpdate.startTime = convert12HourTo24Hour(startTime)
            scheduleToUpdate.endTime = convert12HourTo24Hour(endTime)
            println("Time for $day updated." + dayTimeDataList.toString())
        } else {
            println("Schedule for $day not found.")
        }
    }

    fun updateScheduleAvailability(
        schedules: MutableList<DayTimeData>,
        day: String,
        isAvailable: Int
    ) {
        val scheduleToUpdate = schedules.find { it.day == day }
        if (scheduleToUpdate != null) {
            scheduleToUpdate.is_available = isAvailable
            println("Availability for $day updated.")
        } else {
            println("Schedule for $day not found.")
        }
    }

    fun convert12HourTo24Hour(time12Hour: String): String {
        val inputFormat = SimpleDateFormat("hh:mm a", Locale.getDefault())
        val outputFormat = SimpleDateFormat("HH:mm", Locale.getDefault())

        try {
            val date = inputFormat.parse(time12Hour)
            return outputFormat.format(date)
        } catch (e: ParseException) {
            e.printStackTrace()
        }

        return ""
    }
}