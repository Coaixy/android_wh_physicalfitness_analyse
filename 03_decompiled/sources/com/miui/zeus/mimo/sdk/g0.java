package com.miui.zeus.mimo.sdk;

import android.view.View;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.ad.interstitial.InterstitialUIController;
import com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep;
import com.miui.zeus.mimo.sdk.utils.error.MimoAdError;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class g0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f6716a;
    public final /* synthetic */ InterstitialUIController b;

    public g0(InterstitialUIController interstitialUIController, e0 e0Var) {
        this.b = interstitialUIController;
        this.f6716a = e0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        e0 e0Var;
        try {
            InterstitialUIController interstitialUIController = this.b;
            if (interstitialUIController.b == null) {
                l8 l8Var = new l8(p8.f6839a);
                interstitialUIController.b = l8Var;
                l8Var.setHeight(-1);
                interstitialUIController.b.setWidth(-1);
                interstitialUIController.b.setOutsideDismiss(false);
                interstitialUIController.b.setOnWindowListener(new f0(interstitialUIController));
            }
            InterstitialUIController interstitialUIController2 = this.b;
            if (interstitialUIController2.d == null) {
                interstitialUIController2.d = interstitialUIController2.e.findViewById(android.R.id.content);
            }
            if (this.b.d != null && (e0Var = this.f6716a) != null && e0Var.getRootView() != null) {
                InterstitialUIController interstitialUIController3 = this.b;
                e0 e0Var2 = this.f6716a;
                interstitialUIController3.j = e0Var2;
                l8 l8Var2 = interstitialUIController3.b;
                View rootView = e0Var2.getRootView();
                l8Var2.removeAllViews();
                l8Var2.c = rootView;
                l8Var2.addView(rootView);
                InterstitialUIController interstitialUIController4 = this.b;
                l8 l8Var3 = interstitialUIController4.b;
                View view = interstitialUIController4.d;
                l8Var3.getClass();
                try {
                    l8Var3.f6792a.showAtLocation(view, 17, 0, 0);
                    return;
                } catch (Exception e) {
                    m.a(l8.h, ijiami_1011.s.s.s.d(new byte[]{69, 91, 90, 79, 36, 71, 45, 10, 81, 81, 67, 15, 89, 93, Ascii.NAK, 93, 69, 9, 65}, "6358e3"), e);
                    return;
                }
            }
            String d = this.b.d == null ? ijiami_1011.s.s.s.d(new byte[]{81, 95, 5, 89, 89, 19, 55, 12, 87, 71, Ascii.ETB, 15, 67, 17, 8, 68, 90, 13}, "01f16a") : this.f6716a == null ? ijiami_1011.s.s.s.d(new byte[]{Ascii.SYN, 10, 89, 6, 86, 79, 34, 10, 92, 68, 82, 8, Ascii.NAK, 53, 94, 7, 78, Ascii.CAN, 8, Ascii.SYN, Ascii.DC2, 94, 66, 10, 13}, "ac7b98") : ijiami_1011.s.s.s.d(new byte[]{52, 88, 15, 82, 88, 69, 34, 10, 92, 68, 82, 8, Ascii.ETB, 103, 8, 83, SignedBytes.MAX_POWER_OF_TWO, Ascii.FS, 19, 10, 93, 68, 97, 15, 6, 70, 65, 95, 68, Ascii.DC2, 15, 16, 94, 92}, "c1a672");
            m.b(ijiami_1011.s.s.s.d(new byte[]{120, 95, 66, 3, 19, Ascii.DC2, Ascii.NAK, 12, 70, 89, 86, 10, 100, 120, 117, 9, 15, Ascii.NAK, 19, 10, 94, 92, 82, Ascii.DC4}, "116faa"), ijiami_1011.s.s.s.d(new byte[]{95, 88, 114, 70, 82, 88, Ascii.NAK, 0, 116, 81, 94, 10, 85, 82, 11}, "061479") + d);
            this.b.b(MimoAdError.ERROR_3001, h4.a(DiagnosisStep.KEY_EXCEPTION_WHEN_CREATE_AD_VIEW, d));
        } catch (Exception e2) {
            m.b(ijiami_1011.s.s.s.d(new byte[]{44, 13, Ascii.NAK, 7, 71, 75, Ascii.NAK, 12, 70, 89, 86, 10, 48, 42, 34, 13, 91, 76, 19, 10, 94, 92, 82, Ascii.DC4}, "ecab58"), ijiami_1011.s.s.s.d(new byte[]{9, 15, 123, 69, 6, 83, Ascii.NAK, 0, 116, 81, 94, 10, 3, 5}, "fa87c2"), e2);
            this.b.b(MimoAdError.ERROR_3001, h4.a(DiagnosisStep.KEY_EXCEPTION_WHEN_CREATE_AD_VIEW, e2));
        }
    }
}
