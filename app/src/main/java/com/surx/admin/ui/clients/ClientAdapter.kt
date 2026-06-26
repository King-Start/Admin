package com.surx.admin.ui.clients

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.surx.admin.databinding.ItemClientBinding
import com.surx.admin.data.model.Client
import java.text.SimpleDateFormat
import java.util.Locale

class ClientAdapter(
    private val onItemClick: (Client) -> Unit
) : ListAdapter<Client, ClientAdapter.ClientViewHolder>(ClientDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ClientViewHolder {
        val binding = ItemClientBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ClientViewHolder(binding, onItemClick)
    }

    override fun onBindViewHolder(holder: ClientViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ClientViewHolder(
        private val binding: ItemClientBinding,
        private val onItemClick: (Client) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(client: Client) {
            binding.apply {
                tvClientName.text = client.name
                tvClientModel.text = "${client.model} (${client.androidVersion})"
                tvClientIp.text = client.ipAddress
                tvClientStatus.text = if (client.isOnline) "● Online" else "○ Offline"
                tvClientStatus.setTextColor(
                    if (client.isOnline) 
                        android.graphics.Color.GREEN 
                    else 
                        android.graphics.Color.RED
                )
                tvLastSeen.text = SimpleDateFormat(
                    "HH:mm:ss dd/MM/yy",
                    Locale.getDefault()
                ).format(client.lastSeen)

                root.setOnClickListener {
                    onItemClick(client)
                }
            }
        }
    }

    class ClientDiffCallback : DiffUtil.ItemCallback<Client>() {
        override fun areItemsTheSame(oldItem: Client, newItem: Client): Boolean {
            return oldItem.uid == newItem.uid
        }

        override fun areContentsTheSame(oldItem: Client, newItem: Client): Boolean {
            return oldItem == newItem
        }
    }
}