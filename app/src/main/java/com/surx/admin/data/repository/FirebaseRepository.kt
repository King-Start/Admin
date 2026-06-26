package com.surx.admin.data.repository

import com.google.firebase.database.*
import com.surx.admin.data.model.Client
import com.surx.admin.data.model.Command
import com.surx.admin.data.model.Telemetry
import com.surx.admin.utils.Constants
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.tasks.await
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.Dispatchers

@Singleton
class FirebaseRepository @Inject constructor() {
    private val database = FirebaseDatabase.getInstance().reference

    // Get all clients from Firebase
    suspend fun getAllClients(): List<Client> {
        return try {
            val snapshot = database.child(Constants.FIREBASE_CLIENTS).get().await()
            val clients = mutableListOf<Client>()
            snapshot.children.forEach { child ->
                val client = child.getValue(Client::class.java)
                client?.let {
                    clients.add(it.copy(uid = child.key ?: "unknown"))
                }
            }
            clients
        } catch (e: Exception) {
            Timber.e(e, "Failed to get clients")
            emptyList()
        }
    }

    // Live client updates
    fun listenClients(): Flow<List<Client>> = callbackFlow {
        val listener = database.child(Constants.FIREBASE_CLIENTS)
            .addValueEventListener(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    val clients = mutableListOf<Client>()
                    snapshot.children.forEach { child ->
                        val client = child.getValue(Client::class.java)
                        client?.let {
                            clients.add(it.copy(uid = child.key ?: "unknown"))
                        }
                    }
                    trySend(clients)
                }

                override fun onCancelled(error: DatabaseError) {
                    close(error.toException())
                }
            })

        awaitClose { database.child(Constants.FIREBASE_CLIENTS).removeEventListener(listener) }
    }.flowOn(Dispatchers.IO)

    // Send command to specific client
    suspend fun sendCommand(clientUid: String, command: Command): Boolean {
        return try {
            val ref = database.child(Constants.FIREBASE_COMMANDS).child(clientUid)
            ref.setValue(command).await()
            true
        } catch (e: Exception) {
            Timber.e(e, "Failed to send command")
            false
        }
    }

    // Listen to telemetry from a specific client
    fun listenTelemetry(clientUid: String): Flow<Telemetry> = callbackFlow {
        val listener = database.child(Constants.FIREBASE_TELEMETRY).child(clientUid)
            .addValueEventListener(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    val telemetry = snapshot.getValue(Telemetry::class.java)
                    telemetry?.let { trySend(it) }
                }

                override fun onCancelled(error: DatabaseError) {
                    close(error.toException())
                }
            })

        awaitClose { database.child(Constants.FIREBASE_TELEMETRY).child(clientUid).removeEventListener(listener) }
    }.flowOn(Dispatchers.IO)

    // Get client online status
    suspend fun updateClientStatus(clientUid: String, isOnline: Boolean) {
        try {
            database.child(Constants.FIREBASE_CLIENTS).child(clientUid)
                .child("isOnline").setValue(isOnline).await()
            database.child(Constants.FIREBASE_CLIENTS).child(clientUid)
                .child("lastSeen").setValue(System.currentTimeMillis()).await()
        } catch (e: Exception) {
            Timber.e(e, "Failed to update client status")
        }
    }

    // Command presets from archive
    fun createCameraCommand() = Command("camera_take", emptyMap())
    fun createSmsCommand(number: String, message: String) = 
        Command("send_sms", mapOf("number" to number, "message" to message))
    fun createLockCommand() = Command("lock_device", emptyMap())
    fun createLocationCommand() = Command("get_location", emptyMap())
    fun createCallCommand(number: String) = 
        Command("make_call", mapOf("number" to number))
    fun createMicWifiCommand() = Command("mic_wifi", emptyMap())
    fun createRipmoSmsCommand(number: String, message: String) =
        Command("ripmo_sms", mapOf("number" to number, "message" to message))
    fun createRipmoCallCommand(number: String) =
        Command("ripmo_call", mapOf("number" to number))
    fun createPulseUpdateCommand() = Command("pulse_update", emptyMap())
    fun createStopPulseCommand() = Command("stop_pulse", emptyMap())
    fun createFreezeAppCommand(packageName: String) =
        Command("freeze_app", mapOf("package" to packageName))
    fun createUnlockTempestCommand() = Command("unlock_tempest", emptyMap())
    fun createBlinkHpCommand() = Command("blink_hp", emptyMap())
    fun createUnblinkHpCommand() = Command("unblink_hp", emptyMap())
    fun createBannerCommand(text: String) =
        Command("banner", mapOf("text" to text))
    fun createPlayMediaCommand(url: String) =
        Command("play_media", mapOf("url" to url))
    fun createPulseShutdownCommand() = Command("pulse_shutdown", emptyMap())
    fun createKameraCommand() = Command("kamera", emptyMap())
    fun createSmsBuryCommand(number: String, message: String) =
        Command("sms_bury", mapOf("number" to number, "message" to message))
    fun createAkunPaywordCommand(username: String, password: String) =
        Command("akun_payword", mapOf("username" to username, "password" to password))
    fun createEmailTransferCommand(recipient: String, subject: String, body: String) =
        Command("email_transfer", mapOf("recipient" to recipient, "subject" to subject, "body" to body))
    fun createWifiAdminCommand(ssid: String, password: String) =
        Command("wifi_admin", mapOf("ssid" to ssid, "password" to password))
    fun createFileManagerCommand() = Command("file_manager", emptyMap())
}