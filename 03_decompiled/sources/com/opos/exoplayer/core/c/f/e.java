package com.opos.exoplayer.core.c.f;

import android.util.SparseArray;
import com.google.android.exoplayer2.util.MimeTypes;
import com.opos.exoplayer.core.Format;
import com.opos.exoplayer.core.c.f.u;
import com.opos.exoplayer.core.drm.DrmInitData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e implements u.c {

    /* renamed from: a, reason: collision with root package name */
    private final int f7668a;
    private final List<Format> b;

    public e() {
        this(0);
    }

    @Override // com.opos.exoplayer.core.c.f.u.c
    public SparseArray<u> a() {
        return new SparseArray<>();
    }

    public e(int i) {
        this(i, Collections.emptyList());
    }

    @Override // com.opos.exoplayer.core.c.f.u.c
    public u a(int i, u.b bVar) {
        if (i == 2) {
            return new o(new i());
        }
        if (i == 3 || i == 4) {
            return new o(new n(bVar.b));
        }
        if (i == 15) {
            if (a(2)) {
                return null;
            }
            return new o(new d(false, bVar.b));
        }
        if (i == 17) {
            if (a(2)) {
                return null;
            }
            return new o(new m(bVar.b));
        }
        if (i == 21) {
            return new o(new l());
        }
        if (i == 27) {
            if (a(4)) {
                return null;
            }
            return new o(new j(a(bVar), a(1), a(8)));
        }
        if (i == 36) {
            return new o(new k(a(bVar)));
        }
        if (i == 89) {
            return new o(new g(bVar.c));
        }
        if (i != 138) {
            if (i != 129) {
                if (i != 130) {
                    if (i == 134) {
                        if (a(16)) {
                            return null;
                        }
                        return new r(new s());
                    }
                    if (i != 135) {
                        return null;
                    }
                }
            }
            return new o(new b(bVar.b));
        }
        return new o(new f(bVar.b));
    }

    public e(int i, List<Format> list) {
        this.f7668a = i;
        if (!a(32) && list.isEmpty()) {
            list = Collections.singletonList(Format.a(null, MimeTypes.APPLICATION_CEA608, 0, null));
        }
        this.b = list;
    }

    private w a(u.b bVar) {
        int i;
        String str;
        if (a(32)) {
            return new w(this.b);
        }
        com.opos.exoplayer.core.i.p pVar = new com.opos.exoplayer.core.i.p(bVar.d);
        List<Format> list = this.b;
        while (pVar.b() > 0) {
            int g = pVar.g();
            int d = pVar.d() + pVar.g();
            if (g == 134) {
                list = new ArrayList<>();
                int g2 = pVar.g() & 31;
                for (int i2 = 0; i2 < g2; i2++) {
                    String e = pVar.e(3);
                    int g3 = pVar.g();
                    if ((g3 & 128) != 0) {
                        i = g3 & 63;
                        str = MimeTypes.APPLICATION_CEA708;
                    } else {
                        i = 1;
                        str = MimeTypes.APPLICATION_CEA608;
                    }
                    list.add(Format.a((String) null, str, (String) null, -1, 0, e, i, (DrmInitData) null));
                    pVar.d(2);
                }
            }
            pVar.c(d);
        }
        return new w(list);
    }

    private boolean a(int i) {
        return (i & this.f7668a) != 0;
    }
}
