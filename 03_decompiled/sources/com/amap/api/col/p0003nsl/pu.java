package com.amap.api.col.p0003nsl;

import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class pu extends py {

    /* renamed from: a, reason: collision with root package name */
    private int f3100a;
    private String b;

    public pu(String str, py pyVar) {
        super(pyVar);
        this.f3100a = 30;
        this.b = str;
    }

    private static int a(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                return file.list().length;
            }
            return 0;
        } catch (Throwable th) {
            nv.c(th, "fus", "gfn");
            return 0;
        }
    }

    @Override // com.amap.api.col.p0003nsl.py
    public final boolean c() {
        return a(this.b) >= this.f3100a;
    }
}
