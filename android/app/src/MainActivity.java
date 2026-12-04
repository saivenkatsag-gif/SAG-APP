package com.sagdrones.app;

import android.os.Bundle;
import android.webkit.WebView;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {

    @Override
    public void onBackPressed() {
        WebView webView = getBridge().getWebView();
        if (webView != null && webView.canGoBack()) {
            webView.goBack();
        } else {
            // Inject a custom event into the React app
            webView.evaluateJavascript(
                    "window.dispatchEvent(new CustomEvent('capacitorBackButton'))",
                    null
            );
        }
    }
}