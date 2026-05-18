package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.common.base.Ascii;
import com.miui.zeus.mimo.sdk.ad.reward.view.RewardPHBottomView;
import com.miui.zeus.mimo.sdk.ad.reward.view.RewardPHRightView;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.view.component.AdMarkICP;
import com.miui.zeus.mimo.sdk.view.component.AdMarkICP.a;
import com.miui.zeus.mimo.sdk.view.component.DownloadButtonICP;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class w2 extends f2 {
    public RewardPHBottomView G;
    public RewardPHRightView H;

    public w2(@NonNull Context context) {
        super(context);
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public void a(View view) {
        super.a(view);
        this.G = (RewardPHBottomView) view.findViewById(a0.y2);
        this.H = (RewardPHRightView) view.findViewById(a0.i1);
    }

    @Override // com.miui.zeus.mimo.sdk.f2, com.miui.zeus.mimo.sdk.view.IBindDataView
    public void destroy() {
        DownloadButtonICP downloadButtonICP;
        DownloadButtonICP downloadButtonICP2;
        super.destroy();
        RewardPHBottomView rewardPHBottomView = this.G;
        if (rewardPHBottomView != null && (downloadButtonICP2 = rewardPHBottomView.c) != null) {
            downloadButtonICP2.a();
        }
        RewardPHRightView rewardPHRightView = this.H;
        if (rewardPHRightView == null || (downloadButtonICP = rewardPHRightView.f6582a) == null) {
            return;
        }
        downloadButtonICP.a();
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public void e() {
        this.G.setVisibility(0);
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public void f() {
        this.G.setVisibility(8);
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public View[] getDownloadViews() {
        return new View[]{this.G.getVisibility() == 0 ? this.G.getDownloadButton() : this.H.getDownloadButton()};
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public View getGuideTargetView() {
        return this.G.getVisibility() == 0 ? this.G.getDownloadButton() : this.H.getDownloadButton();
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public int getLayoutId() {
        return a0.b4;
    }

    @Override // com.miui.zeus.mimo.sdk.f2, com.miui.zeus.mimo.sdk.view.IBindDataView
    public void setAdInfo(Activity activity, MimoAdInfo mimoAdInfo, r3 r3Var) {
        super.setAdInfo(activity, mimoAdInfo, r3Var);
        if (mimoAdInfo.p0.trim().startsWith(ijiami_1011.s.s.s.d(new byte[]{80, 86, 82, 81, 86, 68, 8, 19, 87, 102, 94, 2, 92, 87, 121, 91, 74, 89, Ascii.ESC, 10, 92, 68, 86, 10, 102, 104, 0}, "981480")) || mimoAdInfo.p0.trim().startsWith(ijiami_1011.s.s.s.d(new byte[]{93, 11, 80, 7, 95, Ascii.DC2, 8, 19, 87, 102, 94, 2, 81, 10, 123, 13, 67, 15, Ascii.ESC, 10, 92, 68, 86, 10, 107, 53, 1}, "4e3b1f")) || !mimoAdInfo.o()) {
            this.c.setVisibility(0);
            this.G.setVisibility(8);
            this.H.setVisibility(0);
            this.H.a(mimoAdInfo, r3Var, this);
            return;
        }
        this.G.setVisibility(0);
        this.c.setVisibility(8);
        this.H.setVisibility(8);
        RewardPHBottomView rewardPHBottomView = this.G;
        rewardPHBottomView.getClass();
        rewardPHBottomView.d = this;
        rewardPHBottomView.e = r3Var;
        rewardPHBottomView.f6580a.setVisibility(TextUtils.isEmpty(mimoAdInfo.n()) ? 8 : 0);
        rewardPHBottomView.f6580a.a(mimoAdInfo.n(), this);
        AdMarkICP adMarkICP = rewardPHBottomView.f;
        adMarkICP.f6948a.setText(mimoAdInfo.a());
        adMarkICP.setOnClickListener(adMarkICP.new a(mimoAdInfo, this));
        rewardPHBottomView.c.a(mimoAdInfo, false, true, this);
        rewardPHBottomView.c.setClickAreaType(ClickAreaType.TYPE_BOTTOM_BUTTON);
        rewardPHBottomView.b.setTextColor(Color.parseColor(ijiami_1011.s.s.s.d(new byte[]{69, 117, 117, 5, 82, 2, 81, 85, 2}, "f335b2")));
        rewardPHBottomView.b.a(mimoAdInfo.i, mimoAdInfo.k, mimoAdInfo.e(), mimoAdInfo.m, mimoAdInfo.l, mimoAdInfo.n, false);
        rewardPHBottomView.b.setOnItemClickListener(rewardPHBottomView);
    }
}
