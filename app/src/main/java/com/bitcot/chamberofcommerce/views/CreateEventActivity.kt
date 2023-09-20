package com.bitcot.chamberofcommerce.views

import android.app.DatePickerDialog
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.os.Bundle
import android.provider.MediaStore
import android.view.View
import android.widget.AdapterView
import android.widget.DatePicker
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.SpinnerEventAdapter
import com.bitcot.chamberofcommerce.databinding.ActivityCreateEventBinding
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class CreateEventActivity : MyAppCompatActivity() {
    private val calendar = Calendar.getInstance()
    private val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    private val CAMERA_REQUEST = 1
    private val GALLERY_REQUEST = 2

    val binding by viewBinding(ActivityCreateEventBinding::inflate)

    val listing =
        arrayOf(
            "Cultural and Arts Events","Recreational and Sporting Events","Educational and Workshops",
            "Community Service and Volunteering","Social and Networking Events","Health and Wellness Events",
            "Community Planning and Engagement","Women Welfare Event"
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
            isValidate()
        }
        val dateTextView = findViewById<TextView>(R.id.tv_frequency)
        dateTextView.text = dateTextView.hint
        binding.tvFrequency.setOnClickListener {
            showDatePickerDialog()
        }

    }

    override fun initObservers() {
        // Implement your observers if needed
    }

    override fun onErrorCalled(it: String?) {
        // Handle errors if needed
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
        binding.header.ivBack.setOnClickListener { finish() }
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
