package com.byazt.ax;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.hd.i;
import com.byazt.hd.z;
import com.byazt.hv.jf;
import com.byazt.qc.SSWebView;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DEXOAT_EXCEPTION, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class v extends AlertDialog {
    public static volatile AtomicInteger st = new AtomicInteger(0);
    public RelativeLayout dm;
    public String eb;
    public SSWebView ix;
    public TextView k;
    public Context l;
    public RelativeLayout lg;
    public ImageView m;
    public String mi;
    public st re;
    public ImageView v;

    public interface st {
        void st(Dialog dialog);
    }

    public v(Context context, String str) {
        super(context, i.mi(context, "tt_dialog_full"));
        this.mi = str;
        this.l = context;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        st.set(0);
        st stVar = this.re;
        if (stVar != null) {
            stVar.st(this);
        }
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(com.byazt.jm.eb.uh(this.l));
        ix();
        st();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void ix() {
        this.ix = (SSWebView) findViewById(2114387763);
        TextView textView = (TextView) findViewById(2114387652);
        this.k = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ax.v.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (v.this.re != null) {
                    v.this.re.st(v.this);
                }
            }
        });
        setCanceledOnTouchOutside(false);
        this.ix.setWebViewClient(new com.byazt.uq.k(this.l, null, 0 == true ? 1 : 0) { // from class: com.byazt.ax.v.2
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
                    String lowerCase = scheme.toLowerCase(Locale.US);
                    if (!lowerCase.contains("http") && !lowerCase.contains("https")) {
                        return true;
                    }
                    webView.loadUrl(str);
                    return true;
                } catch (Exception unused) {
                    return true;
                }
            }

            @Override // com.byazt.uq.k
            public boolean st(WebView webView, WebResourceRequest webResourceRequest) {
                this.dm = v.st;
                return super.st(webView, webResourceRequest);
            }

            @Override // com.byazt.uq.k
            public boolean st(WebView webView, String str) {
                this.dm = v.st;
                return super.st(webView, str);
            }
        });
        this.ix.setJavaScriptEnabled(true);
        this.ix.setDisplayZoomControls(false);
        this.ix.setCacheMode(2);
        this.ix.loadUrl(this.eb);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(2114387883);
        this.dm = relativeLayout;
        relativeLayout.setVisibility(0);
        RelativeLayout relativeLayout2 = (RelativeLayout) findViewById(2114387894);
        this.lg = relativeLayout2;
        relativeLayout2.setVisibility(8);
        this.k.setVisibility(8);
        this.m = (ImageView) findViewById(2114387813);
        this.v = (ImageView) findViewById(2114387836);
        this.m.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ax.v.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (v.this.re != null) {
                    v.this.re.st(v.this);
                    v.st.set(0);
                }
            }
        });
        this.v.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ax.v.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    ((ClipboardManager) v.this.l.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(null, v.this.eb));
                    z.st(v.this.l, "链接复制成功", 1);
                } catch (Throwable th) {
                    com.byazt.hd.ax.st(th);
                    z.st(v.this.l, "链接复制失败", 1);
                }
            }
        });
    }

    public void st() {
        String nx = jf.ix().nx();
        if (TextUtils.isEmpty(nx)) {
            this.eb = "https://www.pangle.cn/privacy/partner";
        } else {
            this.eb = nx;
        }
        if (TextUtils.isEmpty(this.mi)) {
            return;
        }
        if (this.eb.contains("?")) {
            this.eb += "&ad_info=" + this.mi;
            return;
        }
        this.eb += "?ad_info=" + this.mi;
    }

    public v st(st stVar) {
        this.re = stVar;
        return this;
    }
}
