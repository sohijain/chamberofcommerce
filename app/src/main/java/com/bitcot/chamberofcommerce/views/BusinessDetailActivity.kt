package com.bitcot.chamberofcommerce.views

import android.annotation.SuppressLint
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.provider.MediaStore
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.graphics.drawable.DrawableCompat
import androidx.core.graphics.drawable.toBitmap
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import coil.load
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.AllReviewsListAdapter
import com.bitcot.chamberofcommerce.adapters.ImagesAdapter
import com.bitcot.chamberofcommerce.adapters.WokringHoursAdapter
import com.bitcot.chamberofcommerce.constants.Constants
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.constants.Utils
import com.bitcot.chamberofcommerce.databinding.ActivityBusinessDetailBinding
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.models.BusinessDetailData
import com.bitcot.chamberofcommerce.models.gson.Portfolio
import com.bitcot.chamberofcommerce.viewmodel.BusinessFavViewModel
import com.bitcot.chamberofcommerce.viewmodel.BusinessListingViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.bumptech.glide.Glide
import com.google.gson.JsonParser
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import org.json.JSONObject
import java.io.File
import java.io.FileOutputStream
import java.io.OutputStream
import java.text.ParseException


class BusinessDetailActivity() : MyAppCompatActivity() {
    lateinit var _id: String
    lateinit var userid : String
    lateinit var qr_code : String
    lateinit var name : String
    var businessList: ArrayList<Portfolio> = ArrayList()
    var isFav: Boolean = false
    var workingdaysadapter: WokringHoursAdapter? = null
    var imageslistadapter: ImagesAdapter? = null
    var reviewsadapter: AllReviewsListAdapter? = null
    var edit: Boolean = false

    val binding by viewBinding(ActivityBusinessDetailBinding::inflate)


    val viewModel: BusinessListingViewModel by lazy {
        ViewModelProvider(this).get(BusinessListingViewModel::class.java)
    }


    val viewmodel: BusinessFavViewModel by lazy {
        ViewModelProvider(this).get(BusinessFavViewModel::class.java)
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setUpLoading(viewModel)
        setUpLoading(viewmodel)
        edit = intent.getBooleanExtra("edit", false)
        _id = intent.getStringExtra("_id").toString()
        userid = intent.getStringExtra("userid").toString()
        qr_code = intent.getStringExtra("qr_code").toString()
        name = intent.getStringExtra("name").toString()
        Log.d(TAG, "businessdetailidddddd: ${_id}")
        initViews()

    }

    override fun initObservers() {
        viewModel.businessdetailLiveData.observe(this) {
            workingdaysadapter?.updatePublic(it.operatingHours)
            imageslistadapter?.updatePublic(it.portfolio)
            reviewsadapter?.updatePublic(it.review)
            if (it.review.size > 0) {
               binding.reviewsTV.visibility = View.VISIBLE
            } else {
                binding.reviewsTV.visibility = View.GONE
            }
            setUpDetals(it)

        }
        viewmodel.businessFavLiveData.observe(this, { favorite ->
            val isFavorite = favorite.isFavorite
            val toastMessage = if (isFavorite == 1) {
                "Add to favourite successfully"
            } else {
                "Remove from favourite successfully"
            }
            Toast.makeText(this, toastMessage, Toast.LENGTH_SHORT).show()
        })

    }

    override fun onErrorCalled(it: String?) {
        showSnackbar(it)
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "businessdetailidddddd:onresume:::::: ${_id}")
        viewModel.getBusinessdetail(_id)

    }

    val startEditBusinessForResult = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result: ActivityResult ->
        if (result.resultCode == Constants.RESULT_CODE_SUCCESSFULL_REFRESH) {
            initViews()
        }
    }

    fun initViews() {

        binding.downarrowIV.setOnClickListener {
            if (binding.workingdayslRV.isVisible) {
                binding.workingdayslRV.visibility = View.GONE
                binding.downarrowIV.setImageResource(R.drawable.baseline_keyboard_arrow_down_24)

            } else {
                binding.downarrowIV.setImageResource(R.drawable.baseline_keyboard_arrow_up_24)

                binding.workingdayslRV.visibility = View.VISIBLE
            }
        }

        imageslistadapter = ImagesAdapter(this)

        binding.businessDetailRV.adapter = imageslistadapter
        binding.businessDetailRV.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)

        reviewsadapter = AllReviewsListAdapter(this)

        binding.allReviewsRV.adapter = reviewsadapter
        binding.allReviewsRV.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)


        workingdaysadapter = WokringHoursAdapter(this)

        binding.workingdayslRV.adapter = workingdaysadapter
        binding.workingdayslRV.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        viewModel.getBusinessdetail(_id)

        binding.scanIV.setOnClickListener {
            showPopup(this)
        }

        val userId = sharedPrefManager.getPreference(KBConstants.USER_ID)
        Log.d(TAG, "business_Idddddd: ${userid}")
        if (userId == userid) {
            binding.view5.visibility = View.GONE
            binding.profile.visibility = View.GONE
        } else {
            binding.clickHereTv.setOnClickListener {
                Log.d(TAG, "rateraviewwbusinessiddd: $_id")
                val intent = Intent(this@BusinessDetailActivity, RateReviewActivity::class.java)
                intent.putExtra("_id", _id)
                intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                startActivity(intent)
            }
        }

        binding.shareIV.setOnClickListener {
            val shareIntent = Intent(Intent.ACTION_SEND)
            shareIntent.type = "text/plain"
            val chooser = Intent.createChooser(shareIntent, "Share via")
            if (shareIntent.resolveActivity(packageManager) != null) {
                startActivity(chooser)
            }
        }


            binding.likeIV.setOnClickListener {
                if (SharedPrefManager.getInstance(this)
                        .getBooleanPreference(Constants.IS_LOGIN)) {
                val obj = JSONObject()
                val userId = sharedPrefManager.getPreference(KBConstants.USER_ID)
                if (binding.likeIV.isChecked) {
                    obj.put("is_favorite", 1)
                } else {
                    obj.put("is_favorite", 0)
                }
                obj.put("user_id", userId)
                val gsonParser = JsonParser()
                val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
                viewmodel.isFavourite(_id, gsonObject)
            }else {
                    binding.likeIV.isChecked = false
                    // If the user is not logged in, prevent them from marking as a favorite
                        showOfferDialog(this)

        }
        }


    }

    private fun showOfferDialog(context: Context){
        val inflater = LayoutInflater.from(context)
        val popupView: View = inflater.inflate(R.layout.dilog_showeventdetail, null)
        val alertDialogBuilder = androidx.appcompat.app.AlertDialog.Builder(context)
        alertDialogBuilder.setView(popupView)
        val textdesc = popupView.findViewById<TextView>(R.id.txt_loginDetail)
        val btnCancel = popupView.findViewById<Button>(R.id.btn_cancel)
        val btnLogin = popupView.findViewById<Button>(R.id.btn_login)
        val alertDialog = alertDialogBuilder.create()

        textdesc.text = "You Have to login first to add favourite"
        btnCancel.setOnClickListener {
            alertDialog.dismiss()
        }
        btnLogin.setOnClickListener {
            val intent = Intent(this, SignInActivity::class.java)
            startActivity(intent)
        }
        alertDialog.show()
    }

    private fun showPopup(context: Context) {
        val inflater = LayoutInflater.from(context)
        val popupView: View = inflater.inflate(R.layout.dialog_qr_code, null)

        val businessNameTextView: TextView = popupView.findViewById(R.id.bussinessNameTV)
        val imageView_qrcode: ImageView = popupView.findViewById(R.id.imageView_qrcode)
        val btnDownload: Button = popupView.findViewById(R.id.tv_referral)

        businessNameTextView.text = name
        imageView_qrcode.load(qr_code)

        val alertDialogBuilder = AlertDialog.Builder(context)
        alertDialogBuilder.setView(popupView)
        val alertDialog = alertDialogBuilder.create()

        btnDownload.setOnClickListener {
            // Download and save the image to the gallery
            saveImageToGallery(context, imageView_qrcode.drawable.toBitmap(), "qr_image")
            Toast.makeText(context, "QR Image downloaded and saved to gallery", Toast.LENGTH_SHORT).show()
            alertDialog.dismiss()
        }
        alertDialog.show()
    }


    private fun saveImageToGallery(context: Context, bitmap: Bitmap, title: String) {
        GlobalScope.launch(Dispatchers.IO) {
            // Save image to external storage
            val wrapper = ContextWrapper(context)
            val directory = wrapper.getExternalFilesDir(Environment.DIRECTORY_PICTURES)
            val file = File(directory, "$title.jpg")

            try {
                val stream: OutputStream = FileOutputStream(file)
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream)
                stream.flush()
                stream.close()

                // Trigger MediaScanner to add the file to the media database
                MediaStore.Images.Media.insertImage(
                    context.contentResolver,
                    file.absolutePath,
                    title,
                    "Image saved from ImageView"
                )
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
    @SuppressLint("CheckResult")
    fun setUpDetals(obj: BusinessDetailData) {
        if (obj.name != null && obj.name != "") {
            binding.compTV.setText(obj.name)
        }
        if (obj.description != null && obj.description != "") {
            binding.aboutcompinfoTV.setText(obj.description)
        }
        Log.d(TAG, "detail_business :: aaaaaa")
        if (obj.portfolio.isEmpty()) {
                Glide.with(this)
                    .load(R.drawable.comp)
                    .placeholder(R.drawable.comp)
                    .error(R.drawable.comp)
                    .into(binding.compIV)
            }
         else {
              Glide.with(this)
                  .load(obj.portfolio.get(0).url)
                  .placeholder(R.drawable.placeholder)
                  .error(R.drawable.placeholder)
                  .into(binding.compIV)
        }

        Log.d(TAG, "setUpDetals isFavorite: ${obj.isFavorite}")


        binding.likeIV.isChecked = obj.isFavorite == 1

        if (obj.averageRating != null) {
            binding.rBar.rating = obj.averageRating!!.toFloat()
        } else {
            binding.rBar.rating = 0.0f
        }
        if (obj.location != null && obj.location != "") {
            binding.placeTV.text = obj.location
        }
        try {
            if (obj.operatingHours.isNotEmpty() && obj.operatingHours[0].start_time != null) {
                val startTime = Utils.convertTimeTo12HourFormat(obj.operatingHours[0].start_time?:"")
                val endTime = Utils.convertTimeTo12HourFormat(obj.operatingHours[0].end_time?:"")
                val startTimeWithAMPM = "$startTime AM"
                val endTimeWithAMPM = "$endTime PM"
                binding.timeTV.text = "$startTimeWithAMPM - $endTimeWithAMPM"
            } else {
                binding.timeTV.text = "Data not Available"
            }
        } catch (e: ParseException) {
            e.printStackTrace()
        }


        binding.phoneIV.setOnClickListener {
            val phoneNumber = obj.phone
            if (!phoneNumber.isNullOrBlank()) {
                val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phoneNumber"))
                startActivity(intent)
            }
        }

        binding.directionIV.setOnClickListener {
            val location = obj.location
            if (!location.isNullOrBlank()) {
                val encodedLocation = Uri.encode(location)
                val locationUri = Uri.parse("geo:0,0?q=$encodedLocation")
                val mapIntent = Intent(Intent.ACTION_VIEW, locationUri)
                mapIntent.setPackage("com.google.android.apps.maps")
                if (mapIntent.resolveActivity(packageManager) != null) {
                    startActivity(mapIntent)
                } else {
                    val mapUrl = "https://www.google.com/maps/search/?api=1&query=$encodedLocation"
                    val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse(mapUrl))
                    startActivity(webIntent)
                }
            }
        }

        binding.webIV.setOnClickListener {
            val websiteUrl = obj.website
            if (!websiteUrl.isNullOrBlank()) {
                try {
                    val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(websiteUrl))
                    startActivity(browserIntent)
                } catch (e: ActivityNotFoundException) {
                    // Handle the case where there is no browser installed on the device
                    Toast.makeText(this, "No browser found", Toast.LENGTH_SHORT).show()
                } catch (e: Exception) {
                    // Handle other exceptions
                    Toast.makeText(this, "An error occurred", Toast.LENGTH_SHORT).show()
                    e.printStackTrace()
                }
            } else {
                // Handle the case where the website URL is blank or null
                Toast.makeText(this, "Website URL is not available", Toast.LENGTH_SHORT).show()
            }
        }


        binding.emailIV.setOnClickListener {
            val recipientEmail = obj.email
            val subject = "Subject"
            val message = "Message"
            val emailIntent = Intent(Intent.ACTION_SENDTO)
            emailIntent.data = Uri.parse("mailto:$recipientEmail")
            emailIntent.putExtra(Intent.EXTRA_SUBJECT, subject)
            emailIntent.putExtra(Intent.EXTRA_TEXT, message)
            (emailIntent.resolveActivity(packageManager) != null)
            startActivity(emailIntent)
            startActivity(emailIntent)
        }

        if (edit) {
            binding.editBusinessIV.visibility = View.VISIBLE
            binding.editBusinessIV.setOnClickListener {
                val intent = Intent(this, CreateBuisnessActivity::class.java)
                intent.putExtra("edit", edit)
                intent.putExtra("_id", _id)
                startEditBusinessForResult.launch(intent)
            }
        }
        if (sharedPrefManager.getBooleanPreference(Constants.IS_LOGIN)){
            binding.profile.visibility = View.VISIBLE
        }
        else{
            binding.profile.visibility = View.GONE
            binding.reviews.visibility = View.VISIBLE
            binding.view6.visibility = View.GONE
        }

        if (!obj.brandColor?.equals("string")!!){
            var brandColor = ""
            if (!obj.brandColor?.contains("#")!!) {
                brandColor = "#" + obj.brandColor
            } else {
                brandColor = obj.brandColor ?:""
            }
            binding.compTV.setTextColor(Color.parseColor(brandColor))
            val unwrappedDrawable = AppCompatResources.getDrawable(this@BusinessDetailActivity, R.drawable.background_circle_dynamic_business_detail)
            val wrappedDrawable = DrawableCompat.wrap(unwrappedDrawable!!)
            DrawableCompat.setTint(wrappedDrawable, Color.parseColor(brandColor))
            binding.phoneIV.background = AppCompatResources.getDrawable(this@BusinessDetailActivity,R.drawable.background_circle_dynamic_business_detail)
            binding.emailIV.background = AppCompatResources.getDrawable(this@BusinessDetailActivity,R.drawable.background_circle_dynamic_business_detail)
            binding.directionIV.background = AppCompatResources.getDrawable(this@BusinessDetailActivity,R.drawable.background_circle_dynamic_business_detail)
            binding.webIV.background = AppCompatResources.getDrawable(this@BusinessDetailActivity,R.drawable.background_circle_dynamic_business_detail)
            binding.shareIV.background = AppCompatResources.getDrawable(this@BusinessDetailActivity,R.drawable.background_circle_dynamic_business_detail)
        }
    }
}
