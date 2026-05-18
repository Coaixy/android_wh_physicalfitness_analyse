package com.byazt.leu;

@com.byazt.od.st(st = {0, 1, 577, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi extends BaseException {
    public mi(int i, String str) {
        super(i, str);
    }

    public mi st(String str) {
        setExtraInfo(str);
        return this;
    }

    public String st() {
        return getExtraInfo();
    }
}
