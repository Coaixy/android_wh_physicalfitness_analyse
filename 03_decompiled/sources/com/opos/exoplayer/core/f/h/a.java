package com.opos.exoplayer.core.f.h;

import com.opos.exoplayer.core.f.h.c;
import com.opos.exoplayer.core.i.p;
import com.opos.exoplayer.core.i.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends com.opos.exoplayer.core.f.c {

    /* renamed from: a, reason: collision with root package name */
    private static final int f7781a = y.f("payl");
    private static final int b = y.f("sttg");
    private static final int c = y.f("vttc");
    private final p d;
    private final c.a e;

    public a() {
        super("Mp4WebvttDecoder");
        this.d = new p();
        this.e = new c.a();
    }

    private static com.opos.exoplayer.core.f.b a(p pVar, c.a aVar, int i) {
        aVar.a();
        while (i > 0) {
            if (i < 8) {
                throw new com.opos.exoplayer.core.f.f("Incomplete vtt cue box header found.");
            }
            int o = pVar.o();
            int o2 = pVar.o();
            int i2 = o - 8;
            String str = new String(pVar.f7840a, pVar.d(), i2);
            pVar.d(i2);
            i = (i - 8) - i2;
            if (o2 == b) {
                d.a(str, aVar);
            } else if (o2 == f7781a) {
                d.a((String) null, str.trim(), aVar, (List<b>) Collections.emptyList());
            }
        }
        return aVar.b();
    }

    @Override // com.opos.exoplayer.core.f.c
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public h a(byte[] bArr, int i, boolean z) {
        this.d.a(bArr, i);
        ArrayList arrayList = new ArrayList();
        while (this.d.b() > 0) {
            if (this.d.b() < 8) {
                throw new com.opos.exoplayer.core.f.f("Incomplete Mp4Webvtt Top Level box header found.");
            }
            int o = this.d.o();
            if (this.d.o() == c) {
                arrayList.add(a(this.d, this.e, o - 8));
            } else {
                this.d.d(o - 8);
            }
        }
        return new h(arrayList);
    }
}
