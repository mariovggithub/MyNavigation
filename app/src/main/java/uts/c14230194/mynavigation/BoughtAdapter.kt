package uts.c14230194.mynavigation

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import uts.c14230194.mynavigation.R
import uts.c14230194.mynavigation.databinding.ItemBoughtBinding
import uts.c14230194.mynavigation.Bahan

class BoughtAdapter(
    private val boughtList: MutableList<Bahan>
) : RecyclerView.Adapter<BoughtAdapter.BoughtViewHolder>() {

    inner class BoughtViewHolder(private val binding: ItemBoughtBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(bahan: Bahan) {
            binding.tvNamaBahan.text = bahan.nama

            Glide.with(binding.root.context)
                .load(bahan.imageUrl)
                .placeholder(R.drawable.ic_placeholder)
                .error(R.drawable.ic_placeholder)
                .into(binding.ivBahan)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BoughtViewHolder {
        val binding = ItemBoughtBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return BoughtViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BoughtViewHolder, position: Int) {
        holder.bind(boughtList[position])
    }

    override fun getItemCount(): Int = boughtList.size

    fun updateData(newList: List<Bahan>) {
        boughtList.clear()
        boughtList.addAll(newList)
        notifyDataSetChanged()
    }
}