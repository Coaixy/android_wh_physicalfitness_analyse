package com.xiaomi.push;

import java.nio.ByteBuffer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ey extends es {
    public ey() {
        a("PING", (String) null);
        a("0");
        a(0);
    }

    @Override // com.xiaomi.push.es
    /* renamed from: a */
    public final ByteBuffer mo474a(ByteBuffer byteBuffer) {
        return m477a().length == 0 ? byteBuffer : super.mo474a(byteBuffer);
    }

    @Override // com.xiaomi.push.es
    public final int c() {
        if (m477a().length == 0) {
            return 0;
        }
        return super.c();
    }
}
