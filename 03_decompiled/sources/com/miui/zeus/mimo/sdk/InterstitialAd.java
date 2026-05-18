package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.ADParams;
import com.miui.zeus.mimo.sdk.ad.interstitial.InterstitialAdImpl;
import com.miui.zeus.mimo.sdk.ad.interstitial.InterstitialUIController;
import com.miui.zeus.mimo.sdk.base.BaseAd;
import com.miui.zeus.mimo.sdk.utils.error.MimoAdError;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class InterstitialAd extends BaseAd<InterstitialAdImpl> {

    public interface InterstitialAdInteractionListener {
        void onAdClick();

        void onAdClosed();

        void onAdShow();

        void onRenderFail(int i, String str);

        void onVideoEnd();

        void onVideoPause();

        void onVideoResume();

        void onVideoStart();
    }

    public interface InterstitialAdLoadListener {
        void onAdLoadFailed(int i, String str);

        void onAdLoadSuccess();

        void onAdRequestSuccess();
    }

    public interface InterstitialDownloadListener extends m3 {
        @Override // com.miui.zeus.mimo.sdk.m3
        /* synthetic */ void onDownloadCancel();

        @Override // com.miui.zeus.mimo.sdk.m3
        /* synthetic */ void onDownloadFailed(int i);

        @Override // com.miui.zeus.mimo.sdk.m3
        /* synthetic */ void onDownloadFinished();

        @Override // com.miui.zeus.mimo.sdk.m3
        /* synthetic */ void onDownloadPaused();

        @Override // com.miui.zeus.mimo.sdk.m3
        /* synthetic */ void onDownloadProgressUpdated(int i);

        @Override // com.miui.zeus.mimo.sdk.m3
        /* synthetic */ void onDownloadStarted();

        @Override // com.miui.zeus.mimo.sdk.m3
        /* synthetic */ void onInstallFailed(int i);

        @Override // com.miui.zeus.mimo.sdk.m3
        /* synthetic */ void onInstallStart();

        @Override // com.miui.zeus.mimo.sdk.m3
        /* synthetic */ void onInstallSuccess();
    }

    public InterstitialAd() {
        this.mAdImpl = new InterstitialAdImpl();
    }

    public void destroy() {
        ((InterstitialAdImpl) this.mAdImpl).b();
    }

    @Deprecated
    public void loadAd(String str, InterstitialAdLoadListener interstitialAdLoadListener) {
        loadAd(new ADParams.Builder().setUpId(str).build(), interstitialAdLoadListener);
    }

    public void setDownloadListener(InterstitialDownloadListener interstitialDownloadListener) {
        InterstitialAdImpl interstitialAdImpl = (InterstitialAdImpl) this.mAdImpl;
        interstitialAdImpl.d = interstitialDownloadListener;
        InterstitialUIController interstitialUIController = interstitialAdImpl.m;
        if (interstitialUIController != null) {
            interstitialUIController.h = interstitialDownloadListener;
            e0 e0Var = interstitialUIController.j;
            if (e0Var != null) {
                e0Var.setDownloadListener(interstitialDownloadListener);
            }
        }
    }

    @Deprecated
    public void show(Activity activity, InterstitialAdInteractionListener interstitialAdInteractionListener) {
        ((InterstitialAdImpl) this.mAdImpl).a(activity, interstitialAdInteractionListener);
    }

    public void showAd(Activity activity, InterstitialAdInteractionListener interstitialAdInteractionListener) {
        ((InterstitialAdImpl) this.mAdImpl).a(activity, interstitialAdInteractionListener);
    }

    public void loadAd(ADParams aDParams, InterstitialAdLoadListener interstitialAdLoadListener) {
        InterstitialAdImpl interstitialAdImpl = (InterstitialAdImpl) this.mAdImpl;
        interstitialAdImpl.getClass();
        if (aDParams != null) {
            m.a(InterstitialAdImpl.p, ijiami_1011.s.s.s.d(new byte[]{70, Ascii.DC2, 88, Ascii.DC4, 17, 70, 13, 10, 83, 84, Ascii.ETB, 15, 91, Ascii.DC2, 92, Ascii.DC4, Ascii.SYN, Ascii.DC2, 8, 17, 91, 81, 91, 39, 81, 74, Ascii.EM, 19, Ascii.NAK, 47, 5, 69, 15, 16}, "5f9fef") + aDParams.getUpId());
            interstitialAdImpl.l = interstitialAdLoadListener;
            interstitialAdImpl.a(aDParams, 1);
            return;
        }
        MimoAdError mimoAdError = MimoAdError.ERROR_2011;
        int i = mimoAdError.ERROR_CODE;
        String str = mimoAdError.ERROR_MSG;
        m.b(InterstitialAdImpl.p, ijiami_1011.s.s.s.d(new byte[]{92, 11, 76, 89, 95, 73, 45, 10, 83, 84, 113, 7, 91, 8, 93, 84, Ascii.NAK, 16, 4, Ascii.ETB, SignedBytes.MAX_POWER_OF_TWO, 95, 69, 37, 93, 0, 93, 13}, "2d8090") + i + ijiami_1011.s.s.s.d(new byte[]{Ascii.CAN, 16, 87, 65, 16, 91, 19, 40, 65, 87, 10}, "4023b4") + str);
        InterstitialAdLoadListener interstitialAdLoadListener2 = interstitialAdImpl.l;
        if (interstitialAdLoadListener2 != null) {
            interstitialAdLoadListener2.onAdLoadFailed(i, str);
        }
    }
}
