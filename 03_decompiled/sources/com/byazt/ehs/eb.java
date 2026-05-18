package com.byazt.ehs;

import com.huawei.openalliance.ad.constant.ai;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, ai.y, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb {
    public int ix;
    public com.byazt.qlw.st l;
    public String st;

    public eb(String str, int i) {
        this.st = str;
        this.ix = i;
    }

    public eb(com.byazt.qlw.st stVar) {
        if (stVar != null) {
            this.st = stVar.ix();
            this.ix = stVar.l();
            this.l = stVar;
        }
    }
}
