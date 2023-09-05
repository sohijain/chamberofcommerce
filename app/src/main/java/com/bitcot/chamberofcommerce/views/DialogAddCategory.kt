package com.bitcot.chamberofcommerce.views

import android.os.Bundle
import android.view.View
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.databinding.DialogAddcategoryBinding
import com.bitcot.chamberofcommerce.views.base.MyBaseDialogFragment
import com.google.gson.JsonParser
import org.json.JSONObject

class DialogAddCategory : MyBaseDialogFragment(R.layout.dialog_addcategory) {


    private val binding by viewBinding(DialogAddcategoryBinding::bind)

    override fun onViewCreated(view: View, bundle: Bundle?) {
        super.onViewCreated(view, bundle)
        initViews()

    }

    override fun onErrorCalled(it: String?) {
        showSnackbar(it!!)
    }

    override fun initObservers() {

    }


    fun initViews(){

    }

    fun setupData(){
        val obj = JSONObject()
        obj.put("name",binding.edtCategory.text.toString())
        obj.put("category_id","")
        val gsonParser = JsonParser()
        val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
    }

}