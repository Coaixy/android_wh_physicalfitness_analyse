package com.tianmu.c.i.f;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.pw.BaseConstants;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.tianmu.TianmuSDK;
import com.tianmu.biz.activity.AdDownloadDetailActivity;
import com.tianmu.biz.activity.AppPermissionsActivity;
import com.tianmu.biz.utils.b1;
import com.tianmu.biz.utils.d1;
import com.tianmu.biz.utils.h0;
import com.tianmu.biz.utils.n;
import com.tianmu.c.g.x;
import com.tianmu.c.p.q;
import com.tianmu.config.ImageLoader;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b extends FrameLayout {
    private final String A;
    private boolean B;
    private BroadcastReceiver C;
    private ProgressBar D;
    private TextView E;
    private RelativeLayout F;
    private TextView G;
    private RelativeLayout H;
    private TextView I;
    private LinearLayout J;
    private TextView K;
    private WebView L;
    private ProgressBar M;
    private int N;
    private AdDownloadDetailActivity O;
    private boolean P;

    /* renamed from: a, reason: collision with root package name */
    private final String f10660a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private final String g;
    private final String h;
    private final String i;
    private final String j;
    private final String k;
    private final String l;
    private final String m;
    private final String n;
    private final String o;
    private final String p;
    private final String q;
    private final String r;
    private final String s;
    private final String t;
    private final String u;
    private final com.tianmu.c.j.a v;
    private String w;
    private final boolean x;
    private final int y;
    private int z;

    public class a extends WebChromeClient {

        /* renamed from: a, reason: collision with root package name */
        final b f10661a;

        public a(b bVar) {
            this.f10661a = bVar;
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            super.onProgressChanged(webView, i);
            this.f10661a.M.setProgress(i);
            this.f10661a.M.setVisibility(i == 100 ? 8 : 0);
        }
    }

    /* renamed from: com.tianmu.c.i.f.b$b, reason: collision with other inner class name */
    public class C1086b extends BroadcastReceiver {

        /* renamed from: a, reason: collision with root package name */
        final b f10662a;

        public C1086b(b bVar) {
            this.f10662a = bVar;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (com.tianmu.c.i.d.a.b().a(this.f10662a.b, this.f10662a.o) != null) {
                this.f10662a.a(intent);
            }
        }
    }

    public class c extends com.tianmu.biz.listener.a {
        final b d;

        public c(b bVar) {
            this.d = bVar;
        }

        @Override // com.tianmu.biz.listener.a
        public void onSingleClick(View view) {
            if (this.d.z == 0) {
                this.d.b();
                return;
            }
            if (this.d.z == 4) {
                this.d.c();
            } else if (this.d.O != null) {
                this.d.O.initDownloadAndNoticeService();
                b bVar = this.d;
                bVar.a(bVar.O, true, true);
            }
        }
    }

    public class d extends com.tianmu.biz.listener.a {
        final b d;

        public d(b bVar) {
            this.d = bVar;
        }

        @Override // com.tianmu.biz.listener.a
        public void onSingleClick(View view) {
            if (this.d.z == 4) {
                this.d.c();
            }
        }
    }

    public class e extends com.tianmu.biz.listener.a {
        final b d;

        public e(b bVar) {
            this.d = bVar;
        }

        @Override // com.tianmu.biz.listener.a
        public void onSingleClick(View view) {
            if (this.d.z == 0) {
                this.d.b();
            }
        }
    }

    public class f implements b1.e {

        /* renamed from: a, reason: collision with root package name */
        final b f10663a;

        public f(b bVar) {
            this.f10663a = bVar;
        }

        @Override // com.tianmu.biz.utils.b1.e
        public void a() {
            try {
                if (!TextUtils.isEmpty(this.f10663a.v.k())) {
                    this.f10663a.L.setVisibility(0);
                    this.f10663a.J.setVisibility(0);
                    this.f10663a.L.loadUrl(this.f10663a.v.k());
                } else if (!TextUtils.isEmpty(this.f10663a.v.j())) {
                    AppPermissionsActivity.start(this.f10663a.O, this.f10663a.v.j(), this.f10663a.P);
                }
            } catch (Exception unused) {
            }
        }
    }

    public class g implements b1.e {

        /* renamed from: a, reason: collision with root package name */
        final b f10664a;

        public g(b bVar) {
            this.f10664a = bVar;
        }

        @Override // com.tianmu.biz.utils.b1.e
        public void a() {
            try {
                if (TextUtils.isEmpty(this.f10664a.v.l())) {
                    return;
                }
                this.f10664a.L.setVisibility(0);
                this.f10664a.J.setVisibility(0);
                this.f10664a.L.loadUrl(this.f10664a.v.l());
            } catch (Exception unused) {
            }
        }
    }

    public class h implements b1.e {

        /* renamed from: a, reason: collision with root package name */
        final b f10665a;

        public h(b bVar) {
            this.f10665a = bVar;
        }

        @Override // com.tianmu.biz.utils.b1.e
        public void a() {
            try {
                if (TextUtils.isEmpty(this.f10665a.v.g())) {
                    return;
                }
                this.f10665a.L.setVisibility(0);
                this.f10665a.J.setVisibility(0);
                this.f10665a.L.loadUrl(this.f10665a.v.g());
            } catch (Exception unused) {
            }
        }
    }

    public class i implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final b f10666a;

        public i(b bVar) {
            this.f10666a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f10666a.L.setVisibility(8);
            this.f10666a.J.setVisibility(8);
        }
    }

    public class j extends WebViewClient {
        public j(b bVar) {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            webView.loadUrl(str);
            return true;
        }
    }

    public b(AdDownloadDetailActivity adDownloadDetailActivity, String str, String str2, com.tianmu.c.j.c cVar, boolean z, String str3, com.tianmu.c.j.a aVar, boolean z2) {
        super(adDownloadDetailActivity);
        this.B = true;
        this.C = new C1086b(this);
        this.O = adDownloadDetailActivity;
        String packageName = adDownloadDetailActivity.getPackageName();
        this.f10660a = str;
        this.b = str2;
        this.u = cVar != null ? cVar.getAppIconUrl() : "";
        this.t = cVar != null ? cVar.getTitle() : "";
        this.A = str3;
        String str4 = packageName + ".tianmu.action.download.failed";
        this.c = str4;
        String str5 = packageName + ".tianmu.action.download.success";
        this.d = str5;
        String str6 = packageName + ".tianmu.action.download.installed";
        this.e = str6;
        String str7 = packageName + ".tianmu.action.download.loading";
        this.f = str7;
        String str8 = packageName + ".tianmu.action.download.opened";
        this.g = str8;
        String str9 = packageName + ".tianmu.action.download.idel";
        this.h = str9;
        String str10 = packageName + ".tianmu.action.download.pause";
        this.i = str10;
        String str11 = packageName + ".tianmu.action.download.start";
        this.j = str11;
        String str12 = packageName + ".tianmu.action.download.stop";
        this.k = str12;
        String str13 = packageName + ".tianmu.action.download.progress.update";
        this.l = str13;
        String str14 = packageName + ".tianmu.action.download.notice.stop.click";
        this.m = str14;
        this.x = z;
        this.n = aVar.d();
        this.o = aVar.b();
        this.y = aVar.h();
        this.s = aVar.f();
        this.r = aVar.e();
        this.p = aVar.a();
        this.q = aVar.i();
        this.v = aVar;
        this.P = z2;
        d();
        n.a(this.C, str5, str6, str4, str7, str8, str9, str10, str11, str12, str13, str14);
    }

    private void d() {
        StringBuilder sb;
        String str;
        View inflate = LayoutInflater.from(getContext()).inflate(x.f10627a, (ViewGroup) this, false);
        ImageView imageView = (ImageView) inflate.findViewById(x.b);
        TextView textView = (TextView) inflate.findViewById(x.c);
        TextView textView2 = (TextView) inflate.findViewById(x.d);
        TextView textView3 = (TextView) inflate.findViewById(x.e);
        TextView textView4 = (TextView) inflate.findViewById(x.f);
        TextView textView5 = (TextView) inflate.findViewById(x.g);
        TextView textView6 = (TextView) inflate.findViewById(x.h);
        this.E = (TextView) inflate.findViewById(x.i);
        this.F = (RelativeLayout) inflate.findViewById(x.j);
        this.G = (TextView) inflate.findViewById(x.k);
        this.H = (RelativeLayout) inflate.findViewById(x.l);
        this.I = (TextView) inflate.findViewById(x.m);
        this.D = (ProgressBar) inflate.findViewById(x.n);
        this.J = (LinearLayout) inflate.findViewById(x.o);
        this.K = (TextView) inflate.findViewById(x.p);
        this.L = (WebView) inflate.findViewById(x.q);
        this.M = (ProgressBar) inflate.findViewById(x.r);
        a(this.L);
        ImageLoader imageLoader = TianmuSDK.getInstance().getImageLoader();
        if (imageLoader == null || TextUtils.isEmpty(this.u)) {
            imageView.setImageResource(com.tianmu.c.g.b.s);
        } else {
            imageLoader.loadRoundImage(getContext(), 10, this.u, imageView);
        }
        if (!TextUtils.isEmpty(this.n)) {
            textView.setText(this.n);
        }
        if (TextUtils.isEmpty(this.t)) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(this.t);
        }
        if (!TextUtils.isEmpty(this.s)) {
            if (TextUtils.isEmpty(this.r)) {
                sb = new StringBuilder();
                sb.append("版本号：");
                str = this.s;
            } else {
                sb = new StringBuilder();
                sb.append("版本号：");
                sb.append(this.s);
                sb.append("（");
                sb.append(this.r);
                str = "）";
            }
            sb.append(str);
            textView3.setText(sb.toString());
        }
        if (!TextUtils.isEmpty(this.p)) {
            textView4.setText("开发者：" + this.p);
        }
        if (!TextUtils.isEmpty(this.q)) {
            textView5.setText("备案信息：" + this.q);
        }
        this.E.setOnClickListener(new c(this));
        this.F.setOnClickListener(new d(this));
        this.H.setOnClickListener(new e(this));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (!this.v.m()) {
            b1.a(spannableStringBuilder, "权限信息", (b1.e) new f(this), false);
        }
        if (!TextUtils.isEmpty(this.v.l())) {
            if (!this.v.m()) {
                spannableStringBuilder.append((CharSequence) " | ");
            }
            b1.a(spannableStringBuilder, "隐私政策", (b1.e) new g(this), false);
        }
        if (!TextUtils.isEmpty(this.v.g())) {
            if (!this.v.m() || !TextUtils.isEmpty(this.v.l())) {
                spannableStringBuilder.append((CharSequence) " | ");
            }
            b1.a(spannableStringBuilder, "功能介绍", (b1.e) new h(this), false);
        }
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            textView6.setText(spannableStringBuilder);
            textView6.setMovementMethod(LinkMovementMethod.getInstance());
        }
        this.K.setOnClickListener(new i(this));
        addView(inflate);
    }

    private void g() {
        this.H.setVisibility(0);
        this.E.setVisibility(8);
        this.F.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        try {
            com.tianmu.c.i.d.b.a().a(this.b, this.n, this.o, true);
        } catch (Throwable th) {
            d1.a("下载出错了~");
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        try {
            com.tianmu.c.i.d.b.a().b(this.b, this.n, this.o, true);
        } catch (Throwable th) {
            d1.a("下载出错了~");
            th.printStackTrace();
        }
    }

    private void e() {
        this.E.setVisibility(0);
        this.F.setVisibility(8);
        this.H.setVisibility(8);
    }

    private void f() {
        this.F.setVisibility(0);
        this.E.setVisibility(8);
        this.H.setVisibility(8);
    }

    public void a() {
        BroadcastReceiver broadcastReceiver = this.C;
        if (broadcastReceiver != null) {
            n.a(broadcastReceiver);
            this.C = null;
        }
    }

    private void b(String str) {
        try {
            Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse(BaseConstants.MARKET_PREFIX + this.o));
            if (!TextUtils.isEmpty(str)) {
                intent.setPackage(str);
            }
            intent.addFlags(268435456);
            getContext().startActivity(intent);
            com.tianmu.c.j.c b = q.b().b(this.b);
            if (b != null) {
                b.i0();
            }
        } catch (Exception unused) {
        }
    }

    public void a(int i2) {
        if (1111 == i2) {
            com.tianmu.c.i.d.b.a().a(this.f10660a, this.b, this.n, this.o, this.x, this.A, true);
        }
    }

    public void a(Activity activity, boolean z) {
        a(activity, this.x, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Activity activity, boolean z, boolean z2) {
        if (!TextUtils.isEmpty(this.o) && this.B && com.tianmu.biz.utils.g.c(this.o) == null && 1 == this.y) {
            this.B = false;
            if (h0.n()) {
                a(this.o);
            } else {
                b(h0.a(TianmuSDK.getInstance().getContext()));
            }
        }
        try {
            com.tianmu.c.i.d.b.a().a(this.f10660a, this.b, this.n, this.o, z, this.A, z2);
        } catch (Throwable th) {
            d1.a("下载出错了~");
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Intent intent) {
        TextView textView;
        StringBuilder sb;
        TextView textView2;
        String str;
        String str2;
        int i2;
        String action = intent.getAction();
        String stringExtra = intent.getStringExtra("extraCurrentAdKey");
        String stringExtra2 = intent.getStringExtra("extraAppPackageName");
        String stringExtra3 = intent.getStringExtra("extraRealAppPackageName");
        TextUtils.isEmpty(stringExtra2);
        String str3 = this.b;
        if ((str3 != null && str3.equals(stringExtra)) || ((!TextUtils.isEmpty(this.o) && this.o.equals(stringExtra2)) || (!TextUtils.isEmpty(this.w) && this.w.equals(stringExtra3)))) {
            this.w = stringExtra3;
            if (TextUtils.isEmpty(action)) {
                return;
            }
            if (!this.c.equals(action)) {
                if (this.d.equals(action)) {
                    this.z = 1;
                    e();
                    this.E.setText("下载完成，点击安装");
                } else {
                    if (this.e.equals(action)) {
                        i2 = 2;
                    } else if (this.g.equalsIgnoreCase(action)) {
                        i2 = 3;
                    } else if (!this.h.equals(action)) {
                        if (this.f.equals(action)) {
                            g();
                            this.z = 0;
                            if (this.N == 0) {
                                textView = this.I;
                                str2 = "正在下载";
                                textView.setText(str2);
                                return;
                            }
                            textView = this.I;
                            sb = new StringBuilder();
                        } else {
                            if (this.i.equals(action)) {
                                this.z = 4;
                                f();
                                if (this.N != 0) {
                                    textView2 = this.G;
                                    str = "继续下载 (" + this.N + "%）";
                                } else {
                                    textView2 = this.G;
                                    str = "继续下载";
                                }
                                textView2.setText(str);
                                com.tianmu.c.i.a.c a2 = com.tianmu.c.i.d.a.b().a(stringExtra, stringExtra2);
                                if (a2 == null) {
                                    this.D.setMax(0);
                                    this.D.setProgress(0);
                                    return;
                                } else {
                                    if (this.D.getVisibility() == 4) {
                                        this.D.setVisibility(0);
                                    }
                                    this.D.setMax((int) a2.h());
                                    this.D.setProgress((int) a2.c());
                                    return;
                                }
                            }
                            if (!this.k.equals(action)) {
                                if (!this.l.equals(action)) {
                                    if (this.m.equals(action)) {
                                        ((Activity) getContext()).finish();
                                        return;
                                    }
                                    return;
                                }
                                long longExtra = intent.getLongExtra("extraCurPos", 0L);
                                long longExtra2 = intent.getLongExtra("extraMaxPos", 0L);
                                int i3 = longExtra2 != 0 ? (int) ((longExtra / (longExtra2 * 1.0f)) * 100.0f) : 0;
                                if (this.D.getVisibility() == 4) {
                                    this.D.setVisibility(0);
                                    this.E.setText("暂停下载");
                                }
                                this.D.setMax(100);
                                this.D.setProgress(i3);
                                g();
                                if (longExtra2 != 0) {
                                    this.N = (int) ((longExtra / (longExtra2 * 1.0f)) * 100.0f);
                                } else {
                                    this.N = 0;
                                }
                                textView = this.I;
                                sb = new StringBuilder();
                            }
                        }
                        sb.append("正在下载 (");
                        sb.append(this.N);
                        sb.append("%）");
                        str2 = sb.toString();
                        textView.setText(str2);
                        return;
                    }
                    this.z = i2;
                    e();
                    this.E.setText("应用已安装，点击打开应用");
                }
                this.D.setVisibility(8);
                return;
            }
            com.tianmu.c.i.d.a.b().b(stringExtra, stringExtra2);
            this.z = -1;
            e();
            this.D.setMax(0);
            this.E.setText("下载或安装失败了，点击重试");
            return;
        }
        if (!this.h.equals(action)) {
            return;
        }
        this.z = -2;
        e();
        this.E.setText("立即下载");
    }

    private void a(WebView webView) {
        WebSettings settings = webView.getSettings();
        webView.removeJavascriptInterface("searchBoxJavaBridge_");
        webView.removeJavascriptInterface("accessibility");
        webView.removeJavascriptInterface("accessibilityTraversal");
        settings.setSavePassword(false);
        settings.setAllowFileAccess(false);
        settings.setJavaScriptEnabled(true);
        settings.setCacheMode(2);
        settings.setUseWideViewPort(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setDomStorageEnabled(true);
        settings.setDefaultTextEncodingName("UTF-8");
        settings.setDatabaseEnabled(true);
        settings.setGeolocationEnabled(true);
        webView.clearHistory();
        webView.clearFormData();
        webView.clearCache(true);
        webView.getSettings().setDisplayZoomControls(false);
        webView.getSettings().setSupportMultipleWindows(true);
        webView.getSettings().setMixedContentMode(0);
        settings.setOffscreenPreRaster(false);
        webView.setWebViewClient(new j(this));
        webView.setWebChromeClient(new a(this));
    }

    public void a(String str) {
        try {
            Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse("samsungapps://ProductDetail/" + str));
            intent.setClassName("com.sec.android.app.samsungapps", "com.sec.android.app.samsungapps.Main");
            intent.addFlags(268435456);
            getContext().startActivity(intent);
            com.tianmu.c.j.c b = q.b().b(this.b);
            if (b != null) {
                b.i0();
            }
        } catch (Exception unused) {
        }
    }
}
