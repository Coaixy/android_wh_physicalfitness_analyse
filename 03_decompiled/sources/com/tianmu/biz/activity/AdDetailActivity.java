package com.tianmu.biz.activity;

import android.content.Intent;
import com.tianmu.biz.web.BaseWebActivity;
import com.tianmu.biz.web.a;
import com.tianmu.biz.web.b;
import com.tianmu.c.j.c;
import com.tianmu.http.listener.SimpleHttpListener;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class AdDetailActivity extends BaseWebActivity implements a.b, b.f {
    public static String KEY_DETAIL_KEY = "detailKey";
    public static String KEY_JUMPABLE = "jumpAble";
    public static String KEY_WEB_URL = "webUrl";
    public static final int REQUEST_CODE_MEDIA_DIALOG = 1009;
    private boolean A;
    private String B;
    private boolean C;
    protected String p;
    protected String q;
    protected c r;
    protected boolean s;
    private boolean t;
    private com.tianmu.biz.web.c u;
    private String v;
    protected String w;
    private String x;
    private String y;
    private boolean z;

    /* renamed from: com.tianmu.biz.activity.AdDetailActivity$1, reason: invalid class name */
    public class AnonymousClass1 extends SimpleHttpListener {

        /* renamed from: a, reason: collision with root package name */
        final AdDetailActivity f10338a;

        public AnonymousClass1(AdDetailActivity adDetailActivity) {
            this.f10338a = adDetailActivity;
        }

        @Override // com.tianmu.http.listener.SimpleHttpListener, com.tianmu.http.listener.HttpListener
        public native void onRequestFailed(int i, String str);

        @Override // com.tianmu.http.listener.SimpleHttpListener, com.tianmu.http.listener.HttpListener
        public native void onRequestSuccess(String str);
    }

    /* renamed from: com.tianmu.biz.activity.AdDetailActivity$2, reason: invalid class name */
    public class AnonymousClass2 implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final AdDetailActivity f10339a;

        public AnonymousClass2(AdDetailActivity adDetailActivity) {
            this.f10339a = adDetailActivity;
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native void a(int i);

    private native void g();

    private boolean h() {
        return this.z;
    }

    private native void i();

    /* JADX INFO: Access modifiers changed from: private */
    public native void j();

    @Override // com.tianmu.biz.web.BaseWebActivity
    public native a a();

    @Override // com.tianmu.biz.web.BaseWebActivity
    public native b b();

    @Override // com.tianmu.biz.web.b.f
    public native void checkStartDownload(String str, boolean z);

    public void d() {
    }

    public boolean e() {
        return this.A;
    }

    public boolean f() {
        return false;
    }

    @Override // com.tianmu.biz.web.a.b
    public native void getTitle(String str);

    @Override // com.tianmu.biz.web.BaseWebActivity
    public String getWebUrl() {
        return this.q;
    }

    @Override // com.tianmu.biz.web.BaseWebActivity
    public native void initData();

    @Override // com.tianmu.biz.web.BaseWebActivity
    public native void initView();

    @Override // com.tianmu.biz.web.d
    public boolean isShowOpenSysWebBtn() {
        return true;
    }

    @Override // com.tianmu.biz.web.BaseWebActivity, android.app.Activity
    public native void onActivityResult(int i, int i2, Intent intent);

    @Override // com.tianmu.biz.web.BaseWebActivity, android.app.Activity
    public native void onDestroy();

    @Override // android.webkit.DownloadListener
    public native void onDownloadStart(String str, String str2, String str3, String str4, long j);

    @Override // com.tianmu.biz.web.a.b
    public native void onProgressChanged(int i);

    @Override // android.app.Activity
    public native void onResume();

    @Override // android.app.Activity
    public native void onStop();

    @Override // com.tianmu.biz.web.a.b
    public native void toggledFullscreen(boolean z);
}
