package com.zecarxus.chesscompanion;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.webkit.WebViewAssetLoader;

public class MainActivity extends Activity {
    private WebView webView;
    private TextView status;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(24, 28, 24, 24);
        root.setBackgroundColor(0xff10151d);

        TextView title = new TextView(this);
        title.setText("ChessCompanion");
        title.setTextColor(0xfff1f5f9);
        title.setTextSize(26);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Android compatibility shell");
        subtitle.setTextColor(0xffaab6c5);
        subtitle.setTextSize(14);
        root.addView(subtitle);

        status = new TextView(this);
        status.setText("Checking WebView capabilities…");
        status.setTextColor(0xffdbe4ef);
        status.setPadding(0, 20, 0, 16);
        root.addView(status);

        webView = new WebView(this);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(false);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(true);
        WebViewAssetLoader loader = new WebViewAssetLoader.Builder()
            .addPathHandler("/assets/", new WebViewAssetLoader.AssetsPathHandler(this))
            .build();
        webView.setWebViewClient(new android.webkit.WebViewClient() {
            @Override public android.webkit.WebResourceResponse shouldInterceptRequest(
                WebView view, android.webkit.WebResourceRequest request) {
                return loader.shouldInterceptRequest(request.getUrl());
            }
            @Override public boolean shouldOverrideUrlLoading(WebView view, String url) {
                return true;
            }
        });
        webView.addJavascriptInterface(new Object() {
            @android.webkit.JavascriptInterface public void report(String result) {
                runOnUiThread(() -> status.setText(result));
            }
        }, "AndroidBridge");
        webView.setVisibility(WebView.INVISIBLE);
        root.addView(webView, new LinearLayout.LayoutParams(1, 1));

        Button overlay = new Button(this);
        overlay.setText("Enable floating panel");
        overlay.setOnClickListener(v -> enableOverlay());
        root.addView(overlay, new LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        Button stop = new Button(this);
        stop.setText("Stop floating panel");
        stop.setOnClickListener(v -> stopService(new Intent(this, OverlayService.class)));
        root.addView(stop, new LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        setContentView(root);
        webView.loadUrl("https://appassets.androidplatform.net/assets/wasm-check.html");
    }

    private void enableOverlay() {
        if (Settings.canDrawOverlays(this)) {
            startService(new Intent(this, OverlayService.class));
        } else {
            Intent intent = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:" + getPackageName()));
            startActivity(intent);
        }
    }

    @Override protected void onDestroy() {
        if (webView != null) webView.destroy();
        super.onDestroy();
    }
}
