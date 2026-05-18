package com.opos.exoplayer.core;

import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class h extends Exception {

    /* renamed from: a, reason: collision with root package name */
    public final int f7807a;
    public final int b;
    private String c;

    private h(int i, String str, Throwable th, int i2) {
        super(str, th);
        this.f7807a = i;
        this.b = i2;
    }

    public static h a(IOException iOException) {
        return new h(0, null, iOException, -1);
    }

    public static h b(Exception exc, int i) {
        return new h(3, null, exc, i);
    }

    public static h a(Exception exc, int i) {
        return new h(1, null, exc, i);
    }

    public static h a(RuntimeException runtimeException) {
        return new h(2, null, runtimeException, -1);
    }

    public String a() {
        return this.c;
    }

    public void a(String str) {
        this.c = str;
    }
}
