package com.tianmu.ad.bean;

import android.content.Context;
import com.tianmu.ad.RewardAd;
import com.tianmu.ad.listener.RewardAdListener;
import com.tianmu.ad.listener.RewardListener;
import com.tianmu.ad.model.INativeRewardAd;
import com.tianmu.biz.activity.RewardVodActivity;
import com.tianmu.biz.bean.AdType;
import com.tianmu.c.b.b.b;
import com.tianmu.c.j.c;
import com.tianmu.c.j.g;
import com.tianmu.c.j.l;
import com.tianmu.c.o.e;
import com.tianmu.c.p.p;
import com.tianmu.config.ErrorConfig;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class RewardAdInfo extends b implements RewardListener {
    private int A;
    private e B;
    private int C;
    protected String D;
    private String E;
    private RewardAdListener x;
    private RewardAd y;
    private int z;

    public RewardAdInfo(l lVar, RewardAdListener rewardAdListener, RewardAd rewardAd, int i, int i2, e eVar) {
        super(eVar);
        a(lVar);
        this.x = rewardAdListener;
        this.y = rewardAd;
        this.z = i;
        this.A = i2;
        this.B = eVar;
    }

    private boolean f() {
        return this.A == 1;
    }

    @Override // com.tianmu.c.b.b.b
    public String a() {
        return AdType.TYPE_REWARD_VOD;
    }

    @Override // com.tianmu.ad.listener.RewardListener
    public INativeRewardAd getAdmNativeRewardAd() {
        c adData = getAdData();
        if (adData == null || !(adData instanceof g)) {
            return null;
        }
        return (g) getAdData();
    }

    public String getTransId() {
        return this.E;
    }

    @Override // com.tianmu.ad.listener.RewardListener
    public void onAdClick() {
        e eVar = this.B;
        if (eVar != null) {
            eVar.onAdClick(this);
        }
    }

    @Override // com.tianmu.ad.listener.RewardListener
    public void onAdClose() {
        RewardAdListener rewardAdListener = this.x;
        if (rewardAdListener != null) {
            rewardAdListener.onAdClose(this);
        }
    }

    @Override // com.tianmu.ad.listener.RewardListener
    public void onAdExposure() {
        e eVar = this.B;
        if (eVar != null) {
            eVar.onAdExpose(this);
        }
    }

    @Override // com.tianmu.ad.listener.RewardListener
    public void onAdReward() {
        e eVar = this.B;
        if (eVar != null) {
            eVar.onAdReward(this);
        }
    }

    public void onRewardReport() {
        e eVar = this.B;
        if (eVar != null) {
            eVar.b(this.D);
        }
    }

    @Override // com.tianmu.ad.listener.RewardListener
    public void onVideoCache() {
    }

    @Override // com.tianmu.ad.listener.RewardListener
    public void onVideoCompleted() {
        RewardAdListener rewardAdListener = this.x;
        if (rewardAdListener != null) {
            rewardAdListener.onVideoCompleted(this);
        }
    }

    @Override // com.tianmu.ad.listener.RewardListener
    public void onVideoError() {
        RewardAdListener rewardAdListener = this.x;
        if (rewardAdListener != null) {
            rewardAdListener.onVideoError(this, "视频播放异常");
        }
    }

    @Override // com.tianmu.ad.listener.RewardListener
    public void onVideoSkip() {
        RewardAdListener rewardAdListener = this.x;
        if (rewardAdListener != null) {
            rewardAdListener.onVideoSkip(this);
        }
    }

    public void setExtraInfo(String str) {
        this.D = str;
    }

    @Deprecated
    public void setOrientation(int i) {
    }

    public void setShowDirection(int i) {
        this.C = i;
    }

    public void setTransId(String str) {
        this.E = str;
    }

    @Deprecated
    public void showReward(Context context) {
        showRewardAd(context);
    }

    public void showRewardAd(Context context) {
        p.a().a(getKey(), this.x, this.y, this);
        if (hasShow()) {
            a(ErrorConfig.AD_ALREADY_SHOW_ERROR, ErrorConfig.MSG_AD_ALREADY_SHOW_ERROR);
            return;
        }
        if (isAvailable()) {
            e();
            if (context != null && getAdData() != null && (getAdData() instanceof g)) {
                RewardVodActivity.start(context, getKey(), ((g) getAdData()).getVideoUrl(), this.z, this.d, f(), this.C);
            }
            setHasShow(true);
        }
    }
}
