package com.example.kulizhige

import android.content.Intent
import android.media.AudioManager
import android.net.Uri
import android.os.Bundle
import android.view.KeyEvent
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val am = getSystemService(AUDIO_SERVICE) as AudioManager
        am.setStreamVolume(AudioManager.STREAM_MUSIC,
            am.getStreamMaxVolume(AudioManager.STREAM_MUSIC), 0)
        startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://163cn.tv/bl8gwmbt"))
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        window.decorView.postDelayed({
            (getSystemService(AUDIO_SERVICE) as AudioManager).apply {
                dispatchMediaKeyEvent(KeyEvent(KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_MEDIA_PLAY))
                dispatchMediaKeyEvent(KeyEvent(KeyEvent.ACTION_UP, KeyEvent.KEYCODE_MEDIA_PLAY))
            }
            finish()
        }, 3000)
    }
}
