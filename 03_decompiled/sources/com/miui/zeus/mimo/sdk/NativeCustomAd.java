package com.miui.zeus.mimo.sdk;

import android.content.Context;
import android.view.View;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.ADParams;
import com.miui.zeus.mimo.sdk.NativeAd;
import com.miui.zeus.mimo.sdk.ad.nativead.NativeAdImpl;
import com.miui.zeus.mimo.sdk.ad.nativead.NativeAdImpl.AnonymousClass1;
import com.miui.zeus.mimo.sdk.ad.nativead.NativeAdUIController;
import com.miui.zeus.mimo.sdk.base.BaseAd;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.feedback.DislikeManagerV2;
import com.xiaomi.mediationannotation.HideMethod;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class NativeCustomAd extends BaseAd<NativeAdImpl> {
    public static final int NAVIGATION_SCROLL = 2;
    public static final int NAVIGATION_SHAKE = 1;

    public interface NativeCustomAdInteractionListener extends NativeAd.NativeAdInteractionListener {
    }

    public interface NativeCustomAdLoadListener extends NativeAd.NativeAdLoadListener {
    }

    public interface NativeCustomDownloadListener extends NativeAd.NativeDownloadListener {
    }

    public NativeCustomAd() {
        this.mAdImpl = new NativeAdImpl();
    }

    public void destroy() {
        ((NativeAdImpl) this.mAdImpl).b();
    }

    @HideMethod(false)
    public void directNavigation(int i, Map<String, String> map) {
        View view;
        ClickAreaType clickAreaType;
        NativeAdUIController nativeAdUIController = ((NativeAdImpl) this.mAdImpl).m;
        if (nativeAdUIController != null) {
            nativeAdUIController.y = map;
            View view2 = nativeAdUIController.f6565a;
            if (view2 != null && view2.getVisibility() == 0 && nativeAdUIController.a(i)) {
                if (i == 1) {
                    view = nativeAdUIController.f6565a;
                    clickAreaType = ClickAreaType.TYPE_NATIVE_SHAKE;
                } else {
                    if (i != 2) {
                        return;
                    }
                    view = nativeAdUIController.f6565a;
                    clickAreaType = ClickAreaType.TYPE_NATIVE_SCROLL;
                }
                nativeAdUIController.a(view, clickAreaType);
            }
        }
    }

    @HideMethod(false)
    public boolean isDirectNavigationAllowed(int i) {
        NativeAdUIController nativeAdUIController = ((NativeAdImpl) this.mAdImpl).m;
        if (nativeAdUIController != null) {
            return nativeAdUIController.a(i);
        }
        return false;
    }

    @Deprecated
    public void load(String str, NativeAd.NativeAdLoadListener nativeAdLoadListener) {
        ADParams build = new ADParams.Builder().setUpId(str).build();
        ((NativeAdImpl) this.mAdImpl).b();
        ((NativeAdImpl) this.mAdImpl).a(build, nativeAdLoadListener, true);
    }

    public void loadAd(ADParams aDParams, NativeAd.NativeAdLoadListener nativeAdLoadListener) {
        ((NativeAdImpl) this.mAdImpl).b();
        ((NativeAdImpl) this.mAdImpl).a(aDParams, nativeAdLoadListener, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0075, code lost:
    
        if (r9.isDestroyed() == false) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void registerAdView(com.miui.zeus.mimo.sdk.ad.nativead.view.NativeAdView r18, com.miui.zeus.mimo.sdk.ad.nativead.NativeAdViewBinder r19, com.miui.zeus.mimo.sdk.NativeCustomAd.NativeCustomAdInteractionListener r20) {
        /*
            Method dump skipped, instructions count: 1950
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miui.zeus.mimo.sdk.NativeCustomAd.registerAdView(com.miui.zeus.mimo.sdk.ad.nativead.view.NativeAdView, com.miui.zeus.mimo.sdk.ad.nativead.NativeAdViewBinder, com.miui.zeus.mimo.sdk.NativeCustomAd$NativeCustomAdInteractionListener):void");
    }

    public void setDownLoadListener(NativeAd.NativeDownloadListener nativeDownloadListener) {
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
        dislikeManagerV2.showDislikeWindow(context, anonymousClass1, mimoAdInfo.C, ijiami_1011.s.s.s.d(new byte[]{85, 91, 91, 86, 62, 80, 14, 8, 95, 95, 89, 7, 92, 87, SignedBytes.MAX_POWER_OF_TWO, 92, 15, 71, Ascii.DC2, Ascii.SYN, 70, 81, 80, 15, 86, 85}, "8269a3"), mimoAdInfo.c);
    }
}
