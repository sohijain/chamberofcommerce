package com.bitcot.chamberofcommerce.views.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.adapters.OfferAdapter
import com.bitcot.chamberofcommerce.adapters.Offersdata
import com.bitcot.chamberofcommerce.adapters.RecentSearchAdapter
import com.bitcot.chamberofcommerce.databinding.FragmentOffersBinding
import com.bitcot.chamberofcommerce.databinding.FragmentProfileBinding

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [OffersFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class OffersFragment : Fragment (R.layout.fragment_offers) {

    private val binding by viewBinding(FragmentOffersBinding::bind)

    private lateinit var recyclerView : RecyclerView
    private var layoutManager: RecyclerView.LayoutManager? = null
    private var adapter: RecyclerView.Adapter<OfferAdapter.ViewHolder>? = null
    private lateinit var imageList: ArrayList<Offersdata>


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

//        binding.recyclerview.layoutManager = LinearLayoutManager(requireContext(),
//            LinearLayoutManager.HORIZONTAL,false)


//        binding.recyclerview.adapter = adapter
//        datainitialize()


    }
    private fun datainitialize(){
        imageList = mutableListOf<Offersdata>() as ArrayList<Offersdata>
        imageList.add(
            Offersdata(R.drawable.offer))
        imageList.add(Offersdata(R.drawable.offer2))
        imageList.add(Offersdata(R.drawable.offer3))
        imageList.add(Offersdata(R.drawable.img))

    }


//    override fun onCreateView(
//        inflater: LayoutInflater, container: ViewGroup?,
//        savedInstanceState: Bundle?
//    ): View? {
//        return inflater.inflate(R.layout.fragment_offers, container, false)
//    }


}