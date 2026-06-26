package com.surx.admin.ui.telemetry

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.surx.admin.databinding.FragmentTelemetryBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class TelemetryFragment : Fragment() {
    private var _binding: FragmentTelemetryBinding? = null
    private val binding get() = _binding!!
    private val viewModel: TelemetryViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTelemetryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // For demo, just show static text
        // In real implementation, listen to Firebase telemetry
        binding.tvBattery.text = "Battery: 85%"
        binding.tvLocation.text = "Location: -6.200000, 106.816666"
        binding.tvNetwork.text = "Network: WiFi (Sury22)"
        binding.tvSignal.text = "Signal: 4G - Strong"
        binding.tvWifi.text = "SSID: Sury22"
        binding.tvLastUpdate.text = "Last Update: ${System.currentTimeMillis()}"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}