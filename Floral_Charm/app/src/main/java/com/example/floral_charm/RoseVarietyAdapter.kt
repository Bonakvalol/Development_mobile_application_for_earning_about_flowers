package com.example.floral_charm

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions

public class RoseVarietyAdapter(
    private var varieties: List<FlowerVariety>,
    private val onVarietyClick: (FlowerVariety) -> Unit
) : RecyclerView.Adapter<RoseVarietyAdapter.VarietyViewHolder>() {

    public class VarietyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        public val varietyImage: ImageView = itemView.findViewById(R.id.varietyImage)
        public val varietyName: TextView = itemView.findViewById(R.id.varietyName)
        public val varietyDescription: TextView = itemView.findViewById(R.id.varietyDescription)
        public val varietyCharacteristics: TextView = itemView.findViewById(R.id.varietyCharacteristics)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VarietyViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_rose_variety, parent, false)
        return VarietyViewHolder(view)
    }

    override fun onBindViewHolder(holder: VarietyViewHolder, position: Int) {
        val variety = varieties[position]

        holder.varietyName.text = variety.name
        holder.varietyDescription.text = variety.description
        holder.varietyCharacteristics.text = "Цвет: ${variety.color} • Аромат: ${variety.fragrance}"

        // Загрузка изображения разновидности
        Glide.with(holder.itemView.context)
            .load(ImageConfig.getImagePath(variety.imageUrl))
            .placeholder(R.drawable.ic_flower_placeholder)
            .error(R.drawable.ic_error_placeholder)
            .transition(DrawableTransitionOptions.withCrossFade(300))
            .into(holder.varietyImage)

        holder.itemView.setOnClickListener {
            onVarietyClick(variety)
        }
    }

    override fun getItemCount(): Int = varieties.size

    public fun updateVarieties(newVarieties: List<FlowerVariety>) {
        varieties = newVarieties
        notifyDataSetChanged()
    }
}