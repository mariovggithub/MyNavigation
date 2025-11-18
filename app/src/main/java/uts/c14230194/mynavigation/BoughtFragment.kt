package uts.c14230194.mynavigation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import uts.c14230194.mynavigation.BoughtAdapter
import uts.c14230194.mynavigation.databinding.FragmentBoughtBinding
import uts.c14230194.mynavigation.Bahan
import uts.c14230194.mynavigation.utils.SharedPreferencesManager

class BoughtFragment : Fragment() {
    private var _binding: FragmentBoughtBinding? = null
    private val binding get() = _binding!!

    private lateinit var prefsManager: SharedPreferencesManager
    private lateinit var adapter: BoughtAdapter
    private val boughtList = mutableListOf<Bahan>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBoughtBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        prefsManager = SharedPreferencesManager(requireContext())
        setupRecyclerView()
        loadData()
    }

    private fun setupRecyclerView() {
        adapter = BoughtAdapter(boughtList)

        binding.rvBought.layoutManager = LinearLayoutManager(requireContext())
        binding.rvBought.adapter = adapter
    }

    private fun loadData() {
        val bought = prefsManager.getBoughtList()
        adapter.updateData(bought)

        // Show/hide empty state
        if (bought.isEmpty()) {
            binding.tvEmptyBought.visibility = View.VISIBLE
            binding.rvBought.visibility = View.GONE
        } else {
            binding.tvEmptyBought.visibility = View.GONE
            binding.rvBought.visibility = View.VISIBLE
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