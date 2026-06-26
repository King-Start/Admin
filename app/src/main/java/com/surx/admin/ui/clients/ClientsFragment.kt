package com.surx.admin.ui.clients

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.surx.admin.databinding.FragmentClientsBinding
import com.surx.admin.ui.dashboard.DashboardViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ClientsFragment : Fragment() {
    private var _binding: FragmentClientsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: DashboardViewModel by viewModels()
    private lateinit var adapter: ClientAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentClientsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        adapter = ClientAdapter { client ->
            val bundle = Bundle().apply {
                putString("client_uid", client.uid)
                putString("client_name", client.name)
            }
            parentFragmentManager?.beginTransaction()
                ?.replace(com.surx.admin.R.id.nav_host_fragment, com.surx.admin.ui.command.CommandFragment::class.java, bundle)
                ?.addToBackStack(null)
                ?.commit()
        }

        binding.rvClients.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@ClientsFragment.adapter
        }
    }

    private fun observeViewModel() {
        viewModel.clients.observe(viewLifecycleOwner) { clients ->
            adapter.submitList(clients)
            binding.tvTotalClients.text = "Total: ${clients.size}"
            binding.tvOnlineCount.text = "Online: ${clients.count { it.isOnline }}"
        }

        viewModel.onlineClients.observe(viewLifecycleOwner) { online ->
            binding.tvOnlineCount.text = "Online: $online"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}