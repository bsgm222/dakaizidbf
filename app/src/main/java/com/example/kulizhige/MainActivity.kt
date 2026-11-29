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

        // 2. 强制打开网易云 App 并定位到这首歌
        // 注意：这里改用了网易云底层的 "webview" 协议，并强制指定网易云的包名
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://music.163.com/song?id=1997152691"))
            intent.setPackage("com.netease.cloudmusic") // 强制指定网易云App
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(intent)
        } catch (e: Exception) {
            // 如果对方手机没装网易云，则直接打开网页版
            val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://music.163.com/song?id=1997152691"))
            webIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(webIntent)
        }

        // 3. 延时3.5秒后尝试发送播放键
        window.decorView.postDelayed({
            (getSystemService(AUDIO_SERVICE) as AudioManager).apply {
                dispatchMediaKeyEvent(KeyEvent(KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_MEDIA_PLAY))
                dispatchMediaKeyEvent(KeyEvent(KeyEvent.ACTION_UP, KeyEvent.KEYCODE_MEDIA_PLAY))
            }
            finish()
        }, 3500)
    }
}
