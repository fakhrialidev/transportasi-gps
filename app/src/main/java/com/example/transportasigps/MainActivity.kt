package com.example.transportasigps

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.transportasigps.adapter.OrderAdapter
import com.example.transportasigps.database.AppDatabase
import com.example.transportasigps.database.OrderEntity
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    lateinit var etPickup: EditText
    lateinit var etDestination: EditText
    lateinit var etPrice: EditText
    lateinit var btnSave: Button
    lateinit var recyclerView: RecyclerView
    lateinit var rgVehicle: RadioGroup
    lateinit var rbMotor: RadioButton
    lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etPickup = findViewById(R.id.etPickup)
        etDestination = findViewById(R.id.etDestination)
        etPrice = findViewById(R.id.etPrice)
        btnSave = findViewById(R.id.btnSave)
        recyclerView = findViewById(R.id.recyclerView)
        rgVehicle = findViewById(R.id.rgVehicle)
        rbMotor = findViewById(R.id.rbMotor)

        db = AppDatabase.getDatabase(this)
        recyclerView.layoutManager = LinearLayoutManager(this)

        loadData()

        btnSave.setOnClickListener {
            val pickup = etPickup.text.toString().trim()
            val destination = etDestination.text.toString().trim()
            val price = etPrice.text.toString().trim()

            // Validasi input
            if (pickup.isEmpty()) {
                etPickup.error = "Lokasi penjemputan wajib diisi"
                etPickup.requestFocus()
                return@setOnClickListener
            }
            if (destination.isEmpty()) {
                etDestination.error = "Tujuan wajib diisi"
                etDestination.requestFocus()
                return@setOnClickListener
            }
            if (price.isEmpty()) {
                etPrice.error = "Tarif wajib diisi"
                etPrice.requestFocus()
                return@setOnClickListener
            }

            // Cek pilihan kendaraan — Motor atau Mobil
            val vehicleType = if (rgVehicle.checkedRadioButtonId == R.id.rbMotor) "Motor" else "Mobil"

            lifecycleScope.launch {
                db.orderDao().insertOrder(
                    OrderEntity(
                        pickup = pickup,
                        destination = destination,
                        price = price,
                        vehicleType = vehicleType
                    )
                )
                runOnUiThread {
                    Toast.makeText(this@MainActivity, "Pesanan disimpan", Toast.LENGTH_SHORT).show()
                    etPickup.text.clear()
                    etDestination.text.clear()
                    etPrice.text.clear()
                    loadData()
                }
            }
        }
    }

    private fun loadData() {
        lifecycleScope.launch {
            val data = db.orderDao().getAllOrders()
            runOnUiThread {
                recyclerView.adapter = OrderAdapter(data) { order ->
                    showDeleteDialog(order)
                }
            }
        }
    }

    private fun showDeleteDialog(order: OrderEntity) {
        AlertDialog.Builder(this)
            .setTitle("Hapus Pesanan")
            .setMessage("Yakin ingin menghapus pesanan ${order.pickup} → ${order.destination}?")
            .setPositiveButton("Hapus") { _, _ ->
                lifecycleScope.launch {
                    db.orderDao().deleteOrder(order)
                    runOnUiThread {
                        Toast.makeText(this@MainActivity, "Pesanan dihapus", Toast.LENGTH_SHORT).show()
                        loadData()
                    }
                }
            }
            .setNegativeButton("Batal", null)
            .show()
    }
}