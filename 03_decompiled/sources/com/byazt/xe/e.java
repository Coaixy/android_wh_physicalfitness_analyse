package com.byazt.xe;

@com.byazt.od.st(st = {0, 1, 292, 106})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class e {
    public static Thread st(Runnable runnable, String str) {
        if (runnable == null) {
            return null;
        }
        com.byazt.yo.l lVar = str == null ? new com.byazt.yo.l(runnable, "hreadExecutor") : new com.byazt.yo.l(runnable, str);
        lVar.start();
        return lVar;
    }

    public static Thread st(Runnable runnable) {
        return st(runnable, null);
    }
}
