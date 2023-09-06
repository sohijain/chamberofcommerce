package com.bitcot.chamberofcommerce.views

import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.lifecycle.ViewModelProvider
import com.aquaspy.crophesy.helpers.degates.viewBinding
import com.bitcot.chamberofcommerce.R
import com.bitcot.chamberofcommerce.databinding.DialogAddcategoryBinding
import com.bitcot.chamberofcommerce.helpers.FormValidator
import com.bitcot.chamberofcommerce.viewmodel.CategoryViewModel
import com.bitcot.chamberofcommerce.views.base.MyBaseDialogFragment
import com.google.gson.JsonParser
import org.json.JSONObject

class DialogAddCategory : MyBaseDialogFragment(R.layout.dialog_addcategory) {

    private var errormsg : String?=null

    private val binding by viewBinding(DialogAddcategoryBinding::bind)

    val viewModel : CategoryViewModel by lazy {
        ViewModelProvider(this).get(CategoryViewModel::class.java)
    }

    override fun onViewCreated(view: View, bundle: Bundle?) {
        super.onViewCreated(view, bundle)
        setUpLoader(viewModel)
        initViews()

    }

    override fun onErrorCalled(it: String?) {
        showSnackbar(it!!)
    }

    override fun initObservers() {

        viewModel.addCategoryLiveData.observe(this,{

            setupData()
            dialog?.dismiss()

        })

    }

    fun validateForm() : Boolean{
        if(!FormValidator.requiredField(binding.edtCategory.text.toString(),1)){
            errormsg = "Folder Name is empty"
            return false
        }
        return true
    }


    fun initViews() {

        binding.btnSaveUpdate.setOnClickListener {
            hideKeyboard()
            if (!validateForm()) {
                showSnackbar(errormsg!!)
            } else {
                if (setupData()!=null){

                    //   setupData()
                    it.isClickable = false
                    Log.d("message", "messages")

                } else if (setupData()==null) {
                    //  dialog?.dismiss()

                    it.isClickable = false
                    Log.d("message", "messages")

                } else {
                    it.isClickable = false
                    Log.d("message", "messages")

                }
            }

        }
    }

    fun setupData(){
        val obj = JSONObject()
        obj.put("name",binding.edtCategory.text.toString())
        obj.put("category_id","")
        val gsonParser = JsonParser()
        val gsonObject = gsonParser.parse(obj.toString()).asJsonObject
        viewModel.viewaddCategory(gsonObject)
    }

}