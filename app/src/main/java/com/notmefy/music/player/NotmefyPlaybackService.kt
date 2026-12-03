package com.notmefy.music.player

import android.media.audiofx.BassBoost
import android.media.audiofx.Equalizer
import androidx.annotation.OptIn
import androidx.media3.common.AudioAttributes
import androidx.media3.common.C
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.session.MediaSession
import androidx.media3.session.MediaSessionService

class NotmefyPlaybackService : MediaSessionService() {

    private var mediaSession: MediaSession? = null
    private var equalizer: Equalizer? = null
    private var bassBoost: BassBoost? = null

    @OptIn(UnstableApi::class)
    override fun onCreate() {
        super.onCreate()
        val audioAttributes = AudioAttributes.Builder()
            .setUsage(C.USAGE_MEDIA)
            .setContentType(C.AUDIO_CONTENT_TYPE_MUSIC)
            .build()

        val player = ExoPlayer.Builder(this)
            .setAudioAttributes(audioAttributes, true)
            .setHandleAudioBecomingNoisy(true)
            .build()

        player.addListener(object : Player.Listener {
            override fun onAudioSessionIdChanged(audioSessionId: Int) {
                attachHardwareAudioFx(audioSessionId)
            }
        })

        mediaSession = MediaSession.Builder(this, player).build()
        ActiveAudioFxController.onBandChanged = { band, levelMb ->
            try {
                equalizer?.setBandLevel(band.toShort(), levelMb)
            } catch (_: Exception) {
            }
        }
        ActiveAudioFxController.onBassChanged = { strength ->
            try {
                bassBoost?.setStrength(strength)
            } catch (_: Exception) {
            }
        }
    }

    private fun attachHardwareAudioFx(sessionId: Int) {
        if (sessionId == C.AUDIO_SESSION_ID_UNSET) return
        try {
            equalizer?.release()
            bassBoost?.release()

            equalizer = Equalizer(0, sessionId).apply {
                enabled = true
            }
            bassBoost = BassBoost(0, sessionId).apply {
                enabled = true
                setStrength(250)
            }
        } catch (_: Exception) {
        }
    }

    override fun onGetSession(controllerInfo: MediaSession.ControllerInfo): MediaSession? {
        return mediaSession
    }

    override fun onDestroy() {
        equalizer?.release()
        bassBoost?.release()
        mediaSession?.run {
            player.release()
            release()
            mediaSession = null
        }
        super.onDestroy()
    }
}

object ActiveAudioFxController {
    var onBandChanged: ((Int, Short) -> Unit)? = null
    var onBassChanged: ((Short) -> Unit)? = null
}
