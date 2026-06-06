package com.example.transportasigps.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.transportasigps.R
import com.example.transportasigps.database.OrderEntity

class OrderAdapter(
    private val list: List<OrderEntity>,
    private val onDelete: (OrderEntity) -> Unit
) : RecyclerView.Adapter<OrderAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvIcon: TextView = view.findViewById(R.id.tvIcon)
        val tvRoute: TextView = view.findViewById(R.id.tvRoute)
        val tvPrice: TextView = view.findViewById(R.id.tvPrice)
        val btnDelete: ImageButton = view.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_order, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val order = list[position]

        // Ikon menyesuaikan jenis kendaraan
        holder.tvIcon.text = if (order.vehicleType == "Motor") "🏍️" else "🚗"
        holder.tvRoute.text = "${order.pickup} → ${order.destination}"
        holder.tvPrice.text = "Rp ${order.price} · ${order.vehicleType}"

        holder.btnDelete.setOnClickListener {
            onDelete(order)
        }
    }

    override fun getItemCount(): Int = list.size
}