package com.channapatna.nammapride.adapters

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.channapatna.nammapride.R
import com.channapatna.nammapride.activities.ToyDetailActivity
import com.channapatna.nammapride.models.Toy

class ToyAdapter(
    private val toyList: List<Toy>
) : RecyclerView.Adapter<ToyAdapter.ToyViewHolder>() {

    class ToyViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val tvEmoji =
            itemView.findViewById<TextView>(R.id.tvEmoji)

        val tvToyName =
            itemView.findViewById<TextView>(R.id.tvToyName)

        val tvCategory =
            itemView.findViewById<TextView>(R.id.tvCategory)

        val tvArtisan =
            itemView.findViewById<TextView>(R.id.tvArtisan)

        val tvPrice =
            itemView.findViewById<TextView>(R.id.tvPrice)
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

    override fun getItemCount(): Int {
        return toyList.size
    }

    override fun onBindViewHolder(
        holder: ToyViewHolder,
        position: Int
    ) {

        val toy = toyList[position]

        // DIFFERENT EMOJIS

        when (position) {

            0 -> holder.tvEmoji.text = "🐴"

            1 -> holder.tvEmoji.text = "🐘"

            2 -> holder.tvEmoji.text = "🌀"

            3 -> holder.tvEmoji.text = "🍼"

            4 -> holder.tvEmoji.text = "🍳"

            else -> holder.tvEmoji.text = "🪆"
        }

        holder.tvToyName.text =
            toy.name

        holder.tvCategory.text =
            toy.category

        holder.tvArtisan.text =
            "By ${toy.artisanName}"

        holder.tvPrice.text =
            "₹${toy.price}"

        holder.itemView.setOnClickListener {

            val intent =
                Intent(
                    holder.itemView.context,
                    ToyDetailActivity::class.java
                )

            intent.putExtra(
                "toy_name",
                toy.name
            )

            intent.putExtra(
                "toy_category",
                toy.category
            )

            intent.putExtra(
                "toy_price",
                toy.price
            )

            when (position) {

                0 -> intent.putExtra(
                    "toy_artisan",
                    "Raju Gowda"
                )

                1 -> intent.putExtra(
                    "toy_artisan",
                    "Lakshmi Devi"
                )

                2 -> intent.putExtra(
                    "toy_artisan",
                    "Krishnamurthy"
                )

                3 -> intent.putExtra(
                    "toy_artisan",
                    "Suma Patil"
                )

                else -> intent.putExtra(
                    "toy_artisan",
                    "Venkatesh Naidu"
                )
            }

            intent.putExtra(
                "toy_material",
                toy.material
            )

            intent.putExtra(
                "toy_dye",
                toy.dyeType
            )

            intent.putExtra(
                "toy_id",
                toy.toyId
            )

            holder.itemView.context
                .startActivity(intent)
        }
    }
}