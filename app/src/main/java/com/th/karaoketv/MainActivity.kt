package com.th.karaoketv

import android.os.Bundle
import androidx.fragment.app.FragmentActivity
import com.th.karaoketv.ui.home.HomeFragment

class MainActivity : FragmentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        supportFragmentManager.beginTransaction()
            .replace(android.R.id.content, HomeFragment())
            .commit()
    }
}