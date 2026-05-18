package com.byazt.dbu;

@com.byazt.od.st(st = {0, 1, 663, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix extends RuntimeException {
    public ix(String str, Throwable th) {
        super("Unable to parse expression:".concat(String.valueOf(str)), th);
    }
}
