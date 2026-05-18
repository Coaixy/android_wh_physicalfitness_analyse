package com.miui.zeus.mimo.sdk.ad.interstitial;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.m;
import com.miui.zeus.mimo.sdk.r3;
import com.miui.zeus.mimo.sdk.s0;
import com.miui.zeus.mimo.sdk.t0;
import com.miui.zeus.mimo.sdk.v0;
import com.miui.zeus.mimo.sdk.view.IBindDataView;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class MimoInterstitialView extends RelativeLayout implements IBindDataView {
    private IBindDataView mView;

    public MimoInterstitialView(@NonNull Context context) {
        super(context);
    }

    private IBindDataView createInterstitialView(MimoAdInfo mimoAdInfo) {
        IBindDataView iBindDataView;
        if (mimoAdInfo.p0.trim().contains(s.d(new byte[]{79, 6, 13, 95, 95, 12, 19, Ascii.NAK}, "7cc02c"))) {
            try {
                iBindDataView = (IBindDataView) Class.forName(s.d(new byte[]{87, 94, 14, 76, 84, 10, Ascii.DC4, 12, Ascii.FS, 74, 82, 19, 71, Ascii.US, 14, 11, 84, 12, 79, Ascii.SYN, 86, 91, Ascii.EM, 7, 80, Ascii.US, 10, 12, 77, 6, 19, Ascii.SYN, 70, 89, 67, 15, 85, 93, 77, Ascii.DC4, 80, 6, Ascii.SYN, 75, 123, 94, 67, 3, 70, 88, 16, Ascii.SYN, 80, Ascii.ETB, 8, 4, 94, 104, 82, 8, 91, 92, 12, 16, 73}, "41cb9c")).getConstructor(Context.class).newInstance(getContext());
            } catch (Exception e) {
                m.b(s.d(new byte[]{53, 12, 81, 66, 108, Ascii.DC2, 8, 9, 65}, "ce459f"), s.d(new byte[]{83, 74, 6, 83, 77, 85, 40, 11, 70, 85, 69, Ascii.NAK, 68, 81, Ascii.ETB, 91, 88, 92, 55, 12, 87, 71, Ascii.ETB, 3, 66, 74, 12, SignedBytes.MAX_POWER_OF_TWO, 3, 16}, "08c290") + e.getMessage());
                iBindDataView = null;
            }
            if (iBindDataView != null) {
                return iBindDataView;
            }
        }
        return (mimoAdInfo.p0.trim().startsWith(s.d(new byte[]{70, 84, 16, 81, 85, 8, 55, 0, SignedBytes.MAX_POWER_OF_TWO, 68, 94, 5, 84, 91, 33}, "57b40f")) || mimoAdInfo.p0.trim().startsWith(s.d(new byte[]{69, 80, 71, 6, 1, 95, 41, 10, SignedBytes.MAX_POWER_OF_TWO, 89, 77, 9, 88, 71, 84, 15, 39}, "635cd1")) || mimoAdInfo.p0.trim().toLowerCase().contains(s.d(new byte[]{4, 88, 87, 13, 89, 0, 19, 14}, "f78f4a"))) ? new s0(getContext(), null) : (mimoAdInfo.p0.trim().contains(s.d(new byte[]{Ascii.NAK, 81, 75, 4, 83, 93, 55, 0, SignedBytes.MAX_POWER_OF_TWO, 68, 94, 5, 7, 94, 120, 86}, "f29a63")) || mimoAdInfo.p0.trim().contains(s.d(new byte[]{65, 87, Ascii.DC4, 83, 0, 12, 41, 10, SignedBytes.MAX_POWER_OF_TWO, 89, 77, 9, 92, SignedBytes.MAX_POWER_OF_TWO, 7, 90, 36, 85}, "24f6eb"))) ? new v0(getContext()) : new t0(getContext(), null);
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void destroy() {
        IBindDataView iBindDataView = this.mView;
        if (iBindDataView != null) {
            iBindDataView.destroy();
        }
    }

    @Override // android.view.View, com.miui.zeus.mimo.sdk.view.IBindDataView
    public View getRootView() {
        return this;
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public boolean onBackPressed() {
        return true;
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void pause() {
        IBindDataView iBindDataView = this.mView;
        if (iBindDataView != null) {
            iBindDataView.pause();
        }
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void resume() {
        IBindDataView iBindDataView = this.mView;
        if (iBindDataView != null) {
            iBindDataView.resume();
        }
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void setAdInfo(Activity activity, MimoAdInfo mimoAdInfo, r3 r3Var) {
        IBindDataView createInterstitialView = createInterstitialView(mimoAdInfo);
        this.mView = createInterstitialView;
        createInterstitialView.setAdInfo(activity, mimoAdInfo, r3Var);
        removeAllViews();
        addView(this.mView.getRootView(), new RelativeLayout.LayoutParams(-1, -1));
    }

    public MimoInterstitialView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MimoInterstitialView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
