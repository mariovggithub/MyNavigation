package uts.c14230194.mynavigation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import uts.c14230194.mynavigation.CartAdapter
import uts.c14230194.mynavigation.databinding.FragmentCartBinding
import uts.c14230194.mynavigation.Bahan
import uts.c14230194.mynavigation.utils.SharedPreferencesManager

class CartFragment : Fragment() {
    private var _binding: FragmentCartBinding? = null
    private val binding get() = _binding!!

    private lateinit var prefsManager: SharedPreferencesManager
    private lateinit var adapter: CartAdapter
    private val cartList = mutableListOf<Bahan>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCartBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        prefsManager = SharedPreferencesManager(requireContext())
        setupRecyclerView()
        loadData()
    }

    private fun setupRecyclerView() {
        adapter = CartAdapter(cartList) { bahan ->
            moveToBoought(bahan)
        }

        binding.rvCart.layoutManager = LinearLayoutManager(requireContext())
        binding.rvCart.adapter = adapter
    }

    private fun loadData() {
        val cart = prefsManager.getCartList()
        adapter.updateData(cart)

        // Show/hide empty state
        if (cart.isEmpty()) {
            binding.tvEmptyCart.visibility = View.VISIBLE
            binding.rvCart.visibility = View.GONE
        } else {
            binding.tvEmptyCart.visibility = View.GONE
            binding.rvCart.visibility = View.VISIBLE
        }
    }

    private fun moveToBoought(bahan: Bahan) {
        prefsManager.moveCartToBought(bahan)
        adapter.removeItem(bahan)
        Toast.makeText(requireContext(), "${bahan.nama} sudah dibeli", Toast.LENGTH_SHORT).show()
        loadData()
    }

    override fun onResume() {
        super.onResume()
        loadData()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}