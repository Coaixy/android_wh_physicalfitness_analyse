package com.byazt.ewo;

import com.byazt.tmb.g;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 2012, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb extends st {
    @Override // com.byazt.ewo.st
    public boolean l() {
        this.k = 2;
        int ax = g.ax(this.ix);
        if (ax == 2) {
            return false;
        }
        return (ax == 0 && k() == -1) ? false : true;
    }
}
