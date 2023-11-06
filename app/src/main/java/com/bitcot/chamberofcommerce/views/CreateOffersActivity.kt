package com.bitcot.chamberofcommerce.views

import android.app.DatePickerDialog
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.DatePicker
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.lifecycle.ViewModelProvider
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.constants.Constants
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.constants.Utils
import com.bitcot.chamberofcommerce.databinding.ActivityCreateOffersBinding
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.viewmodel.BusinessMarketingViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.github.dhaval2404.imagepicker.ImagePicker
import com.google.gson.JsonParser
import org.json.JSONObject
import java.io.File
import java.net.URI
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class CreateOffersActivity : MyAppCompatActivity() {
    private val calendar = Calendar.getInstance()
    private val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    private val CAMERA_REQUEST = 1
    private val GALLERY_REQUEST = 2
    private var selectedImageBitmap: Bitmap? = null
    val binding by viewBinding(ActivityCreateOffersBinding::inflate)
    private var uploadedImageUrl: String? = ""
    private var uploadedImageUriPath: String? = ""

    private val businessMarketingViewModel: BusinessMarketingViewModel by lazy {
        ViewModelProvider(this)[BusinessMarketingViewModel::class.java]
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setUpLoader(businessMarketingViewModel)
        initViews()

        binding.txtExpirydate.setOnClickListener {
            showDatePickerDialog()
        }
        binding.btnSaveContinue.setOnClickListener {
            if (isValidate()) {
                val obj = JSONObject()

                val c: Date = Calendar.getInstance().time
                val df = SimpleDateFormat("dd/MM/YYYY", Locale.getDefault())
                val startDate = df.format(c)

                val businessId = sharedPrefManager.getPreference(KBConstants.BUSINESS_ID)
                val userId = sharedPrefManager.getPreference(KBConstants.USER_ID)
                obj.put("title", binding.edtOffertitle.text.toString().trim())
                obj.put("description", binding.edtDescription.text.toString().trim())
                obj.put("event_type", 0)
                obj.put("image", uploadedImageUrl)
                obj.put("start_date", startDate)
                obj.put("end_date", binding.txtExpirydate.text.toString().trim())
                obj.put("terms_and_conditions", binding.edtTermsconditions.text.toString())
                obj.put("promocode", binding.edtPromocode.text.toString())
                obj.put("user_id", userId)
                obj.put("business_id", businessId)
                obj.put("file_path", uploadedImageUriPath)
                val gsonParser = JsonParser()
                val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
                businessMarketingViewModel.createNewBusinessMarketing(gsonObject)
            }
        }
    }

    override fun initObservers() {
        businessMarketingViewModel.createNewBusinessMarketingLiveData.observe(this) {
            if (it != null) {
                Toast.makeText(this@CreateOffersActivity, "Business offer created successfully", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }

    override fun onErrorCalled(it: String?) {
    }

    fun initViews() {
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
        binding.headerLL.tvTitle.setText("Create Offers")

    }

    private fun openCamera() {
        // Create an Intent to capture a photo
        /*val cameraIntent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        startActivityForResult(cameraIntent, CAMERA_REQUEST)*/

        ImagePicker.with(this).cameraOnly()
            .crop()
            .start(CAMERA_REQUEST)
    }

    private fun openGallery() {
        // Create an Intent to pick an image from the gallery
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
                    val imageName = Utils.getFileNameFromUri(this@CreateOffersActivity, imageUri)
                    if (imageName.isNotEmpty()) {
                        selectedImageBitmap = photo
                        // You can set this photo in your ImageView or upload it as needed.
                        binding.fullimageIV.setImageURI(imageUri)
                        binding.fullimageIV.visibility = View.VISIBLE
                        binding.imgPortfolio.visibility = View.GONE
                        binding.txtDragDrop.visibility = View.GONE
                        binding.txtBrowseFile.visibility = View.INVISIBLE
                        FirebaseStorageManager(this@CreateOffersActivity,object : OnFireStoreImageUploadingListener {
                            override fun onSuccessListener(downloadUrl: String?) {
                                hideLoader()
                                uploadedImageUrl = downloadUrl
                                Log.d(TAG, "onSuccessListener: camera::::$uploadedImageUrl")
                            }

                            override fun onFailureListener(exceptionMessage: String?) {
                                hideLoader()
                                Log.d(
                                    TAG,
                                    "ImageUpload:::onFailureListener: exceptionMessage:::$exceptionMessage"
                                )
                            }

                        }).uploadBusinessOffersImage(imageUri, imageName)
                        showLoader()
                    }
                }
            } else if (requestCode == GALLERY_REQUEST) {
                // Photo was selected from the gallery, and you can handle the selected image here.
                val selectedImageUri = data?.data
                val file = File(URI(selectedImageUri.toString()))
                uploadedImageUriPath = file.absolutePath
                val resolver = contentResolver
                try {
                    // Load the selected image as a bitmap
                    val inputStream = resolver.openInputStream(selectedImageUri!!)
                    val selectedImage = BitmapFactory.decodeStream(inputStream)
                    val imageUri = data?.data
                    if (imageUri != null) {
                        val imageName = Utils.getFileNameFromUri(this@CreateOffersActivity, imageUri)
                        if (imageName.isNotEmpty()) {
                            selectedImageBitmap = selectedImage
                            // You can set this image in your ImageView or upload it as needed.
                            binding.fullimageIV.setImageBitmap(selectedImage)
                            binding.fullimageIV.visibility = View.VISIBLE
                            binding.imgPortfolio.visibility = View.GONE
                            binding.txtDragDrop.visibility = View.GONE
                            binding.txtBrowseFile.visibility = View.INVISIBLE
                            FirebaseStorageManager(this@CreateOffersActivity,object : OnFireStoreImageUploadingListener {
                                override fun onSuccessListener(downloadUrl: String?) {
                                    hideLoader()
                                    uploadedImageUrl = downloadUrl
                                    Log.d(TAG, "onSuccessListener: gallery::::$uploadedImageUrl")
                                }

                                override fun onFailureListener(exceptionMessage: String?) {
                                    hideLoader()
                                    Log.d(
                                        TAG,
                                        "ImageUpload:::onFailureListener: exceptionMessage:::$exceptionMessage"
                                    )
                                }

                            }).uploadBusinessOffersImage(imageUri, imageName)
                            showLoader()
                        }
                    }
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
        val dateTextView = findViewById<TextView>(R.id.txt_expirydate)
        dateTextView.text = dateFormat.format(calendar.time)
    }

    private fun isValidate(): Boolean {
        if (binding.edtOffertitle.text.toString().isEmpty()) {
            binding.offerTitleErrorTV.text = "Required"
            binding.offerTitleErrorTV.visibility = View.VISIBLE
            return false
        }else if (binding.edtDescription.text.toString().isEmpty()) {
            binding.descriptionErrorTV.text = "Required"
            binding.descriptionErrorTV.visibility = View.VISIBLE
            binding.offerTitleErrorTV.visibility = View.GONE
            return false
        } else if (binding.edtTermsconditions.text.toString().isEmpty()) {
            binding.termsConditionErrorTV.text = "Required"
            binding.termsConditionErrorTV.visibility = View.VISIBLE
            binding.descriptionErrorTV.visibility = View.GONE
            binding.offerTitleErrorTV.visibility = View.GONE
            return false
        }
        return true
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