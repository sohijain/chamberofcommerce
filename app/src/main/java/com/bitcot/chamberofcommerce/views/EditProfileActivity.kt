package com.bitcot.chamberofcommerce.views

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.widget.TextView
import androidx.lifecycle.ViewModelProvider
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.constants.KBConstants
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
    private val REQUEST_CAMERA = 1001
    private val REQUEST_GALLERY = 1002

    private lateinit var auth : FirebaseAuth
    private lateinit var databaseReference : FirebaseDatabase
    private lateinit var storageReference : FirebaseStorage
    private lateinit var imageUri : Uri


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
        viewModel.updateUserLiveData.observe(this, {
            setUpDetals(it)
            showSnackbar("Profile Updated")
        })

        viewModel.getUserLiveData.observe(this, {
            setUpDetals(it)
        })
    }

    override fun onErrorCalled(it: String?) {
        showSnackbar(it)
    }

    fun initViews() {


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

        databaseReference = FirebaseDatabase.getInstance()
        storageReference = FirebaseStorage.getInstance()
        binding.cameraIV.setOnClickListener {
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
            }
        }
    }

    fun setupData() {
        val obj = JSONObject()
        obj.put("first_name", binding.edtFirstname.text.toString())
        obj.put("last_name", binding.edtLastname.text.toString())
        obj.put("email", binding.edtEmail.text.toString())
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

    private fun uploadData(){
        val reference = storageReference.reference.child("Profile").child(Date().time.toString())
        reference.putFile(imageUri).addOnCompleteListener {
            if (it.isSuccessful){
                reference.downloadUrl.addOnSuccessListener { task ->
                    uploadInfo(task.toString())
                }
            }
        }
    }

    private fun uploadInfo(imgUrl: String) {
//        val user = ProfileImageUriViewModel

    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (resultCode == RESULT_OK) {
            when (requestCode) {
                REQUEST_CAMERA -> {
                    binding.profileIV.setImageURI(data!!.data)
                    val f = File(data.data.toString())
                    val imageName: String = f.name
                    FirebaseStorageManagerProfile().profileImage(this, data.data!!, imageName)
                }

                REQUEST_GALLERY -> {
                    binding.profileIV.setImageURI(data!!.data)
                    val f = File(data.data.toString())
                    val imageName: String = f.name
                    FirebaseStorageManagerProfile().profileImage(this, data.data!!, imageName)

                }
            }
        }
    }


}