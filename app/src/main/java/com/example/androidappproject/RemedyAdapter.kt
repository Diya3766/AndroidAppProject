package com.example.androidappproject

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import kotlinx.coroutines.withContext

//class RemedyAdapter(
//private val list: List<Remedy>,
//    private val onUpdate: (Remedy) -> Unit,
//    private val onDelete: (Remedy) -> Unit,
//    private val onItemClick: (Remedy) -> Unit
//) : RecyclerView.Adapter<RemedyAdapter.RemedyViewHolder>() {
//
//    inner class RemedyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
////        val textTitle: TextView = itemView.findViewById(R.id.textTitle)
//        val btnUpdate: Button = itemView.findViewById(R.id.btnUpdate)
//        val btnDelete: Button = itemView.findViewById(R.id.btnDelete)
//      //  val remedyImage: ImageView = itemView.findViewById(R.id.remedyImage)
//      val remedyName: TextView = itemView.findViewById(R.id.textTitle)
//        val remedyImage: ImageView = itemView.findViewById(R.id.imageIcon)
//    }
//
//    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RemedyViewHolder {
//        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_remedy, parent, false)
//        return RemedyViewHolder(view)
//    }
//
//    override fun onBindViewHolder(holder: RemedyViewHolder, position: Int) {
//       val remedy = list[position]
//      // holder.textTitle.text = remedy.remedy
//
//      //  Glide.with(holder.itemView.context)
//
//         //   .load(remedy.imageUrl)
//         //   .placeholder(R.drawable.wllscr)
//        //    .into(holder.remedyImage)
//
//
//        holder.remedyName.text = remedy.remedy ?:""
//        Glide.with(holder.itemView.context)
//            .load(remedy.imageUrl)
//            .into(holder.remedyImage)
//
//        holder.btnUpdate.setOnClickListener { onUpdate(remedy)
//        }
//        holder.btnDelete.setOnClickListener { onDelete(remedy) }
//
//        holder.itemView.setOnClickListener {
//            onItemClick(remedy)
//        }}
//
//  override fun getItemCount(): Int = list.size
//}
class RemedyAdapter(
    private val list: List<Remedy>,
    private val isAdmin: Boolean,
    private val onUpdate: (Remedy) -> Unit,
    private val onDelete: (Remedy) -> Unit,
    private val onItemClick: (Remedy) -> Unit
) : RecyclerView.Adapter<RemedyAdapter.RemedyViewHolder>() {

    inner class RemedyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val btnUpdate: Button = itemView.findViewById(R.id.btnUpdate)
        val btnDelete: Button = itemView.findViewById(R.id.btnDelete)
        val remedyName: TextView = itemView.findViewById(R.id.textTitle)
        val remedyImage: ImageView = itemView.findViewById(R.id.imageIcon)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RemedyViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_remedy, parent, false)
        return RemedyViewHolder(view)
    }

    override fun onBindViewHolder(holder: RemedyViewHolder, position: Int) {
        val remedy = list[position]

        // Set remedy name
        holder.remedyName.text = remedy.remedy ?: ""

        // Load remedy image with Glide
//        Glide.with(holder.itemView.context)
//            .load(remedy.imageUrl)
//            .into(holder.remedyImage)

        // Show/Hide buttons based on isAdmin
        if (isAdmin) {
            holder.btnUpdate.visibility = View.VISIBLE
            holder.btnDelete.visibility = View.VISIBLE

            holder.btnUpdate.setOnClickListener { onUpdate(remedy) }
            holder.btnDelete.setOnClickListener { onDelete(remedy) }
        } else {
            holder.btnUpdate.visibility = View.GONE
            holder.btnDelete.visibility = View.GONE
        }

        // Item click (open remedy details)
        holder.itemView.setOnClickListener {
            onItemClick(remedy)
        }
    }

    override fun getItemCount(): Int = list.size
}