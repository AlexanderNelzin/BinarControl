package com.ddinform.advers.activities.about;

import android.os.Bundle;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.ddinform.advers.R;
import com.ddinform.advers.utils.extensions.StatusBarUtils;

/* JADX INFO: loaded from: classes.dex */
public class WebBrowserActivity extends AppCompatActivity {
    private ImageButton btnBack;
    private ProgressBar progressBar;
    private TextView tvTitle;
    private WebView webView;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        setContentView(R.layout.activity_web_browser);
        StatusBarUtils.setupStatusBar(this, 0, false);
        initViews();
        setupWebView();
        setupToolbar();
        String stringExtra = getIntent().getStringExtra("url");
        if (stringExtra != null) {
            this.webView.loadUrl(stringExtra);
        }
    }

    private void initViews() {
        this.webView = (WebView) findViewById(R.id.webView);
        this.progressBar = (ProgressBar) findViewById(R.id.progressBar);
        this.tvTitle = (TextView) findViewById(R.id.tvTitle);
        this.btnBack = (ImageButton) findViewById(R.id.btnBack);
    }

    private void setupWebView() {
        this.webView.getSettings().setJavaScriptEnabled(true);
        this.webView.getSettings().setDomStorageEnabled(true);
        this.webView.getSettings().setLoadWithOverviewMode(true);
        this.webView.getSettings().setUseWideViewPort(true);
        this.webView.setWebViewClient(new WebViewClient() { // from class: com.ddinform.advers.activities.about.WebBrowserActivity.1
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                webView.loadUrl(str);
                return true;
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                String title = webView.getTitle();
                if (title == null || title.isEmpty()) {
                    return;
                }
                WebBrowserActivity.this.tvTitle.setText(title);
            }
        });
        this.webView.setWebChromeClient(new WebChromeClient() { // from class: com.ddinform.advers.activities.about.WebBrowserActivity.2
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                if (i < 100) {
                    WebBrowserActivity.this.progressBar.setVisibility(0);
                    WebBrowserActivity.this.progressBar.setProgress(i);
                } else {
                    WebBrowserActivity.this.progressBar.setVisibility(8);
                }
            }
        });
    }

    private void setupToolbar() {
        this.btnBack.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.about.WebBrowserActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m306x15c5c1e4(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupToolbar$0$com-ddinform-advers-activities-about-WebBrowserActivity, reason: not valid java name */
    /* synthetic */ void m306x15c5c1e4(View view) {
        if (this.webView.canGoBack()) {
            this.webView.goBack();
        } else {
            finish();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.webView.canGoBack()) {
            this.webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
