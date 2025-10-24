package com.pearl.myapplication.adapter


import android.content.Context
import android.os.Build
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.annotation.RequiresApi
import androidx.recyclerview.widget.RecyclerView
import com.pearl.myapplication.R
import com.pearl.myapplication.databinding.ItemlayoutBinding
import com.pearl.myapplication.model.UserItemItem

class UserAdapter(
    private var data: MutableList<UserItemItem>,
    val listener: OnItemClicked
): RecyclerView.Adapter<UserAdapter.ViewHolder>() {
    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){
        val binding = ItemlayoutBinding.bind(itemView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.itemlayout,parent,false))
    }

    override fun getItemCount(): Int {
        return data?.size!!
    }
    @RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val user = data.get(position)

            // Basic Info
            holder.binding.tvId.text = "ID: ${user?.id.toString()}"
            holder.binding.tvName.text = "Name: ${user?.name}"
            holder.binding.tvUsername.text = "Username: ${user?.username}"
            holder.binding.tvEmail.text = "Email: ${user?.email}"
            holder.binding.tvPhone.text = "Phone: ${user?.phone}"
            holder.binding.tvWebsite.text = "Website: ${user?.website}"

            // Address
            holder.binding.tvAddress.text =
                "${user?.address?.street}, ${user?.address?.suite}, ${user?.address?.city}, ${user?.address?.zipcode}"
            holder.binding.tvGeo.text = "Geo: (${user?.address?.geo?.lat}, ${user?.address?.geo?.lng})"

            // Company
            holder.binding.tvCompanyName.text = "Company: ${user?.company?.name}"
            holder.binding.tvCatchPhrase.text = "Catch Phrase: ${user?.company?.catchPhrase}"
            holder.binding.tvBs.text = "BS: ${user?.company?.bs}"
        holder.itemView.setOnClickListener {
            listener.onItemClick(position)
        }

    }

    interface OnItemClicked{
        fun onItemClick(position:Int)
    }


}