package com.yfanads.android.adx.webview;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.hihonor.adsdk.base.c;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.yfanads.android.adx.R;
import com.yfanads.android.adx.utils.d;
import com.yfanads.android.adx.webview.AdxWebViewActivity;
import com.yfanads.android.adx.webview.client.c;
import com.yfanads.android.adx.webview.view.WebViewPage;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class AdxWebViewActivity extends Activity {
    public static final /* synthetic */ int e = 0;

    /* renamed from: a, reason: collision with root package name */
    public WebViewPage f12511a;
    public String b;
    public String c;
    public boolean d;

    public class a extends c {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TextView f12512a;

        public a(TextView textView) {
            this.f12512a = textView;
        }

        @Override // com.yfanads.android.adx.webview.client.c, android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            String title = webView.getTitle();
            if (!TextUtils.isEmpty(title)) {
                com.yfanads.android.adx.utils.a.a("AdxWebViewActivity title " + title);
                this.f12512a.setText(title);
            }
            AdxWebViewActivity.this.f12511a.b.setVisibility(8);
            if (TextUtils.isEmpty(AdxWebViewActivity.this.c)) {
                return;
            }
            AdxWebViewActivity adxWebViewActivity = AdxWebViewActivity.this;
            if (adxWebViewActivity.d) {
                return;
            }
            adxWebViewActivity.d = true;
            try {
                Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse(AdxWebViewActivity.this.c));
                intent.addFlags(268435456);
                AdxWebViewActivity.this.startActivity(intent);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.yfanads.android.adx.webview.client.c, android.webkit.WebViewClient
        public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            AdxWebViewActivity.this.f12511a.b.setVisibility(0);
        }

        @Override // com.yfanads.android.adx.webview.client.c, android.webkit.WebViewClient
        public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            AdxWebViewActivity.this.f12511a.b.setVisibility(8);
        }

        @Override // com.yfanads.android.adx.webview.client.c, android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
    }

    public class b extends com.yfanads.android.adx.webview.client.b {
        public b() {
        }

        @Override // com.yfanads.android.adx.webview.client.b, android.webkit.WebChromeClient
        public final void onProgressChanged(WebView webView, int i) {
            if (i >= 100) {
                AdxWebViewActivity.this.f12511a.b.setVisibility(8);
            } else {
                if (AdxWebViewActivity.this.f12511a.b.getVisibility() == 8) {
                    AdxWebViewActivity.this.f12511a.b.setVisibility(0);
                }
                AdxWebViewActivity.this.f12511a.b.setProgress(i);
            }
            super.onProgressChanged(webView, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(View view) {
        setResult(101);
        finish();
    }

    public final void a() {
        TextView textView = (TextView) findViewById(R.id.tev_title);
        ImageView imageView = (ImageView) findViewById(R.id.img_back);
        ImageView imageView2 = (ImageView) findViewById(R.id.img_close);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.layout_web_view);
        WebViewPage webViewPage = new WebViewPage(this);
        this.f12511a = webViewPage;
        frameLayout.addView(webViewPage);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: o0oOo0O0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AdxWebViewActivity.this.a(view);
            }
        });
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: o0O0oo00
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AdxWebViewActivity.this.b(view);
            }
        });
        this.f12511a.setWebViewClient(new a(textView));
        this.f12511a.setWebChromeClient(new b());
        this.f12511a.setDownloadListener(new com.yfanads.android.adx.webview.client.a(getApplicationContext()));
        WebViewPage webViewPage2 = this.f12511a;
        String str = this.b;
        com.yfanads.android.adx.webview.settings.a aVar = webViewPage2.f12518a.b;
        boolean z = !("file://".equals(str) || "content://".equals(str));
        aVar.b = z;
        aVar.f12516a.setJavaScriptEnabled(z);
        webViewPage2.f12518a.loadUrl(str);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        WebViewPage webViewPage = this.f12511a;
        if (webViewPage != null) {
            if (webViewPage.f12518a.canGoBack()) {
                webViewPage.f12518a.goBack();
                return;
            }
            com.yfanads.android.adx.utils.a.a("AdxWebViewActivity onBackPressed setResult");
            setResult(101);
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        d.b(this);
        d.a(this);
        setContentView(R.layout.activity_adx_web_view);
        this.b = getIntent().getStringExtra("url");
        this.c = getIntent().getStringExtra(c.r1.hnadsd);
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        onBackPressed();
    }
}
