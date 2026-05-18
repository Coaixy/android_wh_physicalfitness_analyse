package com.miui.zeus.mimo.sdk.ad.reward;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.a0;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.d2;
import com.miui.zeus.mimo.sdk.f2;
import com.miui.zeus.mimo.sdk.i7;
import com.miui.zeus.mimo.sdk.r2;
import com.miui.zeus.mimo.sdk.r3;
import com.miui.zeus.mimo.sdk.s2;
import com.miui.zeus.mimo.sdk.t2;
import com.miui.zeus.mimo.sdk.u2;
import com.miui.zeus.mimo.sdk.v2;
import com.miui.zeus.mimo.sdk.view.IBindDataView;
import com.miui.zeus.mimo.sdk.view.component.RootICP;
import com.miui.zeus.mimo.sdk.w2;
import com.miui.zeus.mimo.sdk.x2;
import com.miui.zeus.mimo.sdk.y2;
import com.miui.zeus.mimo.sdk.z2;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class MimoRewardVideoView extends RootICP implements IBindDataView, i7 {
    private Activity mActivity;
    private final FrameLayout mEndLayout;
    private final FrameLayout mHeadLayout;
    private d2 mRewardEView;
    private f2 mRewardPView;

    public MimoRewardVideoView(@NonNull Context context) {
        this(context, null);
    }

    private d2 createEView(MimoAdInfo mimoAdInfo) {
        if (mimoAdInfo.u()) {
            return null;
        }
        return mimoAdInfo.s() ? new y2(getContext(), null) : (mimoAdInfo.o() && mimoAdInfo.p0.trim().endsWith(s.d(new byte[]{62, 124, 4}, "a95caf"))) ? new r2(getContext()) : new s2(getContext());
    }

    private f2 createPView(MimoAdInfo mimoAdInfo) {
        return mimoAdInfo.s() ? new z2(getContext()) : mimoAdInfo.u() ? new v2(getContext(), null) : this.mActivity.getResources().getConfiguration().orientation == 1 ? mimoAdInfo.p0.trim().startsWith(s.d(new byte[]{13, 95, 90, 86, 89, Ascii.DC2, 8, 19, 87, 121, 90, 1, 50, 84, 75, 108, 103, 87}, "d1937f")) ? new u2(getContext()) : new x2(getContext()) : mimoAdInfo.p0.trim().startsWith(s.d(new byte[]{11, 89, 85, 3, 12, SignedBytes.MAX_POWER_OF_TWO, 8, 19, 87, 121, 90, 1, 42, 88, 68, 57, 50, 5}, "b76fb4")) ? new t2(getContext()) : new w2(getContext());
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void destroy() {
        f2 f2Var = this.mRewardPView;
        if (f2Var != null) {
            f2Var.destroy();
        }
        d2 d2Var = this.mRewardEView;
        if (d2Var != null) {
            d2Var.destroy();
        }
    }

    @Override // android.view.View, com.miui.zeus.mimo.sdk.view.IBindDataView
    public View getRootView() {
        return this;
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public boolean onBackPressed() {
        f2 f2Var = this.mRewardPView;
        if (f2Var != null && f2Var.getVisibility() == 0) {
            return this.mRewardPView.onBackPressed();
        }
        d2 d2Var = this.mRewardEView;
        if (d2Var == null || d2Var.getVisibility() != 0) {
            return true;
        }
        return this.mRewardEView.onBackPressed();
    }

    @Override // com.miui.zeus.mimo.sdk.i7
    public void onNeedEndPage() {
        this.mEndLayout.removeAllViews();
        this.mEndLayout.addView(this.mRewardEView);
        this.mEndLayout.setVisibility(0);
        this.mHeadLayout.removeAllViews();
        this.mRewardPView.setVisibility(8);
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void pause() {
        f2 f2Var = this.mRewardPView;
        if (f2Var != null) {
            f2Var.pause();
        }
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void resume() {
        f2 f2Var = this.mRewardPView;
        if (f2Var != null) {
            f2Var.resume();
        }
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void setAdInfo(Activity activity, MimoAdInfo mimoAdInfo, r3 r3Var) {
        if (mimoAdInfo == null) {
            return;
        }
        mimoAdInfo.T = true;
        this.mActivity = activity;
        setBackgroundColor((mimoAdInfo.u() || mimoAdInfo.s()) ? 0 : -16777216);
        f2 createPView = createPView(mimoAdInfo);
        this.mRewardPView = createPView;
        createPView.setAdInfo(activity, mimoAdInfo, r3Var);
        this.mHeadLayout.removeAllViews();
        this.mHeadLayout.addView(this.mRewardPView);
        d2 createEView = createEView(mimoAdInfo);
        this.mRewardEView = createEView;
        if (createEView != null) {
            this.mRewardPView.setOnNeedEndPageListener(this);
            this.mRewardEView.setAdInfo(this.mActivity, mimoAdInfo, r3Var);
        }
    }

    public MimoRewardVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MimoRewardVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(getContext()).inflate(a0.t1, (ViewGroup) this, true);
        this.mHeadLayout = (FrameLayout) findViewById(a0.S1);
        this.mEndLayout = (FrameLayout) findViewById(a0.N0);
    }
}
