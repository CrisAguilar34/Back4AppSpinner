package com.example.myapplication6

import android.app.Application
import com.parse.Parse

class ParseInt: Application(){
    override fun onCreate() {
        super.onCreate()
        Parse.initialize(
            Parse.Configuration.Builder(this)
                .applicationId("ROFU93ci0FRtWLzybzY45G1hHXwUaKldMPwpMagI")
                .clientKey("tfdLUPLDUmpEDcGaSYEjJdGQ10YCrRNBxOMsDN47")
                .server("https://parseapi.back4app.com/")
                .build()
        )
    }
}