package com.surx.admin.ui.command

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.surx.admin.databinding.FragmentCommandBinding
import com.surx.admin.R
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class CommandFragment : Fragment() {
    private var _binding: FragmentCommandBinding? = null
    private val binding get() = _binding!!
    private val viewModel: CommandViewModel by viewModels()
    private var clientUid: String = ""
    private var clientName: String = "Unknown"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        clientUid = arguments?.getString("client_uid") ?: ""
        clientName = arguments?.getString("client_name") ?: "Unknown"
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCommandBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.tvClientName.text = clientName
        binding.tvClientUid.text = "UID: $clientUid"
        setupListeners()
        observeViewModel()
    }

    private fun setupListeners() {
        // Quick commands (from archive)
        binding.btnKamera.setOnClickListener { sendCommand("kamera", emptyMap()) }
        binding.btnSmsBury.setOnClickListener { 
            showSmsDialog("sms_bury")
        }
        binding.btnSmsLainnya.setOnClickListener { 
            showSmsDialog("sms_lainnya")
        }
        binding.btnPanggilan.setOnClickListener { 
            showCallDialog()
        }
        binding.btnBilam.setOnClickListener { 
            sendCommand("bilam", emptyMap()) 
        }
        binding.btnGambar.setOnClickListener { 
            sendCommand("gambar", emptyMap()) 
        }
        binding.btnBaterai.setOnClickListener { 
            sendCommand("baterai", emptyMap()) 
        }
        binding.btnLock.setOnClickListener { 
            sendCommand("lock_device", emptyMap()) 
        }
        binding.btnUnlock.setOnClickListener { 
            sendCommand("unlock_tempest", emptyMap()) 
        }
        binding.btnCamera.setOnClickListener { 
            sendCommand("camera_take", emptyMap()) 
        }
        binding.btnLocation.setOnClickListener { 
            sendCommand("get_location", emptyMap()) 
        }
        binding.btnMicWifi.setOnClickListener { 
            sendCommand("mic_wifi", emptyMap()) 
        }
        binding.btnRipmoSms.setOnClickListener { 
            showSmsDialog("ripmo_sms")
        }
        binding.btnRipmoCall.setOnClickListener { 
            showCallDialog()
        }
        binding.btnPulseUpdate.setOnClickListener { 
            sendCommand("pulse_update", emptyMap()) 
        }
        binding.btnStopPulse.setOnClickListener { 
            sendCommand("stop_pulse", emptyMap()) 
        }
        binding.btnFreezeApp.setOnClickListener { 
            showFreezeDialog()
        }
        binding.btnBanner.setOnClickListener { 
            showBannerDialog()
        }
        binding.btnPlayMedia.setOnClickListener { 
            showMediaDialog()
        }
        binding.btnStopMedia.setOnClickListener { 
            sendCommand("stop_media", emptyMap()) 
        }
        binding.btnBlinkHp.setOnClickListener { 
            sendCommand("blink_hp", emptyMap()) 
        }
        binding.btnUnblinkHp.setOnClickListener { 
            sendCommand("unblink_hp", emptyMap()) 
        }
        binding.btnPulseShutdown.setOnClickListener { 
            sendCommand("pulse_shutdown", emptyMap()) 
        }
        binding.btnAkunPayword.setOnClickListener { 
            showAkunPaywordDialog()
        }
        binding.btnEmailTransfer.setOnClickListener { 
            showEmailTransferDialog()
        }
        binding.btnWifiAdmin.setOnClickListener { 
            showWifiAdminDialog()
        }
        binding.btnFileManager.setOnClickListener { 
            sendCommand("file_manager", emptyMap()) 
        }
    }

    private fun sendCommand(command: String, payload: Map<String, Any>) {
        if (clientUid.isEmpty()) {
            Toast.makeText(requireContext(), "Tidak ada client yang dipilih", Toast.LENGTH_SHORT).show()
            return
        }
        viewModel.sendCommand(clientUid, command, payload)
    }

    // Tambahkan fungsi-fungsi ini di CommandFragment.kt

private fun showSmsDialog(type: String) {
    val dialogView = layoutInflater.inflate(R.layout.dialog_sms, null)
    val etNumber = dialogView.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.etNumber)
    val etMessage = dialogView.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.etMessage)

    AlertDialog.Builder(requireContext())
        .setTitle("Kirim SMS ($type)")
        .setView(dialogView)
        .setPositiveButton("Kirim") { _, _ ->
            val number = etNumber.text.toString()
            val message = etMessage.text.toString()
            if (number.isNotEmpty() && message.isNotEmpty()) {
                val payload = mapOf("number" to number, "message" to message)
                sendCommand(type, payload)
            } else {
                Toast.makeText(requireContext(), "Nomor & Pesan harus diisi", Toast.LENGTH_SHORT).show()
            }
        }
        .setNegativeButton("Batal", null)
        .show()
}

private fun showCallDialog() {
    val dialogView = layoutInflater.inflate(R.layout.dialog_call, null)
    val etNumber = dialogView.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.etNumber)

    AlertDialog.Builder(requireContext())
        .setTitle("Panggilan")
        .setView(dialogView)
        .setPositiveButton("Panggil") { _, _ ->
            val number = etNumber.text.toString()
            if (number.isNotEmpty()) {
                sendCommand("panggilan", mapOf("number" to number))
            } else {
                Toast.makeText(requireContext(), "Nomor harus diisi", Toast.LENGTH_SHORT).show()
            }
        }
        .setNegativeButton("Batal", null)
        .show()
}

private fun showFreezeDialog() {
    val dialogView = layoutInflater.inflate(R.layout.dialog_freeze, null)
    val etPackage = dialogView.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.etPackage)

    AlertDialog.Builder(requireContext())
        .setTitle("Freeze App")
        .setView(dialogView)
        .setPositiveButton("Freeze") { _, _ ->
            val packageName = etPackage.text.toString()
            if (packageName.isNotEmpty()) {
                sendCommand("freeze_app", mapOf("package" to packageName))
            } else {
                Toast.makeText(requireContext(), "Package name harus diisi", Toast.LENGTH_SHORT).show()
            }
        }
        .setNegativeButton("Batal", null)
        .show()
}

private fun showBannerDialog() {
    val dialogView = layoutInflater.inflate(R.layout.dialog_banner, null)
    val etText = dialogView.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.etBannerText)

    AlertDialog.Builder(requireContext())
        .setTitle("Tampilkan Banner")
        .setView(dialogView)
        .setPositiveButton("Tampilkan") { _, _ ->
            val text = etText.text.toString()
            if (text.isNotEmpty()) {
                sendCommand("banner", mapOf("text" to text))
            } else {
                Toast.makeText(requireContext(), "Text harus diisi", Toast.LENGTH_SHORT).show()
            }
        }
        .setNegativeButton("Batal", null)
        .show()
}

private fun showMediaDialog() {
    val dialogView = layoutInflater.inflate(R.layout.dialog_media, null)
    val etUrl = dialogView.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.etMediaUrl)

    AlertDialog.Builder(requireContext())
        .setTitle("Play Media")
        .setView(dialogView)
        .setPositiveButton("Play") { _, _ ->
            val url = etUrl.text.toString()
            if (url.isNotEmpty()) {
                sendCommand("play_media", mapOf("url" to url))
            } else {
                Toast.makeText(requireContext(), "URL harus diisi", Toast.LENGTH_SHORT).show()
            }
        }
        .setNegativeButton("Batal", null)
        .show()
}

private fun showAkunPaywordDialog() {
    val dialogView = layoutInflater.inflate(R.layout.dialog_akun_payword, null)
    val etUsername = dialogView.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.etUsername)
    val etPassword = dialogView.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.etPassword)

    AlertDialog.Builder(requireContext())
        .setTitle("Akun Payword")
        .setView(dialogView)
        .setPositiveButton("Simpan") { _, _ ->
            val username = etUsername.text.toString()
            val password = etPassword.text.toString()
            if (username.isNotEmpty() && password.isNotEmpty()) {
                sendCommand("akun_payword", mapOf("username" to username, "password" to password))
            } else {
                Toast.makeText(requireContext(), "Username & Password harus diisi", Toast.LENGTH_SHORT).show()
            }
        }
        .setNegativeButton("Batal", null)
        .show()
}

private fun showEmailTransferDialog() {
    val dialogView = layoutInflater.inflate(R.layout.dialog_email_transfer, null)
    val etRecipient = dialogView.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.etRecipient)
    val etSubject = dialogView.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.etSubject)
    val etBody = dialogView.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.etBody)

    AlertDialog.Builder(requireContext())
        .setTitle("Email Transfer")
        .setView(dialogView)
        .setPositiveButton("Kirim") { _, _ ->
            val recipient = etRecipient.text.toString()
            val subject = etSubject.text.toString()
            val body = etBody.text.toString()
            if (recipient.isNotEmpty()) {
                sendCommand("email_transfer", mapOf("recipient" to recipient, "subject" to subject, "body" to body))
            } else {
                Toast.makeText(requireContext(), "Recipient harus diisi", Toast.LENGTH_SHORT).show()
            }
        }
        .setNegativeButton("Batal", null)
        .show()
}

private fun showWifiAdminDialog() {
    val dialogView = layoutInflater.inflate(R.layout.dialog_wifi_admin, null)
    val etSsid = dialogView.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.etSsid)
    val etPassword = dialogView.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.etPassword)

    AlertDialog.Builder(requireContext())
        .setTitle("WiFi Admin")
        .setView(dialogView)
        .setPositiveButton("Simpan") { _, _ ->
            val ssid = etSsid.text.toString()
            val password = etPassword.text.toString()
            if (ssid.isNotEmpty()) {
                sendCommand("wifi_admin", mapOf("ssid" to ssid, "password" to password))
            } else {
                Toast.makeText(requireContext(), "SSID harus diisi", Toast.LENGTH_SHORT).show()
            }
        }
        .setNegativeButton("Batal", null)
        .show()
}


    private fun observeViewModel() {
        lifecycleScope.launch {
            viewModel.commandResult.collect { result ->
                Toast.makeText(
                    requireContext(),
                    result.message,
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}