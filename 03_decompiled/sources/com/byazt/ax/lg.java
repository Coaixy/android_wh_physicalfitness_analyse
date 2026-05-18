package com.byazt.ax;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.hd.i;
import com.byazt.iv.tp;
import com.byazt.qc.SSWebView;
import com.byazt.tmb.zw;
import com.byazt.tz.TTViewStub;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DEXOAT_EXCEPTION, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class lg extends AlertDialog {
    public static volatile AtomicInteger k = new AtomicInteger(0);
    public TTViewStub ax;
    public TextView dm;
    public FrameLayout e;
    public LinearLayout eb;
    public TTViewStub ek;
    public Context ix;
    public int iy;
    public st l;
    public TextView lg;
    public com.byazt.ld.ix m;
    public ImageView mi;
    public ImageView re;
    public String sl;
    public SSWebView st;
    public com.byazt.su.ix t;
    public Intent v;

    public interface st {
        void st(Dialog dialog);
    }

    public lg(Context context, Intent intent) {
        super(context, i.mi(context, "tt_dialog_full"));
        this.iy = 0;
        this.ix = context;
        this.v = intent;
    }

    public static /* synthetic */ int ix(lg lgVar) {
        int i = lgVar.iy;
        lgVar.iy = i - 1;
        return i;
    }

    public static /* synthetic */ int l(lg lgVar) {
        int i = lgVar.iy;
        lgVar.iy = i + 1;
        return i;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        k.set(0);
        st stVar = this.l;
        if (stVar != null) {
            stVar.st(this);
        }
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        zw zwVar;
        super.onCreate(bundle);
        getWindow().clearFlags(131072);
        getWindow().setBackgroundDrawable(new ColorDrawable(-1));
        LinearLayout linearLayout = new LinearLayout(this.ix);
        this.eb = linearLayout;
        linearLayout.setBackgroundColor(-1);
        this.eb.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        this.eb.setOrientation(1);
        this.st = new SSWebView(this.ix);
        if (this.v != null && (zwVar = TTDelegateActivity.st) != null) {
            this.t = zwVar.vc();
            this.sl = this.v.getStringExtra("event_tag");
        }
        setContentView(com.byazt.jm.eb.by(this.ix));
        ix();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        getWindow().getAttributes().height = tp.eb(this.ix) - tp.l(this.ix, 50.0f);
    }

    private void l() {
        TTViewStub tTViewStub;
        this.e = (FrameLayout) findViewById(2114387634);
        this.ax = (TTViewStub) findViewById(2114387770);
        this.ek = (TTViewStub) findViewById(2114387792);
        this.e.addView(this.st, new LinearLayout.LayoutParams(-1, -1));
        int z = com.byazt.hv.dm.iy().z();
        if (z == 0) {
            TTViewStub tTViewStub2 = this.ax;
            if (tTViewStub2 != null) {
                tTViewStub2.setVisibility(0);
            }
        } else if (z == 1 && (tTViewStub = this.ek) != null) {
            tTViewStub.setVisibility(0);
        }
        ImageView imageView = (ImageView) findViewById(2114387705);
        this.re = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ax.lg.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    lg.k.set(0);
                    SSWebView sSWebView = lg.this.st;
                    if (sSWebView != null && sSWebView.canGoBack() && lg.this.iy > 1) {
                        lg.this.st.goBack();
                        lg.ix(lg.this);
                        return;
                    }
                    lg.this.dismiss();
                    lg lgVar = lg.this;
                    st stVar = lgVar.l;
                    if (stVar != null) {
                        stVar.st(lgVar);
                    }
                }
            });
        }
        ImageView imageView2 = (ImageView) findViewById(2114387704);
        this.mi = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ax.lg.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    lg.k.set(0);
                    lg.this.dismiss();
                    lg lgVar = lg.this;
                    st stVar = lgVar.l;
                    if (stVar != null) {
                        stVar.st(lgVar);
                    }
                }
            });
        }
        this.dm = (TextView) findViewById(2114387952);
        TextView textView = (TextView) findViewById(2114387627);
        this.lg = textView;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ax.lg.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    lg.this.st();
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"SetJavaScriptEnabled"})
    public void ix() {
        zw zwVar;
        l();
        if (this.dm != null && (zwVar = TTDelegateActivity.st) != null && !TextUtils.isEmpty(zwVar.af())) {
            this.dm.setText(TTDelegateActivity.st.af());
        }
        com.byazt.uq.ix.st(this.ix).st(false).ix(false).st(this.st);
        this.st.setWebViewClient(new com.byazt.uq.k(this.ix, null, 0 == true ? 1 : 0) { // from class: com.byazt.ax.lg.4
            @Override // com.byazt.uq.k, android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (webView == null) {
                    return true;
                }
                try {
                    if (TextUtils.isEmpty(str)) {
                        return true;
                    }
                    String scheme = Uri.parse(str).getScheme();
                    if (TextUtils.isEmpty(scheme)) {
                        return true;
                    }
                    String lowerCase = scheme.toLowerCase(Locale.getDefault());
                    if (!lowerCase.contains("http") && !lowerCase.contains("https")) {
                        return true;
                    }
                    webView.loadUrl(str);
                    lg.l(lg.this);
                    return true;
                } catch (Exception e) {
                    com.byazt.hd.ax.st(e);
                    return true;
                }
            }

            @Override // com.byazt.uq.k
            public boolean st(WebView webView, WebResourceRequest webResourceRequest) {
                this.dm = lg.k;
                return super.st(webView, webResourceRequest);
            }

            @Override // com.byazt.uq.k
            public boolean st(WebView webView, String str) {
                this.dm = lg.k;
                return super.st(webView, str);
            }
        });
        this.st.setJavaScriptEnabled(true);
        this.st.setDisplayZoomControls(false);
        this.st.setCacheMode(2);
        this.st.loadUrl("https://phoniex.toutiao.com");
    }

    public void st() {
        com.byazt.su.ix ixVar;
        Context context = this.ix;
        if (context == null || (ixVar = this.t) == null) {
            return;
        }
        if (this.m == null) {
            com.byazt.ld.ix ixVar2 = new com.byazt.ld.ix(context, ixVar, this.sl, true, com.byazt.va.ix.st());
            this.m = ixVar2;
            com.byazt.on.l.st(this.ix, TTDelegateActivity.st, ixVar2);
        }
        this.m.st();
    }

    public lg st(st stVar) {
        this.l = stVar;
        return this;
    }
}
