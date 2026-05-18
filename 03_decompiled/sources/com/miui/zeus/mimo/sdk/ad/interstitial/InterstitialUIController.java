package com.miui.zeus.mimo.sdk.ad.interstitial;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.common.ViewMeasureHelper;
import com.miui.zeus.mimo.sdk.d0;
import com.miui.zeus.mimo.sdk.e0;
import com.miui.zeus.mimo.sdk.h0;
import com.miui.zeus.mimo.sdk.h4;
import com.miui.zeus.mimo.sdk.l8;
import com.miui.zeus.mimo.sdk.m3;
import com.miui.zeus.mimo.sdk.utils.error.MimoAdError;
import ijiami_1011.NCall;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class InterstitialUIController implements h0, d0 {

    /* renamed from: a, reason: collision with root package name */
    public MimoAdInfo f6562a;
    public l8 b;
    public d0 c;
    public View d;
    public Activity e;
    public String f;
    public String g;
    public m3 h;
    public ViewMeasureHelper i;
    public e0 j;
    public boolean k = false;
    public Bitmap l;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f6563a;

        public a(View view) {
            this.f6563a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            NCall.IV(new Object[]{47, this});
        }
    }

    public void a() {
        NCall.IV(new Object[]{15, this});
    }

    @Override // com.miui.zeus.mimo.sdk.d0
    public void b(MimoAdError mimoAdError, h4 h4Var) {
        NCall.IV(new Object[]{16, this, mimoAdError, h4Var});
    }

    @Override // com.miui.zeus.mimo.sdk.InterstitialAd.InterstitialAdInteractionListener
    public void onAdClick() {
        NCall.IV(new Object[]{17, this});
    }

    @Override // com.miui.zeus.mimo.sdk.InterstitialAd.InterstitialAdInteractionListener
    public void onAdClosed() {
        NCall.IV(new Object[]{18, this});
    }

    @Override // com.miui.zeus.mimo.sdk.InterstitialAd.InterstitialAdInteractionListener
    public void onAdShow() {
        NCall.IV(new Object[]{19, this});
    }

    @Override // com.miui.zeus.mimo.sdk.InterstitialAd.InterstitialAdInteractionListener
    public void onRenderFail(int i, String str) {
        NCall.IV(new Object[]{20, this, Integer.valueOf(i), str});
    }

    @Override // com.miui.zeus.mimo.sdk.InterstitialAd.InterstitialAdInteractionListener
    public void onVideoEnd() {
        NCall.IV(new Object[]{21, this});
    }

    @Override // com.miui.zeus.mimo.sdk.InterstitialAd.InterstitialAdInteractionListener
    public void onVideoPause() {
        NCall.IV(new Object[]{22, this});
    }

    @Override // com.miui.zeus.mimo.sdk.InterstitialAd.InterstitialAdInteractionListener
    public void onVideoResume() {
        NCall.IV(new Object[]{23, this});
    }

    @Override // com.miui.zeus.mimo.sdk.InterstitialAd.InterstitialAdInteractionListener
    public void onVideoStart() {
        NCall.IV(new Object[]{24, this});
    }
}
