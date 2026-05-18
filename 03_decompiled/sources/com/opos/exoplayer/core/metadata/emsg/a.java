package com.opos.exoplayer.core.metadata.emsg;

import com.opos.exoplayer.core.i.p;
import com.opos.exoplayer.core.i.y;
import com.opos.exoplayer.core.metadata.Metadata;
import com.opos.exoplayer.core.metadata.d;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a implements com.opos.exoplayer.core.metadata.a {
    @Override // com.opos.exoplayer.core.metadata.a
    public Metadata a(d dVar) {
        ByteBuffer byteBuffer = dVar.b;
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        p pVar = new p(array, limit);
        String y = pVar.y();
        String y2 = pVar.y();
        long m = pVar.m();
        return new Metadata(new EventMessage(y, y2, y.d(pVar.m(), 1000L, m), pVar.m(), Arrays.copyOfRange(array, pVar.d(), limit), y.d(pVar.m(), 1000000L, m)));
    }
}
