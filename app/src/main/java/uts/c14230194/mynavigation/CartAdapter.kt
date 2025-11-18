package uts.c14230194.mynavigation

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import uts.c14230194.mynavigation.R
import uts.c14230194.mynavigation.databinding.ItemCartBinding
import uts.c14230194.mynavigation.Bahan

class CartAdapter(
    private val cartList: MutableList<Bahan>,
    private val onCheckClick: (Bahan) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    inner class CartViewHolder(private val binding: ItemCartBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(bahan: Bahan) {
            binding.tvNamaBahan.text = bahan.nama

            Glide.with(binding.root.context)
                .load(bahan.imageUrl)
                .placeholder(R.drawable.ic_placeholder)
                .error(R.drawable.ic_placeholder)
                .into(binding.ivBahan)

            binding.ivCheck.setOnClickListener {
                onCheckClick(bahan)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val binding = ItemCartBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CartViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        holder.bind(cartList[position])
    }

    override fun getItemCount(): Int = cartList.size

    fun updateData(newList: List<Bahan>) {
        cartList.clear()
        cartList.addAll(newList)
        notifyDataSetChanged()
    }

    fun removeItem(bahan: Bahan) {
        val position = cartList.indexOf(bahan)
        if (position != -1) {
            cartList.removeAt(position)
            notifyItemRemoved(position)
        }
    }
}