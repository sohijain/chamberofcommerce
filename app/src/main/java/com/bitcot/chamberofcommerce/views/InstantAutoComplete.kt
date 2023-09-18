package com.bitcot.chamberofcommerce.views

import android.content.Context
import android.graphics.Rect
import android.util.AttributeSet
import android.widget.AdapterView
import androidx.appcompat.widget.AppCompatAutoCompleteTextView

class InstantAutoComplete : AppCompatAutoCompleteTextView {

    constructor(context: Context) : super(context) {
    }

    constructor(arg0: Context, arg1: AttributeSet?) : super(arg0, arg1) {

    }

    constructor(arg0: Context, arg1: AttributeSet?, arg2: Int) : super(arg0, arg1, arg2) {

    }


    override fun enoughToFilter(): Boolean {
        return true
    }

    override fun onFocusChanged(
        focused: Boolean, direction: Int,
        previouslyFocusedRect: Rect?
    ) {
        super.onFocusChanged(focused, direction, previouslyFocusedRect)
        if (focused && adapter != null) {
            showDropDown()
            performFiltering(text, 0)
        }
    }

    override fun setOnItemClickListener(l: AdapterView.OnItemClickListener?) {
        super.setOnItemClickListener(l)
        setSelection(0)
        clearFocus()
    }


}