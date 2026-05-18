package com.byazt.fn;

@com.byazt.od.st(st = {0, 1, 503, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class mi {
    public int ix;
    public float st;

    public void st(float f) {
        float f2 = this.st + f;
        this.st = f2;
        int i = this.ix + 1;
        this.ix = i;
        if (i == Integer.MAX_VALUE) {
            this.st = f2 / 2.0f;
            this.ix = i / 2;
        }
    }
}
