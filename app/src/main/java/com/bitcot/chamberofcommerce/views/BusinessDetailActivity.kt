package com.bitcot.chamberofcommerce.views

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import androidx.appcompat.app.AlertDialog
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
    private var adapter: RecyclerView.Adapter<BusinessDetailAdapter.ViewHolder>? = null
    private var adapters: RecyclerView.Adapter<AllReviewsListAdapter.ViewHolder>? = null
    private lateinit var businessList: ArrayList<businessDetaildata>
    var isFav: Boolean = false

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

        binding.businessDetailRV.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.businessDetailRV.adapter = adapter


        binding.likeIV.setOnClickListener {
            isFav = !isFav // Toggle the favorite status
            updateFavImage()
        }


//            binding.likeIV.setImageResource(R.drawable.baseline_favorite)
//        }

        binding.clickHereTv.setOnClickListener {
            val intent = Intent(this@BusinessDetailActivity, RateReviewActivity::class.java)
            startActivity(intent)
        }

        binding.phoneIV.setOnClickListener {
            val phoneNumber = "1234567890"  // Replace with the desired phone number
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phoneNumber"))
            startActivity(intent)
        }

        binding.emailIV.setOnClickListener {
            val recipientEmail =
                "recipient@example.com"  // Replace with the recipient's email address
            val subject = "Subject"
            val message = "Message"

            val emailIntent = Intent(Intent.ACTION_SENDTO)
            emailIntent.data = Uri.parse("mailto:$recipientEmail")
            emailIntent.putExtra(Intent.EXTRA_SUBJECT, subject)
            emailIntent.putExtra(Intent.EXTRA_TEXT, message)
            (emailIntent.resolveActivity(packageManager) != null)
                startActivity(emailIntent)

        }

        binding.directionIV.setOnClickListener {
            val locationUri = Uri.parse("geo:0,0?q=Your+Destination+Name")

            // Create an Intent with the ACTION_VIEW action and the location Uri
            val mapIntent = Intent(Intent.ACTION_VIEW, locationUri)

            // Set the package to Google Maps to ensure it's opened in Google Maps
            mapIntent.setPackage("com.google.android.apps.maps")

            // Check if Google Maps is installed on the device
            if (mapIntent.resolveActivity(packageManager) != null) {
                // Start the Google Maps activity
                startActivity(mapIntent)
            } else {
                // If Google Maps is not installed, you can provide a fallback action or message
                // For example, you can open a web browser with Google Maps website.
                val mapUrl = "https://www.google.com/maps/search/?api=1&query=Your+Destination+Name"
                val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse(mapUrl))
                startActivity(webIntent)
            }
        }
        binding.webIV.setOnClickListener {
            val websiteUrl = "https://www.bitcot.com"
            val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(websiteUrl))
            startActivity(browserIntent)
        }
        binding.shareIV.setOnClickListener {
            val shareIntent = Intent(Intent.ACTION_SEND)
            shareIntent.type = "text/plain"
//            shareIntent.putExtra(Intent.EXTRA_TEXT, shareText)

            val chooser = Intent.createChooser(shareIntent, "Share via")
            if (shareIntent.resolveActivity(packageManager) != null) {
                startActivity(chooser)
            }
        }
    }

  private  fun updateFavImage() {
        // Change the image of ivFav based on the isFav status
        val favImage = if (isFav) R.drawable.baseline_detail_favorite_24 else R.drawable.baseline_detail_two_favorite_24
        binding.likeIV.setImageResource(favImage)
    }
        private fun datainitialize() {
            businessList = mutableListOf<businessDetaildata>() as ArrayList<businessDetaildata>
            businessList.add(
                businessDetaildata(R.drawable.comp)
            )
            businessList.add(businessDetaildata(R.drawable.comp2))
            businessList.add(businessDetaildata(R.drawable.comp3))

            adapter = BusinessDetailAdapter(businessList)


            binding.allReviewsRV.layoutManager = LinearLayoutManager(
                this,
                LinearLayoutManager.VERTICAL, false
            )
            adapters = AllReviewsListAdapter()
            binding.allReviewsRV.adapter = adapters
        }

       private fun showPopup(context: Context) {
            val inflater = LayoutInflater.from(context)
            val popupView: View = inflater.inflate(R.layout.dialog_qr_code, null)

            val alertDialogBuilder = AlertDialog.Builder(context)
            alertDialogBuilder.setView(popupView)

            // You can customize the dialog further using alertDialogBuilder methods

            val alertDialog = alertDialogBuilder.create()
            alertDialog.show()
        }


    }
