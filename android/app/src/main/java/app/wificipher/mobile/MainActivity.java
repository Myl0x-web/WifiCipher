package app.wificipher.mobile;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {
  private static final String TAG = "WifiCipher";

  @Override public void onCreate(Bundle state) {
    super.onCreate(state);
    getWindow().setStatusBarColor(Color.rgb(8, 13, 22));
    getWindow().setNavigationBarColor(Color.rgb(8, 13, 22));

    WebView view = new WebView(this);
    view.setBackgroundColor(Color.rgb(8, 13, 22));
    view.setWebViewClient(new WebViewClient() {
      @Override
      public void onReceivedError(WebView webView, WebResourceRequest request, WebResourceError error) {
        super.onReceivedError(webView, request, error);
        if (request.isForMainFrame()) {
          Log.e(TAG, "Main page load failed: " + error.getDescription());
        }
      }
    });
    view.setWebChromeClient(new WebChromeClient());
    view.getSettings().setJavaScriptEnabled(true);
    view.getSettings().setDomStorageEnabled(true);
    // The app UI is packaged in android_asset; WebView must be allowed to read it.
    view.getSettings().setAllowFileAccess(true);
    view.getSettings().setAllowContentAccess(false);
    setContentView(view);
    view.loadUrl("file:///android_asset/www/index.html");
  }
}
