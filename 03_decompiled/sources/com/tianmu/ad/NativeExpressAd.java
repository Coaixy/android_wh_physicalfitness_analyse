package com.tianmu.ad;

import android.content.Context;
import com.tianmu.ad.bean.NativeExpressAdInfo;
import com.tianmu.ad.entity.AdSize;
import com.tianmu.ad.listener.NativeExpressAdListener;
import com.tianmu.biz.bean.AdType;
import com.tianmu.c.b.b.d;
import com.tianmu.c.d.e;
import com.tianmu.c.j.l;
import com.tianmu.c.p.r;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class NativeExpressAd extends d<NativeExpressAdListener, NativeExpressAdInfo, com.tianmu.c.o.d> {
    private AdSize x;

    public NativeExpressAd(Context context, AdSize adSize) {
        super(context);
        this.x = adSize;
    }

    @Override // com.tianmu.c.b.b.a
    public e a() {
        this.r = r.L().a(getPosId());
        com.tianmu.c.o.d dVar = new com.tianmu.c.o.d(this, this.f10493a);
        this.s = dVar;
        return dVar;
    }

    public AdSize getAdSize() {
        return this.x;
    }

    @Override // com.tianmu.c.b.b.a
    public String getAdType() {
        return AdType.TYPE_FLOW;
    }

    @Override // com.tianmu.c.b.b.a
    public int getRenderType() {
        return 1;
    }

    public void loadAd(String str) {
        loadAd(str, 1);
    }

    public void setAdSize(AdSize adSize) {
        this.x = adSize;
    }

    public void setMute(boolean z) {
        this.o = z;
    }

    @Override // com.tianmu.c.b.b.d
    public void a(l lVar) {
        NativeExpressAdInfo nativeExpressAdInfo = new NativeExpressAdInfo(lVar, this, getContext(), this.o, this.n, (com.tianmu.c.o.d) this.s, Integer.valueOf(hashCode()));
        List<E> list = this.p;
        if (list != 0) {
            list.add(nativeExpressAdInfo);
        }
    }

    @Override // com.tianmu.c.b.b.a
    public void loadAd(String str, int i) {
        super.loadAd(str, i);
    }

    @Override // com.tianmu.c.b.b.a
    public void setListener(NativeExpressAdListener nativeExpressAdListener) {
        super.setListener((NativeExpressAd) nativeExpressAdListener);
    }
}
