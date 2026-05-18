package com.opos.exoplayer.core.f.b;

import com.opos.exoplayer.core.i.p;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends com.opos.exoplayer.core.f.c {

    /* renamed from: a, reason: collision with root package name */
    private final b f7753a;

    public a(List<byte[]> list) {
        super("DvbDecoder");
        p pVar = new p(list.get(0));
        this.f7753a = new b(pVar.h(), pVar.h());
    }

    @Override // com.opos.exoplayer.core.f.c
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public c a(byte[] bArr, int i, boolean z) {
        if (z) {
            this.f7753a.a();
        }
        return new c(this.f7753a.a(bArr, i));
    }
}
