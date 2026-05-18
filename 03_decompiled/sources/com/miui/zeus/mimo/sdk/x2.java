package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.TranslateAnimation;
import androidx.annotation.NonNull;
import com.miui.zeus.mimo.sdk.ad.reward.view.RewardPBottomView;
import com.miui.zeus.mimo.sdk.ad.reward.view.RewardPTopView;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.view.component.DownloadButtonICP;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class x2 extends f2 {
    public RewardPTopView G;
    public RewardPBottomView H;

    public x2(@NonNull Context context) {
        super(context);
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public void a(View view) {
        super.a(view);
        this.G = (RewardPTopView) view.findViewById(a0.K3);
        this.H = (RewardPBottomView) view.findViewById(a0.q3);
    }

    @Override // com.miui.zeus.mimo.sdk.f2, com.miui.zeus.mimo.sdk.view.IBindDataView
    public void destroy() {
        DownloadButtonICP downloadButtonICP;
        DownloadButtonICP downloadButtonICP2;
        super.destroy();
        RewardPTopView rewardPTopView = this.G;
        if (rewardPTopView != null && (downloadButtonICP2 = rewardPTopView.d) != null) {
            downloadButtonICP2.a();
        }
        RewardPBottomView rewardPBottomView = this.H;
        if (rewardPBottomView == null || (downloadButtonICP = rewardPBottomView.f) == null) {
            return;
        }
        downloadButtonICP.a();
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public void e() {
        this.H.setVisibility(0);
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public void f() {
        this.H.setVisibility(8);
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public View[] getDownloadViews() {
        return new View[]{this.G.getDownloadButton(), this.H.getDownloadButton()};
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public View getGuideTargetView() {
        return this.H.getDownloadButton();
    }

    @Override // com.miui.zeus.mimo.sdk.f2
    public int getLayoutId() {
        return a0.A1;
    }

    @Override // com.miui.zeus.mimo.sdk.f2, com.miui.zeus.mimo.sdk.y6
    public void onVideoProgressUpdate(int i, int i2) {
        RewardPTopView rewardPTopView;
        super.onVideoProgressUpdate(i, i2);
        if (i < 1000 || !this.f.v() || (rewardPTopView = this.G) == null || rewardPTopView.getVisibility() == 0) {
            return;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, -1.0f, 1, 0.0f);
        translateAnimation.setDuration(330L);
        translateAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
        rewardPTopView.setVisibility(0);
        rewardPTopView.startAnimation(translateAnimation);
    }

    @Override // com.miui.zeus.mimo.sdk.f2, com.miui.zeus.mimo.sdk.view.IBindDataView
    public void setAdInfo(Activity activity, MimoAdInfo mimoAdInfo, r3 r3Var) {
        super.setAdInfo(activity, mimoAdInfo, r3Var);
        RewardPTopView rewardPTopView = this.G;
        rewardPTopView.getClass();
        if (mimoAdInfo != null) {
            rewardPTopView.e = this;
            rewardPTopView.f6587a.setVisibility(mimoAdInfo.o() ? 0 : 8);
            rewardPTopView.f6587a.a(b.h(mimoAdInfo.b(r3Var)) ? mimoAdInfo.b(r3Var) : mimoAdInfo.A, this);
            rewardPTopView.b.setVisibility(TextUtils.isEmpty(mimoAdInfo.n()) ? 8 : 0);
            rewardPTopView.b.a(mimoAdInfo.n(), this);
            rewardPTopView.c.a(mimoAdInfo.l(), this);
            rewardPTopView.d.a(mimoAdInfo, true, true, this);
            rewardPTopView.d.setClickAreaType(ClickAreaType.TYPE_TOP_BUTTON);
        }
        this.H.a(this.f, r3Var, this);
    }
}
