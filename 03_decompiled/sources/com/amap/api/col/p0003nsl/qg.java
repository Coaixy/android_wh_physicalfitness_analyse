package com.amap.api.col.p0003nsl;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class qg {

    /* renamed from: a, reason: collision with root package name */
    qi f3112a;
    private ByteBuffer b;

    public qg(int i) {
        ByteBuffer allocate = ByteBuffer.allocate(i);
        this.b = allocate;
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        this.f3112a = new qi(this.b);
    }

    public final qg a() {
        this.f3112a.a(this.b);
        return this;
    }
}
