package com.opos.mobad.service.h;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private StringBuilder f8717a = new StringBuilder();

    public int a() {
        return this.f8717a.length();
    }

    public String b() {
        return this.f8717a.toString();
    }

    public d a(String str, String str2) {
        if (this.f8717a.length() > 0) {
            this.f8717a.append(";");
        }
        this.f8717a.append(str);
        this.f8717a.append(":");
        this.f8717a.append(str2);
        return this;
    }
}
