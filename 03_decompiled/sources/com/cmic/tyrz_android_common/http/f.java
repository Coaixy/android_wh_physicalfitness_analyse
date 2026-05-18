package com.cmic.tyrz_android_common.http;

import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private int f4033a;
    private Map<String, List<String>> b;
    private String c;

    public f(int i, Map<String, List<String>> map, String str) {
        this.f4033a = i;
        this.b = map;
        this.c = str;
    }

    public String a() {
        String str = this.c;
        return str == null ? "" : str;
    }
}
