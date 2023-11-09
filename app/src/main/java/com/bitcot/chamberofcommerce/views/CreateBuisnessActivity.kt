package com.bitcot.chamberofcommerce.views

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.AdapterView
import androidx.activity.result.ActivityResult
import androidx.activity.result.ActivityResultCallback
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.constants.KBConstants
import com.bitcot.chamberofcommerce.databinding.ActivityCreateBuisnessBinding
import com.bitcot.chamberofcommerce.helpers.COCLog
import com.bitcot.chamberofcommerce.models.BusinessDetailData
import com.bitcot.chamberofcommerce.models.gson.BusinessTypeListData
import com.bitcot.chamberofcommerce.viewmodel.BusinessListingViewModel
import com.bitcot.chamberofcommerce.viewmodel.BusinessViewModel
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity
import com.google.android.libraries.places.api.model.AutocompleteSessionToken
import com.google.android.libraries.places.api.model.Place
import com.google.android.libraries.places.widget.Autocomplete
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode


class CreateBuisnessActivity : MyAppCompatActivity() {

    private var selectedIndex: Int? = 0
    private var location: String = ""
    lateinit var _id: String
    private lateinit var autocompleteSessionToken: AutocompleteSessionToken
    private var selectedLat: Double? = 0.0
    private var selectedLng: Double? = 0.0
    private var selectedCity: String? = ""
    private var selectedZipCOde: String? = ""
    private var selectedCountry: String? = ""
    var edit: Boolean = false

    val binding by viewBinding(ActivityCreateBuisnessBinding::inflate)
    var selectedItemId: String = "";

    private val createViewModel: BusinessViewModel by lazy {
        ViewModelProvider(this)[BusinessViewModel::class.java]
    }

    val businessdetail: BusinessListingViewModel by lazy {
        ViewModelProvider(this).get(BusinessListingViewModel::class.java)
    }
    private var businessDetailData : BusinessDetailData ?= null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setUpLoader(createViewModel)
        setUpLoader(businessdetail)

        _id = intent.getStringExtra("_id").toString()
        edit = intent.getBooleanExtra("edit", false)

        autocompleteSessionToken = AutocompleteSessionToken.newInstance()
        initViews()

    }

    var listingArrayList: ArrayList<BusinessTypeListData>? = null
    override fun initObservers() {
        createViewModel.BusniessTypeListLiveData.observe(this) {
            listingArrayList = it
            val customDropDownAdapter = CustomDropDownAdapter(this, listingArrayList!!)
            //

            /*  val adapter = SpinnerListAdapter(this,android.R.layout.simple_spinner_item, it)
              adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) */// Set the dropdown item layout
            binding.spinnerTypeListing.adapter = customDropDownAdapter
            binding.spinnerTypeListing.onItemSelectedListener =
                object : AdapterView.OnItemSelectedListener {
                    override fun onItemSelected(
                        parent: AdapterView<*>?,
                        view: View?,
                        position: Int,
                        id: Long
                    ) {
                        if (position == 0) {
                            val selectedItem = it[position]
                            selectedItemId =
                                selectedItem._id.toString() // Replace '_id' with the actual property name if needed
                        }

                        // Now, 'selectedItemId' contains the ID of the selected item.
                        // You can use it as needed.
                    }
                    override fun onNothingSelected(parent: AdapterView<*>?) {
                        // This method is called when nothing is selected. You can handle this case as needed.
                    }
                }
            Log.d(TAG, "businessTypeNameeee : $selectedItemId")

            if (selectedItemId != "") {
                showSelectedList()
            }
        }

        businessdetail.businessdetailLiveData.observe(this) {
            setUpBusiness(it)
            businessDetailData = it
        }

    }
    override fun onErrorCalled(it: String?) {

    }
    fun initViews() {
        createViewModel.getBusniessTypeLIst()

        /*val adapter = SpinnerListAdapter(this, R.layout.spinner_typelisting, businessTYpeList)
        adapter.setDropDownViewResource(R.layout.spinner_typelisting) // Set the dropdown item layout
        spinner.adapter = adapter*/


        binding.headerLL.tvTitle.setText("Create a Business")


        binding.btnSubmit.setOnClickListener {
            if (!isValidate()) {

                intent = Intent(this, BusinessAdditionalDetailActivity::class.java)
                intent.putExtra("_id", _id)
                intent.putExtra("edit", edit)
                intent.putExtra(KBConstants.BUSINESS_NAME, binding.edtBusinessName.text.toString())
                intent.putExtra(
                    KBConstants.BUSINESS_DESCRIPTION,
                    binding.edtBusinessDescription.text.toString()
                )
                intent.putExtra(
                    KBConstants.BUSINESS_EMAIL,
                    binding.edtBusinessEmail.text.toString()
                )
                intent.putExtra(
                    KBConstants.BUSINESS_PHONENUMBER,
                    binding.edtBusinessPhone.text.toString()
                )
                intent.putExtra(
                    KBConstants.BUSINESS_WEBSITE,
                    binding.edtBusinessWebsite.text.toString()
                )
                intent.putExtra(KBConstants.BUSINESS_TYPE_LISTING, selectedItemId)
                intent.putExtra(KBConstants.BUSINESS_LOCATION, binding.edtLocations.text.toString())
                intent.putExtra("latitude", selectedLat)
                intent.putExtra("longitude", selectedLng)
                intent.putExtra("city", selectedCity)
                intent.putExtra("zipcode", selectedZipCOde)
                intent.putExtra("country", selectedCountry)
                intent.putExtra("allData", businessDetailData)
                startActivity(intent)
            }
        }

        binding.headerLL.ivBack.setOnClickListener { finish() }
        binding.headerLL.ivBack.visibility = View.GONE

        binding.edtLocations.setOnClickListener {
            createViewModel.setLocation()
            startAutocompleteIntent((getString(R.string.location)))
        }

        if (edit) {
            businessdetail.getBusinessdetail(_id)
            binding.headerLL.tvTitle.text = "Edit Business"
        }
    }

    private fun isValidate(): Boolean {

        if (selectedItemId == "") {
            binding.tvBusinessTypeRequired.visibility = View.VISIBLE
            return false
        } else if (binding.edtBusinessName.text.toString().isEmpty()) {
            binding.tvBusinessTypeRequired.visibility = View.GONE
            binding.tvBusinessNameRequired.visibility = View.VISIBLE
            return false
        } else if (binding.edtBusinessDescription.text.toString().isEmpty()) {
            binding.tvBusinessTypeRequired.visibility = View.GONE
            binding.tvBusinessNameRequired.visibility = View.GONE
            binding.tvBusinessDescriptionRequired.visibility = View.VISIBLE
            return false
        } else if (binding.edtBusinessEmail.text.toString().isEmpty()) {
            binding.tvBusinessTypeRequired.visibility = View.GONE
            binding.tvBusinessNameRequired.visibility = View.GONE
            binding.tvBusinessDescriptionRequired.visibility = View.GONE
            binding.tvBusinessEmailRequired.visibility = View.VISIBLE
            return false
        } else if (binding.edtBusinessPhone.text.toString().isEmpty()) {
            binding.tvBusinessTypeRequired.visibility = View.GONE
            binding.tvBusinessNameRequired.visibility = View.GONE
            binding.tvBusinessDescriptionRequired.visibility = View.GONE
            binding.tvBusinessEmailRequired.visibility = View.GONE
            binding.tvBusinessPhoneRequired.visibility = View.VISIBLE
            return false
        } else if (binding.edtLocations.text.toString().isEmpty()) {
            binding.tvBusinessTypeRequired.visibility = View.GONE
            binding.tvBusinessNameRequired.visibility = View.GONE
            binding.tvBusinessDescriptionRequired.visibility = View.GONE
            binding.tvBusinessEmailRequired.visibility = View.GONE
            binding.tvBusinessPhoneRequired.visibility = View.GONE
            binding.tvBusinessLocationRequired.visibility = View.VISIBLE
            return false
        } else if (binding.edtBusinessWebsite.text.toString().isEmpty()) {
            binding.tvBusinessTypeRequired.visibility = View.GONE
            binding.tvBusinessNameRequired.visibility = View.GONE
            binding.tvBusinessDescriptionRequired.visibility = View.GONE
            binding.tvBusinessEmailRequired.visibility = View.GONE
            binding.tvBusinessPhoneRequired.visibility = View.GONE
            binding.tvBusinessLocationRequired.visibility = View.GONE
            binding.tvBusinessWebsiteRequired.visibility = View.VISIBLE
            return false
        }

        return true
    }

    private fun startAutocompleteIntent(location: String) {
        val fields = listOf(
            Place.Field.ID,
            Place.Field.NAME,
            Place.Field.ADDRESS,
            Place.Field.ADDRESS_COMPONENTS,
            Place.Field.LAT_LNG
        )
        this.location = location

        val intent =
            Autocomplete.IntentBuilder(AutocompleteActivityMode.FULLSCREEN, fields).build(this)
        startAutocomplete.launch(intent)
    }

    private val startAutocomplete: ActivityResultLauncher<Intent> = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult(),
        (ActivityResultCallback<ActivityResult> { result: ActivityResult ->
            val status = Autocomplete.getStatusFromIntent(result.data)
            COCLog.e(TAG, status.toString())
            if (result.getResultCode() === RESULT_OK) {
                val intent: Intent? = result.data
                if (intent != null) {

                    val place = Autocomplete.getPlaceFromIntent(intent)
                    setLocationName(place.address)
                    val locationName = place.address
                    val city = place.name
                    val zipcode = if (place.addressComponents?.asList()
                            ?.any { it.types.contains("postal_code") } == true
                    ) {
                        place.addressComponents?.asList()
                            ?.find { it.types.contains("postal_code") }?.name ?: ""
                    } else {
                        ""
                    }

                    val country = if (place.addressComponents?.asList()
                            ?.any { it.types.contains("country") } == true
                    ) {
                        place.addressComponents?.asList()
                            ?.find { it.types.contains("country") }?.name ?: ""
                    } else {
                        ""

                    }

                    val latitude = place.latLng?.latitude ?: 0.0
                    val longitude = place.latLng?.longitude ?: 0.0

                    selectedLat = latitude
                    selectedLng = longitude
                    selectedCity = city
                    selectedZipCOde = zipcode
                    selectedCountry = country

                    intent.putExtra("locationName", locationName)
                    intent.putExtra("city", city)
                    intent.putExtra("zipcode", zipcode)
                    intent.putExtra("country", country)
                    intent.putExtra("latitude", latitude)
                    intent.putExtra("longitude", longitude)

                    // Write a method to read the address components from the Place
                    // and populate the form with the address components
                    COCLog.d(TAG, "Place: " + place.address)
                    Log.d(TAG, "Place: " + place.toString())


                }
            } else if (result.getResultCode() === RESULT_CANCELED) {
                // The user canceled the operation.

                COCLog.i(TAG, "User canceled autocomplete")
            }

        } as ActivityResultCallback<ActivityResult>?)!!


    )

    private fun setLocationName(name: String?) {
        createViewModel.locationName.postValue(location)
        createViewModel.locationName.observe(this, Observer {
            if (it == getString(R.string.location)) {
                binding.edtLocations.setText(name)
            }
        })
    }


    fun setUpBusiness(obj: BusinessDetailData) {

        if (obj.name != null && obj.name != "") {
            binding.edtBusinessName.setText(obj.name)
        }
        if (obj.description != null && obj.description != "") {
            binding.edtBusinessDescription.setText(obj.description)
        }
        if (obj.email != null && obj.email != "") {
            binding.edtBusinessEmail.setText(obj.email)
        }
        if (obj.phone != null && obj.phone != "") {
            binding.edtBusinessPhone.setText(obj.phone)
        }
        if (obj.location != null && obj.location != "") {
            binding.edtLocations.setText(obj.location)
        }
        if (obj.website != null && obj.website != "") {
            binding.edtBusinessWebsite.setText(obj.website)
        }
        if (obj.businessTypeId != null && obj.businessTypeId != "") {
            Log.d(TAG, "businessTypeNameeee 1: $selectedItemId")
            selectedItemId = obj.businessTypeId.toString()
            showSelectedList()
        }

        if (obj.businessTypeName != null && obj.businessTypeName != "") {
            selectedItemId = obj.businessTypeId.toString()
        }

        if (obj.country != null && obj.country != "") {
            selectedCountry = obj.country.toString()
        }
        if (obj.zipcode != null && obj.zipcode != "") {
            selectedZipCOde = obj.zipcode.toString()
        }

        if (obj.latitude != null && obj.latitude != "") {
            selectedLat = obj.latitude?.toDouble()
        }
        if (obj.longitude != null && obj.longitude != "") {
            selectedLng = obj.longitude?.toDouble()
        }

    }

    private fun showSelectedList() {
        showProgress()
        Log.d(TAG, "businessTypeNameeee : $selectedItemId")
        if(listingArrayList!=null && listingArrayList!!.size>0){
            for (i in 0 until listingArrayList!!.size) {
                if (listingArrayList!!.get(i)._id.equals(selectedItemId)) {
                    selectedIndex = i
                    hideProgress()
                    break
                }
            }
        }

        if (selectedIndex != -1) {
            binding.spinnerTypeListing.setSelection(selectedIndex!!)
        }else {
            // Handle the case when the selected item is not found in the list.
            // You might want to log an error or take appropriate action.
            Log.e(TAG, "Selected item with ID $selectedItemId not found in the list.")
        }
    }

}