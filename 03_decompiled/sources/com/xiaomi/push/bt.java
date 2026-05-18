package com.xiaomi.push;

import com.xiaomi.push.bx;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class bt extends bx.d {

    /* renamed from: a, reason: collision with root package name */
    protected String f12087a;

    public bt(String str, String str2, String[] strArr, String str3) {
        super(str, str2, strArr);
        this.f12087a = str3;
    }

    public static bt a(String str) {
        return new bt(str, "status = ?", new String[]{"2"}, "a job build to delete uploaded job");
    }
}
