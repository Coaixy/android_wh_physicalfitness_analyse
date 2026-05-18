package com.xiaomi.push;

import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class at {

    /* renamed from: a, reason: collision with root package name */
    public int f12057a;

    /* renamed from: a, reason: collision with other field name */
    public String f167a;

    /* renamed from: a, reason: collision with other field name */
    public Map<String, String> f168a = new HashMap();

    public String a() {
        return this.f167a;
    }

    public String toString() {
        return String.format("resCode = %1$d, headers = %2$s, response = %3$s", Integer.valueOf(this.f12057a), this.f168a.toString(), this.f167a);
    }
}
