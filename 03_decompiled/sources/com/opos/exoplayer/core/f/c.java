package com.opos.exoplayer.core.f;

import java.nio.ByteBuffer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class c extends com.opos.exoplayer.core.b.g<h, i, f> implements e {

    /* renamed from: a, reason: collision with root package name */
    private final String f7764a;

    public c(String str) {
        super(new h[2], new i[2]);
        this.f7764a = str;
        a(1024);
    }

    public abstract d a(byte[] bArr, int i, boolean z);

    @Override // com.opos.exoplayer.core.b.g
    public final f a(h hVar, i iVar, boolean z) {
        try {
            ByteBuffer byteBuffer = hVar.b;
            iVar.a(hVar.c, a(byteBuffer.array(), byteBuffer.limit(), z), hVar.d);
            iVar.c(Integer.MIN_VALUE);
            return null;
        } catch (f e) {
            return e;
        }
    }

    @Override // com.opos.exoplayer.core.b.g
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final f a(Throwable th) {
        return new f("Unexpected decode error", th);
    }

    @Override // com.opos.exoplayer.core.b.g
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public final h g() {
        return new h();
    }

    @Override // com.opos.exoplayer.core.b.g
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final i h() {
        return new l(this);
    }

    @Override // com.opos.exoplayer.core.f.e
    public void a(long j) {
    }

    @Override // com.opos.exoplayer.core.b.g
    public final void a(i iVar) {
        super.a((c) iVar);
    }
}
