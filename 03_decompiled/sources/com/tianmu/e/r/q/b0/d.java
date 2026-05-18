package com.tianmu.e.r.q.b0;

import com.tianmu.e.r.q.b0.a;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d implements a.InterfaceC1110a {

    /* renamed from: a, reason: collision with root package name */
    private final long f10916a;
    private final a b;

    public interface a {
        File a();
    }

    public d(a aVar, long j) {
        this.f10916a = j;
        this.b = aVar;
    }

    @Override // com.tianmu.e.r.q.b0.a.InterfaceC1110a
    public com.tianmu.e.r.q.b0.a a() {
        File a2 = this.b.a();
        if (a2 != null && (a2.isDirectory() || a2.mkdirs())) {
            return e.a(a2, this.f10916a);
        }
        return null;
    }
}
