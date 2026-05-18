package com.tianmu.biz.web;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.webkit.SslErrorHandler;
import android.webkit.WebViewClient;
import com.tencent.smtt.sdk.WebView;
import com.tianmu.apilib.utils.QuickAppLinkUtil;
import com.tianmu.c.p.q;
import com.tianmu.http.constant.HttpConstant;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b extends WebViewClient {

    /* renamed from: a, reason: collision with root package name */
    private f f10410a;
    private BaseWebActivity b;
    private AlertDialog c;
    private String e;
    private boolean g;
    private boolean h;
    private Handler d = new Handler(Looper.getMainLooper());
    private List<String> f = new ArrayList();

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final SslErrorHandler f10411a;
        final b b;

        public a(b bVar, SslErrorHandler sslErrorHandler) {
            this.b = bVar;
            this.f10411a = sslErrorHandler;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.a(this.f10411a);
        }
    }

    /* renamed from: com.tianmu.biz.web.b$b, reason: collision with other inner class name */
    public class DialogInterfaceOnClickListenerC1049b implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final SslErrorHandler f10412a;

        public DialogInterfaceOnClickListenerC1049b(b bVar, SslErrorHandler sslErrorHandler) {
            this.f10412a = sslErrorHandler;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            this.f10412a.cancel();
        }
    }

    public class c implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final SslErrorHandler f10413a;

        public c(b bVar, SslErrorHandler sslErrorHandler) {
            this.f10413a = sslErrorHandler;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            this.f10413a.proceed();
        }
    }

    public class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final String f10414a;
        final boolean b;
        final b c;

        public d(b bVar, String str, boolean z) {
            this.c = bVar;
            this.f10414a = str;
            this.b = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.c.f10410a != null) {
                this.c.f10410a.checkStartDownload(this.f10414a, this.b);
            }
        }
    }

    public class e implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final String f10415a;
        final b b;

        public e(b bVar, String str) {
            this.b = bVar;
            this.f10415a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.b.b != null) {
                try {
                    if (this.f10415a.startsWith(WebView.SCHEME_TEL)) {
                        Intent intent = new Intent("android.intent.action.DIAL");
                        intent.setData(Uri.parse(this.f10415a));
                        intent.addFlags(268435456);
                        this.b.b.startActivity(intent);
                    } else {
                        q.b().b(this.b.b, this.f10415a);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public interface f {
        void checkStartDownload(String str, boolean z);
    }

    public b(BaseWebActivity baseWebActivity) {
        this.b = baseWebActivity;
    }

    private void c(String str) {
        Handler handler;
        if (!q.b().a() || (handler = this.d) == null) {
            return;
        }
        handler.post(new e(this, str));
    }

    @Override // android.webkit.WebViewClient
    public void onFormResubmission(android.webkit.WebView webView, Message message, Message message2) {
        super.onFormResubmission(webView, message, message2);
        message2.sendToTarget();
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(android.webkit.WebView webView, String str) {
        super.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(android.webkit.WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        if (Build.VERSION.SDK_INT >= 35) {
            a(webView);
        }
        if (this.h) {
            return;
        }
        this.h = true;
        this.f.add(str);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(android.webkit.WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(android.webkit.WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        Handler handler = this.d;
        if (handler != null) {
            handler.post(new a(this, sslErrorHandler));
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(android.webkit.WebView webView, String str) {
        if (str != null) {
            if (QuickAppLinkUtil.isFilterLandingPageQuickLink(str)) {
                if (this.g) {
                    return true;
                }
                this.g = true;
                this.f.add(str);
                com.tianmu.h.a.a(this.f, this.e);
                return true;
            }
            if (str.contains(com.huawei.hms.ads.dynamicloader.b.b)) {
                a(str, true);
                return true;
            }
            if (!str.startsWith("http://") && !str.startsWith(HttpConstant.HTTPS)) {
                c(str);
                return true;
            }
        }
        return false;
    }

    public void a() {
        AlertDialog alertDialog = this.c;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.c = null;
        }
        this.f10410a = null;
        this.b = null;
        Handler handler = this.d;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.d = null;
        }
        List<String> list = this.f;
        if (list != null) {
            list.clear();
        }
        this.h = false;
        this.g = false;
    }

    public void b(String str) {
        this.e = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(SslErrorHandler sslErrorHandler) {
        BaseWebActivity baseWebActivity;
        if (sslErrorHandler == null || (baseWebActivity = this.b) == null) {
            return;
        }
        if (this.c == null) {
            AlertDialog.Builder builder = new AlertDialog.Builder(baseWebActivity);
            builder.setTitle("SSL证书授权错误");
            builder.setMessage("确定继续访问该网址吗？");
            builder.setNegativeButton("取消", new DialogInterfaceOnClickListenerC1049b(this, sslErrorHandler));
            builder.setPositiveButton("确定", new c(this, sslErrorHandler));
            AlertDialog create = builder.create();
            this.c = create;
            create.setCancelable(false);
            this.c.setCanceledOnTouchOutside(false);
        }
        try {
            this.c.show();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void a(android.webkit.WebView webView) {
        if (webView != null) {
            try {
                webView.evaluateJavascript("javascript:navigator.requestMIDIAccess = () => Promise.reject(new Error('Blocked'));", null);
            } catch (Exception unused) {
            }
        }
    }

    public void a(f fVar) {
        this.f10410a = fVar;
    }

    public void a(String str) {
    }

    private void a(String str, boolean z) {
        Handler handler = this.d;
        if (handler != null) {
            handler.post(new d(this, str, z));
        }
    }
}
