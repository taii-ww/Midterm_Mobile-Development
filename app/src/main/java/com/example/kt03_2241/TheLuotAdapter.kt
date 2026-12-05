package com.example.kt03_2241

import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TheLuotAdapter(
    private val ds: List<TheLuot>,
    private val onClick: (TheLuot) -> Unit
) : RecyclerView.Adapter<TheLuotAdapter.VH>() {

    class VH(val txt: TextView) : RecyclerView.ViewHolder(txt)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val t = TextView(parent.context)
        t.layoutParams = ViewGroup.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT)
        t.setPadding(24, 24, 24, 24)
        t.textSize = 16f
        return VH(t)
    }
    override fun onBindViewHolder(holder: VH, position: Int) {
        val the = ds[position]
        holder.txt.text = "${the.maThe_2241} · ${the.hoTen_2241} · ${the.soLuot_2241} lượt\n" +
                "${the.tenVietTat_2241} · ${the.nhomPhanLoai_2241}"
        holder.txt.setOnClickListener { onClick(ds[holder.bindingAdapterPosition]) }
    }
    override fun getItemCount() = ds.size
}
