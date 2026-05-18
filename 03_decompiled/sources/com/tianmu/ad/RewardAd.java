package com.tianmu.ad;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.tianmu.ad.bean.RewardAdInfo;
import com.tianmu.ad.error.TianmuError;
import com.tianmu.ad.listener.RewardAdListener;
import com.tianmu.biz.bean.AdType;
import com.tianmu.c.b.b.a;
import com.tianmu.c.j.c;
import com.tianmu.c.j.f;
import com.tianmu.c.j.g;
import com.tianmu.c.j.l;
import com.tianmu.c.o.e;
import com.tianmu.c.p.r;
import com.tianmu.config.ErrorConfig;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class RewardAd extends a<RewardAdListener> {
    private e n;
    private f o;
    private boolean p;
    private int q;
    private String r;
    private RewardAdInfo s;

    public RewardAd(Context context) {
        super(context);
        this.q = 1;
    }

    @Override // com.tianmu.c.b.b.a
    public com.tianmu.c.d.e a() {
        this.o = r.L().a(getPosId());
        e eVar = new e(this, this.f10493a);
        this.n = eVar;
        return eVar;
    }

    @Override // com.tianmu.c.b.b.a
    public String getAdType() {
        return AdType.TYPE_REWARD_VOD;
    }

    @Override // com.tianmu.c.b.b.a
    public int getRenderType() {
        return 0;
    }

    @Override // com.tianmu.c.b.b.a
    public void initAdInfo(l lVar) {
        c i = lVar.i();
        RewardAdInfo rewardAdInfo = new RewardAdInfo(lVar, getListener(), this, getAdPosId().j(), getAdPosId().i(), this.n);
        this.s = rewardAdInfo;
        rewardAdInfo.setMute(this.p);
        this.s.setExtraInfo(this.r);
        this.s.setShowDirection(this.q);
        if (i instanceof g) {
            g gVar = (g) i;
            if (TextUtils.isEmpty(gVar.getVideoUrl())) {
                onAdFailed(new TianmuError(ErrorConfig.AD_MATERIAL_DELIVERY_TYPE_REWARD_VIDEO_URL, ErrorConfig.MSG_AD_MATERIAL_DELIVERY_TYPE_REWARD_VIDEO_URL));
                return;
            } else {
                gVar.cache();
                this.n.onAdReceive(this.s);
            }
        } else {
            onAdFailed(new TianmuError(ErrorConfig.AD_MATERIAL_DELIVERY_TYPE_INCORRECT, ErrorConfig.MSG_AD_MATERIAL_DELIVERY_TYPE_INCORRECT));
        }
        b();
    }

    public void loadAd(String str) {
        loadAd(str, 1);
    }

    @Override // com.tianmu.c.b.b.a
    public void onAdFailed(TianmuError tianmuError) {
        super.onAdFailed(tianmuError);
        b();
    }

    @Override // com.tianmu.c.b.b.a
    public void release() {
        super.release();
        Handler handler = this.f10493a;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f10493a = null;
        }
        RewardAdInfo rewardAdInfo = this.s;
        if (rewardAdInfo != null) {
            rewardAdInfo.release();
            this.s = null;
        }
    }

    public void setMute(boolean z) {
        this.p = z;
    }

    public void setSensorDisable(boolean z) {
        this.i = z;
    }

    public void setServerVerificationExtraInfo(String str) {
        this.r = str;
    }

    public void setShowDirection(int i) {
        this.q = i;
    }

    @Override // com.tianmu.c.b.b.a
    public void startLoopLoadAd() {
        e eVar = this.n;
        if (eVar != null) {
            eVar.a(this.o, getCount());
        }
    }
}
