package com.byazt.alo;

import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 212, TbsListener.ErrorCode.RENAME_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class iy extends Exception {
    public final int st;

    public iy(int i, String str) {
        super(str);
        this.st = i;
    }

    public iy(int i, String str, Throwable th) {
        super(str, th);
        this.st = i;
    }
}
