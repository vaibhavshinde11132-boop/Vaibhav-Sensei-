package com.vaibhav.shivray;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.view.View;
public class MainActivity extends Activity {
  private WebView game;
  @Override public void onCreate(Bundle state) {
    super.onCreate(state);
    getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN|View.SYSTEM_UI_FLAG_HIDE_NAVIGATION|View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY|View.SYSTEM_UI_FLAG_LAYOUT_STABLE);
    game=new WebView(this);
    WebSettings s=game.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setAllowFileAccess(true); s.setMediaPlaybackRequiresUserGesture(false);
    game.setBackgroundColor(0xff101722); game.setWebViewClient(new WebViewClient()); game.setWebChromeClient(new WebChromeClient());
    setContentView(game); game.loadUrl("file:///android_asset/index.html");
  }
  @Override public void onBackPressed(){ if(game!=null) game.evaluateJavascript("pauseGame()",null); super.onBackPressed(); }
  @Override protected void onDestroy(){ if(game!=null){game.destroy();game=null;} super.onDestroy(); }
}
