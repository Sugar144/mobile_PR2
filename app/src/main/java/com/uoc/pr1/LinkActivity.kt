package com.uoc.pr1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.uoc.pr1.databinding.ActivityLinkBinding

class LinkActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLinkBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityLinkBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val link = intent.getStringExtra("link")

        binding.html.loadUrl(link!!)

        // The permission added in the Manifest.xml file to load the web page is:
        // android.permission.INTERNET
    }
}
