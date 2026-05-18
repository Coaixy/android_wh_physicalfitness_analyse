package com.byazt.vmi;

import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 1186, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public final int ix;
    public final boolean k;
    public final String l;
    public final boolean st;

    public eb(boolean z, int i, String str, boolean z2) {
        this.st = z;
        this.ix = i;
        this.l = str;
        this.k = z2;
    }

    public String toString() {
        return "AdEventUploadResult{mSuccess=" + this.st + ", mStatusCode=" + this.ix + ", mMsg='" + this.l + "', mIsDataError=" + this.k + '}';
    }
}
