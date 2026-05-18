package com.byazt.ni;

@com.byazt.od.st(st = {0, 1, 1383, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {
    public final float ix;
    public final String l;
    public final float st;

    public re(String str, float f, float f2) {
        this.l = str;
        this.ix = f2;
        this.st = f;
    }

    public boolean st(String str) {
        if (this.l.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.l.endsWith("\r")) {
            String str2 = this.l;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
