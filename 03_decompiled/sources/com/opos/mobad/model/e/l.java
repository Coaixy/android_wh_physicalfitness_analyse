package com.opos.mobad.model.e;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    private StringBuilder f8541a = new StringBuilder();

    public l a(String str, int i) {
        this.f8541a.append(str);
        this.f8541a.append(":");
        this.f8541a.append(i);
        this.f8541a.append(";");
        return this;
    }

    public l a(String str, String str2) {
        this.f8541a.append(str);
        this.f8541a.append(":");
        this.f8541a.append(str2);
        this.f8541a.append(";");
        return this;
    }

    public String a() {
        return this.f8541a.toString();
    }
}
