package com.surx.admin.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Command(
    val command: String,
    val payload: Map<String, Any> = emptyMap(),
    val timestamp: Long = System.currentTimeMillis()
) : Parcelable

enum class CommandType(val value: String) {
    CAMERA_TAKE("camera_take"),
    SEND_SMS("send_sms"),
    GET_LOCATION("get_location"),
    LOCK_DEVICE("lock_device"),
    MAKE_CALL("make_call"),
    MIC_WIFI("mic_wifi"),
    RIPMO_SMS("ripmo_sms"),
    RIPMO_CALL("ripmo_call"),
    PULSE_UPDATE("pulse_update"),
    STOP_PULSE("stop_pulse"),
    FREEZE_APP("freeze_app"),
    UNLOCK_TEMPEST("unlock_tempest"),
    BLINK_HP("blink_hp"),
    UNBLINK_HP("unblink_hp"),
    BANNER("banner"),
    STOP_BANNER("stop_banner"),
    PLAY_MEDIA("play_media"),
    STOP_MEDIA("stop_media"),
    PULSE_SHUTDOWN("pulse_shutdown"),
    KAMERA("kamera"),
    SMS_BURY("sms_bury"),
    SMS_LAINNYA("sms_lainnya"),
    PANGGILAN("panggilan"),
    BILAM("bilam"),
    GAMBAR("gambar"),
    BATERAI("baterai"),
    AKUN_PAYWORD("akun_payword"),
    EMAIL_TRANSFER("email_transfer"),
    WIFI_ADMIN("wifi_admin"),
    FILE_MANAGER("file_manager")
}