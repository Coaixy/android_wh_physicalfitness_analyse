package com.miui.zeus.mimo.sdk.ad.reward;

import android.content.Context;
import com.miui.zeus.mimo.sdk.base.BaseAdView;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.v1;
import com.miui.zeus.mimo.sdk.w1;
import com.miui.zeus.mimo.sdk.x1;
import com.tencent.smtt.sdk.TbsListener;
import ijiami_1011.NCall;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class RewardView extends BaseAdView implements v1 {
    private static final String TAG = null;
    public x1 eventListener;
    public w1 mRewardViewCreateListener;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Throwable f6569a;

        public a(Throwable th) {
            this.f6569a = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            NCall.IV(new Object[]{222, this});
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NCall.IV(new Object[]{221, this});
        }
    }

    static {
        NCall.IV(new Object[]{223});
    }

    public RewardView(Context context) {
        super(context);
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdView, com.miui.zeus.mimo.sdk.c0
    public void destroy() {
        NCall.IV(new Object[]{224, this});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdView, com.miui.zeus.mimo.sdk.v1
    public boolean onBackPressed() {
        return NCall.IZ(new Object[]{225, this});
    }

    @Override // com.miui.zeus.mimo.sdk.common.CommonEventImpl, com.miui.zeus.mimo.sdk.r3
    public void onClickCloseView() {
        NCall.IV(new Object[]{Integer.valueOf(TbsListener.ErrorCode.DEXOAT_EXCEPTION), this});
    }

    @Override // com.miui.zeus.mimo.sdk.common.CommonEventImpl, com.miui.zeus.mimo.sdk.r3
    public void onClicked() {
        NCall.IV(new Object[]{Integer.valueOf(TbsListener.ErrorCode.HOST_CONTEXT_IS_NULL), this});
    }

    @Override // com.miui.zeus.mimo.sdk.common.CommonEventImpl, com.miui.zeus.mimo.sdk.r3
    public void onGetReward() {
        NCall.IV(new Object[]{Integer.valueOf(TbsListener.ErrorCode.INCR_ERROR_DETAIL), this});
    }

    @Override // com.miui.zeus.mimo.sdk.common.CommonEventImpl, com.miui.zeus.mimo.sdk.r3
    public void onPicAdEnd() {
        NCall.IV(new Object[]{Integer.valueOf(TbsListener.ErrorCode.INSTALL_FROM_UNZIP), this});
    }

    @Override // com.miui.zeus.mimo.sdk.common.CommonEventImpl, com.miui.zeus.mimo.sdk.r3
    public void onVideoComplete() {
        NCall.IV(new Object[]{230, this});
    }

    @Override // com.miui.zeus.mimo.sdk.common.CommonEventImpl, com.miui.zeus.mimo.sdk.r3
    public void onVideoPause() {
        NCall.IV(new Object[]{231, this});
    }

    @Override // com.miui.zeus.mimo.sdk.common.CommonEventImpl, com.miui.zeus.mimo.sdk.r3
    public void onVideoSkip() {
        NCall.IV(new Object[]{Integer.valueOf(TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK), this});
    }

    @Override // com.miui.zeus.mimo.sdk.common.CommonEventImpl, com.miui.zeus.mimo.sdk.r3
    public void onVideoStart() {
        NCall.IV(new Object[]{Integer.valueOf(TbsListener.ErrorCode.DECOUPLE_INSTLL_SUCCESS), this});
    }

    @Override // com.miui.zeus.mimo.sdk.common.CommonEventImpl
    public void onViewCreateFailed(Throwable th) {
        NCall.IV(new Object[]{Integer.valueOf(TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS), this, th});
    }

    @Override // com.miui.zeus.mimo.sdk.common.CommonEventImpl
    public void onViewCreateSuccess() {
        NCall.IV(new Object[]{Integer.valueOf(TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL), this});
    }

    @Override // com.miui.zeus.mimo.sdk.common.CommonEventImpl, com.miui.zeus.mimo.sdk.v1
    public void setAdInfo(MimoAdInfo mimoAdInfo) {
        NCall.IV(new Object[]{Integer.valueOf(TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS), this, mimoAdInfo});
    }

    @Override // com.miui.zeus.mimo.sdk.v1
    public void setRewardVideoAdViewListener(x1 x1Var) {
        NCall.IV(new Object[]{Integer.valueOf(TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS), this, x1Var});
    }

    @Override // com.miui.zeus.mimo.sdk.v1
    public void setRewardViewCreateListener(w1 w1Var) {
        NCall.IV(new Object[]{Integer.valueOf(TbsListener.ErrorCode.TPATCH_FAIL), this, w1Var});
    }
}
