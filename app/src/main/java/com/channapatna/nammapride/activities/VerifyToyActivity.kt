package com.channapatna.nammapride.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.channapatna.nammapride.R
import com.google.firebase.database.FirebaseDatabase

class VerifyToyActivity : AppCompatActivity() {

    private lateinit var etToyId: EditText
    private lateinit var btnVerify: Button
    private lateinit var tvResult: TextView
    private lateinit var btnArtisanProfile: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_verify_toy)

        val btnBack =
            findViewById<ImageView>(R.id.btnBack)

        btnBack.setOnClickListener {
            finish()
        }

        etToyId =
            findViewById(R.id.etToyId)

        btnVerify =
            findViewById(R.id.btnVerify)

        tvResult =
            findViewById(R.id.tvResult)

        btnArtisanProfile =
            findViewById(R.id.btnArtisanProfile)

        val database =
            FirebaseDatabase.getInstance()
                .reference
                .child("toys")

        btnVerify.setOnClickListener {

            val toyId =
                etToyId.text.toString().trim()

            if (toyId.isEmpty()) {

                Toast.makeText(
                    this,
                    getString(R.string.enter_toy_id),
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            database.child(toyId).get()
                .addOnSuccessListener { snapshot ->

                    if (snapshot.exists()) {

                        val isKannada =
                            resources.configuration.locale.language == "kn"

                        val name =
                            snapshot.child("name")
                                .value.toString()

                        val category =
                            snapshot.child("category")
                                .value.toString()

                        val artisan =
                            snapshot.child("artisanName")
                                .value.toString()

                        val material =
                            snapshot.child("material")
                                .value.toString()

                        val dyeType =
                            snapshot.child("dyeType")
                                .value.toString()

                        val price =
                            snapshot.child("price")
                                .value.toString()

                        // KANNADA DISPLAY NAMES

                        val displayArtisan = when (artisan) {

                            "Raju Gowda" ->

                                if (isKannada)
                                    "ರಾಜು ಗೌಡ"
                                else
                                    "Raju Gowda"

                            "Lakshmi Devi" ->

                                if (isKannada)
                                    "ಲಕ್ಷ್ಮೀ ದೇವಿ"
                                else
                                    "Lakshmi Devi"

                            "Krishnamurthy" ->

                                if (isKannada)
                                    "ಕೃಷ್ಣಮೂರ್ತಿ"
                                else
                                    "Krishnamurthy"

                            "Suma Patil" ->

                                if (isKannada)
                                    "ಸುಮಾ ಪಾಟೀಲ್"
                                else
                                    "Suma Patil"

                            else ->

                                if (isKannada)
                                    "ವೆಂಕಟೇಶ್ ನಾಯ್ಡು"
                                else
                                    "Venkatesh Naidu"
                        }

                        tvResult.text = """
✅ Authentic GI Product

$name
$category
$displayArtisan
$material
$dyeType

$price
                        """.trimIndent()

                        tvResult.visibility =
                            View.VISIBLE

                        btnArtisanProfile.visibility =
                            View.VISIBLE

                        // OPEN ARTISAN PROFILE

                        btnArtisanProfile.setOnClickListener {

                            val intent =
                                Intent(
                                    this,
                                    ArtisanDetailActivity::class.java
                                )

                            intent.putExtra(
                                "artisan_name",
                                displayArtisan
                            )

                            when (artisan) {

                                "Raju Gowda" -> {

                                    intent.putExtra("artisan_id", "1")
                                    intent.putExtra("artisan_workshop", "Gowda Crafts")
                                    intent.putExtra("artisan_location", "Channapatna Main Bazaar")
                                    intent.putExtra("artisan_experience", "25 Years")
                                    intent.putExtra("artisan_speciality", "Rocking Horses & Dolls")
                                    intent.putExtra("artisan_rating", 4.8f)
                                }

                                "Lakshmi Devi" -> {

                                    intent.putExtra("artisan_id", "2")
                                    intent.putExtra("artisan_workshop", "Devi Toy House")
                                    intent.putExtra("artisan_location", "Channapatna 2nd Cross")
                                    intent.putExtra("artisan_experience", "18 Years")
                                    intent.putExtra("artisan_speciality", "Animal Figurines")
                                    intent.putExtra("artisan_rating", 4.7f)
                                }

                                "Krishnamurthy" -> {

                                    intent.putExtra("artisan_id", "3")
                                    intent.putExtra("artisan_workshop", "Heritage Crafts")
                                    intent.putExtra("artisan_location", "Channapatna Circle")
                                    intent.putExtra("artisan_experience", "32 Years")
                                    intent.putExtra("artisan_speciality", "Traditional Toys")
                                    intent.putExtra("artisan_rating", 4.9f)
                                }

                                "Suma Patil" -> {

                                    intent.putExtra("artisan_id", "4")
                                    intent.putExtra("artisan_workshop", "Patil Art Center")
                                    intent.putExtra("artisan_location", "Market Road")
                                    intent.putExtra("artisan_experience", "14 Years")
                                    intent.putExtra("artisan_speciality", "Kids Wooden Toys")
                                    intent.putExtra("artisan_rating", 4.6f)
                                }

                                else -> {

                                    intent.putExtra("artisan_id", "5")
                                    intent.putExtra("artisan_workshop", "Naidu Toys")
                                    intent.putExtra("artisan_location", "Ramanagara Road")
                                    intent.putExtra("artisan_experience", "22 Years")
                                    intent.putExtra("artisan_speciality", "Kitchen Sets")
                                    intent.putExtra("artisan_rating", 4.8f)
                                }
                            }

                            startActivity(intent)
                        }

                    } else {

                        tvResult.text =
                            "❌ Fake Toy or Invalid Toy ID"

                        tvResult.visibility =
                            View.VISIBLE

                        btnArtisanProfile.visibility =
                            View.GONE
                    }

                }.addOnFailureListener {

                    Toast.makeText(
                        this,
                        "Database Error",
                        Toast.LENGTH_SHORT
                    ).show()
                }
        }
    }
}