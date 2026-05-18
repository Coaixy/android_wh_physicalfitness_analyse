package com.opos.exoplayer.core.c;

import com.opos.exoplayer.core.Format;
import com.opos.exoplayer.core.c.n;
import com.opos.exoplayer.core.i.p;
import java.io.EOFException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d implements n {
    @Override // com.opos.exoplayer.core.c.n
    public int a(f fVar, int i, boolean z) {
        int a2 = fVar.a(i);
        if (a2 != -1) {
            return a2;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // com.opos.exoplayer.core.c.n
    public void a(long j, int i, int i2, int i3, n.a aVar) {
    }

    @Override // com.opos.exoplayer.core.c.n
    public void a(Format format) {
    }

    @Override // com.opos.exoplayer.core.c.n
    public void a(p pVar, int i) {
        pVar.d(i);
    }
}
