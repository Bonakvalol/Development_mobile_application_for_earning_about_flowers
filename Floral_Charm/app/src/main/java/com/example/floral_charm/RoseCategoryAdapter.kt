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

public class RoseCategoryAdapter(
    private var categories: List<FlowerCategory>,
    private val onCategoryClick: (FlowerCategory) -> Unit,
    private val onTestClick: (FlowerCategory) -> Unit  // 🆕 Добавляем callback для теста
) : RecyclerView.Adapter<RoseCategoryAdapter.CategoryViewHolder>() {

    public class CategoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        public val categoryImage: ImageView = itemView.findViewById(R.id.categoryImage)
        public val categoryName: TextView = itemView.findViewById(R.id.categoryName)
        public val categoryDescription: TextView = itemView.findViewById(R.id.categoryDescription)
        public val varietiesCount: TextView = itemView.findViewById(R.id.varietiesCount)
        public val testButton: Button = itemView.findViewById(R.id.testButton)  // 🆕 Кнопка теста
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_rose_category, parent, false)
        return CategoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        val category = categories[position]

        holder.categoryName.text = category.name
        holder.categoryDescription.text = category.description
        holder.varietiesCount.text = category.varieties.size.toString()

        // Загрузка изображения категории
        Glide.with(holder.itemView.context)
            .load(ImageConfig.getImagePath(category.imageUrl))
            .placeholder(R.drawable.ic_flower_placeholder)
            .error(R.drawable.ic_error_placeholder)
            .transition(DrawableTransitionOptions.withCrossFade(300))
            .into(holder.categoryImage)

        // Обработчик клика на весь элемент
        holder.itemView.setOnClickListener {
            onCategoryClick(category)
        }

        // 🆕 Обработчик клика на кнопку теста
        holder.testButton.setOnClickListener {
            onTestClick(category)
        }
    }

    override fun getItemCount(): Int = categories.size

    public fun updateCategories(newCategories: List<FlowerCategory>) {
        categories = newCategories
        notifyDataSetChanged()
    }
}