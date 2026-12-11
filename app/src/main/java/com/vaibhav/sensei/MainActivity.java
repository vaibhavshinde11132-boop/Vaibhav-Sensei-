package com.vaibhav.sensei;

import android.app.Activity;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import java.util.Locale;
import java.util.UUID;

public class MainActivity extends Activity {
    private WebView webView;
    private TextToSpeech japaneseTts;
    private boolean ttsReady = false;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(0xFF101D35);
        getWindow().setNavigationBarColor(0xFF101D35);
        japaneseTts = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                int result = japaneseTts.setLanguage(Locale.JAPAN);
                ttsReady = result != TextToSpeech.LANG_MISSING_DATA && result != TextToSpeech.LANG_NOT_SUPPORTED;
            }
        });
        webView = new WebView(this);
        WebSettings s = webView.getSettings();
        s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setDatabaseEnabled(true);
        s.setAllowFileAccess(true); s.setAllowContentAccess(true); s.setMediaPlaybackRequiresUserGesture(false);
        s.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        webView.addJavascriptInterface(new JapaneseAudioBridge(), "AndroidTTS");
        webView.setWebViewClient(new WebViewClient()); webView.setWebChromeClient(new WebChromeClient());
        setContentView(webView);
        if (state == null) webView.loadUrl("file:///android_asset/index.html"); else webView.restoreState(state);
    }

    private class JapaneseAudioBridge {
        @JavascriptInterface public void speak(String text) {
            runOnUiThread(() -> {
                if (japaneseTts != null && ttsReady && text != null && !text.trim().isEmpty()) {
                    japaneseTts.speak(text, TextToSpeech.QUEUE_FLUSH, null, UUID.randomUUID().toString());
                } else {
                    Toast.makeText(MainActivity.this, "Japanese voice pack उपलब्ध नाही. Android Text-to-speech settings मध्ये Japanese voice install करा.", Toast.LENGTH_LONG).show();
                }
            });
        }
    }

    @Override protected void onSaveInstanceState(Bundle out) { super.onSaveInstanceState(out); if (webView != null) webView.saveState(out); }
    @Override public void onBackPressed() { if (webView != null && webView.canGoBack()) webView.goBack(); else super.onBackPressed(); }
    @Override protected void onDestroy() {
        if (webView != null) { webView.destroy(); webView = null; }
        if (japaneseTts != null) { japaneseTts.stop(); japaneseTts.shutdown(); japaneseTts = null; }
        super.onDestroy();
    }
}