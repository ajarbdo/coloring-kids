package com.bndtsstudio.coloringkids;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import com.appodeal.ads.Appodeal;
import com.appodeal.ads.initializing.ApdInitializationCallback;
import com.appodeal.ads.initializing.ApdInitializationError;
import java.util.List;

public class MainActivity extends Activity {
    private WebView web;
    private long startMs;
    private long lastInterstitialMs = 0;

    public class AdsBridge {
        @JavascriptInterface public void onDone() {
            runOnUiThread(() -> maybeShowInterstitial());
        }
    }

    private void maybeShowInterstitial() {
        if (BuildConfig.APPODEAL_APP_KEY.isEmpty()) return;
        long now = System.currentTimeMillis();
        // Cap: none in first 60s, then at most one every 3 minutes, only after «Sali!».
        if (now - startMs < 60_000) return;
        if (now - lastInterstitialMs < 180_000) return;
        if (Appodeal.isLoaded(Appodeal.INTERSTITIAL)) {
            lastInterstitialMs = now;
            Appodeal.show(this, Appodeal.INTERSTITIAL);
        }
    }

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        startMs = System.currentTimeMillis();
        web = new WebView(this);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setBuiltInZoomControls(false);
        s.setDisplayZoomControls(false);
        s.setLoadWithOverviewMode(true);
        s.setUseWideViewPort(true);
        web.setWebViewClient(new WebViewClient());
        web.addJavascriptInterface(new AdsBridge(), "AndroidAds");
        // Reserve bottom space so the banner never covers the coloring canvas.
        FrameLayout root = new FrameLayout(this);
        int bannerReserve = (int) (56 * getResources().getDisplayMetrics().density);
        FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT);
        lp.bottomMargin = BuildConfig.APPODEAL_APP_KEY.isEmpty() ? 0 : bannerReserve;
        root.addView(web, lp);
        setContentView(root);
        web.loadUrl("file:///android_asset/index.html");

        if (!BuildConfig.APPODEAL_APP_KEY.isEmpty()) {
            // Kids app: child-directed treatment BEFORE initialization (COPPA).
            Appodeal.setChildDirectedTreatment(true);
            Appodeal.initialize(this, BuildConfig.APPODEAL_APP_KEY,
                    Appodeal.BANNER | Appodeal.INTERSTITIAL,
                    new ApdInitializationCallback() {
                        @Override public void onInitializationFinished(List<ApdInitializationError> errors) {
                            Appodeal.show(MainActivity.this, Appodeal.BANNER_BOTTOM);
                        }
                    });
        }
    }

    @Override public void onBackPressed() {
        if (web != null && web.canGoBack()) web.goBack(); else super.onBackPressed();
    }
}
