package com.kwad.sdk;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e {
    public static final e aFi = new e(10000, "其他异常");
    public static final e aFj = new e(10001, "初始化参数异常");
    public static final e aFk = new e(11001, "SDK未调用init方法");
    public int code;
    public String msg;

    public e(int i, String str) {
        this.code = i;
        this.msg = str;
    }
}
