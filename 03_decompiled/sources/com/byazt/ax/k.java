package com.byazt.ax;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.widget.TextView;
import com.byazt.hd.i;
import com.byazt.qc.SSWebView;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DEXOAT_EXCEPTION, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k extends AlertDialog {
    public static volatile AtomicInteger re = new AtomicInteger(0);
    public st eb;
    public Context ix;
    public String k;
    public TextView l;
    public String mi;
    public SSWebView st;

    public interface st {
        void st(Dialog dialog);
    }

    public k(Context context, String str, String str2) {
        super(context, i.mi(context, "tt_dialog_full"));
        this.ix = context;
        this.mi = str2;
        this.k = str;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        re.set(0);
        st stVar = this.eb;
        if (stVar != null) {
            stVar.st(this);
        }
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(com.byazt.jm.eb.an(getContext()));
        st();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void st() {
        this.st = (SSWebView) findViewById(2114387839);
        this.l = (TextView) findViewById(2114387912);
        ((TextView) findViewById(2114387696)).setText(this.mi);
        this.l.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ax.k.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                k.re.set(0);
                k kVar = k.this;
                st stVar = kVar.eb;
                if (stVar != null) {
                    stVar.st(kVar);
                }
            }
        });
        setCanceledOnTouchOutside(false);
        this.st.setWebViewClient(new com.byazt.uq.k(this.ix, null, 0 == true ? 1 : 0) { // from class: com.byazt.ax.k.2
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
                    return true;
                } catch (Exception e) {
                    com.byazt.hd.ax.st(e);
                    return true;
                }
            }

            @Override // com.byazt.uq.k
            public boolean st(WebView webView, WebResourceRequest webResourceRequest) {
                this.dm = k.re;
                return super.st(webView, webResourceRequest);
            }

            @Override // com.byazt.uq.k
            public boolean st(WebView webView, String str) {
                this.dm = k.re;
                return super.st(webView, str);
            }
        });
        this.st.setJavaScriptEnabled(true);
        this.st.setDisplayZoomControls(false);
        this.st.setCacheMode(2);
        this.st.loadUrl(this.k);
    }

    public k st(st stVar) {
        this.eb = stVar;
        return this;
    }
}
