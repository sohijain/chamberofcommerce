package com.bitcot.chamberofcommerce.views

import android.media.AudioAttributes
import android.media.AudioFocusRequest
import android.media.AudioManager
import android.net.Uri
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageButton
import android.widget.MediaController
import android.widget.VideoView
import com.bitcot.chamberofcommerce.R

class FullScreenVideoActivity : AppCompatActivity() {

    private lateinit var videoView: VideoView
    private lateinit var audioManager: AudioManager
    private lateinit var audioFocusRequest: AudioFocusRequest

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_full_screen_video)

        // Get the video URI from the intent
        val videoUriString = intent.getStringExtra("videoUri")
        val videoUri = Uri.parse(videoUriString)

        // Initialize the VideoView
        videoView = findViewById(R.id.fullScreenVideoView)
        videoView.setVideoURI(videoUri)
        videoView.start()

        // Set up media controller for the VideoView
        val mediaController = MediaController(this)
        videoView.setMediaController(mediaController)
        mediaController.setAnchorView(videoView)

        // Initialize AudioManager and request audio focus
        audioManager = getSystemService(AUDIO_SERVICE) as AudioManager
        initAudioFocus()

        // Set an OnCompletionListener to finish the activity when the video playback completes
        videoView.setOnCompletionListener {
            releaseAudioFocus()
            finish()
        }

        val closeButton = findViewById<ImageButton>(R.id.closeButton)
        closeButton.setOnClickListener {
            releaseAudioFocus()
            finish()
        }
    }

    private fun initAudioFocus() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val audioAttributes = AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_MEDIA)
                .setContentType(AudioAttributes.CONTENT_TYPE_MOVIE)
                .build()

            audioFocusRequest = AudioFocusRequest.Builder(AudioManager.AUDIOFOCUS_GAIN)
                .setAudioAttributes(audioAttributes)
                .setOnAudioFocusChangeListener { focusChange ->
                    // Handle audio focus changes if needed
                }
                .build()

            audioManager.requestAudioFocus(audioFocusRequest)
        } else {
            audioManager.requestAudioFocus(
                null,
                AudioManager.STREAM_MUSIC,
                AudioManager.AUDIOFOCUS_GAIN
            )
        }
    }

    private fun releaseAudioFocus() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            audioManager.abandonAudioFocusRequest(audioFocusRequest)
        } else {
            audioManager.abandonAudioFocus(null)
        }
    }

    override fun onDestroy() {
        releaseAudioFocus()
        super.onDestroy()
    }
}