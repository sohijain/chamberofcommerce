package com.bitcot.chamberofcommerce.views

import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import android.graphics.Bitmap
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
import androidx.appcompat.app.AlertDialog
import androidx.core.graphics.drawable.toBitmap
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.CategoryListAdapter
import com.bitcot.chamberofcommerce.adapters.FavouritesListAdapter
import com.bitcot.chamberofcommerce.adapters.SearchResultsAdapter
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.databinding.ActivityFavouritesListBinding
import com.bitcot.chamberofcommerce.models.gson.Listing
import com.bitcot.chamberofcommerce.viewmodel.BusinessFavViewModel
import com.bitcot.chamberofcommerce.viewmodel.BusinessListingViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.google.gson.JsonParser
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import org.json.JSONObject
import java.io.File
import java.io.FileOutputStream
import java.io.OutputStream

class FavouritesListActivity : MyAppCompatActivity() {

    val binding by viewBinding(ActivityFavouritesListBinding::inflate)
    var filterSortByName : String = ""
    var filterByCategories: String = ""
    var adapters: FavouritesListAdapter? = null
    var adapter: CategoryListAdapter?= null
    var businessdetail: ArrayList<Listing> = ArrayList()

    val businessListingViewModel: BusinessListingViewModel by lazy {
        ViewModelProvider(this).get(BusinessListingViewModel::class.java)
    }

    val viewmodel: BusinessFavViewModel by lazy {
        ViewModelProvider(this).get(BusinessFavViewModel::class.java)
    }

    private var page : Int = 1
    private var arrBusinessList : ArrayList<Listing> ?= null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        initView()
        setUpLoader(businessListingViewModel)
        setUpLoader(viewmodel)

    }

    override fun initObservers() {

        businessListingViewModel.businessListingLiveData.observe(this) {
            if (it != null) {
                arrBusinessList?.addAll(it)
                arrBusinessList?.let { it1 -> adapters?.updateBusinessList(it1) }
            }
            businessdetail = it as ArrayList<Listing>
        }

        viewmodel.businessFavLiveData.observe(this,{

        })

    }

    override fun onErrorCalled(it: String?) {
//        showSnackbar(it)
    }

    fun initView(){

        adapters = FavouritesListAdapter(this,businessdetail)
        val layoutManager = GridLayoutManager(this@FavouritesListActivity, 2, GridLayoutManager.VERTICAL, false)
        binding.recentSearchRV.layoutManager = layoutManager
        binding.recentSearchRV.adapter = adapters

        binding.recentSearchRV.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)
                val lastVisibleItemPosition = layoutManager.findLastVisibleItemPosition()
                if (lastVisibleItemPosition == (arrBusinessList?.size?.minus(1) ?: 0)){
                    page += 1
                    val offset = (page-1)*20
                    businessListingViewModel.getBusinessListing(filterSortByName, filterByCategories, "0", offset)
                }
            }
        })
        businessListingViewModel.getBusinessListing(filterSortByName,filterByCategories,"1", 0)
        binding.header.tvTitle.text = "Favourites"
        binding.recentSearchRV.layoutManager = LinearLayoutManager(this,
            LinearLayoutManager.VERTICAL,false)

        adapters?.onConnected = { position, id, userId,qr,name ->
            val intent = Intent(this, BusinessDetailActivity::class.java)
            intent.putExtra("_id", id)
            intent.putExtra("userid", userId)
            intent.putExtra("qr_code",qr)
            intent.putExtra("name",name)
            Log.d(TAG, "businessdetailid: ${id}")
            startActivity(intent)
        }
        adapters?.onImage = {position, name, qr ->
            showPopup(this, name , qr)
        }

        adapters?.onDirection = { position, location ->
            val location = location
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


        adapters?.onCall = { position, phone ->
            val phoneNumber = phone
            if (!phoneNumber.isNullOrBlank()) {
                val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phoneNumber"))
                startActivity(intent)
            }
        }

        adapters?.onFav = { position , id ->
            val obj = JSONObject()
            val userId = sharedPrefManager.getPreference(KBConstants.USER_ID)
            obj.put("is_favorite", 0)
            obj.put("user_id",userId)
            val gsonParser = JsonParser()
            val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
            viewmodel.isFavourite(id,gsonObject)
            adapters?.removeAt(position)
            businessdetail.removeAt(position)
        }

        binding.ivFilter.setOnClickListener {
            if (binding.showfiltersCC.visibility == View.VISIBLE) {
                binding.showfiltersCC.visibility = View.GONE
                binding.ivFilter.setImageResource(R.drawable.filters)

            } else {
                binding.ivFilter.setImageResource(R.drawable.filterdown)
                binding.showfiltersCC.visibility = View.VISIBLE

            }
        }



        binding.sortbyTV.setOnClickListener {
            if (binding.sortbyCC.isVisible) {
                binding.sortbyCC.visibility = View.GONE
                binding.sortbyTV.setCompoundDrawablesWithIntrinsicBounds(
                    0,
                    0,
                    R.drawable.baseline_keyboard_arrow_down_24,
                    0
                )

            } else {
                binding.sortbyTV
                    .setCompoundDrawablesWithIntrinsicBounds(
                        0,
                        0,
                        R.drawable.baseline_keyboard_arrow_up_24,
                        0
                    )

                binding.sortbyCC.visibility = View.VISIBLE
            }
        }

        binding.categoriesTitleTV.setOnClickListener {
            if (binding.tagRV.isVisible){
                binding.tagRV.visibility = View.GONE

                binding.categoriesTitleTV.setCompoundDrawablesWithIntrinsicBounds(
                    0,
                    0,
                    R.drawable.baseline_keyboard_arrow_down_24,
                    0
                )

            } else {
                binding.categoriesTitleTV
                    .setCompoundDrawablesWithIntrinsicBounds(
                        0,
                        0,
                        R.drawable.baseline_keyboard_arrow_up_24,
                        0
                    )

                binding.tagRV.visibility = View.VISIBLE
            }

        }

        binding.alphabeticalAtoZTV.setOnClickListener {
            if (binding.alphabeticalAtoZTV.isChecked) {
                binding.alphabeticalZtoATV.isChecked = false
            }
        }

        binding.alphabeticalZtoATV.setOnClickListener {
            if (binding.alphabeticalZtoATV.isChecked) {
                binding.alphabeticalAtoZTV.isChecked = false
            }
        }

    }

    fun showPopup(context: Context, businessName: String, qrImageUrl: String) {
        val inflater = LayoutInflater.from(context)
        val popupView: View = inflater.inflate(R.layout.dialog_qr_code, null)

        val businessNameTextView: TextView = popupView.findViewById(R.id.bussinessNameTV)
        val imageView_qrcode: ImageView = popupView.findViewById(R.id.imageView_qrcode)
        val btnDownload: Button = popupView.findViewById(R.id.tv_referral)
        businessNameTextView.text = businessName
        // Load QR image using Coil library
        imageView_qrcode.load(qrImageUrl)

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

}