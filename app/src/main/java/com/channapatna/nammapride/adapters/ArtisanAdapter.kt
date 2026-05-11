package com.channapatna.nammapride.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.channapatna.nammapride.R
import com.channapatna.nammapride.models.Artisan

class ArtisanAdapter(
    private val artisanList: List<Artisan>,
    private val onItemClick: (Artisan) -> Unit
) : RecyclerView.Adapter<ArtisanAdapter.ArtisanViewHolder>() {

    inner class ArtisanViewHolder(view: View) :
        RecyclerView.ViewHolder(view) {

        val tvLetter =
            view.findViewById<TextView>(R.id.tvLetter)

        val tvName =
            view.findViewById<TextView>(R.id.tvName)

        val tvShop =
            view.findViewById<TextView>(R.id.tvShop)

        val tvLocation =
            view.findViewById<TextView>(R.id.tvLocation)

        val tvExperience =
            view.findViewById<TextView>(R.id.tvExperience)

        val tvSpeciality =
            view.findViewById<TextView>(R.id.tvSpeciality)

        val tvRating =
            view.findViewById<TextView>(R.id.tvRating)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ArtisanViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_artisan, parent, false)

        return ArtisanViewHolder(view)
    }

    override fun getItemCount(): Int {
        return artisanList.size
    }

    override fun onBindViewHolder(
        holder: ArtisanViewHolder,
        position: Int
    ) {

        holder.setIsRecyclable(false)

        val artisan = artisanList[position]

        holder.tvLetter.text =
            artisan.name.first().toString()

        holder.tvName.text =
            artisan.name

        holder.tvShop.text =
            artisan.workshopName

        holder.tvLocation.text =
            "📍 ${artisan.location}"

        holder.tvExperience.text =
            "⏱ ${artisan.experience}"

        holder.tvSpeciality.text =
            "🎨 ${artisan.speciality}"

        holder.tvRating.text =
            "⭐ ${artisan.rating}"

        holder.itemView.setOnClickListener {

            onItemClick(artisan)
        }
    }
}