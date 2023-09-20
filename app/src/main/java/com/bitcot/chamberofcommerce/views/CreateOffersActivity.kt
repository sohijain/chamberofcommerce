package com.bitcot.chamberofcommerce.views

import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.app.DatePickerDialog
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.provider.MediaStore
import android.view.View
import android.widget.DatePicker
import androidx.appcompat.app.AlertDialog
import android.widget.TextView
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.databinding.ActivityCreateBuisnessBinding
import com.bitcot.chamberofcommerce.databinding.ActivityCreateOffersBinding
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class CreateOffersActivity : MyAppCompatActivity() {
    private val calendar = Calendar.getInstance()
    private val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    private val CAMERA_REQUEST = 1
    private val GALLERY_REQUEST = 2
    private var selectedImageBitmap: Bitmap? = null
    val binding by viewBinding(ActivityCreateOffersBinding::inflate)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        initViews()
        val dateTextView = findViewById<TextView>(R.id.tv_frequency)
        dateTextView.text = dateTextView.hint
        binding.txtExpirydate.setOnClickListener {
            showDatePickerDialog()
        }
        binding.btnSaveContinue.setOnClickListener {
            isValidate()
        }

    }

    override fun initObservers() {
        TODO("Not yet implemented")
    }

    override fun onErrorCalled(it: String?) {
        TODO("Not yet implemented")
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
        binding.headerLL.ivBack.setOnClickListener { finish() }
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
                binding.imgPortfolio.visibility = View.GONE
                binding.txtDragDrop.visibility = View.GONE
                binding.txtBrowseFile.visibility = View.INVISIBLE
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
                    binding.imgPortfolio.visibility = View.GONE
                    binding.txtDragDrop.visibility = View.GONE
                    binding.txtBrowseFile.visibility = View.INVISIBLE
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }
    }
    private fun showDatePickerDialog() {
        val dateSetListener = DatePickerDialog.OnDateSetListener { _: DatePicker, year: Int, monthOfYear: Int, dayOfMonth: Int ->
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
            binding.offerTitleErrorTV.text = "Field is required"
            binding.offerTitleErrorTV.visibility = View.VISIBLE
            return false
        } else if (!isValidName(binding.edtOffertitle.text.toString())) {
            binding.offerTitleErrorTV.text = "Invalid Field"
            binding.offerTitleErrorTV.visibility = View.VISIBLE
            return false
        } else if (binding.edtDescription.text.toString().isEmpty()) {
            binding.descriptionErrorTV.text = "Field is required"
            binding.descriptionErrorTV.visibility = View.VISIBLE
            binding.offerTitleErrorTV.visibility = View.GONE
            return false
        } else if (!isValidName(binding.edtDescription.text.toString())) {
            binding.descriptionErrorTV.text = "Invalid Field"
            binding.descriptionErrorTV.visibility = View.VISIBLE
            binding.offerTitleErrorTV.visibility = View.GONE
            return false
        } else if (binding.edtTermsconditions.text.toString().isEmpty()) {
            binding.termsConditionErrorTV.text = "Field is required"
            binding.termsConditionErrorTV.visibility = View.VISIBLE
            binding.descriptionErrorTV.visibility = View.GONE
            binding.offerTitleErrorTV.visibility = View.GONE
            return false
        } else if (!isValidName(binding.edtTermsconditions.text.toString())) {
            binding.termsConditionErrorTV.text = "Invalid Field"
            binding.termsConditionErrorTV.visibility = View.VISIBLE
            binding.descriptionErrorTV.visibility = View.GONE
            binding.offerTitleErrorTV.visibility = View.GONE
            return false
        }
        return true
    }

    private fun isValidName(name: String): Boolean {
        val regex = "^[A-Za-z\\s]{1,}[\\.]{0,1}[A-Za-z\\s]{0,}\$"
        return name.matches(Regex(regex))
    }


}