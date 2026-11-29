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
        
        // 1. 媒体音量拉满
        val am = getSystemService(AUDIO_SERVICE) as AudioManager
        am.setStreamVolume(AudioManager.STREAM_MUSIC,
            am.getStreamMaxVolume(AudioManager.STREAM_MUSIC), 0)

        // 2. 强制把短链接交给网易云 App 解析（无视系统默认浏览器）
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://163cn.tv/bl8gwmbt"))
        intent.setPackage("com.netease.cloudmusic") // 锁定网易云包名
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        
        try {
            startActivity(intent)
        } catch (e: Exception) {
            // 如果对方没装网易云 App，才用浏览器打开
            val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://163cn.tv/bl8gwmbt"))
            webIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(webIntent)
        }

        // 3. 延迟 3.5 秒尝试发送“播放”指令
        window.decorView.postDelayed({
            (getSystemService(AUDIO_SERVICE) as AudioManager).apply {
                dispatchMediaKeyEvent(KeyEvent(KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_MEDIA_PLAY))
                dispatchMediaKeyEvent(KeyEvent(KeyEvent.ACTION_UP, KeyEvent.KEYCODE_MEDIA_PLAY))
            }
            finish()
        }, 3500)
    }
}
