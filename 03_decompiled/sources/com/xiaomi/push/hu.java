package com.xiaomi.push;

import com.xiaomi.push.hx;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class hu {

    /* renamed from: a, reason: collision with root package name */
    private final ib f12271a;

    /* renamed from: a, reason: collision with other field name */
    private final ik f860a;

    public hu() {
        this(new hx.a());
    }

    public void a(hr hrVar, byte[] bArr) {
        try {
            this.f860a.a(bArr);
            hrVar.a(this.f12271a);
        } finally {
            this.f12271a.k();
        }
    }

    public hu(id idVar) {
        ik ikVar = new ik();
        this.f860a = ikVar;
        this.f12271a = idVar.a(ikVar);
    }
}
