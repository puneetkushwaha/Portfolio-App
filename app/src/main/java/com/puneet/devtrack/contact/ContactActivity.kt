package com.puneet.devtrack.contact


import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.puneet.devtrack.R

class ContactActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contact)

        findViewById<android.view.View>(R.id.cardEmail).setOnClickListener {
            openLink("mailto:puneetkushwaha9452@gmail.com")
        }

        findViewById<android.view.View>(R.id.cardPhone).setOnClickListener {
            openLink("tel:+917380663685") // apna number daal dena
        }

        findViewById<android.view.View>(R.id.cardLinkedIn).setOnClickListener {
            openLink("https://www.linkedin.com/in/puneettkushwaha/")
        }

        findViewById<android.view.View>(R.id.cardGitHub).setOnClickListener {
            openLink("https://github.com/puneetkushwaha")
        }
    }

    private fun openLink(url: String) {
        startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
    }
}
