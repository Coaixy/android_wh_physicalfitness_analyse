package com.tianmu.ad.bean;

import android.view.View;
import com.tianmu.ad.error.TianmuError;
import com.tianmu.biz.utils.f0;
import com.tianmu.biz.widget.o;
import com.tianmu.c.b.b.b;
import com.tianmu.c.d.e;
import com.tianmu.c.j.l;
import com.tianmu.c.o.f;
import com.tianmu.config.ErrorConfig;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class SplashAdInfo extends b {
    private o x;
    private boolean y;

    public SplashAdInfo(l lVar, f fVar) {
        super(fVar);
        a(lVar);
    }

    private void b(int i, String str) {
        e eVar = this.f10497a;
        if (eVar != null) {
            eVar.onAdFailed(new TianmuError(i, str));
        }
    }

    @Override // com.tianmu.c.b.b.b
    public String a() {
        return "splash";
    }

    public View getSplashAdView() {
        o oVar;
        if (!this.y && (oVar = this.x) != null) {
            oVar.o();
            this.y = true;
        }
        return this.x;
    }

    @Override // com.tianmu.c.b.b.b
    public void release() {
        super.release();
        o oVar = this.x;
        if (oVar != null) {
            oVar.e();
            this.x = null;
        }
    }

    public void render() {
        int i;
        String str;
        if (hasShow()) {
            a(ErrorConfig.AD_ALREADY_SHOW_ERROR, ErrorConfig.MSG_AD_ALREADY_SHOW_ERROR);
            return;
        }
        if (isAvailable()) {
            e();
            o oVar = this.x;
            if (oVar == null) {
                i = ErrorConfig.SPLASH_AD_VIEW_ERROR;
                str = ErrorConfig.MSG_SPLASH_AD_VIEW_ERROR;
            } else {
                if (!oVar.isShown()) {
                    f0.a(ErrorConfig.MSG_SPLASH_AD_VIEW_NO_SHOW);
                }
                if (this.x.getParent() != null) {
                    o oVar2 = this.x;
                    if (oVar2 != null) {
                        oVar2.m();
                    }
                    setHasShow(true);
                    return;
                }
                i = -3001;
                str = ErrorConfig.MSG_SPLASH_AD_VIEW_NO_PARENT_GROUP;
            }
            b(i, str);
        }
    }

    public void setSplashAdView(o oVar) {
        this.x = oVar;
    }
}
