package com.example.ramazanstestapplication.Adapter


import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.os.Looper
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.compose.material3.FabPosition
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.ramazanstestapplication.Activity.ItemsListActivity
import com.example.ramazanstestapplication.Domain.CategoryModel
import com.example.ramazanstestapplication.R
import com.example.ramazanstestapplication.R.*
import com.example.ramazanstestapplication.databinding.ViewholderCategoryBinding

class CategoryAdapter(val items: MutableList<CategoryModel>) :
    RecyclerView.Adapter<CategoryAdapter.ViewHolder>() {
    inner class ViewHolder(val binding: ViewholderCategoryBinding) :
        RecyclerView.ViewHolder(binding.root)

    private lateinit var context: Context
    private var selectedPosition = -1
    private var lastSelectedPosition = -1


    override fun onCreateViewHolder(
        parent: ViewGroup, viewType: Int
    ):
            CategoryAdapter.ViewHolder {


        context = parent.context

        val binding = ViewholderCategoryBinding.inflate(LayoutInflater.from(context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: CategoryAdapter.ViewHolder,
        @SuppressLint("RecyclerView") position: Int
    ) {
        val item = items[position]
        holder.binding.titleCat.text = item.title

        holder.binding.root.setOnClickListener {
            lastSelectedPosition = selectedPosition
            selectedPosition = position
            notifyItemChanged(lastSelectedPosition)
            notifyItemChanged(selectedPosition)

            android.os.Handler(Looper.getMainLooper()).postDelayed({
                val intent = Intent(context, ItemsListActivity::class.java).apply {
                    putExtra("id", item.id.toString())
                    putExtra("title", item.title)
                }

                ContextCompat.startActivity(context, intent, null)
            }, 500)


        }

        if (selectedPosition == position) {
            holder.binding.titleCat.setBackgroundResource(drawable.brown_full_corner_bg)
            holder.binding.titleCat.setTextColor(ContextCompat.getColor(context, color.white))
        } else {
            holder.binding.titleCat.setBackgroundResource(drawable.white_full_corner_bg)
            holder.binding.titleCat.setTextColor(ContextCompat.getColor(context, color.darkBrown))
        }
    }

    override fun getItemCount(): Int {
        return items.size
    }
}
