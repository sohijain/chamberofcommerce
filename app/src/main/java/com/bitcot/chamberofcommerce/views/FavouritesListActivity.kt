package com.bitcot.chamberofcommerce.views

import android.content.Context
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.EventsLIstAdapter
import com.bitcot.chamberofcommerce.adapters.SearchResultsAdapter
import com.bitcot.chamberofcommerce.databinding.ActivityFavouritesListBinding
import com.bitcot.chamberofcommerce.databinding.ActivitySearchRecentBinding
import com.bitcot.chamberofcommerce.views.base.MyAppCompatActivity

class FavouritesListActivity : MyAppCompatActivity() {

    val binding by viewBinding(ActivityFavouritesListBinding::inflate)

    var adapters: SearchResultsAdapter? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        initView()
    }

    override fun initObservers() {
        TODO("Not yet implemented")
    }

    override fun onErrorCalled(it: String?) {
        TODO("Not yet implemented")
    }

    fun initView(){

        binding.header.tvTitle.text = "Favourites"

        binding.recentSearchRV.layoutManager = LinearLayoutManager(this,
            LinearLayoutManager.VERTICAL,false)
        adapters = SearchResultsAdapter(this)
        binding.recentSearchRV.adapter = adapters

        adapters?.onConnected = {
            showPopup(this)
        }


    }

    fun showPopup(context: Context) {
        val inflater = LayoutInflater.from(context)
        val popupView: View = inflater.inflate(R.layout.dialog_qr_code, null)

        val alertDialogBuilder = AlertDialog.Builder(context)
        alertDialogBuilder.setView(popupView)

        // You can customize the dialog further using alertDialogBuilder methods

        val alertDialog = alertDialogBuilder.create()
        alertDialog.show()
    }
}