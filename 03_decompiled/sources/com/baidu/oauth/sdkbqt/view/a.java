package com.baidu.oauth.sdkbqt.view;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsoluteLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.baidu.mobads.sdk.internal.b.a;
import com.baidu.oauth.sdkbqt.R;
import com.baidu.oauth.sdkbqt.auth.AuthInfo;
import com.baidu.oauth.sdkbqt.auth.BdOauthSdk;
import com.baidu.oauth.sdkbqt.auth.i;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class a extends Activity {

    /* renamed from: a, reason: collision with root package name */
    private View f3702a;
    private TextView b;
    private AuthInfo c;
    protected com.baidu.oauth.sdkbqt.auth.i oauthWebView;

    /* renamed from: com.baidu.oauth.sdkbqt.view.a$a, reason: collision with other inner class name */
    public class ViewOnClickListenerC0097a implements View.OnClickListener {
        private ViewOnClickListenerC0097a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.oauthWebView.b();
        }

        public /* synthetic */ ViewOnClickListenerC0097a(a aVar, b bVar) {
            this();
        }
    }

    private void b() {
        int i;
        int i2;
        LayoutInflater layoutInflater = (LayoutInflater) getSystemService("layout_inflater");
        AuthInfo authInfo = this.c;
        if (authInfo == null || authInfo.getFindViewDelegate() == null) {
            i = R.layout.layout_bd_oauth_sdk_loading_timeout;
            i2 = R.id.btn_retry;
        } else {
            i = this.c.getFindViewDelegate().oauthResID(a.b.c);
            i2 = this.c.getFindViewDelegate().oauthResID(a.b.h);
        }
        View inflate = layoutInflater.inflate(i, (ViewGroup) null);
        inflate.findViewById(i2).setOnClickListener(new e(this, inflate));
        this.oauthWebView.b(inflate);
    }

    private void c() {
        try {
            ProgressBar progressBar = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
            progressBar.setLayoutParams(new AbsoluteLayout.LayoutParams(-1, com.baidu.oauth.sdkbqt.a.i.a(this, 2.0f), 0, 0));
            this.oauthWebView.a(progressBar);
        } catch (Throwable th) {
            com.baidu.oauth.sdkbqt.a.d.a(th);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        onFinish();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.oauthWebView.destroy();
    }

    public void onFinish() {
        finish();
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.oauthWebView.a(i.b.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.oauthWebView.a(i.b.ON_RESUME);
    }

    public void setTitle(String str) {
        this.b.setText(str);
    }

    public void setupViews() {
        int i;
        int i2;
        int i3;
        this.oauthWebView = new com.baidu.oauth.sdkbqt.auth.i(this);
        this.oauthWebView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        AuthInfo authInfo = BdOauthSdk.getAuthInfo();
        this.c = authInfo;
        if (authInfo == null || authInfo.getFindViewDelegate() == null) {
            i = R.id.oauth_title_back;
            i2 = R.id.oauth_title;
            i3 = R.id.oauth_webview_container;
        } else {
            i = this.c.getFindViewDelegate().oauthResID(a.b.d);
            i2 = this.c.getFindViewDelegate().oauthResID(a.b.f);
            i3 = this.c.getFindViewDelegate().oauthResID(a.b.e);
        }
        this.f3702a = findViewById(i);
        this.b = (TextView) findViewById(i2);
        LinearLayout linearLayout = (LinearLayout) findViewById(i3);
        if (linearLayout != null) {
            linearLayout.addView(this.oauthWebView);
        }
        this.f3702a.setOnClickListener(new ViewOnClickListenerC0097a(this, null));
        a();
        b();
        c();
        this.oauthWebView.a(new b(this));
        this.oauthWebView.a(new c(this));
    }

    private void a() {
        int i;
        int i2;
        LayoutInflater layoutInflater = (LayoutInflater) getSystemService("layout_inflater");
        AuthInfo authInfo = this.c;
        if (authInfo == null || authInfo.getFindViewDelegate() == null) {
            i = R.layout.layout_bd_oauth_sdk_network_unavailable;
            i2 = R.id.btn_network_settings;
        } else {
            i = this.c.getFindViewDelegate().oauthResID(a.b.b);
            i2 = this.c.getFindViewDelegate().oauthResID(a.b.g);
        }
        View inflate = layoutInflater.inflate(i, (ViewGroup) null);
        inflate.findViewById(i2).setOnClickListener(new d(this));
        this.oauthWebView.a(inflate);
    }
}
