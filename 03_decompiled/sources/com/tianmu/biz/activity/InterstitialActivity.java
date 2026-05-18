package com.tianmu.biz.activity;

import android.content.Context;
import android.widget.FrameLayout;
import com.tianmu.ad.InterstitialAd;
import com.tianmu.ad.bean.InterstitialAdInfo;
import com.tianmu.ad.listener.InterstitialAdListener;
import com.tianmu.biz.widget.h;
import com.tianmu.c.g.y;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class InterstitialActivity extends BaseActivity {

    /* renamed from: a, reason: collision with root package name */
    private h f10346a;
    private InterstitialAdListener b;
    private InterstitialAd c;
    private InterstitialAdInfo d;
    private String e;
    private FrameLayout f;
    private boolean g;

    /* renamed from: com.tianmu.biz.activity.InterstitialActivity$1, reason: invalid class name */
    public class AnonymousClass1 implements h.f {

        /* renamed from: a, reason: collision with root package name */
        final InterstitialActivity f10347a;

        public AnonymousClass1(InterstitialActivity interstitialActivity) {
            this.f10347a = interstitialActivity;
        }

        @Override // com.tianmu.biz.widget.h.f
        public native void onClose();
    }

    public static native void start(Context context, String str, int i);

    @Override // com.tianmu.biz.activity.BaseActivity
    public int a() {
        return y.f10629a;
    }

    public boolean b() {
        return false;
    }

    @Override // com.tianmu.biz.activity.BaseActivity
    public native void initData();

    @Override // com.tianmu.biz.activity.BaseActivity
    public native void initView();

    @Override // android.app.Activity
    public void onBackPressed() {
    }

    @Override // android.app.Activity
    public native void onDestroy();

    @Override // android.app.Activity
    public native void onPause();

    @Override // android.app.Activity
    public native void onResume();
}
