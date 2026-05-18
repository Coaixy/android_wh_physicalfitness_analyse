package com.hihonor.hianalytics.hnha;

import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class g2 {

    /* renamed from: a, reason: collision with root package name */
    private String f5082a;
    private long b;
    private long c;

    public g2(String str, long j) {
        this.c = 0L;
        this.f5082a = str;
        this.b = j;
    }

    public String a() {
        return this.f5082a;
    }

    public long b() {
        return this.c;
    }

    public long c() {
        return this.b;
    }

    public boolean d() {
        return !TextUtils.isEmpty(this.f5082a) && this.b > 0 && this.c >= 0;
    }

    public g2(String str, long j, long j2) {
        this.f5082a = str;
        this.b = j;
        this.c = j2;
    }
}
