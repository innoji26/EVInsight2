package com.innoji.evinsight2.ui.cost

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.innoji.evinsight2.data.repository.CostRepository
import com.innoji.evinsight2.databinding.FragmentCostBinding

class CostFragment : Fragment() {

    private lateinit var binding: FragmentCostBinding
    private lateinit var viewModel: CostViewModel
    private lateinit var listrikAdapter: CostAdapter
    private lateinit var bensinAdapter: CostAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentCostBinding.inflate(inflater, container, false)

        val repository = CostRepository()
        val factory = CostViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[CostViewModel::class.java]

        listrikAdapter = CostAdapter()
        bensinAdapter = CostAdapter()

        binding.rvListrik.layoutManager = LinearLayoutManager(requireContext())
        binding.rvListrik.adapter = listrikAdapter

        binding.rvBensin.layoutManager = LinearLayoutManager(requireContext())
        binding.rvBensin.adapter = bensinAdapter

        binding.btnHitung.setOnClickListener {
            val jarak = binding.etJarak.text.toString().toIntOrNull()
            if (jarak != null && jarak > 0) {
                binding.tilJarak.error = null
                viewModel.calculateCost(jarak)
            } else {
                binding.tilJarak.error = "Masukkan jarak dalam km yang valid"
            }
        }

        viewModel.listrikList.observe(viewLifecycleOwner) {
            listrikAdapter.submitList(it)
        }

        viewModel.bensinList.observe(viewLifecycleOwner) {
            bensinAdapter.submitList(it)
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { loading ->
            if (loading) {
                binding.shimmerListrik.shimmerRoot.visibility = View.VISIBLE
                binding.shimmerBensin.shimmerRoot.visibility = View.VISIBLE
                binding.rvListrik.visibility = View.GONE
                binding.rvBensin.visibility = View.GONE
            } else {
                binding.shimmerListrik.shimmerRoot.visibility = View.GONE
                binding.shimmerBensin.shimmerRoot.visibility = View.GONE
                binding.rvListrik.visibility = View.VISIBLE
                binding.rvBensin.visibility = View.VISIBLE
            }
        }

        binding.btnInfoListrik.setOnClickListener {
            AlertDialog.Builder(requireContext())
                .setTitle("Info Perhitungan Listrik")
                .setMessage("Simulasi menggunakan tarif SPKLU Rp 2.466/kWh.\n\n- Hyundai Ioniq 5 Std: 58 kWh -> Rp 143.028 -> 384 km\n- Wuling Air ev Std: 17,3 kWh -> Rp 42.662 -> 200 km")
                .setPositiveButton("Tutup", null)
                .show()
        }

        binding.btnInfoBensin.setOnClickListener {
            AlertDialog.Builder(requireContext())
                .setTitle("Info Perhitungan Bensin")
                .setMessage("Asumsi konsumsi 20 km/liter:\n\n- Pertalite: Rp 10.000/liter -> Rp 500/km\n- Pertamax: Rp 14.500/liter -> Rp 725/km")
                .setPositiveButton("Tutup", null)
                .show()
        }

        return binding.root
    }
}
