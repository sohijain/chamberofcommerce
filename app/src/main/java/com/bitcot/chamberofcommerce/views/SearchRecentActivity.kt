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
import com.bitcot.chamberofcommerce.adapters.SearchResultsAdapter
import com.bitcot.chamberofcommerce.constants.Constants
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.databinding.ActivitySearchRecentBinding
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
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

class SearchRecentActivity : MyAppCompatActivity() {
    lateinit var listingId: String
    var filterSortByName: String = ""
    var filterByCategories: String = ""
    var isFavorite: String = ""
    var isShowingAllItems = false


    val binding by viewBinding(ActivitySearchRecentBinding::inflate)

    val businessListingViewModel: BusinessListingViewModel by lazy {
        ViewModelProvider(this).get(BusinessListingViewModel::class.java)
    }

    val categoryListingViewModel: CategoryViewModel by lazy {
        ViewModelProvider(this).get(CategoryViewModel::class.java)
    }

    val viewmodel: BusinessFavViewModel by lazy {
        ViewModelProvider(this).get(BusinessFavViewModel::class.java)
    }


    var categoryadapter: CategoryListAdapter? = null

    var businessdetail: ArrayList<Listing> = ArrayList()
    var categorylist: ArrayList<CategoryListData> = ArrayList()
    var businessListAdapter: SearchResultsAdapter? = null

    private var page: Int = 1
    private var arrBusinessList: ArrayList<Listing>? = ArrayList()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setUpLoader(businessListingViewModel)
        setUpLoader(viewmodel)
        initViews()
        listingId = intent.getStringExtra(KBConstants.BUSINESS_TYPE_LISTING).toString()

        //businessListingViewModel.getBusinessListing(filterSortByName,filterByCategories,isFavorite, 0)
    }

    override fun onResume() {
        super.onResume()
        businessListingViewModel.getBusinessListing(
            filterSortByName,
            filterByCategories,
            isFavorite,
            0
        )
    }

    override fun initObservers() {

        businessListingViewModel.businessListingLiveData.observe(this) {
            businessListAdapter?.updateBusinessList(it)
            businessdetail = it as ArrayList<Listing>
        }

        categoryListingViewModel.categoryListLiveData.observe(this) {
            categoryadapter?.updateCategoryList(it)

        }

        viewmodel.businessFavLiveData.observe(this) {

        }
    }

    override fun onErrorCalled(it: String?) {
//        showSnackbar(it)
    }

    fun initViews() {
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                businessListingViewModel.viewsearch(query!!)
                binding.recentSearchTV.visibility = View.VISIBLE
                setUpLoader(businessListingViewModel)
                businessListAdapter?.getFilter()?.filter(query)
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                Log.d(TAG, "onQueryTextChange: $newText")
                businessListAdapter?.getFilter()?.filter(newText)
                businessListAdapter?.notifyDataSetChanged()
                return true
            }
        })
        binding.searchicon.setOnClickListener {
            val query = binding.searchView.query.toString()
            businessListingViewModel.viewsearch(query)
            binding.recentSearchTV.visibility = View.VISIBLE
            setUpLoader(businessListingViewModel)
            businessListAdapter?.getFilter()?.filter(query)
        }

        categoryadapter = CategoryListAdapter(this, categorylist)
        binding.tagRV.adapter = categoryadapter
        binding.tagRV.apply {
            layoutManager = GridLayoutManager(this@SearchRecentActivity, 3)
        }
        categoryadapter?.onConnected = { position, id ->
            filterByCategories = id
            businessListingViewModel.getBusinessListing(
                filterSortByName,
                filterByCategories,
                isFavorite,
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


        binding.header.ivFav.visibility = View.VISIBLE

        businessListAdapter = SearchResultsAdapter(this, businessdetail)
        binding.recentSearchRV.adapter = businessListAdapter
        val layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        binding.recentSearchRV.layoutManager = layoutManager
        binding.recentSearchRV.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)
                if (!binding.recentSearchRV.canScrollVertically(1)) {
                    businessListingViewModel.getBusinessListing(
                        filterSortByName,
                        filterByCategories,
                        isFavorite,
                        0
                    )
                }
            }
        })

/*
        binding.recentSearchRV.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)
                val lastVisibleItemPosition = layoutManager.findLastVisibleItemPosition()
                if (lastVisibleItemPosition == (arrBusinessList?.size?.minus(1) ?: 0)) {
                    page += 1
                    val offset = (page - 1) * 20
                    businessListingViewModel.getBusinessListing(
                        filterSortByName,
                        filterByCategories,
                        "0",
                        offset
                    )
                }
            }
        })
*/


        businessListAdapter?.onConnected = { position, id, userId, qr, name ->
            val intent = Intent(this, BusinessDetailActivity::class.java)
            intent.putExtra("_id", id)
            intent.putExtra("userid", userId)
            intent.putExtra("qr_code", qr)
            intent.putExtra("name", name)
            Log.d(TAG, "businessdetailid: ${id}")
            startActivity(intent)
        }
        businessListAdapter?.onFav = { position, id ->
            val obj = JSONObject()
            val userId = sharedPrefManager.getPreference(KBConstants.USER_ID)
            val businessId: String? = sharedPrefManager.getPreference(KBConstants.BUSINESS_ID)
            obj.put("is_favorite", position)
            obj.put("user_id", userId)
            val gsonParser = JsonParser()
            val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
            viewmodel.isFavourite(businessId ?: "", gsonObject)
        }
        businessListAdapter?.onImage = { position, name, qr ->
            showPopup(this, name, qr)
        }
        businessListAdapter?.onDirection = { position, location ->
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

        businessListAdapter?.onCall = { position, phone ->
            val phoneNumber = phone
            if (!phoneNumber.isNullOrBlank()) {
                val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phoneNumber"))
                startActivity(intent)
            }
        }

        if (this.let {
                SharedPrefManager.getInstance(it).getBooleanPreference(Constants.IS_LOGIN)
            }) {
            binding.header.ivFav.visibility = View.VISIBLE
            binding.header.ivFav.setImageResource(R.drawable.baseline_detail_two_favorite_24)

        } else {
            binding.header.ivFav.visibility = View.VISIBLE
            binding.header.ivFav.setImageResource(R.drawable.baseline_detail_favorite_24)
        }


        binding.header.ivFav.setOnClickListener {
            if (this.let {
                    SharedPrefManager.getInstance(it).getBooleanPreference(Constants.IS_LOGIN)
                })
            {
                val intent = Intent(this, FavouritesListActivity::class.java)
                startActivity(intent)
            } else {
                showFavouriteListDialog(this)
            }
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


        binding.recentSearchTV.setOnClickListener {
            binding.showfiltersCC.visibility = View.VISIBLE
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
            if (binding.tagRV.isVisible) {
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
            businessListingViewModel.getBusinessListing("desc", filterByCategories, isFavorite, 0)
        }

        binding.alphabeticalZtoATV.setOnClickListener {
            if (!binding.alphabeticalZtoATV.isChecked) {
                return@setOnClickListener
            }
            binding.alphabeticalAtoZTV.isChecked = false
            businessListingViewModel.getBusinessListing("asc", filterByCategories, isFavorite, 0)
        }
    }

    fun showPopup(context: Context, businessName: String, qrImageUrl: String) {
        val inflater = LayoutInflater.from(context)
        val popupView: View = inflater.inflate(R.layout.dialog_qr_code, null)

        val businessNameTextView: TextView = popupView.findViewById(R.id.bussinessNameTV)
        val imageView_qrcode: ImageView = popupView.findViewById(R.id.imageView_qrcode)
        val btnDownload: Button = popupView.findViewById(R.id.tv_referral)

        businessNameTextView.text = businessName
        imageView_qrcode.load(qrImageUrl)


        val alertDialogBuilder = AlertDialog.Builder(context)
        alertDialogBuilder.setView(popupView)

        val alertDialog = alertDialogBuilder.create()

        btnDownload.setOnClickListener {
            // Download and save the image to the gallery
            saveImageToGallery(context, imageView_qrcode.drawable.toBitmap(), "qr_image")
            Toast.makeText(context, "QR Image downloaded and saved to gallery", Toast.LENGTH_SHORT)
                .show()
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
    private fun showFavouriteListDialog(context: Context){
        val inflater = LayoutInflater.from(context)
        val popupView: View = inflater.inflate(R.layout.dialog_favouritelist, null)
        val alertDialogBuilder = AlertDialog.Builder(context)
        alertDialogBuilder.setView(popupView)
        val btnCancel = popupView.findViewById<Button>(R.id.btn_cancel)
        val btnLogin = popupView.findViewById<Button>(R.id.btn_login)
        val alertDialog = alertDialogBuilder.create()

        btnCancel.setOnClickListener {
            alertDialog.dismiss()
        }
        btnLogin.setOnClickListener {
            val intent = Intent(this,SignInActivity::class.java)
            startActivity(intent)
        }
        alertDialog.show()
    }
}