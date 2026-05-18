package com.tianmu.c.o;

import android.os.Handler;
import com.tianmu.ad.BannerAd;
import com.tianmu.ad.bean.BannerAdInfo;
import com.tianmu.ad.error.TianmuError;
import com.tianmu.ad.listener.BannerAdListener;
import com.tianmu.biz.utils.f0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a extends com.tianmu.c.d.c<com.tianmu.c.d.f, BannerAdInfo, BannerAdListener, BannerAd> implements BannerAdListener {
    private boolean p;
    private Map<Integer, BannerAdInfo> q;

    public a(BannerAd bannerAd, Handler handler) {
        super(bannerAd, handler);
        this.p = true;
        this.q = new HashMap();
    }

    @Override // com.tianmu.c.d.e
    public com.tianmu.c.d.f a() {
        return new com.tianmu.c.d.f();
    }

    @Override // com.tianmu.c.d.c, com.tianmu.ad.listener.AdInfoListener
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onAdReceive(BannerAdInfo bannerAdInfo) {
        if (bannerAdInfo != null) {
            if (this.q == null) {
                this.q = new HashMap();
            }
            this.q.put(Integer.valueOf(bannerAdInfo.hashCode()), bannerAdInfo);
        }
        if (j()) {
            c().clear();
            a(false);
        }
        super.onAdReceive(bannerAdInfo);
    }

    @Override // com.tianmu.c.d.e
    public void o() {
        com.tianmu.c.c.g.a(d(), f(), "close", 1, g());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.tianmu.c.b.b.a] */
    @Override // com.tianmu.c.d.e, com.tianmu.ad.base.BaseAdListener
    public void onAdFailed(TianmuError tianmuError) {
        if (!j() && !com.tianmu.biz.utils.d.b(e()) && ((BannerAd) e()).getContainer() != null) {
            ((BannerAd) e()).getContainer().removeAllViews();
        }
        if (j() && !i() && !com.tianmu.biz.utils.d.b(this.b)) {
            a(tianmuError);
        } else {
            super.onAdFailed(tianmuError);
            f0.a(tianmuError.toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tianmu.c.d.e
    public void q() {
        BannerAd bannerAd = (BannerAd) e();
        if (bannerAd != null && bannerAd.getContainer() != null) {
            bannerAd.getContainer().removeAllViews();
        }
        super.q();
        Map<Integer, BannerAdInfo> map = this.q;
        if (map != null) {
            for (BannerAdInfo bannerAdInfo : map.values()) {
                if (bannerAdInfo != null) {
                    bannerAdInfo.release();
                }
            }
            this.q.clear();
        }
    }

    @Override // com.tianmu.c.d.c
    public void t() {
        if (this.p) {
            this.p = false;
        } else {
            com.tianmu.c.c.g.a(d(), f(), "request", 1, g());
        }
    }

    @Override // com.tianmu.c.d.e, com.tianmu.ad.base.BaseAdListener
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onAdExpose(BannerAdInfo bannerAdInfo) {
        super.onAdExpose(bannerAdInfo);
        if (bannerAdInfo != null) {
            bannerAdInfo.deleteAdCatch();
        }
        Map<Integer, BannerAdInfo> map = this.q;
        if (map == null || map.size() <= 1) {
            return;
        }
        Iterator<Map.Entry<Integer, BannerAdInfo>> it = this.q.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, BannerAdInfo> next = it.next();
            if (next.getKey() != null && next.getKey().intValue() != bannerAdInfo.hashCode()) {
                BannerAdInfo value = next.getValue();
                if (value != null) {
                    value.release();
                }
                it.remove();
            }
        }
    }
}
