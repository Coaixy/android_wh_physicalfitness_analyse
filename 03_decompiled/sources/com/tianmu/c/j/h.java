package com.tianmu.c.j;

import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private String f10674a;
    private String b;

    public h(String str) {
        this.f10674a = "0";
        this.b = "0001";
        if (!TextUtils.isEmpty(str) && str.contains(":")) {
            String[] split = str.split(":");
            if (split.length >= 3) {
                String str2 = split[0];
                this.f10674a = split[1];
                this.b = split[2];
            }
        }
    }

    public String a() {
        return this.b;
    }

    public String b() {
        return this.f10674a;
    }
}
