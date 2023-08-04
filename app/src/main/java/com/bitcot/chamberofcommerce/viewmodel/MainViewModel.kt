package com.bitcot.chamberofcommerce.viewmodel

import android.app.Application
import com.bitcot.chamberofcommerce.helpers.COCLog
import com.bitcot.chamberofcommerce.viewmodel.base.MyBaseViewModel

class MainViewModel(application: Application) : MyBaseViewModel(application) {

    fun doSomeAction() {
        COCLog.d("doSomeAction", "Clicked..")
    }

}