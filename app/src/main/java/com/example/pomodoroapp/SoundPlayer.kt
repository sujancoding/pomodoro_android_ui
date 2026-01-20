package com.example.pomodoroapp

import android.content.Context
import android.media.MediaPlayer
import android.media.RingtoneManager

object SoundPlayer {

    private var mediaPlayer: MediaPlayer? = null

    fun playSound(context: Context, soundName: String) {

        stop()

        when (soundName) {
            "Default" -> {
                val uri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
                val ringtone = RingtoneManager.getRingtone(context, uri)
                ringtone.play()
            }

            // ✅ These need sound files in res/raw
            "Bell" -> playRaw(context, R.raw.bell)
            "Chime" -> playRaw(context, R.raw.chime)
            "Digital" -> playRaw(context, R.raw.digital)
            "Pop" -> playRaw(context, R.raw.pop)

            else -> {
                val uri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
                val ringtone = RingtoneManager.getRingtone(context, uri)
                ringtone.play()
            }
        }
    }

    private fun playRaw(context: Context, resId: Int) {
        mediaPlayer = MediaPlayer.create(context, resId)
        mediaPlayer?.start()
    }

    fun stop() {
        mediaPlayer?.release()
        mediaPlayer = null
    }
}
