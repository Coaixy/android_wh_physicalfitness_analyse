package com.byazt.um;

import com.byazt.mr.dm;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 43, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb implements dm {
    public long ix;
    public long l;
    public long st;

    @Override // com.byazt.mr.dm
    public long getEndRequestTime() {
        return this.l;
    }

    @Override // com.byazt.mr.dm
    public long getFirstFrameTime() {
        return this.ix;
    }

    @Override // com.byazt.mr.dm
    public long getStartRequestTime() {
        return this.st;
    }

    public void ix(long j) {
        this.ix = j;
    }

    public void l(long j) {
        this.l = j;
    }

    public void st(long j) {
        this.st = j;
    }
}
