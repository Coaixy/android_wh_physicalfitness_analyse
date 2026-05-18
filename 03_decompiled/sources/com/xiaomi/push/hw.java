package com.xiaomi.push;

import com.xiaomi.push.hx;
import java.io.ByteArrayOutputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class hw {

    /* renamed from: a, reason: collision with root package name */
    private ib f12272a;

    /* renamed from: a, reason: collision with other field name */
    private final ii f861a;

    /* renamed from: a, reason: collision with other field name */
    private final ByteArrayOutputStream f862a;

    public hw() {
        this(new hx.a());
    }

    public byte[] a(hr hrVar) {
        this.f862a.reset();
        hrVar.b(this.f12272a);
        return this.f862a.toByteArray();
    }

    public hw(id idVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f862a = byteArrayOutputStream;
        ii iiVar = new ii(byteArrayOutputStream);
        this.f861a = iiVar;
        this.f12272a = idVar.a(iiVar);
    }
}
