package com.miui.zeus.mimo.sdk.ad.nativead;

import android.app.Activity;
import com.miui.zeus.mimo.sdk.ADParams;
import com.miui.zeus.mimo.sdk.NativeAd;
import com.miui.zeus.mimo.sdk.NegativeFeedbackCallback;
import com.miui.zeus.mimo.sdk.ad.nativead.NativeAdUIController;
import com.miui.zeus.mimo.sdk.base.BaseAdImpl;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.h4;
import com.miui.zeus.mimo.sdk.utils.error.MimoAdError;
import com.miui.zeus.mimo.sdk.v6;
import com.tencent.smtt.sdk.TbsListener;
import com.xiaomi.ad.feedback.IAdFeedbackListener;
import ijiami_1011.NCall;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class NativeAdImpl extends BaseAdImpl implements NativeAdUIController.b {
    public static final String r = null;
    public NativeAd.NativeAdLoadListener l;
    public NativeAdUIController m;
    public NativeAd.NativeAdInteractionListener n;
    public long o;
    public boolean p = false;
    public Activity q;

    /* renamed from: com.miui.zeus.mimo.sdk.ad.nativead.NativeAdImpl$1, reason: invalid class name */
    public class AnonymousClass1 extends IAdFeedbackListener.Stub {
        public final /* synthetic */ NegativeFeedbackCallback val$callback;

        /* renamed from: com.miui.zeus.mimo.sdk.ad.nativead.NativeAdImpl$1$a */
        public class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f6564a;

            public a(int i) {
                this.f6564a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                NCall.IV(new Object[]{159, this});
            }
        }

        public AnonymousClass1(NegativeFeedbackCallback negativeFeedbackCallback) {
            this.val$callback = negativeFeedbackCallback;
        }

        @Override // com.xiaomi.ad.feedback.IAdFeedbackListener
        public void onFinished(int i) {
            NCall.IV(new Object[]{158, this, Integer.valueOf(i)});
        }
    }

    static {
        NCall.IV(new Object[]{160});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public void a(long j) {
        NCall.IV(new Object[]{161, this, Long.valueOf(j)});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public void b() {
        NCall.IV(new Object[]{165, this});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public boolean c() {
        return NCall.IZ(new Object[]{168, this});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public void f() {
        NCall.IV(new Object[]{169, this});
    }

    public final void i() {
        NCall.IV(new Object[]{Integer.valueOf(TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE), this});
    }

    @Override // com.miui.zeus.mimo.sdk.NativeAd.NativeAdInteractionListener
    public void onAdClick() {
        NCall.IV(new Object[]{171, this});
    }

    @Override // com.miui.zeus.mimo.sdk.NativeAd.NativeAdInteractionListener
    public void onAdClosed() {
        NCall.IV(new Object[]{172, this});
    }

    @Override // com.miui.zeus.mimo.sdk.NativeAd.NativeAdInteractionListener
    public void onAdShow() {
        NCall.IV(new Object[]{173, this});
    }

    @Override // com.miui.zeus.mimo.sdk.NativeAd.NativeAdInteractionListener
    public void onRenderFail(int i, String str) {
        NCall.IV(new Object[]{174, this, Integer.valueOf(i), str});
    }

    public void a(ADParams aDParams, NativeAd.NativeAdLoadListener nativeAdLoadListener, boolean z) {
        NCall.IV(new Object[]{162, this, aDParams, nativeAdLoadListener, Boolean.valueOf(z)});
    }

    public void b(MimoAdError mimoAdError, h4 h4Var) {
        NCall.IV(new Object[]{166, this, mimoAdError, h4Var});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public void a(MimoAdInfo mimoAdInfo) {
        NCall.IV(new Object[]{163, this, mimoAdInfo});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public void b(v6 v6Var) {
        NCall.IV(new Object[]{167, this, v6Var});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public void a(boolean z) {
        NCall.IV(new Object[]{164, this, Boolean.valueOf(z)});
    }
}
