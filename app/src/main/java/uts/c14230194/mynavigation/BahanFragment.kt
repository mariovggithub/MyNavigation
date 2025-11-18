package uts.c14230194.mynavigation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import uts.c14230194.mynavigation.BahanAdapter
import uts.c14230194.mynavigation.databinding.FragmentBahanBinding
import uts.c14230194.mynavigation.Bahan
import uts.c14230194.mynavigation.utils.SharedPreferencesManager
import java.util.UUID

class BahanFragment : Fragment() {
    private var _binding: FragmentBahanBinding? = null
    private val binding get() = _binding!!

    private lateinit var prefsManager: SharedPreferencesManager
    private lateinit var adapter: BahanAdapter
    private val bahanList = mutableListOf<Bahan>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBahanBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        prefsManager = SharedPreferencesManager(requireContext())

        // Initialize data jika belum
        if (!prefsManager.isInitialized()) {
            initializeDefaultData()
            prefsManager.setInitialized(true)
        }

        setupRecyclerView()
        loadData()
        setupAddButton()
    }

    private fun initializeDefaultData() {
        val defaultBahan = listOf(
            Bahan(UUID.randomUUID().toString(), "Beras", "https://images.unsplash.com/photo-1586201375761-83865001e31c"),
            Bahan(UUID.randomUUID().toString(), "Gula", "https://images.unsplash.com/photo-1587735243475-46e1a6d5e6d7"),
            Bahan(UUID.randomUUID().toString(), "Garam", "https://images.unsplash.com/photo-1599909533730-c1e7aef0b8bf"),
            Bahan(UUID.randomUUID().toString(), "Minyak Goreng", "https://images.unsplash.com/photo-1474979266404-7eaacbcd87c5"),
            Bahan(UUID.randomUUID().toString(), "Telur", "https://images.unsplash.com/photo-1582722872445-44dc5f7e3c8f"),
            Bahan(UUID.randomUUID().toString(), "Daging Ayam", "https://images.unsplash.com/photo-1604503468506-a8da13d82791"),
            Bahan(UUID.randomUUID().toString(), "Daging Sapi", "https://images.unsplash.com/photo-1588347818036-3d1746c6c8c2"),
            Bahan(UUID.randomUUID().toString(), "Ikan", "https://images.unsplash.com/photo-1534766438357-2b8f5b0b0e3d"),
            Bahan(UUID.randomUUID().toString(), "Bawang Merah", "https://images.unsplash.com/photo-1618512496248-a07fe83aa8cb"),
            Bahan(UUID.randomUUID().toString(), "Bawang Putih", "https://images.unsplash.com/photo-1588102094566-48c8eb57c40f"),
            Bahan(UUID.randomUUID().toString(), "Cabai", "https://images.unsplash.com/photo-1583663183477-2e67e1f082cc"),
            Bahan(UUID.randomUUID().toString(), "Tomat", "https://images.unsplash.com/photo-1592924357228-91a4daadcfea"),
            Bahan(UUID.randomUUID().toString(), "Wortel", "https://images.unsplash.com/photo-1598170845058-32b9d6a5da37"),
            Bahan(UUID.randomUUID().toString(), "Kentang", "https://images.unsplash.com/photo-1518977676601-b53f82aba655"),
            Bahan(UUID.randomUUID().toString(), "Kol", "https://images.unsplash.com/photo-1594282486552-05b4d80fbb9f"),
            Bahan(UUID.randomUUID().toString(), "Bayam", "https://images.unsplash.com/photo-1576045057995-568f588f82fb"),
            Bahan(UUID.randomUUID().toString(), "Kacang Tanah", "https://images.unsplash.com/photo-1604667937003-06926d0d3e0a"),
            Bahan(UUID.randomUUID().toString(), "Tahu", "https://images.unsplash.com/photo-1608797178974-15b35a64ede9"),
            Bahan(UUID.randomUUID().toString(), "Tempe", "https://images.unsplash.com/photo-1598511726623-d2e9996892f0"),
            Bahan(UUID.randomUUID().toString(), "Susu", "https://images.unsplash.com/photo-1563636619-e9143da7973b")
        )
        prefsManager.saveBahanList(defaultBahan)
    }

    private fun setupRecyclerView() {
        adapter = BahanAdapter(bahanList) { bahan ->
            toggleCart(bahan)
        }

        binding.rvBahan.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.rvBahan.adapter = adapter
    }

    private fun loadData() {
        val allBahan = prefsManager.getBahanList().toMutableList()
        val cartList = prefsManager.getCartList()

        // Update status isInCart
        allBahan.forEach { bahan ->
            bahan.isInCart = cartList.any { it.id == bahan.id }
        }

        adapter.updateData(allBahan)
    }

    private fun toggleCart(bahan: Bahan) {
        if (bahan.isInCart) {
            prefsManager.removeFromCart(bahan.id)
            Toast.makeText(requireContext(), "${bahan.nama} dihapus dari keranjang", Toast.LENGTH_SHORT).show()
        } else {
            prefsManager.addToCart(bahan)
            Toast.makeText(requireContext(), "${bahan.nama} ditambahkan ke keranjang", Toast.LENGTH_SHORT).show()
        }
        loadData()
    }

    private fun setupAddButton() {
        binding.btnAddBahan.setOnClickListener {
            val nama = binding.etNamaBahan.text.toString().trim()
            val url = binding.etUrlGambar.text.toString().trim()

            if (nama.isEmpty() || url.isEmpty()) {
                Toast.makeText(requireContext(), "Mohon isi semua field", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val newBahan = Bahan(UUID.randomUUID().toString(), nama, url)
            val currentList = prefsManager.getBahanList().toMutableList()
            currentList.add(newBahan)
            prefsManager.saveBahanList(currentList)

            binding.etNamaBahan.text?.clear()
            binding.etUrlGambar.text?.clear()

            Toast.makeText(requireContext(), "Bahan berhasil ditambahkan", Toast.LENGTH_SHORT).show()
            loadData()
        }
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