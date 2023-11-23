package com.bitcot.chamberofcommerce.viewmodel

import android.app.Application
import androidx.lifecycle.MutableLiveData
import com.bitcot.chamberofcommerce.enums.LoaderStatus
import com.bitcot.chamberofcommerce.managers.RetrofitManager
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.models.BusinessDetailData
import com.bitcot.chamberofcommerce.models.gson.BusinessListingData
import com.bitcot.chamberofcommerce.models.gson.BusinessTypeListData
import com.bitcot.chamberofcommerce.models.gson.CategoryData
import com.bitcot.chamberofcommerce.models.gson.GetUserData
import com.bitcot.chamberofcommerce.models.gson.Listing
import com.bitcot.chamberofcommerce.viewmodel.base.MyBaseViewModel
import com.google.gson.JsonObject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

class BusinessListingViewModel(application: Application) : MyBaseViewModel(application) {
    private val OFFSET = "offset"
    private val LIIMIT = "perPage"
    private val HAS_NEXT = "hasNext"
    private val INITIAL_MAP: HashMap<String, Any> =
        hashMapOf(
            Pair(OFFSET, 0),
            Pair(LIIMIT, 10),
            Pair(HAS_NEXT, true)
        )
    private var listingQueryParams: HashMap<String, Any> = HashMap(INITIAL_MAP)


    val businessListingLiveData: MutableLiveData<ArrayList<Listing>> = MutableLiveData()
    val businessdetailLiveData: MutableLiveData<BusinessDetailData> = MutableLiveData()
    val totalCount: MutableLiveData<Int> = MutableLiveData()
    val completeList: ArrayList<Listing> = arrayListOf()

    fun getBusinessListing(
        filter_sort_by_name: String,
        filter_by_categories: String,
        is_fav: String,
        offset: Int
    ) {
        CoroutineScope(exceptionHandler).launch {
            val currentPage: Int = listingQueryParams.get(OFFSET) as Int
            val limit: Int = listingQueryParams.get(LIIMIT) as Int

            if (listingQueryParams.get(HAS_NEXT) as Boolean) {
                isLoading.postValue(LoaderStatus.loading)
                var response: Any?=null
                val request = RetrofitManager.getInstance(getApplication()).getBusinessList()
                //Just for home screen loading issue
                if(offset == 100){
                    response = request?.getBusinessListing(
                        filter_sort_by_name,
                        filter_by_categories,
                        is_fav,
                        currentPage,
                        100
                    )
                }
                else{
                    response = request?.getBusinessListing(
                        filter_sort_by_name,
                        filter_by_categories,
                        is_fav,
                        currentPage,
                        limit
                    )

                }

                if (isResponseSuccess(response!!)) {
                    val nextPage = currentPage + limit
                    listingQueryParams.put(OFFSET, nextPage)
                    val apiResponse = response.body()
                    if (apiResponse!!.total!! < currentPage) {
                        listingQueryParams.put(
                            HAS_NEXT,
                            false
                        )
                    }

                    if (apiResponse?.status == true) {
                        apiResponse.businessList?.let {
                            completeList.addAll(it)
                        }
                        businessListingLiveData.postValue(completeList)
                        totalCount.postValue(apiResponse.total)

                    } else {
                        errorLiveData.postValue(apiResponse?.messages)
                    }
                }
                val token = response.body()?.auth?.token
                if (token != null && token != "") {
                    SharedPrefManager.getInstance(getApplication()).saveAuthToken(token)
                }
                isLoading.postValue(LoaderStatus.success)
            }


        }
    }

    fun viewsearch(filter_by_search_text: String) {
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = RetrofitManager.getInstance(getApplication()).getBusinessList()
            val response = request?.searchbusiness(filter_by_search_text)
            if (isResponseSuccess(response!!)) {
                val apiResponse = response.body()
                if (apiResponse?.status == true) {
                    businessListingLiveData.postValue(apiResponse.businessList)

                } else {
                    errorLiveData.postValue(apiResponse?.messages)
                }
            }
            val token = response.body()?.auth?.token
            if (token != null && token != "") {
                SharedPrefManager.getInstance(getApplication()).saveAuthToken(token)
            }
            isLoading.postValue(LoaderStatus.success)
        }
    }

    fun viewfavsearch(is_fav: String, filter_by_search_text: String) {
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = RetrofitManager.getInstance(getApplication()).getBusinessList()
            val response = request?.searchfavbusiness(is_fav, filter_by_search_text)
            if (isResponseSuccess(response!!)) {
                val apiResponse = response.body()
                if (apiResponse?.status == true) {
                    businessListingLiveData.postValue(apiResponse.businessList)

                } else {
                    errorLiveData.postValue(apiResponse?.messages)
                }
            }
            val token = response.body()?.auth?.token
            if (token != null && token != "") {
                SharedPrefManager.getInstance(getApplication()).saveAuthToken(token)
            }
            isLoading.postValue(LoaderStatus.success)
        }
    }

    fun getBusinessdetail(id: String) {
        CoroutineScope(exceptionHandler).launch {
            isLoading.postValue(LoaderStatus.loading)
            val request = retrofitManager.business()
            val response = request?.getBusinessDetails(id)
            if (isResponseSuccess(response!!)) {
                val apiResponse = response.body()
                if (apiResponse?.status == true) {
                    businessdetailLiveData.postValue(apiResponse.getbusinessdetailLiveData)
                } else {
                    errorLiveData.postValue(apiResponse?.messages)
                }
            }
            val token = response.body()?.auth?.token
            if (token != null && token != "") {
                SharedPrefManager.getInstance(getApplication()).saveAuthToken(token)
            }
            isLoading.postValue(LoaderStatus.success)
        }
    }
}

