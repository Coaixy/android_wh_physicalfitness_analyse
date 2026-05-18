package com.opos.exoplayer.core.metadata.scte35;

import com.opos.exoplayer.core.i.o;
import com.opos.exoplayer.core.i.p;
import com.opos.exoplayer.core.i.w;
import com.opos.exoplayer.core.metadata.Metadata;
import com.opos.exoplayer.core.metadata.d;
import java.nio.ByteBuffer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a implements com.opos.exoplayer.core.metadata.a {

    /* renamed from: a, reason: collision with root package name */
    private final p f7874a = new p();
    private final o b = new o();
    private w c;

    @Override // com.opos.exoplayer.core.metadata.a
    public Metadata a(d dVar) {
        w wVar = this.c;
        if (wVar == null || dVar.d != wVar.c()) {
            w wVar2 = new w(dVar.c);
            this.c = wVar2;
            wVar2.e(dVar.c - dVar.d);
        }
        ByteBuffer byteBuffer = dVar.b;
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        this.f7874a.a(array, limit);
        this.b.a(array, limit);
        this.b.b(39);
        long c = (this.b.c(1) << 32) | this.b.c(32);
        this.b.b(20);
        int c2 = this.b.c(12);
        int c3 = this.b.c(8);
        this.f7874a.d(14);
        Metadata.Entry a2 = c3 != 0 ? c3 != 255 ? c3 != 4 ? c3 != 5 ? c3 != 6 ? null : TimeSignalCommand.a(this.f7874a, c, this.c) : SpliceInsertCommand.a(this.f7874a, c, this.c) : SpliceScheduleCommand.a(this.f7874a) : PrivateCommand.a(this.f7874a, c2, c) : new SpliceNullCommand();
        return a2 == null ? new Metadata(new Metadata.Entry[0]) : new Metadata(a2);
    }
}
