package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.ADParams;
import com.miui.zeus.mimo.sdk.ad.reward.RewardVideoAdImpl;
import com.miui.zeus.mimo.sdk.base.BaseAd;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep;
import com.miui.zeus.mimo.sdk.utils.MimoSdkInitHolder;
import com.miui.zeus.mimo.sdk.utils.error.MimoAdError;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class RewardVideoAd extends BaseAd<RewardVideoAdImpl> {

    public interface RewardVideoDownloadListener extends m3 {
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

    public interface RewardVideoInteractionListener {
        void onAdClick();

        void onAdDismissed();

        void onAdFailed(String str);

        void onAdPresent();

        void onPicAdEnd();

        void onReward();

        void onVideoComplete();

        void onVideoPause();

        void onVideoSkip();

        void onVideoStart();
    }

    public interface RewardVideoLoadListener {
        void onAdLoadFailed(int i, String str);

        void onAdLoadSuccess();

        void onAdRequestSuccess();
    }

    public RewardVideoAd() {
        this.mAdImpl = new RewardVideoAdImpl();
    }

    public void destroy() {
        ((RewardVideoAdImpl) this.mAdImpl).b();
    }

    public void loadAd(ADParams aDParams, RewardVideoLoadListener rewardVideoLoadListener) {
        ((RewardVideoAdImpl) this.mAdImpl).a(aDParams, rewardVideoLoadListener);
    }

    @Deprecated
    public void recycle() {
        ((RewardVideoAdImpl) this.mAdImpl).b();
    }

    public void setDownloadListener(RewardVideoDownloadListener rewardVideoDownloadListener) {
        ((RewardVideoAdImpl) this.mAdImpl).d = rewardVideoDownloadListener;
    }

    public void showAd(Activity activity, RewardVideoInteractionListener rewardVideoInteractionListener) {
        MimoAdError mimoAdError;
        h4 a2;
        DiagnosisStep diagnosisStep;
        MimoAdError mimoAdError2;
        RewardVideoAdImpl rewardVideoAdImpl = (RewardVideoAdImpl) this.mAdImpl;
        rewardVideoAdImpl.getClass();
        try {
            m.a(RewardVideoAdImpl.q, ijiami_1011.s.s.s.d(new byte[]{Ascii.NAK, Ascii.ETB, 80, SignedBytes.MAX_POWER_OF_TWO, 67, 66, Ascii.DC2, 13, 93, 71, Ascii.ETB, Ascii.DC4, 3, Ascii.DC4, 80, SignedBytes.MAX_POWER_OF_TWO, 83, 52, 8, 1, 87, 95, 118, 2}, "fc127b"));
            b.c();
            rewardVideoAdImpl.o = System.currentTimeMillis();
            rewardVideoAdImpl.n = rewardVideoInteractionListener;
            if (!MimoSdkInitHolder.isHasInit()) {
                mimoAdError2 = MimoAdError.ERROR_1001;
            } else {
                if (MimoSdkInitHolder.isInitSuccess()) {
                    if (b.a(activity)) {
                        mimoAdError = MimoAdError.ERROR_9002;
                        diagnosisStep = DiagnosisStep.KEY_EXCEPTION_WHEN_SHOW_AD;
                    } else {
                        if (rewardVideoAdImpl.f6645a != null) {
                            long uptimeMillis = SystemClock.uptimeMillis();
                            long abs = Math.abs(uptimeMillis - RewardVideoAdImpl.r);
                            MimoAdInfo mimoAdInfo = rewardVideoAdImpl.f6645a;
                            if (abs <= mimoAdInfo.R0) {
                                return;
                            }
                            if (mimoAdInfo.u() && b.g(rewardVideoAdImpl.f6645a.f()) && b.g(rewardVideoAdImpl.f6645a.B) && b.g(rewardVideoAdImpl.f6645a.l()) && b.g(rewardVideoAdImpl.f6645a.A)) {
                                mimoAdError = MimoAdError.ERROR_2009;
                                a2 = h4.a(DiagnosisStep.KEY_EXCEPTION_WHEN_SHOW_AD, mimoAdError);
                            } else {
                                if (!rewardVideoAdImpl.f6645a.u() || ((!rewardVideoAdImpl.f6645a.t() && !rewardVideoAdImpl.f6645a.o()) || !TextUtils.isEmpty(rewardVideoAdImpl.f6645a.A))) {
                                    RewardVideoAdImpl.r = uptimeMillis;
                                    z3.a(rewardVideoAdImpl.p, rewardVideoAdImpl.f6645a);
                                    z3.a(rewardVideoAdImpl.p + ijiami_1011.s.s.s.d(new byte[]{59, 83, Ascii.DC4, 86, 93, Ascii.NAK}, "d6b33a"), rewardVideoAdImpl);
                                    z3.a(rewardVideoAdImpl.p + ijiami_1011.s.s.s.d(new byte[]{106, 2, 92, 78, 93, 95, 14, 4, 86}, "5f3933"), rewardVideoAdImpl.d);
                                    if (rewardVideoAdImpl.i != null) {
                                        z3.a(rewardVideoAdImpl.p + ijiami_1011.s.s.s.d(new byte[]{108, 4, 90, 67, 8, 88, 17}, "3f37e9"), rewardVideoAdImpl.i);
                                    }
                                    rewardVideoAdImpl.a(activity, rewardVideoAdImpl.p, rewardVideoAdImpl.f6645a.u() || rewardVideoAdImpl.f6645a.s());
                                    activity.startActivity(rewardVideoAdImpl.m);
                                    return;
                                }
                                mimoAdError = MimoAdError.ERROR_2010;
                                a2 = h4.a(DiagnosisStep.KEY_EXCEPTION_WHEN_SHOW_AD, mimoAdError);
                            }
                            rewardVideoAdImpl.c(mimoAdError, a2);
                            return;
                        }
                        mimoAdError = MimoAdError.ERROR_2003;
                        diagnosisStep = DiagnosisStep.KEY_EXCEPTION_WHEN_SHOW_AD;
                    }
                    a2 = h4.a(diagnosisStep, mimoAdError);
                    rewardVideoAdImpl.c(mimoAdError, a2);
                    return;
                }
                mimoAdError2 = MimoAdError.ERROR_1002;
            }
            rewardVideoAdImpl.c(mimoAdError2, null);
        } catch (Exception e) {
            b.b(rewardVideoAdImpl.f.getUpId(), h4.a(DiagnosisStep.KEY_EXCEPTION_WHEN_CREATE_ACTIVITY, e));
            m.b(RewardVideoAdImpl.q, ijiami_1011.s.s.s.d(new byte[]{66, 12, 13, Ascii.SYN, 39, 1, 65, 0, 74, 83, 82, Ascii.SYN, 69, 13, 13, 15, 70, 69, 91, 69}, "1dbafe"), e);
        }
    }

    @Deprecated
    public void loadAd(String str, RewardVideoLoadListener rewardVideoLoadListener) {
        ((RewardVideoAdImpl) this.mAdImpl).a(new ADParams.Builder().setUpId(str).build(), rewardVideoLoadListener);
    }
}
