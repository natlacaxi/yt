package fr.talco.watcher

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient

class MainActivity : Activity() {
    private lateinit var web: WebView
    private var custom: View? = null
    private var customCb: WebChromeClient.CustomViewCallback? = null
    private val chrome = object : WebChromeClient() {
        override fun onShowCustomView(view: View, cb: CustomViewCallback) {
            custom = view; customCb = cb
            setContentView(view)
            window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_FULLSCREEN or
                View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY or
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE
        }
        override fun onHideCustomView() {
            window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_VISIBLE
            setContentView(web)
            customCb?.onCustomViewHidden()
            custom = null
        }
    }

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        web = WebView(this)
        web.setBackgroundColor(Color.BLACK)
        setContentView(web)
        web.settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true
            mediaPlaybackRequiresUserGesture = false
            allowFileAccess = true
        }
        web.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(v: WebView, r: WebResourceRequest): Boolean {
                if (!r.isForMainFrame || r.url.scheme == "file") return false
                startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(r.url.toString())))
                return true
            }
        }
        web.webChromeClient = chrome
        web.loadUrl("file:///android_asset/index.html")
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        if (custom != null) { chrome.onHideCustomView(); return }
        web.evaluateJavascript("document.getElementById('watch').style.display==='block'") { r ->
            if (r == "true") web.evaluateJavascript("quitter()", null) else finish()
        }
    }
}
