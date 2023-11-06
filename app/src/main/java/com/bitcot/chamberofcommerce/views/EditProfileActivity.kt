package com.bitcot.chamberofcommerce.views

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.util.Log
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.lifecycle.ViewModelProvider
import coil.load
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.constants.Utils
import com.bitcot.chamberofcommerce.databinding.ActivityEditProfileBinding
import com.bitcot.chamberofcommerce.models.gson.GetUserData
import com.bitcot.chamberofcommerce.viewmodel.GetUserViewModel
import com.bitcot.chamberofcommerce.viewmodel.ProfileImageUriViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.github.dhaval2404.imagepicker.ImagePicker
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.storage.FirebaseStorage
import com.google.firebase.storage.StorageReference
import com.google.gson.JsonParser
import org.json.JSONObject
import java.io.File
import java.util.Date

class EditProfileActivity : MyAppCompatActivity() {


    var dialog: BottomSheetDialog? = null
    private val CAMERA_REQUEST = 1
    private val GALLERY_REQUEST = 2
    private var selectedImageBitmap: Bitmap? = null
    private var uploadedImageUrl: String? = ""
    private var uploadedImageUriPath: String? = ""


    val binding by viewBinding(ActivityEditProfileBinding::inflate)


    val viewModel: GetUserViewModel by lazy {
        ViewModelProvider(this).get(GetUserViewModel::class.java)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setUpLoader(viewModel)
        val UserId = sharedPrefManager.getPreference(KBConstants.USER_ID)
        if (UserId != null) {
            viewModel.getUser(UserId)
        }
        initViews()
    }

    override fun initObservers() {
        viewModel.updateUserLiveData.observe(this) {
            setUpDetals(it)
            showSnackbar("Profile Updated")
        }

        viewModel.getUserLiveData.observe(this) {
            setUpDetals(it)
        }
    }

    override fun onErrorCalled(it: String?) {
        showSnackbar(it)
    }

    fun initViews() {

        binding.cameraIV.setOnClickListener {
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


        binding.header.tvTitle.text = "Edit Profile"

        binding.btnSaveUpdate.setOnClickListener {
            setupData()
            val intent = Intent(this@EditProfileActivity, MainActivity::class.java)
            startActivity(intent)
        }

        binding.cancel.setOnClickListener() {
            finish()
        }
        binding.edtEmail.isEnabled = false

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

    fun setupData() {
        val obj = JSONObject()
        obj.put("first_name", binding.edtFirstname.text.toString())
        obj.put("last_name", binding.edtLastname.text.toString())
        obj.put("profile", uploadedImageUrl)
        obj.put("file_path", "")
        obj.put("latitude", "")
        obj.put("longitude", "binding.edtEmail.text.toString()")
        val gsonParser = JsonParser()
        val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
        val UserId = sharedPrefManager.getPreference(KBConstants.USER_ID)
        if (UserId != null) {
            viewModel.updateUser(UserId, gsonObject)
        }
    }

    fun setUpDetals(obj: GetUserData) {
        if (obj.first_name != null && obj.first_name != "") {
            binding.edtFirstname.setText(obj.first_name)
        }
        if (obj.last_name != null && obj.last_name != "") {
            binding.edtLastname.setText(obj.last_name)
        }
        if (obj.email != null && obj.email != "") {
            binding.edtEmail.setText(obj.email)
        }
        if (!obj.profile.isNullOrEmpty() && obj.profile != null && obj.profile!!.isNotEmpty()) {
            binding.profileIV.load(obj.profile)
        } else {
            binding.profileIV.load(R.drawable.imageprofile)
        }
    }


    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (resultCode == RESULT_OK) {
            if (requestCode == CAMERA_REQUEST) {
                val photo = data?.extras?.get("data") as Bitmap?
                val imageUri = data?.data
                if (imageUri != null) {
                    uploadedImageUriPath = imageUri.toString()
                    val imageName = Utils.getFileNameFromUri(this@EditProfileActivity, imageUri)
                    if (imageName.isNotEmpty()) {
                        selectedImageBitmap = photo
                        // You can set this photo in your ImageView or upload it as needed.
                        binding.profileIV.setImageBitmap(photo)
                        FirebaseStorageManager(this@EditProfileActivity,object : OnFireStoreImageUploadingListener {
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

                        }).uploadProfileImage(imageUri, imageName)

                        showLoader()
                    }
                }
            } else if (requestCode == GALLERY_REQUEST) {
                // Photo was selected from the gallery, and you can handle the selected image here.
                val selectedImageUri = data?.data
                uploadedImageUriPath = selectedImageUri.toString()
                val resolver = contentResolver
                try {
                    // Load the selected image as a bitmap
                    val inputStream = resolver.openInputStream(selectedImageUri!!)
                    val selectedImage = BitmapFactory.decodeStream(inputStream)
                    val imageUri = data?.data
                    if (imageUri != null) {
                        val imageName = Utils.getFileNameFromUri(this@EditProfileActivity, imageUri)
                        if (imageName.isNotEmpty()) {
                            selectedImageBitmap = selectedImage
                            // You can set this image in your ImageView or upload it as needed.
                            binding.profileIV.setImageBitmap(selectedImage)
                            FirebaseStorageManager(this@EditProfileActivity,object : OnFireStoreImageUploadingListener {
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

                            }).uploadProfileImage(imageUri, imageName)
                            showLoader()
                        }
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }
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