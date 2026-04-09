package com.example.swala_wellnessapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class MainActivity : AppCompatActivity() {
    //create a private variable to hold the interstitial ad
    private var mInterstitialAd : InterstitialAd?=null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        //initialize  Admob Ads
        MobileAds.initialize(this)
        val adView=findViewById<AdView>(R.id.AdView)
        val adRequest= AdRequest.Builder().build()
        adView.loadAd(adRequest)
        //load interstitial ad
        loadInterstitialAd()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    // find views by id
    val healthy_Tips=findViewById<Button>(R.id.healthy_tips)
    val nutrition_Advice=findViewById<Button>(R.id.nutrition_advice)
    val medication=findViewById<Button>(R.id.medication)
    val hydration_alert=findViewById<Button>(R.id.hydration_alert)
    val start_exercise=findViewById< Button>(R.id.start_exercise)
    val daily_motivation=findViewById<Button>(R.id.daily_motivation)
    val weekly_goals=findViewById<Button>(R.id.weekly_goals)
    val check_progress=findViewById<Button>(R.id.check_progress)
    healthy_Tips.setOnClickListener {
        val intent= Intent(applicationContext,Healthy_Tips::class.java)
        startActivity(intent)

    }
    nutrition_Advice.setOnClickListener {
        val intent=Intent(applicationContext,Nutrition_Advice::class.java)
        startActivity(intent)

    }
    medication.setOnClickListener {
        val intent= Intent(applicationContext,Medication::class.java)
        startActivity(intent)

    }
    hydration_alert.setOnClickListener {
        val intent=Intent(applicationContext,Hydration_alert::class.java)
        startActivity(intent)

    }
    start_exercise.setOnClickListener {
        val intent=Intent(applicationContext,Start_exercise::class.java)
        startActivity(intent)

    }
    daily_motivation.setOnClickListener {
        val intent=Intent(applicationContext,Daily_motivation::class.java)
        startActivity(intent)
    }
    weekly_goals.setOnClickListener {
        val intent=Intent(applicationContext,Weekly_goals::class.java)
        startActivity(intent)

    }
    check_progress.setOnClickListener {
        val intent=Intent(applicationContext,Check_progress::class.java)
        startActivity(intent)
        showInterstitialAd()
    }
    }
//load the interstitial ad
    fun loadInterstitialAd(){
    //requesting ad from admob
    val adRequest = AdRequest.Builder().build()
    //loading
    InterstitialAd.load(
        this,
        "ca-app-pub-3940256099942544/1033173712",//test id
        adRequest,
        object : InterstitialAdLoadCallback(){
            override fun onAdLoaded(ad: InterstitialAd) {
                mInterstitialAd=ad //load the ad and store it in our member variable
            }
            //set the ad to null if it fails example.network failure
            override fun onAdFailedToLoad(ad: LoadAdError) {
                mInterstitialAd=null
            }
        }
    )
}
//display the ad in this activity
fun showInterstitialAd(){
    if (mInterstitialAd !=null){
        mInterstitialAd?.show(this)
    }
}
}