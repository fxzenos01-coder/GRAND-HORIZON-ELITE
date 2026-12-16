package com.example.runner3d

import android.annotation.SuppressLint
import android.app.Activity
import android.graphics.Color
import android.graphics.Typeface
import android.opengl.GLSurfaceView
import android.os.Bundle
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.FrameLayout
import android.widget.TextView
import kotlin.math.abs

class MainActivity : Activity() {

    private lateinit var glView: GLSurfaceView
    private lateinit var renderer: GameRenderer
    private lateinit var scoreText: TextView
    private lateinit var messageText: TextView
    private var crashShown = false

    @SuppressLint("ClickableViewAccessibility")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)

        scoreText = TextView(this).apply {
            setTextColor(Color.WHITE)
            textSize = 24f
            typeface = Typeface.DEFAULT_BOLD
            setShadowLayer(4f, 2f, 2f, Color.BLACK)
            setPadding(32, 64, 32, 0)
            text = "Score 0"
        }

        messageText = TextView(this).apply {
            setTextColor(Color.WHITE)
            textSize = 30f
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
            setShadowLayer(6f, 2f, 2f, Color.BLACK)
            text = "Swipe left / right to dodge\nSwipe up to jump"
        }

        renderer = GameRenderer { score, over, best ->
            runOnUiThread {
                scoreText.text = "Score $score    Best $best"
                if (over) {
                    crashShown = true
                    messageText.text = "Crashed!\nScore $score\n\nTap to restart"
                    messageText.visibility = View.VISIBLE
                } else if (crashShown) {
                    crashShown = false
                    messageText.visibility = View.GONE
                }
            }
        }

        glView = GLSurfaceView(this).apply {
            setEGLContextClientVersion(2)
            setRenderer(renderer)
            renderMode = GLSurfaceView.RENDERMODE_CONTINUOUSLY
        }

        val root = FrameLayout(this)
        root.addView(glView, ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT)
        root.addView(messageText, FrameLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT))
        root.addView(scoreText, FrameLayout.LayoutParams(
            ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT))
        setContentView(root)

        // Hide the intro hint after a few seconds.
        messageText.postDelayed({
            if (!crashShown) messageText.visibility = View.GONE
        }, 3500)

        var downX = 0f
        var downY = 0f
        root.setOnTouchListener { v, e ->
            when (e.actionMasked) {
                MotionEvent.ACTION_DOWN -> {
                    downX = e.x
                    downY = e.y
                }
                MotionEvent.ACTION_UP -> {
                    val dx = e.x - downX
                    val dy = e.y - downY
                    when {
                        dy < -100f && abs(dy) > abs(dx) -> renderer.jump()
                        abs(dx) > 80f -> renderer.move(if (dx > 0) 1 else -1)
                        else -> renderer.move(if (e.x < v.width / 2f) -1 else 1)
                    }
                }
            }
            true
        }
    }

    override fun onPause() {
        super.onPause()
        glView.onPause()
    }

    override fun onResume() {
        super.onResume()
        glView.onResume()
    }
}
