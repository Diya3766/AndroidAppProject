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

class RemedySearchAdapter(
private val list: List<Remedy>,
    private val onUpdate: (Remedy) -> Unit,
    private val onDelete: (Remedy) -> Unit,
    private val onItemClick: (Remedy) -> Unit
) : RecyclerView.Adapter<RemedySearchAdapter.RemedyViewHolder>() {

    inner class RemedyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textTitle: TextView = itemView.findViewById(R.id.textTitle)
//        val btnUpdate: Button = itemView.findViewById(R.id.btnUpdate)
//        val btnDelete: Button = itemView.findViewById(R.id.btnDelete)
      //  val remedyImage: ImageView = itemView.findViewById(R.id.remedyImage)
      val remedyName: TextView = itemView.findViewById(R.id.textTitle)
        val remedyImage: ImageView = itemView.findViewById(R.id.imageIcon)
        val remedyfavImage: ImageView = itemView.findViewById(R.id.imgfavorite)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RemedyViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_remedysearch, parent, false)
        return RemedyViewHolder(view)
    }

    override fun onBindViewHolder(holder: RemedyViewHolder, position: Int) {
       val remedy = list[position]
      // holder.textTitle.text = remedy.remedy

      //  Glide.with(holder.itemView.context)

         //   .load(remedy.imageUrl)
         //   .placeholder(R.drawable.wllscr)
        //    .into(holder.remedyImage)

        holder.remedyName.text = remedy.remedy ?:""
//        Glide.with(holder.itemView.context)
//            .load(remedy.imageUrl)
//            .into(holder.remedyImage)

//        holder.btnUpdate.setOnClickListener { onUpdate(remedy)
//        }
//        holder.btnDelete.setOnClickListener { onDelete(remedy) }

        holder.itemView.setOnClickListener {
            onItemClick(remedy)
        }}

  override fun getItemCount(): Int = list.size
}