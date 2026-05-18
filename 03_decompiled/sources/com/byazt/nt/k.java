package com.byazt.nt;

@com.byazt.od.st(st = {0, 1, 1028, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends Exception {
    public final int st;

    public k(int i, String str) {
        super(str);
        this.st = i;
    }

    public int st() {
        return this.st;
    }

    public k(int i, String str, Throwable th) {
        super(str, th);
        this.st = i;
    }
}
