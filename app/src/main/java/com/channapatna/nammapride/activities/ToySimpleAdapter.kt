package com.channapatna.nammapride.activities

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.channapatna.nammapride.R
import com.channapatna.nammapride.models.Toy

class ToySimpleAdapter(
    private val toyList: List<Toy>,
    private val onItemClick: (Toy) -> Unit
) : RecyclerView.Adapter<ToySimpleAdapter.ToyViewHolder>() {

    inner class ToyViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView) {

        val tvToyName =
            itemView.findViewById<TextView>(R.id.tvToyName)

        val tvCategory =
            itemView.findViewById<TextView>(R.id.tvCategory)

        val tvPrice =
            itemView.findViewById<TextView>(R.id.tvPrice)

        val tvArtisan =
            itemView.findViewById<TextView>(R.id.tvArtisan)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ToyViewHolder {

        val view =
            LayoutInflater.from(parent.context)
                .inflate(
                    R.layout.item_toy,
                    parent,
                    false
                )

        return ToyViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ToyViewHolder,
        position: Int
    ) {

        val toy = toyList[position]

        holder.tvToyName.text =
            toy.name

        holder.tvCategory.text =
            toy.category

        holder.tvPrice.text =
            "₹${toy.price}"

        holder.tvArtisan.text =
            "By ${toy.artisanName}"

        // CLICK

        holder.itemView.setOnClickListener {

            onItemClick(toy)
        }
    }

    override fun getItemCount(): Int {

        return toyList.size
    }
}