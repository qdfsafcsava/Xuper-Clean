
package com.xuper.clean

import android.app.Activity
import android.os.Bundle
import android.view.ViewGroup
import android.widget.*
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView

class MainActivity : Activity() {

    private var player: ExoPlayer? = null
    private lateinit var playerView: PlayerView
    private lateinit var urlInput: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 24, 24, 24)
        }

        val title = TextView(this).apply {
            text = "Xuper Clean"
            textSize = 26f
        }

        urlInput = EditText(this).apply {
            hint = "Pegá tu URL M3U8 o de video HTTPS"
        }

        val button = Button(this).apply {
            text = "REPRODUCIR"
        }

        playerView = PlayerView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 240
            )
        }

        layout.addView(title)
        layout.addView(urlInput)
        layout.addView(button)
        layout.addView(playerView)

        setContentView(layout)

        player = ExoPlayer.Builder(this).build()
        playerView.player = player

        button.setOnClickListener {
            val url = urlInput.text.toString().trim()

            if (!url.startsWith("https://")) {
                Toast.makeText(
                    this,
                    "Ingresá una URL HTTPS válida",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            player?.setMediaItem(MediaItem.fromUri(url))
            player?.prepare()
            player?.play()
        }
    }

    override fun onDestroy() {
        playerView.player = null
        player?.release()
        player = null
        super.onDestroy()
    }
}
