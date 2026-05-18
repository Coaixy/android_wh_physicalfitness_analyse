package com.byazt.ksu;

import android.content.Context;
import com.byazt.tmb.zw;
import java.lang.ref.WeakReference;

@com.byazt.od.st(st = {0, 1, 24, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends ix {
    public l(Context context, zw zwVar, com.byazt.cy.ix ixVar) {
        super(context, zwVar, ixVar);
    }

    @Override // com.byazt.aji.ix
    public com.byazt.wy.st sl() {
        WeakReference<BannerExpressBackupView> weakReference = this.mi;
        if (weakReference != null && weakReference.get() != null) {
            return this.mi.get().getVideoModel();
        }
        st stVar = ((ix) this).st;
        if (stVar != null) {
            return ((BannerExpressVideoView) stVar).getVideoModel();
        }
        return null;
    }

    @Override // com.byazt.ksu.ix
    public void st(Context context, zw zwVar, com.byazt.cy.ix ixVar) {
        if (context == null) {
            return;
        }
        ((ix) this).st = new BannerExpressVideoView(context, zwVar, ixVar);
    }

    @Override // com.byazt.aji.ix, com.byazt.uj.ax
    public void st(com.byazt.ob.l lVar) {
        st stVar = ((ix) this).st;
        if (stVar != null) {
            stVar.setVideoAdListener(lVar);
        }
    }
}
