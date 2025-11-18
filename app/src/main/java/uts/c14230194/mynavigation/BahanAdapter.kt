package uts.c14230194.mynavigation

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import uts.c14230194.mynavigation.R
import uts.c14230194.mynavigation.databinding.ItemBahanBinding
import uts.c14230194.mynavigation.Bahan

class BahanAdapter(
    private val bahanList: MutableList<Bahan>,
    private val onCartClick: (Bahan) -> Unit
) : RecyclerView.Adapter<BahanAdapter.BahanViewHolder>() {

    inner class BahanViewHolder(private val binding: ItemBahanBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(bahan: Bahan) {
            binding.tvNamaBahan.text = bahan.nama

            // Load image using Glide
            Glide.with(binding.root.context)
                .load(bahan.imageUrl)
                .placeholder(R.drawable.ic_placeholder)
                .error(R.drawable.ic_placeholder)
                .into(binding.ivBahan)

            // Set cart icon based on status
            if (bahan.isInCart) {
                binding.ivCart.setImageResource(R.drawable.ic_cart_filled)
            } else {
                binding.ivCart.setImageResource(R.drawable.ic_cart)
            }

            binding.ivCart.setOnClickListener {
                onCartClick(bahan)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BahanViewHolder {
        val binding = ItemBahanBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return BahanViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BahanViewHolder, position: Int) {
        holder.bind(bahanList[position])
    }

    override fun getItemCount(): Int = bahanList.size

    fun updateData(newList: List<Bahan>) {
        bahanList.clear()
        bahanList.addAll(newList)
        notifyDataSetChanged()
    }
}