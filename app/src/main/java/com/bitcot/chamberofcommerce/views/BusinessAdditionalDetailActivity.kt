package com.bitcot.chamberofcommerce.views


import android.app.AlertDialog
import android.app.TimePickerDialog
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.provider.MediaStore
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.widget.*
import androidx.appcompat.widget.AppCompatButton
import androidx.recyclerview.widget.LinearLayoutManager
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.ImagesAdapter
import com.bitcot.chamberofcommerce.adapters.SelectedItemsAdapter
import com.bitcot.chamberofcommerce.adapters.UploadImageAdapter
import com.bitcot.chamberofcommerce.databinding.ActivityBusinessAdditionalDetailBinding
import com.bitcot.chamberofcommerce.views.fragments.MultipleSelectionBottomSheet
import com.google.gson.JsonParser
import org.json.JSONObject
import java.util.Calendar


class BusinessAdditionalDetailActivity : AppCompatActivity(), MultipleSelectionBottomSheet.MultipleSelectionListener {

    private lateinit var selectedImages: MutableList<Bitmap>
    private lateinit var imagesAdapter: UploadImageAdapter

    private val REQUEST_CAMERA = 1
    private val REQUEST_GALLERY = 2
    private val SELECT_VIDEO_REQUEST = 100
    private var selectedImageBitmap: Bitmap? = null

    val binding by viewBinding(ActivityBusinessAdditionalDetailBinding::inflate)

    private lateinit var selectedItemsAdapter: SelectedItemsAdapter
    private val selectedItemsList = mutableListOf<String>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        selectedImages = mutableListOf()
        imagesAdapter = UploadImageAdapter(this, selectedImages as ArrayList<Bitmap>)
        initUI()
        initButtonListeners()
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


//        binding.edtBrandcolor.setOnClickListener {
//            showColorPicker()
//        }

        binding.timePicker.setOnClickListener {
            OnClickTime()
        }
        binding.timePickerTo.setOnClickListener {
            OnClickTime()
        }
        binding.btnSaveSubmit.setOnClickListener {
            showCreatedDialog()
        }

        binding.recyclerview.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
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

//
//        binding.edtBrandcolor.setOnClickListener {
//            ColorPickerDialog.newBuilder()
//                .setDialogType(ColorPickerDialog.TYPE_PRESETS)
//                .setDialogId(0)
//                .setPresets(resources.getIntArray(R.array.color_presets)) // Define your color presets in resources
//                .setOnColorSelectedListener(object : OnColorSelectedListener {
//                    override fun onColorSelected(dialogId: Int, color: Int) {
//                        // Set the selected color to the TextView
//                        binding.edtBrandcolor.setBackgroundColor(color)
//                    }
//                })
//                .show(this)
//        }


    }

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
        Log.i(application.javaClass.name,"selectedItems..."+selectedItems)
    }

    private fun initButtonListeners() {
        val buttons = listOf(
            binding.btnMon,
            binding.btnTue,
            binding.btnWed,
            binding.btnThur,
            binding.btnFri,
            binding.btnSat,
            binding.btnSun
        )
        var currentSelectedButton: AppCompatButton? = null

        for (button in buttons) {
            button.setOnClickListener {
                // Deselect the previously selected button
                currentSelectedButton?.setBackgroundColor(resources.getColor(R.color.white))
                currentSelectedButton?.setBackgroundResource(R.drawable.btn_days_background)

                // Set the background color of the clicked button to black
                button.setBackgroundColor(resources.getColor(R.color.grey))

                // Update the reference to the currently selected button
                currentSelectedButton = button
            }
        }
    }

    private fun initUI() {
        // Initialize the RecyclerView for selected images
        binding.addimgaesrecyclerview.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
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


}