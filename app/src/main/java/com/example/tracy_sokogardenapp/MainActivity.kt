package com.example.tracy_sokogardenapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.MobileAds

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        code comes here

//        initialize mobile ads
        MobileAds.initialize(applicationContext)
//        variable for the ad
        val adRequest = AdRequest.Builder().build()

//        val for the view
//        val adView : AdView = findViewById(R.id.adview)
//
////        show the ad
//        adView.loadAd(adRequest)
//        val for signup btn
        val signUpBtn : Button = findViewById(R.id.sign_up)
        signUpBtn.setOnClickListener {
            val intent = Intent(applicationContext, SignUpActivity::class.java)
            startActivity(intent)
        }
//        end of signup btn
        val signInBtn : Button = findViewById(R.id.sign_in)
        signInBtn.setOnClickListener {
            val intent = Intent(applicationContext, SignInActivity::class.java)
            startActivity(intent)
        }
//        contact us btn
        val contactUsBtn : Button = findViewById(R.id.contact)
        contactUsBtn.setOnClickListener {
            startActivity(Intent(applicationContext, ContactUsActivity::class.java))
        }
//        end of contact us btn

//        about us btn
        val aboutUsBtn : Button = findViewById(R.id.about_us)
        aboutUsBtn.setOnClickListener {
            startActivity(Intent(applicationContext, AboutUsActivity::class.java))
        }
//        log out btn
        val logOutBtn : Button = findViewById(R.id.log_out)
        logOutBtn.setOnClickListener {
            getSharedPreferences("user_session", MODE_PRIVATE).edit().clear().apply()
            recreate()
        }
//        log out btn
        val prefs =getSharedPreferences("user_session",MODE_PRIVATE)
        val username = prefs.getString("username", "")

        val usernameTxt : TextView = findViewById(R.id.username_txt)

        if (username == "") {
            logOutBtn.visibility = View.GONE
            usernameTxt.visibility = View.GONE
        } else {
            signInBtn.visibility = View.GONE
            signUpBtn.visibility = View.GONE
            logOutBtn.visibility = View.VISIBLE
            usernameTxt.visibility = View.VISIBLE
            usernameTxt.text = "Welcome $username"
        }
        // find the views for progress bar and recycler view

        val progressBar : ProgressBar = findViewById(R.id.progress_bar)
        val recyclerView : RecyclerView = findViewById(R.id.recycler_view)

        // api end point for get products
        val api = "https://kmuturi.alwaysdata.net/api/get_products"
        // get the api helper to fetch the products
        val helper = ApiHelper(applicationContext)
        helper.loadProducts(api,recyclerView,progressBar)
    }
}