package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.view.ViewGroup;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.ADParams;
import com.miui.zeus.mimo.sdk.ad.banner.BannerAdImpl;
import com.miui.zeus.mimo.sdk.ad.banner.BannerAdImpl.a;
import com.miui.zeus.mimo.sdk.ad.banner.BannerUIController;
import com.miui.zeus.mimo.sdk.base.BaseAd;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class BannerAd extends BaseAd<BannerAdImpl> {

    public interface BannerDownloadListener extends m3 {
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

    public interface BannerInteractionListener {
        void onAdClick();

        void onAdDismiss();

        void onAdShow();

        void onRenderFail(int i, String str);

        void onRenderSuccess();
    }

    public interface BannerLoadListener {
        void onAdLoadFailed(int i, String str);

        void onBannerAdLoadSuccess();
    }

    public BannerAd() {
        this.mAdImpl = new BannerAdImpl();
    }

    public void destroy() {
        ((BannerAdImpl) this.mAdImpl).b();
    }

    @Deprecated
    public void loadAd(String str, BannerLoadListener bannerLoadListener) {
        loadAd(new ADParams.Builder().setUpId(str).build(), bannerLoadListener);
    }

    public void setDownLoadListener(BannerDownloadListener bannerDownloadListener) {
        BannerAdImpl bannerAdImpl = (BannerAdImpl) this.mAdImpl;
        bannerAdImpl.d = bannerDownloadListener;
        BannerUIController bannerUIController = bannerAdImpl.l;
        if (bannerUIController != null) {
            bannerUIController.setDownLoadListener(bannerDownloadListener);
        }
    }

    public void showAd(Activity activity, ViewGroup viewGroup, float f, BannerInteractionListener bannerInteractionListener) {
        ((BannerAdImpl) this.mAdImpl).a(activity, viewGroup, f, bannerInteractionListener);
    }

    public void loadAd(ADParams aDParams, BannerLoadListener bannerLoadListener) {
        BannerAdImpl bannerAdImpl = (BannerAdImpl) this.mAdImpl;
        bannerAdImpl.getClass();
        m.a(BannerAdImpl.u, ijiami_1011.s.s.s.d(new byte[]{75, SignedBytes.MAX_POWER_OF_TWO, 81, Ascii.ETB, SignedBytes.MAX_POWER_OF_TWO, Ascii.ETB, 13, 10, 83, 84, Ascii.ETB, 4, 89, 90, 94, 0, 70, 118, 5, 73, Ascii.DC2, 69, 71, 47, 92, Ascii.DC4, 13, 69}, "840e47") + aDParams.getUpId());
        bannerAdImpl.m = bannerLoadListener;
        bannerAdImpl.q = true;
        bannerAdImpl.a(aDParams, 0);
        bannerAdImpl.n = p8.b();
        bannerAdImpl.o = bannerAdImpl.new a();
    }

    public void showAd(Activity activity, ViewGroup viewGroup, BannerInteractionListener bannerInteractionListener) {
        ((BannerAdImpl) this.mAdImpl).a(activity, viewGroup, 1.0f, bannerInteractionListener);
    }
}
