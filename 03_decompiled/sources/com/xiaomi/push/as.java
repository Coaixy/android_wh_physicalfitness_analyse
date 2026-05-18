package com.xiaomi.push;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class as implements au {

    /* renamed from: a, reason: collision with root package name */
    private final String f12056a;
    private final String b;

    public as(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("Name may not be null");
        }
        this.f12056a = str;
        this.b = str2;
    }

    @Override // com.xiaomi.push.au
    public String a() {
        return this.f12056a;
    }

    @Override // com.xiaomi.push.au
    public String b() {
        return this.b;
    }
}
