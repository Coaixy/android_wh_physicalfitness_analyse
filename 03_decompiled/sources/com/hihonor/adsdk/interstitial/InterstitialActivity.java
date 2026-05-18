package com.hihonor.adsdk.interstitial;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.base.callback.AdListener;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class InterstitialActivity extends com.hihonor.adsdk.base.widget.base.a {
    private static final String h = "InterstitialActivityTAG";
    private static final String i = "info";
    private static AdListener j;

    /* renamed from: a, reason: collision with root package name */
    private BaseAd f4961a;
    private InterstitialAdView b;
    private FrameLayout c;
    private com.hihonor.adsdk.interstitial.adapter.a d;
    private int e;
    private com.hihonor.adsdk.interstitial.g.a f;
    private View g;

    @SuppressLint({"SourceLockedOrientationActivity"})
    private native int a();

    private native void a(int i2, String str);

    public static native void a(Activity activity, BaseAd baseAd);

    private native void a(InterstitialAdView interstitialAdView, BaseAd baseAd, com.hihonor.adsdk.base.g.j.d.h1.a aVar);

    private native void b();

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(InterstitialAdView interstitialAdView, View view) {
        if (Objects.nonNull(interstitialAdView)) {
            interstitialAdView.a(0);
        }
    }

    private native void c();

    private native void d();

    private native void d(@NonNull View view);

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        if (Objects.isNull(this.c)) {
            com.hihonor.adsdk.common.b.b.hnadsc(h, "handleAfterCreateTextAreaView post adPictureTextLayout is null", new Object[0]);
            return;
        }
        if (Objects.isNull(this.f)) {
            com.hihonor.adsdk.common.b.b.hnadsc(h, "handleAfterCreateTextAreaView mTextArea is null", new Object[0]);
            return;
        }
        g();
        if (Objects.nonNull(this.c)) {
            this.c.setVisibility(0);
        }
        if (Objects.nonNull(this.d)) {
            this.d.b(this.c.getHeight());
            this.d.a(this.f4961a, this);
        }
    }

    private native void f();

    private native void g();

    private native void h();

    @Override // com.hihonor.adsdk.base.widget.base.a
    public native void hnadsb(Bundle bundle);

    @Override // android.app.Activity
    public native void onBackPressed();

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public native void onConfigurationChanged(@NonNull Configuration configuration);

    @Override // android.app.Activity
    public native void onDestroy();

    @Override // android.app.Activity
    public native void onPause();

    @Override // android.app.Activity
    public native void onResume();

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(View view) {
        if (Objects.nonNull(this.b)) {
            this.b.a(2);
        }
    }

    public static void a(AdListener adListener) {
        j = adListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        if (Objects.nonNull(this.b)) {
            this.b.a(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(InterstitialAdView interstitialAdView, View view) {
        if (Objects.nonNull(interstitialAdView)) {
            interstitialAdView.a(5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        if (Objects.nonNull(this.b)) {
            this.b.a(9);
        }
    }
}
