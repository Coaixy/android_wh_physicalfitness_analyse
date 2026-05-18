package com.tianmu.ad;

import android.content.Context;
import com.tianmu.ad.bean.NativeAdInfo;
import com.tianmu.ad.listener.NativeAdListener;
import com.tianmu.biz.bean.AdType;
import com.tianmu.c.b.b.d;
import com.tianmu.c.d.e;
import com.tianmu.c.j.l;
import com.tianmu.c.o.c;
import com.tianmu.c.p.r;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class NativeAd extends d<NativeAdListener, NativeAdInfo, c> {
    public NativeAd(Context context) {
        super(context);
    }

    @Override // com.tianmu.c.b.b.a
    public e a() {
        this.r = r.L().a(getPosId());
        c cVar = new c(this, this.f10493a);
        this.s = cVar;
        return cVar;
    }

    @Override // com.tianmu.c.b.b.a
    public String getAdType() {
        return AdType.TYPE_FLOW;
    }

    @Override // com.tianmu.c.b.b.a
    public int getRenderType() {
        return 2;
    }

    public void loadAd(String str) {
        loadAd(str, 1);
    }

    public void setMute(boolean z) {
        this.o = z;
    }

    @Override // com.tianmu.c.b.b.d
    public void a(l lVar) {
        NativeAdInfo nativeAdInfo = new NativeAdInfo(lVar, this, getContext(), this.o, this.n, (c) this.s);
        List<E> list = this.p;
        if (list != 0) {
            list.add(nativeAdInfo);
        }
    }

    @Override // com.tianmu.c.b.b.a
    public void loadAd(String str, int i) {
        super.loadAd(str, i);
    }
}
