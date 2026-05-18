package com.byazt.bz;

import java.util.UUID;

@com.byazt.od.st(st = {0, 1, 297, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class ix implements Comparable<ix>, Runnable {
    public String l;
    public int st = 5;
    public String ix = UUID.randomUUID().toString() + "-" + String.valueOf(System.nanoTime());

    public ix(String str) {
        this.l = str;
    }

    public void st(int i) {
        this.st = i;
    }

    public int st() {
        return this.st;
    }

    @Override // java.lang.Comparable
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public int compareTo(ix ixVar) {
        if (st() < ixVar.st()) {
            return 1;
        }
        return st() >= ixVar.st() ? -1 : 0;
    }
}
