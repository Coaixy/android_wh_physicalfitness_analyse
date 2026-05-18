package com.tianmu.biz.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tianmu.ad.RewardAd;
import com.tianmu.ad.bean.RewardAdInfo;
import com.tianmu.ad.model.IInteractionView;
import com.tianmu.biz.listener.IViewLifecycleCallbacks;
import com.tianmu.c.p.r;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class RewardParentLayout extends com.tianmu.biz.widget.q.a implements IInteractionView, com.tianmu.biz.listener.b {
    private RewardAd m;
    private RewardAdInfo n;
    private ImageView o;
    private IViewLifecycleCallbacks p;
    private View q;
    private View r;
    private a s;

    public interface a {
        void onInteract();
    }

    public RewardParentLayout(Context context) {
        super(context);
    }

    @Override // com.tianmu.biz.listener.ILifecycleMonitor
    public void addLifecycleMonitor(IViewLifecycleCallbacks iViewLifecycleCallbacks) {
        this.p = iViewLifecycleCallbacks;
    }

    @Override // com.tianmu.ad.model.IInteractionView
    public View getClickableView() {
        return this.o;
    }

    @Override // com.tianmu.ad.model.IInteractionView
    public View getInteractionPicView() {
        View view;
        RewardAd rewardAd = this.m;
        if (rewardAd != null) {
            com.tianmu.c.j.f a2 = r.L().a(rewardAd.getPosId());
            if (a2 != null && a2.l() && (view = this.r) != null) {
                return view;
            }
        }
        return this;
    }

    public IViewLifecycleCallbacks getLifecycleCallbacks() {
        return this.p;
    }

    @Override // com.tianmu.ad.model.IInteractionView
    public View getWakeUpView() {
        return this.q;
    }

    @Override // com.tianmu.biz.listener.IAdSListener
    public boolean isAdClick() {
        RewardAdInfo rewardAdInfo;
        RewardAd rewardAd = this.m;
        if ((rewardAd != null && rewardAd.isReleased()) || (rewardAdInfo = this.n) == null || rewardAdInfo.getAdInfoStatus() == null) {
            return true;
        }
        return this.n.getAdInfoStatus().a();
    }

    @Override // com.tianmu.biz.listener.IAdSListener
    public boolean isAdSkipOrClose() {
        RewardAdInfo rewardAdInfo;
        RewardAd rewardAd = this.m;
        if ((rewardAd != null && rewardAd.isReleased()) || (rewardAdInfo = this.n) == null || rewardAdInfo.getAdInfoStatus() == null) {
            return true;
        }
        return this.n.getAdInfoStatus().b();
    }

    @Override // com.tianmu.ad.model.IInteractionListener
    public void onInteract(int i, Map<Object, Object> map) {
        RewardAd rewardAd;
        RewardAdInfo rewardAdInfo;
        RewardAd rewardAd2 = this.m;
        if (rewardAd2 == null || !rewardAd2.isReleased()) {
            if (i == -2 && (rewardAdInfo = this.n) != null && rewardAdInfo.getAdData() != null) {
                this.n.getAdData().j(1);
                return;
            }
            RewardAdInfo rewardAdInfo2 = this.n;
            if (rewardAdInfo2 != null && rewardAdInfo2.getAdInfoStatus() != null) {
                this.n.getAdInfoStatus().a(true);
            }
            RewardAdInfo rewardAdInfo3 = this.n;
            if (rewardAdInfo3 != null && (rewardAd = this.m) != null) {
                rewardAd.onAdClick(this, rewardAdInfo3, i, map);
            }
            a aVar = this.s;
            if (aVar != null) {
                aVar.onInteract();
            }
        }
    }

    public void setActionBtn(TextView textView) {
        this.r = textView;
    }

    public void setAutoWakeUpView(View view) {
        this.q = view;
    }

    public void setCallBack(a aVar) {
        this.s = aVar;
    }

    public void setIvSkip(ImageView imageView) {
        this.o = imageView;
    }

    public void setRewardAd(RewardAd rewardAd) {
        this.m = rewardAd;
    }

    public void setRewardAdInfo(RewardAdInfo rewardAdInfo) {
        this.n = rewardAdInfo;
    }

    public RewardParentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public RewardParentLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
