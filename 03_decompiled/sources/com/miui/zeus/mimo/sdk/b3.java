package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.view.ViewGroup;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.ad.splash.SplashAdImpl;
import com.miui.zeus.mimo.sdk.ad.splash.SplashAdUIController;
import com.miui.zeus.mimo.sdk.ad.splash.SplashAdView;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep;
import com.miui.zeus.mimo.sdk.utils.error.MimoAdError;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f6634a;
    public final /* synthetic */ SplashAdImpl b;

    public b3(SplashAdImpl splashAdImpl, Activity activity) {
        this.b = splashAdImpl;
        this.f6634a = activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        SplashAdImpl splashAdImpl = this.b;
        String str = SplashAdImpl.r;
        splashAdImpl.f.getUpId();
        w8.a(this.f6634a);
        this.b.l = new SplashAdUIController();
        SplashAdImpl splashAdImpl2 = this.b;
        SplashAdUIController splashAdUIController = splashAdImpl2.l;
        splashAdUIController.e = splashAdImpl2.b;
        splashAdUIController.i = splashAdImpl2.c;
        m3 m3Var = splashAdImpl2.d;
        splashAdUIController.d = m3Var;
        SplashAdView splashAdView = splashAdUIController.g;
        if (splashAdView != null) {
            splashAdView.setDownloadListener(m3Var);
        }
        SplashAdImpl splashAdImpl3 = this.b;
        SplashAdUIController splashAdUIController2 = splashAdImpl3.l;
        MimoAdInfo mimoAdInfo = splashAdImpl3.f6645a;
        ViewGroup viewGroup = splashAdImpl3.m;
        splashAdUIController2.getClass();
        try {
            Activity a2 = b.a(viewGroup);
            splashAdUIController2.c = splashAdImpl3;
            splashAdUIController2.f = mimoAdInfo.u;
            splashAdUIController2.b = mimoAdInfo;
            splashAdUIController2.f6603a = viewGroup;
            SplashAdView splashAdView2 = new SplashAdView(a2);
            splashAdUIController2.g = splashAdView2;
            splashAdView2.setMute(splashAdUIController2.i);
            splashAdUIController2.g.setDownloadListener(splashAdUIController2.d);
            splashAdUIController2.g.setSplashInteractionListener(splashAdUIController2);
            splashAdUIController2.g.setAdInfo(a2, mimoAdInfo, 2);
        } catch (Exception e) {
            m.b(ijiami_1011.s.s.s.d(new byte[]{107, SignedBytes.MAX_POWER_OF_TWO, 88, 84, 68, 90, 32, 1, 103, 121, 116, 9, 86, 68, 70, 90, 91, 94, 4, Ascii.ETB}, "804572"), ijiami_1011.s.s.s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 89, 14, Ascii.DC4, 39, 87, 65, 32, 74, 83, 82, Ascii.SYN, 71, 88, 14, 13, 92}, "31acf3"), e);
            MimoAdError mimoAdError = MimoAdError.ERROR_3001;
            h4 a3 = h4.a(DiagnosisStep.KEY_EXCEPTION_WHEN_CREATE_AD_VIEW, e);
            m.b(ijiami_1011.s.s.s.d(new byte[]{99, 73, 84, 89, 16, 91, 32, 1, 103, 121, 116, 9, 94, 77, 74, 87, 15, 95, 4, Ascii.ETB}, "0988c3"), ijiami_1011.s.s.s.d(new byte[]{86, 13, 16, 89, 82, Ascii.US, 51, 0, 92, 84, 82, Ascii.DC4, 126, 3, 13, 92, 81, 2, 65, 0, SignedBytes.MAX_POWER_OF_TWO, 66, 88, Ascii.DC4, Ascii.SYN, 1, 11, 84, 81, 91}, "8bd04f") + mimoAdError.ERROR_CODE + ijiami_1011.s.s.s.d(new byte[]{Ascii.NAK, 80, 66, Ascii.SYN, 93, SignedBytes.MAX_POWER_OF_TWO, 79, 8, 65, 87, 10}, "950d22") + mimoAdError.ERROR_MSG);
            a3 a3Var = splashAdUIController2.c;
            if (a3Var != null) {
                a3Var.a(mimoAdError, a3);
            }
        }
    }
}
