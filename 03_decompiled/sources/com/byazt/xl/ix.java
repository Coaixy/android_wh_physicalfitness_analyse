package com.byazt.xl;

import com.bytedance.pangle.log.ZeusLogger;

@com.byazt.od.st(st = {0, 1, 1740, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public long eb;
    public String ix;
    public long k;
    public String l;
    public String st;

    private ix(String str, String str2, String str3) {
        this.st = str;
        this.ix = str2;
        this.l = str3;
        long currentTimeMillis = System.currentTimeMillis();
        this.eb = currentTimeMillis;
        this.k = currentTimeMillis;
        ZeusLogger.i(this.st, this.ix + String.format(" watcher[%s]-start", str3));
    }

    public static ix st(String str, String str2, String str3) {
        return new ix(str, str2, str3);
    }

    public long st(String str) {
        long currentTimeMillis = System.currentTimeMillis() - this.eb;
        long currentTimeMillis2 = System.currentTimeMillis() - this.k;
        ZeusLogger.i(this.st, this.ix + String.format(" watcher[%s]-%s cost=%s, total=%s", this.l, str, Long.valueOf(currentTimeMillis), Long.valueOf(currentTimeMillis2)));
        return currentTimeMillis2;
    }

    public long st() {
        return System.currentTimeMillis() - this.k;
    }
}
