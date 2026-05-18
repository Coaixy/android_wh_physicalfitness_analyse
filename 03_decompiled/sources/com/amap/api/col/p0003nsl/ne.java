package com.amap.api.col.p0003nsl;

import android.text.TextUtils;
import java.util.Vector;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ne {
    private static int b = 100;
    private static int d = 10000;

    /* renamed from: a, reason: collision with root package name */
    private Vector<nb> f3009a;
    private int c;
    private int e;

    public ne() {
        this.e = 0;
        this.c = 10;
        this.f3009a = new Vector<>();
    }

    public final synchronized boolean a(String str) {
        if (str == null) {
            return false;
        }
        if (this.f3009a.size() >= this.c) {
            return true;
        }
        return this.e + str.getBytes().length > d;
    }

    public final synchronized void b() {
        this.f3009a.clear();
        this.e = 0;
    }

    public ne(byte b2) {
        this.c = b;
        this.e = 0;
        this.f3009a = new Vector<>();
    }

    public final Vector<nb> a() {
        return this.f3009a;
    }

    public final synchronized void a(nb nbVar) {
        if (nbVar != null) {
            if (!TextUtils.isEmpty(nbVar.b())) {
                this.f3009a.add(nbVar);
                this.e += nbVar.b().getBytes().length;
            }
        }
    }
}
