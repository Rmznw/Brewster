package com.example.ramazanstestapplication.Activity

import android.os.Bundle
import android.widget.Adapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.ramazanstestapplication.Adapter.CartAdapter
import com.example.ramazanstestapplication.Helper.ChangeNumberItemsListener
import com.example.ramazanstestapplication.Helper.ManagmentCart
import com.example.ramazanstestapplication.R
import com.example.ramazanstestapplication.databinding.ActivityCartBinding
import com.example.ramazanstestapplication.databinding.ActivityDetailBinding
import kotlinx.coroutines.MainScope

class CartActivity : AppCompatActivity() {

    lateinit var binding: ActivityCartBinding


    lateinit var managmentCart: ManagmentCart
    private var tax: Double = 0.0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        managmentCart = ManagmentCart(this)
        calculateCart()
        setVariable()
        initCartList()


    }

    private fun initCartList() {
        binding.apply {
            listView.layoutManager= LinearLayoutManager(this@CartActivity, LinearLayoutManager.VERTICAL,false)
            listView.adapter= CartAdapter(
                managmentCart.getListCart(),
                this@CartActivity,
                object : ChangeNumberItemsListener{
                    override fun onChanged() {
                        calculateCart()
                    }
                }
            )
        }
    }

    private fun setVariable() {
        binding.tvBack.setOnClickListener { finish() }
    }

    fun calculateCart() {
        val percentTax = 0.02
        val delivery = 15
        tax = ((managmentCart.getTotalFee() * percentTax) * 100) / 100.0
        val total = ((managmentCart.getTotalFee() + tax + delivery) * 100) / 100
        val itemtotal = (managmentCart.getTotalFee() * 100) / 100
        binding.apply {
            tvSubtotal.text = "$$itemtotal"
            tvTax.text = "$$tax"
            tvDelivery.text = "$$delivery"
            tvTotal.text = "$$total"
        }


    }
}
