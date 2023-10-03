package com.bitcot.chamberofcommerce.views.fragments


import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.OfferAdapter
import com.bitcot.chamberofcommerce.adapters.OffersListAdapter
import com.bitcot.chamberofcommerce.constants.Constants
import com.bitcot.chamberofcommerce.databinding.FragmentOffersBinding
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import com.bitcot.chamberofcommerce.views.CreateOffersActivity
import com.bitcot.chamberofcommerce.views.base.MyBaseFragment


class OffersFragment(private val onItemClick: onItemClickListener) :
    MyBaseFragment(R.layout.fragment_offers) {


    private val binding by viewBinding(FragmentOffersBinding::bind)

    private var adapter: RecyclerView.Adapter<OfferAdapter.ViewHolder>? = null
    private var offerListAdapter: RecyclerView.Adapter<OffersListAdapter.ViewHolder>? = null
    var isShow = false

    override fun onErrorCalled(it: String?) {
        TODO("Not yet implemented")
    }

    override fun initObservers() {
        TODO("Not yet implemented")
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        iniViews()

    }

    fun iniViews() {

        binding.header.tvTitle.text = "Offers"

        binding.recentSearchRV.layoutManager = LinearLayoutManager(
            requireContext(),
            LinearLayoutManager.HORIZONTAL, false
        )
        adapter = OfferAdapter(object : OfferAdapter.OnItemClickListener {
            override fun itemClick(position: Int) {
                val builder: AlertDialog.Builder = AlertDialog.Builder(activity)
                val dialogView = LayoutInflater.from(activity).inflate(R.layout.dialog_offer, null)
                builder.setView(dialogView)
                val alertDialog = builder.create()
                alertDialog.setCancelable(true)
                val txtShow = dialogView.findViewById<TextView>(R.id.txt_show)
                val txtCode = dialogView.findViewById<TextView>(R.id.txt_code)
                txtShow.setOnClickListener {
                    if (!isShow) {
                        txtCode.inputType = InputType.TYPE_CLASS_TEXT
                        txtShow.text = "Hide"
                        isShow = true
                    } else {
                        txtCode.inputType =
                            InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                        txtShow.text = "Show"
                        isShow = false
                    }
                }
                val ivClose = dialogView.findViewById<ImageView>(R.id.ivClose)
                ivClose.setOnClickListener() {
                    alertDialog.dismiss()
                }

                alertDialog.show()
            }

        })

        binding.recentSearchRV.adapter = adapter
        binding.header.ivAdd.visibility = View.VISIBLE

        binding.header.ivAdd.setOnClickListener {
            if (SharedPrefManager.getInstance(requireActivity())
                    .getBooleanPreference(Constants.HAS_OWN_BUSINESS)
            ) {
                val intent = Intent(activity, CreateOffersActivity::class.java)
                startActivity(intent)
            } else {
                showSnackbar("Please Add Business First")
            }
        }
        binding.offersListRV.setOnClickListener {

        }

        binding.offersListRV.apply {
            layoutManager = GridLayoutManager(activity, 2)
            offerListAdapter = OffersListAdapter(object : OffersListAdapter.onItemClickListener {
                override fun itemClick(position: Int) {
                    val builder: AlertDialog.Builder = AlertDialog.Builder(activity)
                    val dialogView =
                        LayoutInflater.from(activity).inflate(R.layout.dialog_offer, null)
                    builder.setView(dialogView)
                    val alertDialog = builder.create()
                    alertDialog.setCancelable(true)
                    val txtShow = dialogView.findViewById<TextView>(R.id.txt_show)
                    val txtCode = dialogView.findViewById<TextView>(R.id.txt_code)
                    txtShow.setOnClickListener {
                        Log.d(TAG, "itemClick:::isShow::: $isShow")
                        if (!isShow) {
                            txtCode.inputType = InputType.TYPE_CLASS_TEXT
                            txtShow.text = "Hide"
                            isShow = true
                        } else {
                            txtCode.inputType =
                                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                            txtShow.text = "Show"
                            isShow = false
                        }
                    }

                    val ivClose = dialogView.findViewById<ImageView>(R.id.ivClose)
                    ivClose.setOnClickListener() {
                        alertDialog.dismiss()
                    }

                    alertDialog.show()
                }


            })
            binding.offersListRV.adapter = offerListAdapter
        }

//        binding.header.ivBack.setOnClickListener {
//            onItemClick.onBackClick()
//        }

    }

    public interface onItemClickListener {
        fun onBackClick()
    }


}