package com.opos.cmn.module.ui.c.b;

import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private String f7546a;
    private boolean b;
    private Object[] c;

    public b(String str, boolean z, Object[] objArr) {
        this.f7546a = str;
        this.b = z;
        this.c = objArr;
    }

    public String a() {
        return this.f7546a;
    }

    public boolean b() {
        return this.b;
    }

    public Object[] c() {
        return this.c;
    }

    public String toString() {
        return "ToastParams{pkgName='" + this.f7546a + "', gbClick=" + this.b + ", objects=" + Arrays.toString(this.c) + '}';
    }
}
