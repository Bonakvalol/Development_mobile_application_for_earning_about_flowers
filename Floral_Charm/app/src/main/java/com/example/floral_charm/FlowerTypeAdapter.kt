package com.example.floral_charm

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions

public class FlowerTypeAdapter(
    private var flowerTypes: List<FlowerType>,
    private val onFlowerTypeClick: (FlowerType) -> Unit,
    private val onTestClick: (FlowerType) -> Unit  // 🆕 Добавляем callback для теста
) : RecyclerView.Adapter<FlowerTypeAdapter.FlowerTypeViewHolder>() {

    public class FlowerTypeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        public val flowerTypeImage: ImageView = itemView.findViewById(R.id.flowerTypeImage)
        public val flowerTypeName: TextView = itemView.findViewById(R.id.flowerTypeName)
        public val flowerTypeDescription: TextView = itemView.findViewById(R.id.flowerTypeDescription)
        public val categoriesCount: TextView = itemView.findViewById(R.id.categoriesCount)
        public val testButton: Button = itemView.findViewById(R.id.testButton)  // 🆕 Кнопка теста
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FlowerTypeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_flower_type, parent, false)
        return FlowerTypeViewHolder(view)
    }

    override fun onBindViewHolder(holder: FlowerTypeViewHolder, position: Int) {
        val flowerType = flowerTypes[position]

        holder.flowerTypeName.text = flowerType.name
        holder.flowerTypeDescription.text = flowerType.description
        holder.categoriesCount.text = "${flowerType.categories.size} категорий"

        // Загрузка изображения
        Glide.with(holder.itemView.context)
            .load(ImageConfig.getImagePath(flowerType.imageUrl))
            .placeholder(R.drawable.ic_flower_placeholder)
            .error(R.drawable.ic_error_placeholder)
            .transition(DrawableTransitionOptions.withCrossFade(300))
            .into(holder.flowerTypeImage)

        // Обработчик клика на весь элемент
        holder.itemView.setOnClickListener {
            onFlowerTypeClick(flowerType)
        }

        // 🆕 Обработчик клика на кнопку теста
        holder.testButton.setOnClickListener {
            onTestClick(flowerType)
        }
    }

    override fun getItemCount(): Int = flowerTypes.size

    public fun updateFlowerTypes(newFlowerTypes: List<FlowerType>) {
        flowerTypes = newFlowerTypes
        notifyDataSetChanged()
    }
}