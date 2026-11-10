package com.adian.flashgps.network

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.adian.flashgps.R

class OutletAdapter(private val outletList: List<GrabResponse.Restaurant>) :
    RecyclerView.Adapter<OutletAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNama: TextView = itemView.findViewById(R.id.tvNamaOutlet)
        val tvAlamat: TextView = itemView.findViewById(R.id.tvAlamat)
        val tvJam: TextView = itemView.findViewById(R.id.tvJamBuka)
        val tvHp: TextView = itemView.findViewById(R.id.tvNoHp)
        val tvKoordinat: TextView = itemView.findViewById(R.id.tvKoordinat)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_outlet, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val outlet = outletList[position]

        holder.tvNama.text = outlet.address?.name ?: "Tanpa Nama"
        holder.tvAlamat.text = outlet.address?.combinedAddress ?: "Alamat tidak tersedia"
        
        val jamBuka = outlet.restaurantData?.serviceHours?.displayedHours ?: "N/A"
        holder.tvJam.text = "Open Time : $jamBuka"
        
        val noHp = outlet.restaurantData?.phoneNumber ?: "N/A"
        holder.tvHp.text = "Nomer Hp : $noHp"
        
        val lat = outlet.latlng?.latitude ?: 0.0
        val lng = outlet.latlng?.longitude ?: 0.0
        holder.tvKoordinat.text = "$lat, $lng"
    }

    override fun getItemCount(): Int = outletList.size
}