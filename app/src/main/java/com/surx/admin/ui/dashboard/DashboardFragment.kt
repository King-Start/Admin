package com.surx.admin.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.surx.admin.R
import com.surx.admin.databinding.FragmentDashboardBinding
import dagger.hilt.android.AndroidEntryPoint
import androidx.fragment.app.viewModels
import com.surx.admin.ui.clients.ClientAdapter
import android.widget.Toast

@AndroidEntryPoint
class DashboardFragment : Fragment() {
    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!
    private val viewModel: DashboardViewModel by viewModels()
    private lateinit var adapter: ClientAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        adapter = ClientAdapter { client ->
            // Navigate to command fragment with client
            val bundle = Bundle().apply {
                putString("client_uid", client.uid)
                putString("client_name", client.name)
            }
            parentFragmentManager?.beginTransaction()
                ?.replace(R.id.nav_host_fragment, CommandFragment::class.java, bundle)
                ?.addToBackStack(null)
                ?.commit()
        }

        binding.rvClients.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@DashboardFragment.adapter
        }
    }

    private fun observeViewModel() {
        viewModel.clients.observe(viewLifecycleOwner) { clients ->
            adapter.submitList(clients)
            binding.tvClientCount.text = "${clients.size} devices"
        }

        viewModel.onlineClients.observe(viewLifecycleOwner) { online ->
            binding.tvOnlineCount.text = "$online online"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}