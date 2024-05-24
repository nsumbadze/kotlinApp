package com.example.androidprojectapp.fragments

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.androidprojectapp.R

class ItemAdapter(private val itemList: List<UserItems>) : RecyclerView.Adapter<ItemAdapter.ItemViewHolder>(){

    class ItemViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){
        val imageViewRV : ImageView
        val itemsInfo : TextView
        val itemsPrice : TextView


        init {
            imageViewRV = itemView.findViewById(R.id.imageViewRV)
            itemsInfo = itemView.findViewById(R.id.textViewInfo)
            itemsPrice = itemView.findViewById(R.id.textViewPrice)

        }

        fun setData(userItems: UserItems){
            Glide.with(itemView).load(userItems.imgUrl).into(imageViewRV)

            itemsInfo.text = userItems.itemInfo
            itemsPrice.text = userItems.itemPrice
        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.user_items, parent, false)
        return ItemViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        val userItems = itemList[position]
        holder.setData(userItems)
    }

    override fun getItemCount() = itemList.size

}