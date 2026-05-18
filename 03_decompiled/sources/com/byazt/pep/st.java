package com.byazt.pep;

@com.byazt.od.st(st = {0, 1, 1358, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static l ix = null;
    public static k l = null;
    public static volatile boolean st = false;

    public static k ix() {
        return l;
    }

    public static void st(l lVar, k kVar) {
        if (st) {
            return;
        }
        st = true;
        ix = lVar;
        l = kVar;
    }

    public static l st() {
        return ix;
    }
}
