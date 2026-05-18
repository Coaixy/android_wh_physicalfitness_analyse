package com.tianmu.ad.bean;

import android.view.View;
import com.tianmu.c.b.b.b;
import com.tianmu.c.b.d.a;
import com.tianmu.c.d.e;
import com.tianmu.c.j.l;
import com.tianmu.config.ErrorConfig;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class BannerAdInfo extends b {
    private a x;

    public BannerAdInfo(l lVar, e eVar) {
        super(eVar);
        a(lVar);
    }

    @Override // com.tianmu.c.b.b.b
    public String a() {
        return "banner";
    }

    public View getAdView() {
        return this.x;
    }

    @Override // com.tianmu.c.b.b.b
    public void release() {
        super.release();
        this.x = null;
    }

    public void render() {
        if (hasShow()) {
            a(ErrorConfig.AD_ALREADY_SHOW_ERROR, ErrorConfig.MSG_AD_ALREADY_SHOW_ERROR);
            return;
        }
        if (isAvailable()) {
            e();
            a aVar = this.x;
            if (aVar != null) {
                aVar.m();
            }
        }
    }

    public void setAdView(a aVar) {
        this.x = aVar;
    }
}
