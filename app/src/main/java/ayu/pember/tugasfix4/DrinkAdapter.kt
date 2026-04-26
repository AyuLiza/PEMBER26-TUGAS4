package ayu.pember.tugasfix4.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import ayu.pember.tugasfix4.R
import ayu.pember.tugasfix4.model.DrinkEntry

class DrinkAdapter(
    private val items: MutableList<DrinkEntry>
) : RecyclerView.Adapter<DrinkAdapter.DrinkViewHolder>() {

    inner class DrinkViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvInitial : TextView = itemView.findViewById(R.id.tvInitial)
        val tvLabel   : TextView = itemView.findViewById(R.id.tvLabel)
        val tvJenis   : TextView = itemView.findViewById(R.id.tvJenis)
        val tvJumlah  : TextView = itemView.findViewById(R.id.tvJumlah)
        val tvWaktu   : TextView = itemView.findViewById(R.id.tvWaktu)
        val tvCatatan : TextView = itemView.findViewById(R.id.tvCatatan)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DrinkViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_drink, parent, false)
        return DrinkViewHolder(view)
    }

    override fun onBindViewHolder(holder: DrinkViewHolder, position: Int) {
        val entry = items[position]
        holder.tvInitial.text = entry.label.take(1).uppercase()
        holder.tvLabel.text   = entry.label
        holder.tvJenis.text   = entry.jenis
        holder.tvJumlah.text  = "${entry.jumlahMl} ml"
        holder.tvWaktu.text   = entry.waktu

        if (entry.catatan.isBlank()) {
            holder.tvCatatan.visibility = View.GONE
        } else {
            holder.tvCatatan.visibility = View.VISIBLE
            holder.tvCatatan.text = entry.catatan
        }
    }

    override fun getItemCount(): Int = items.size

    fun updateData(newItems: List<DrinkEntry>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }
}