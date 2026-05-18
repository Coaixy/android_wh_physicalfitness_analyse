package com.opos.exoplayer.core.f.h;

import android.text.TextUtils;
import com.opos.exoplayer.core.f.h.c;
import com.opos.exoplayer.core.i.p;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e extends com.opos.exoplayer.core.f.c {

    /* renamed from: a, reason: collision with root package name */
    private final d f7788a;
    private final p b;
    private final c.a c;
    private final g d;
    private final List<b> e;

    public e() {
        super("WebvttDecoder");
        this.f7788a = new d();
        this.b = new p();
        this.c = new c.a();
        this.d = new g();
        this.e = new ArrayList();
    }

    private static int a(p pVar) {
        int i = -1;
        int i2 = 0;
        while (i == -1) {
            i2 = pVar.d();
            String z = pVar.z();
            i = z == null ? 0 : "STYLE".equals(z) ? 2 : "NOTE".startsWith(z) ? 1 : 3;
        }
        pVar.c(i2);
        return i;
    }

    @Override // com.opos.exoplayer.core.f.c
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public i a(byte[] bArr, int i, boolean z) {
        this.b.a(bArr, i);
        this.c.a();
        this.e.clear();
        f.a(this.b);
        while (!TextUtils.isEmpty(this.b.z())) {
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            int a2 = a(this.b);
            if (a2 == 0) {
                return new i(arrayList);
            }
            if (a2 == 1) {
                b(this.b);
            } else if (a2 == 2) {
                if (!arrayList.isEmpty()) {
                    throw new com.opos.exoplayer.core.f.f("A style block was found after the first cue.");
                }
                this.b.z();
                b c = this.d.c(this.b);
                if (c != null) {
                    this.e.add(c);
                }
            } else if (a2 == 3 && this.f7788a.a(this.b, this.c, this.e)) {
                arrayList.add(this.c.b());
                this.c.a();
            }
        }
    }

    private static void b(p pVar) {
        while (!TextUtils.isEmpty(pVar.z())) {
        }
    }
}
