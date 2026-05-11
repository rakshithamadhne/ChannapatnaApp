package com.channapatna.nammapride.activities

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.channapatna.nammapride.databinding.ActivityAdminPanelBinding
import com.channapatna.nammapride.models.Artisan
import com.channapatna.nammapride.models.Toy
import com.channapatna.nammapride.utils.FirebaseHelper

class AdminPanelActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAdminPanelBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdminPanelBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Admin Panel"

        binding.btnAddToy.setOnClickListener { addToy() }
        binding.btnAddArtisan.setOnClickListener { addArtisan() }
    }

    private fun addToy() {
        val toyId = binding.etNewToyId.text.toString().trim()
        val toyName = binding.etNewToyName.text.toString().trim()
        val category = binding.etNewToyCategory.text.toString().trim()
        val artisanId = binding.etNewToyArtisanId.text.toString().trim()
        val artisanName = binding.etNewToyArtisanName.text.toString().trim()
        val price = binding.etNewToyPrice.text.toString().trim()
        val description = binding.etNewToyDesc.text.toString().trim()

        if (toyId.length != 6) {
            Toast.makeText(this, "Toy ID must be exactly 6 digits", Toast.LENGTH_SHORT).show()
            return
        }

        if (toyName.isEmpty() || category.isEmpty() || artisanId.isEmpty()) {
            Toast.makeText(this, "Please fill all required fields", Toast.LENGTH_SHORT).show()
            return
        }

        val toy = Toy(
            toyId = toyId,
            name = toyName,
            category = category,
            artisanId = artisanId,
            artisanName = artisanName,
            price = price,
            description = description,
            isAuthentic = true
        )

        FirebaseHelper.toysRef.child(toyId).setValue(toy)
            .addOnSuccessListener {
                Toast.makeText(this, "Toy added successfully!", Toast.LENGTH_SHORT).show()
                clearToyFields()
            }
            .addOnFailureListener {
                Toast.makeText(this, "Failed: ${it.message}", Toast.LENGTH_SHORT).show()
            }
    }

    private fun addArtisan() {
        val artisanId = binding.etNewArtisanId.text.toString().trim()
        val name = binding.etNewArtisanName.text.toString().trim()
        val workshop = binding.etNewArtisanWorkshop.text.toString().trim()
        val location = binding.etNewArtisanLocation.text.toString().trim()
        val experience = binding.etNewArtisanExp.text.toString().trim()
        val speciality = binding.etNewArtisanSpeciality.text.toString().trim()
        val phone = binding.etNewArtisanPhone.text.toString().trim()
        val story = binding.etNewArtisanStory.text.toString().trim()

        if (artisanId.isEmpty() || name.isEmpty()) {
            Toast.makeText(this, "Artisan ID and Name are required", Toast.LENGTH_SHORT).show()
            return
        }

        val artisan = Artisan(
            artisanId = artisanId,
            name = name,
            workshopName = workshop,
            location = location,
            experience = experience,
            speciality = speciality,
            phone = phone,
            story = story
        )

        FirebaseHelper.artisansRef.child(artisanId).setValue(artisan)
            .addOnSuccessListener {
                Toast.makeText(this, "Artisan added successfully!", Toast.LENGTH_SHORT).show()
                clearArtisanFields()
            }
            .addOnFailureListener {
                Toast.makeText(this, "Failed: ${it.message}", Toast.LENGTH_SHORT).show()
            }
    }

    private fun clearToyFields() {
        binding.etNewToyId.text?.clear()
        binding.etNewToyName.text?.clear()
        binding.etNewToyCategory.text?.clear()
        binding.etNewToyArtisanId.text?.clear()
        binding.etNewToyArtisanName.text?.clear()
        binding.etNewToyPrice.text?.clear()
        binding.etNewToyDesc.text?.clear()
    }

    private fun clearArtisanFields() {
        binding.etNewArtisanId.text?.clear()
        binding.etNewArtisanName.text?.clear()
        binding.etNewArtisanWorkshop.text?.clear()
        binding.etNewArtisanLocation.text?.clear()
        binding.etNewArtisanExp.text?.clear()
        binding.etNewArtisanSpeciality.text?.clear()
        binding.etNewArtisanPhone.text?.clear()
        binding.etNewArtisanStory.text?.clear()
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}
