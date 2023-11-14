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
import androidx.appcompat.widget.SearchView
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
import com.bitcot.chamberofcommerce.models.gson.CategoryListData
import com.bitcot.chamberofcommerce.models.gson.Listing
import com.bitcot.chamberofcommerce.viewmodel.BusinessFavViewModel
import com.bitcot.chamberofcommerce.viewmodel.BusinessListingViewModel
import com.bitcot.chamberofcommerce.viewmodel.CategoryViewModel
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
    var isShowingAllItems = false
    var adapters: FavouritesListAdapter? = null
    var categoryadapter: CategoryListAdapter?= null
    var categorylist: ArrayList<CategoryListData> = ArrayList()
    var businessdetail: ArrayList<Listing> = ArrayList()

    val businessListingViewModel: BusinessListingViewModel by lazy {
        ViewModelProvider(this).get(BusinessListingViewModel::class.java)
    }

    val categoryListingViewModel: CategoryViewModel by lazy {
        ViewModelProvider(this).get(CategoryViewModel::class.java)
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

        viewmodel.businessFavLiveData.observe(this,{

        })

        categoryListingViewModel.categoryListLiveData.observe(this) {
            categoryadapter?.updateCategoryList(it)

        }


        businessListingViewModel.businessListingLiveData.observe(this) {
           if (it.isEmpty()){
               binding.noDataTextView.visibility = View.VISIBLE
               binding.recentSearchRV.visibility = View.GONE
           } else {
               binding.noDataTextView.visibility = View.GONE
               binding.recentSearchRV.visibility = View.VISIBLE
               adapters?.updateBusinessList(it)
               businessdetail = it as ArrayList<Listing>
           }
        }

    }

    override fun onErrorCalled(it: String?) {
//        showSnackbar(it)
    }

    fun initView(){

        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                businessListingViewModel.viewfavsearch("1",query!!)
                binding.recentSearchTV.visibility = View.VISIBLE
                setUpLoader(businessListingViewModel)
                adapters?.getFilter()?.filter(query)
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                Log.d(TAG, "onQueryTextChange: $newText")
                adapters?.getFilter()?.filter(newText)
                adapters?.notifyDataSetChanged()
                return true
            }
        })

        binding.searchicon.setOnClickListener {
            val query = binding.searchView.query.toString()
            businessListingViewModel.viewfavsearch("1",query)
            binding.recentSearchTV.visibility = View.VISIBLE
            setUpLoader(businessListingViewModel)
            adapters?.getFilter()?.filter(query)
        }


        categoryadapter = CategoryListAdapter(this, categorylist)
        binding.tagRV.adapter = categoryadapter
        binding.tagRV.apply {
            layoutManager = GridLayoutManager(this@FavouritesListActivity, 3)
        }
        categoryadapter?.onConnected = { position, id ->
            filterByCategories = id
            businessListingViewModel.getBusinessListing(
                filterSortByName,
                filterByCategories,
                "1",
                0
            )
            intent.putExtra("category_id", id)
        }
        categoryListingViewModel.getCategoryList()


        binding.seeMoreTV.setOnClickListener {
            if (isShowingAllItems) {
                categoryadapter!!.showOnlySixItems()
                binding.seeMoreTV.text = "See More"
            } else {
                categoryadapter!!.showAllItems()
                binding.seeMoreTV.text = "Show Less"
            }
            isShowingAllItems = !isShowingAllItems
        }

        adapters = FavouritesListAdapter(this,businessdetail)
        val layoutManager = GridLayoutManager(this@FavouritesListActivity, 2, GridLayoutManager.VERTICAL, false)
        binding.recentSearchRV.layoutManager = layoutManager
        binding.recentSearchRV.adapter = adapters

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
            if (!binding.alphabeticalAtoZTV.isChecked) {
                return@setOnClickListener
            }
            binding.alphabeticalZtoATV.isChecked = false
            businessListingViewModel.getBusinessListing("desc", filterByCategories, "1", 0)
        }

        binding.alphabeticalZtoATV.setOnClickListener {
            if (!binding.alphabeticalZtoATV.isChecked) {
                return@setOnClickListener
            }
            binding.alphabeticalAtoZTV.isChecked = false
            businessListingViewModel.getBusinessListing("asc", filterByCategories, "1", 0)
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