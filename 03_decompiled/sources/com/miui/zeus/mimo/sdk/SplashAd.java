package com.miui.zeus.mimo.sdk;

import android.view.ViewGroup;
import com.miui.zeus.mimo.sdk.ADParams;
import com.miui.zeus.mimo.sdk.ad.splash.SplashAdImpl;
import com.miui.zeus.mimo.sdk.ad.splash.SplashAdUIController;
import com.miui.zeus.mimo.sdk.ad.splash.SplashAdView;
import com.miui.zeus.mimo.sdk.base.BaseAd;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class SplashAd extends BaseAd<SplashAdImpl> {

    public interface BaseAdLoadListener {
        void onAdLoadFailed(int i, String str);

        void onAdLoaded();
    }

    public interface SplashAdInteractionListener {
        void onAdClick();

        void onAdDismissed();

        void onAdRenderFailed(int i, String str);

        void onAdShow();
    }

    public interface SplashAdListener extends BaseAdLoadListener, SplashAdInteractionListener {
    }

    public interface SplashAdLoadListener extends BaseAdLoadListener {
        void onAdRequestSuccess();
    }

    public interface SplashDownloadListener extends m3 {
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

    public SplashAd() {
        this.mAdImpl = new SplashAdImpl();
    }

    public void destroy() {
        ((SplashAdImpl) this.mAdImpl).b();
    }

    public void loadAd(ADParams aDParams, SplashAdLoadListener splashAdLoadListener) {
        ((SplashAdImpl) this.mAdImpl).a(aDParams, splashAdLoadListener);
    }

    @Deprecated
    public void loadAndShow(ViewGroup viewGroup, String str, SplashAdListener splashAdListener) {
        ((SplashAdImpl) this.mAdImpl).a(viewGroup, new ADParams.Builder().setUpId(str).build(), splashAdListener);
    }

    public void loadAndShowAd(ViewGroup viewGroup, ADParams aDParams, SplashAdListener splashAdListener) {
        ((SplashAdImpl) this.mAdImpl).a(viewGroup, aDParams, splashAdListener);
    }

    public void setSplashDownloadListener(SplashDownloadListener splashDownloadListener) {
        SplashAdImpl splashAdImpl = (SplashAdImpl) this.mAdImpl;
        splashAdImpl.d = splashDownloadListener;
        SplashAdUIController splashAdUIController = splashAdImpl.l;
        if (splashAdUIController != null) {
            splashAdUIController.d = splashDownloadListener;
            SplashAdView splashAdView = splashAdUIController.g;
            if (splashAdView != null) {
                splashAdView.setDownloadListener(splashDownloadListener);
            }
        }
    }

    public void showAd(ViewGroup viewGroup, SplashAdInteractionListener splashAdInteractionListener) {
        ((SplashAdImpl) this.mAdImpl).a(viewGroup, splashAdInteractionListener);
    }

    @Deprecated
    public void loadAd(String str, SplashAdLoadListener splashAdLoadListener) {
        ((SplashAdImpl) this.mAdImpl).a(new ADParams.Builder().setUpId(str).build(), splashAdLoadListener);
    }
}
