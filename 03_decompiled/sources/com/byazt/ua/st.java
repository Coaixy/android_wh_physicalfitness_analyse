package com.byazt.ua;

import android.app.Activity;
import com.byazt.ps.ix;
import com.byazt.ps.m;
import com.byazt.tmb.gh;
import com.byazt.tmb.zw;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INSTALL_FROM_UNZIP, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st extends com.byazt.ps.ix {
    public String st;

    public st(Activity activity, zw zwVar) {
        super(activity, zwVar);
    }

    public void st(String str) {
        this.st = str;
    }

    public st(Activity activity, zw zwVar, gh ghVar) {
        super(activity, zwVar, ghVar);
    }

    @Override // com.byazt.ps.ix
    public ix.st st(m mVar) {
        k kVar = new k(this.dm, this.mi);
        kVar.k(this.v);
        kVar.l(this.sl);
        kVar.ix(this.ek);
        kVar.st(this.st);
        return kVar.st(mVar);
    }
}
