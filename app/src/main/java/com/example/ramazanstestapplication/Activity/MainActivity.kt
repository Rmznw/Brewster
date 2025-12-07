package com.example.ramazanstestapplication.Activity

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.example.ramazanstestapplication.Adapter.CategoryAdapter
import com.example.ramazanstestapplication.Adapter.PopularAdapter
import com.example.ramazanstestapplication.R
import com.example.ramazanstestapplication.ViewModele.MainViewModel
import com.example.ramazanstestapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {


    private lateinit var binding: ActivityMainBinding


    private val viewModel = MainViewModel()

    override fun onCreate(savedInstanceState: Bundle?) {


        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)


        initBanner()
        initCategory()
        initPopular()
        initBottomMenu()


    }

    private fun initBottomMenu() {
        binding.cartBtn.setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }
    }

    private fun initPopular() {
        binding.ProgressbarPopular.visibility = View.VISIBLE
        viewModel.loadPopular().observe(this) { items ->
            binding.recyclerViewPopular.layoutManager = GridLayoutManager(this, 2)
            binding.recyclerViewPopular.adapter = PopularAdapter(items)
            binding.ProgressbarPopular.visibility = View.GONE
        }
    }

    private fun initCategory() {
        binding.progressCategoryBar4.visibility = View.VISIBLE
        viewModel.loadCategory().observe(this) { categories ->
            binding.CategoryView
                .layoutManager = LinearLayoutManager(
                this@MainActivity, LinearLayoutManager.HORIZONTAL, false
            )
            binding.CategoryView.adapter = CategoryAdapter(categories)
            binding.progressCategoryBar4.visibility = View.GONE
        }
    }

    private fun initBanner() {
        binding.progressBannerBar.visibility = View.VISIBLE
        viewModel.loadBanner().observe(this) { banners ->
            if (banners.isNotEmpty()) {
                Glide.with(this@MainActivity)
                    .load(banners[0].url)
                    .into(binding.Banner)
            }
            binding.progressBannerBar.visibility = View.GONE
        }
    }
}
