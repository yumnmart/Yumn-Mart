package com.yumnmart.business;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebSettings;

public class MainActivity extends Activity {
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        WebView web = new WebView(this);
        WebSettings settings = web.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        web.setWebViewClient(new WebViewClient());
        web.loadUrl("https://yumnmart.github.io/Yumn-Mart/business.html");
        setContentView(web);
    }
    @Override public void onBackPressed() {
        WebView web = (WebView) ((android.view.ViewGroup)findViewById(android.R.id.content)).getChildAt(0);
        if (web.canGoBack()) web.goBack(); else super.onBackPressed();
    }
}
