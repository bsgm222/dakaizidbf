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
        
        // 1. 媒体音量设最大
        val am = getSystemService(AUDIO_SERVICE) as AudioManager
        am.setStreamVolume(AudioManager.STREAM_MUSIC,
            am.getStreamMaxVolume(AudioManager.STREAM_MUSIC), 0)

        try {
            // 2. 尝试使用网易云专属协议唤起 App (分享链接的 ID 是 bl8gwmbt)
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("orpheus://song/bl8gwmbt"))
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(intent)
        } catch (e: Exception) {
            // 如果没装 App，兜底打开网页
            val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://163cn.tv/bl8gwmbt"))
            webIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(webIntent)
        }

        // 3. 延时尝试发送播放键
        window.decorView.postDelayed({
            (getSystemService(AUDIO_SERVICE) as AudioManager).apply {
                dispatchMediaKeyEvent(KeyEvent(KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_MEDIA_PLAY))
                dispatchMediaKeyEvent(KeyEvent(KeyEvent.ACTION_UP, KeyEvent.KEYCODE_MEDIA_PLAY))
            }
            finish()
        }, 3500)
    }
}
