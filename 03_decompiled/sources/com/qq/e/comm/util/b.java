package com.qq.e.comm.util;

import android.os.SystemClock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private long f9837a;
    private final StringBuilder b = new StringBuilder();
    private long c;

    public void a() {
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.f9837a;
        this.c += elapsedRealtime;
        StringBuilder sb = this.b;
        sb.append(elapsedRealtime);
        sb.append(",");
    }

    public void b() {
        a();
        c();
    }

    public void c() {
        this.f9837a = SystemClock.elapsedRealtime();
    }

    public String toString() {
        int length = this.b.length();
        if (length <= 0) {
            return "";
        }
        StringBuilder deleteCharAt = this.b.deleteCharAt(length - 1);
        deleteCharAt.append(":");
        deleteCharAt.append(this.c);
        return deleteCharAt.toString();
    }
}
