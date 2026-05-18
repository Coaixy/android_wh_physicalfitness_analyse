package com.miui.zeus.mimo.sdk;

import android.content.Context;
import android.view.View;
import com.google.common.base.Ascii;
import com.miui.zeus.mimo.sdk.ADParams;
import com.miui.zeus.mimo.sdk.ad.nativead.NativeAdImpl;
import com.miui.zeus.mimo.sdk.ad.nativead.NativeAdImpl.AnonymousClass1;
import com.miui.zeus.mimo.sdk.ad.nativead.NativeAdUIController;
import com.miui.zeus.mimo.sdk.base.BaseAd;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.common.ViewEventHelper;
import com.miui.zeus.mimo.sdk.feedback.DislikeManagerV2;
import com.miui.zeus.mimo.sdk.utils.MimoSdkInitHolder;
import com.miui.zeus.mimo.sdk.utils.error.MimoAdError;
import com.miui.zeus.mimo.sdk.view.AdImpressMonitor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class NativeAd extends BaseAd<NativeAdImpl> {

    public interface NativeAdInteractionListener {
        void onAdClick();

        void onAdClosed();

        void onAdShow();

        void onRenderFail(int i, String str);
    }

    public interface NativeAdLoadListener {
        void onAdLoadFailed(int i, String str);

        void onAdLoadSuccess(NativeAdData nativeAdData);
    }

    public interface NativeDownloadListener extends m3 {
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

    public NativeAd() {
        this.mAdImpl = new NativeAdImpl();
    }

    public void destroy() {
        ((NativeAdImpl) this.mAdImpl).b();
    }

    @Deprecated
    public void load(String str, NativeAdLoadListener nativeAdLoadListener) {
        loadAd(new ADParams.Builder().setUpId(str).build(), nativeAdLoadListener);
    }

    public void loadAd(ADParams aDParams, NativeAdLoadListener nativeAdLoadListener) {
        ((NativeAdImpl) this.mAdImpl).a(aDParams, nativeAdLoadListener, false);
    }

    public void registerAdView(View view, NativeAdInteractionListener nativeAdInteractionListener) {
        MimoAdError mimoAdError;
        T t = this.mAdImpl;
        if (t != 0) {
            NativeAdImpl nativeAdImpl = (NativeAdImpl) t;
            nativeAdImpl.n = nativeAdInteractionListener;
            if (!MimoSdkInitHolder.isHasInit()) {
                mimoAdError = MimoAdError.ERROR_1001;
            } else {
                if (MimoSdkInitHolder.isInitSuccess()) {
                    nativeAdImpl.i();
                    nativeAdImpl.q = b.a(view);
                    NativeAdUIController nativeAdUIController = nativeAdImpl.m;
                    nativeAdUIController.f6565a = view;
                    if (view == null) {
                        nativeAdUIController.a(MimoAdError.ERROR_9001);
                        return;
                    }
                    nativeAdUIController.f = nativeAdImpl;
                    nativeAdUIController.l = new ViewEventHelper(view.getContext());
                    if (nativeAdUIController.d == null) {
                        m.b(ijiami_1011.s.s.s.d(new byte[]{43, 81, Ascii.SYN, 91, 70, 81, 32, 1, 103, 121, 116, 9, 11, 68, 16, 93, 92, 88, 4, Ascii.ETB}, "e0b204"), ijiami_1011.s.s.s.d(new byte[]{16, 86, 1, 8, 17, Ascii.SYN, 4, Ascii.ETB, 115, 84, 97, 15, 7, 68, 70, 12, 35, 6, 40, 11, 84, 95, Ascii.ETB, 15, 17, 19, 8, Ascii.DC4, 14, 14}, "b3fabb"));
                        return;
                    }
                    if (b.b(view) < nativeAdUIController.d.U0) {
                        nativeAdUIController.a(MimoAdError.ERROR_9003);
                        return;
                    }
                    View view2 = nativeAdUIController.f6565a;
                    if (view2 != null) {
                        view2.requestFocus();
                        nativeAdUIController.f6565a.post(new l1(nativeAdUIController));
                        nativeAdUIController.f6565a.setOnClickListener(new m1(nativeAdUIController));
                    }
                    AdImpressMonitor adImpressMonitor = nativeAdUIController.h;
                    if (adImpressMonitor != null) {
                        nativeAdUIController.g.removeCallbacks(adImpressMonitor);
                    }
                    AdImpressMonitor adImpressMonitor2 = nativeAdUIController.h;
                    if (adImpressMonitor2 != null) {
                        adImpressMonitor2.e = new n1(nativeAdUIController);
                        adImpressMonitor2.f = view;
                        nativeAdUIController.g.post(adImpressMonitor2);
                        return;
                    }
                    return;
                }
                mimoAdError = MimoAdError.ERROR_1002;
            }
            nativeAdImpl.b(mimoAdError, null);
        }
    }

    public void setDownLoadListener(NativeDownloadListener nativeDownloadListener) {
        NativeAdImpl nativeAdImpl = (NativeAdImpl) this.mAdImpl;
        nativeAdImpl.d = nativeDownloadListener;
        NativeAdUIController nativeAdUIController = nativeAdImpl.m;
        if (nativeAdUIController != null) {
            nativeAdUIController.e.setDownloadListener(nativeDownloadListener);
        }
    }

    public void showNegativeFeedbackDialog(NegativeFeedbackCallback negativeFeedbackCallback) {
        NativeAdImpl nativeAdImpl = (NativeAdImpl) this.mAdImpl;
        nativeAdImpl.getClass();
        DislikeManagerV2 dislikeManagerV2 = DislikeManagerV2.getInstance();
        Context context = p8.f6839a;
        NativeAdImpl.AnonymousClass1 anonymousClass1 = nativeAdImpl.new AnonymousClass1(negativeFeedbackCallback);
        MimoAdInfo mimoAdInfo = nativeAdImpl.f6645a;
        dislikeManagerV2.showDislikeWindow(context, anonymousClass1, mimoAdInfo.C, ijiami_1011.s.s.s.d(new byte[]{92, 13, 93, 93, 102, 80, 14, 8, 95, 95, 89, 7, 85, 1, 70, 87, 87, 71, Ascii.DC2, Ascii.SYN, 70, 81, 80, 15, 95, 3}, "1d0293"), mimoAdInfo.c);
    }
}
