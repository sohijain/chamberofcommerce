package com.bitcot.chamberofcommerce.views

import android.content.Context
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import androidx.appcompat.app.AlertDialog
import androidx.core.content.ContentProviderCompat.requireContext
import androidx.core.view.isVisible
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.AllReviewsListAdapter
import com.bitcot.chamberofcommerce.adapters.BusinessDetailAdapter
import com.bitcot.chamberofcommerce.adapters.businessDetaildata
import com.bitcot.chamberofcommerce.databinding.ActivityBusinessDetailBinding


class BusinessDetailActivity : AppCompatActivity() {
    private var layoutManager: RecyclerView.LayoutManager? = null
    private var adapter: RecyclerView.Adapter<BusinessDetailAdapter.ViewHolder>? = null
    private var adapters: RecyclerView.Adapter<AllReviewsListAdapter.ViewHolder>? = null
    private lateinit var businessList : ArrayList<businessDetaildata>

    val binding by viewBinding(ActivityBusinessDetailBinding::inflate)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        datainitialize()

        binding.scanIV.setOnClickListener {
            showPopup(this)
        }


        binding.downarrowIV.setOnClickListener {
            if (binding.llTimeScheudle.isVisible) {
                binding.llTimeScheudle.visibility = View.GONE
                binding.downarrowIV.setImageResource(R.drawable.baseline_keyboard_arrow_down_24)

            } else {
                binding.downarrowIV.setImageResource(R.drawable.baseline_keyboard_arrow_up_24)

                binding.llTimeScheudle.visibility = View.VISIBLE
            }
        }

        binding.businessDetailRV.layoutManager = LinearLayoutManager(this,LinearLayoutManager.HORIZONTAL,false)
        binding.businessDetailRV.adapter = adapter



    }
    private fun datainitialize(){
        businessList = mutableListOf<businessDetaildata>() as ArrayList<businessDetaildata>
        businessList.add(
            businessDetaildata(R.drawable.comp))
        businessList.add(businessDetaildata(R.drawable.comp2))
        businessList.add(businessDetaildata(R.drawable.comp3))

        adapter = BusinessDetailAdapter(businessList)


        binding.allReviewsRV.layoutManager = LinearLayoutManager(this,
            LinearLayoutManager.VERTICAL,false)
        adapters = AllReviewsListAdapter()
        binding.allReviewsRV.adapter = adapters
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