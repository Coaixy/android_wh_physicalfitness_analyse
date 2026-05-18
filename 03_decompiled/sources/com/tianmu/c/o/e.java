package com.tianmu.c.o;

import android.os.Handler;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.tianmu.ad.RewardAd;
import com.tianmu.ad.bean.RewardAdInfo;
import com.tianmu.ad.error.TianmuError;
import com.tianmu.ad.listener.RewardAdListener;
import com.tianmu.biz.utils.f0;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class e extends com.tianmu.c.d.c<com.tianmu.c.d.f, RewardAdInfo, RewardAdListener, RewardAd> implements RewardAdListener {
    public e(RewardAd rewardAd, Handler handler) {
        super(rewardAd, handler);
    }

    @Override // com.tianmu.c.d.e
    public com.tianmu.c.d.f a() {
        return new com.tianmu.c.d.f();
    }

    @Override // com.tianmu.c.d.e, com.tianmu.ad.base.BaseAdListener
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onAdExpose(RewardAdInfo rewardAdInfo) {
        super.onAdExpose(rewardAdInfo);
        if (rewardAdInfo != null) {
            rewardAdInfo.deleteAdCatch();
        }
    }

    @Override // com.tianmu.c.d.e, com.tianmu.ad.base.BaseAdListener
    public void onAdFailed(TianmuError tianmuError) {
        if (j() && !i() && !com.tianmu.biz.utils.d.b(this.b)) {
            a(tianmuError);
        } else {
            super.onAdFailed(tianmuError);
            f0.a(tianmuError.toString());
        }
    }

    @Override // com.tianmu.ad.listener.RewardAdListener
    public void onAdReward(RewardAdInfo rewardAdInfo) {
        if (!j() || rewardAdInfo == null) {
            return;
        }
        com.tianmu.c.d.f fVar = (com.tianmu.c.d.f) this.k.get(rewardAdInfo);
        if (fVar != null && !fVar.d()) {
            fVar.d(true);
            com.tianmu.c.c.g.a(d(), f(), "rewarded", this.i, this.j);
        }
        if (!com.tianmu.biz.utils.d.a(this.b) || ((RewardAd) this.b).getListener() == null) {
            return;
        }
        rewardAdInfo.setTransId(this.j);
        ((RewardAd) this.b).getListener().onAdReward(rewardAdInfo);
    }

    @Override // com.tianmu.ad.listener.RewardAdListener
    public void onVideoCompleted(RewardAdInfo rewardAdInfo) {
    }

    @Override // com.tianmu.ad.listener.RewardAdListener
    public void onVideoError(RewardAdInfo rewardAdInfo, String str) {
    }

    @Override // com.tianmu.ad.listener.RewardAdListener
    public void onVideoSkip(RewardAdInfo rewardAdInfo) {
    }

    @Override // com.tianmu.c.d.e, com.tianmu.ad.base.BaseAdListener
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onAdClick(RewardAdInfo rewardAdInfo) {
        super.onAdClick(rewardAdInfo);
    }

    public void b(String str) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            hashMap.put(MediationConstant.KEY_EXTRA_INFO, str);
        }
        hashMap.put("adPositionId", f());
        hashMap.put("adTraceId", this.j);
        com.tianmu.c.l.f.e().b(com.tianmu.c.c.d.y, hashMap, null);
    }
}
