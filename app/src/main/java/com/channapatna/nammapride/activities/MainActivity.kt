package com.channapatna.nammapride.activities

import android.content.Intent
import android.content.SharedPreferences
import android.content.res.Configuration
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import com.channapatna.nammapride.R
import java.util.Locale

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        loadLanguage()

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        // VERIFY TOY
        val btnVerifyToy =
            findViewById<LinearLayout>(R.id.btnVerifyToy)

        btnVerifyToy.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    VerifyToyActivity::class.java
                )
            )
        }

        // HOW ITS MADE
        val btnHowItsMade =
            findViewById<LinearLayout>(R.id.btnHowItsMade)

        btnHowItsMade.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    HowItsMadeActivity::class.java
                )
            )
        }

        // MEET MAKER
        val btnMeetMaker =
            findViewById<LinearLayout>(R.id.btnMeetMaker)

        btnMeetMaker.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    MeetMakerActivity::class.java
                )
            )
        }

        // TOY CATALOG
        val btnToyCatalog =
            findViewById<LinearLayout>(R.id.btnToyCatalog)

        btnToyCatalog.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    ToyCatalogActivity::class.java
                )
            )
        }

        // ADMIN PANEL
        val btnAdminPanel =
            findViewById<Button>(R.id.btnAdminPanel)

        btnAdminPanel.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    AdminLoginActivity::class.java
                )
            )
        }

        // LANGUAGE BUTTON
        val btnLanguage =
            findViewById<Button>(R.id.btnLanguage)

        btnLanguage.setOnClickListener {

            val currentLanguage =
                Locale.getDefault().language

            val newLanguage =
                if (currentLanguage == "en") {
                    "kn"
                } else {
                    "en"
                }

            saveLanguage(newLanguage)

            setLocale(newLanguage)

            finish()

            startActivity(intent)
        }
    }

    private fun saveLanguage(language: String) {

        val preferences: SharedPreferences =
            getSharedPreferences(
                "Settings",
                MODE_PRIVATE
            )

        val editor = preferences.edit()

        editor.putString(
            "App_Lang",
            language
        )

        editor.apply()
    }

    private fun loadLanguage() {

        val preferences: SharedPreferences =
            getSharedPreferences(
                "Settings",
                MODE_PRIVATE
            )

        val language =
            preferences.getString(
                "App_Lang",
                "en"
            )

        if (language != null) {
            setLocale(language)
        }
    }

    private fun setLocale(language: String) {

        val locale = Locale(language)

        Locale.setDefault(locale)

        val configuration =
            Configuration()

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {

            configuration.setLocale(locale)

        } else {

            configuration.locale = locale
        }

        resources.updateConfiguration(
            configuration,
            resources.displayMetrics
        )
    }
}