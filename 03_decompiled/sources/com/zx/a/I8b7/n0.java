package com.zx.a.I8b7;

import com.zx.a.I8b7.u0;
import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class n0 implements u0 {
    @Override // com.zx.a.I8b7.u0
    public b2 a(u0.a aVar) throws IOException {
        if (!j4.a(x3.f12732a, true)) {
            throw new IllegalStateException("network is not available");
        }
        r1 r1Var = (r1) aVar;
        return r1Var.a(r1Var.c, r1Var.d);
    }
}
