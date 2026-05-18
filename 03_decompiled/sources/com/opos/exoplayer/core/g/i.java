package com.opos.exoplayer.core.g;

import com.opos.exoplayer.core.e.m;
import com.opos.exoplayer.core.i.y;
import com.opos.exoplayer.core.v;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final m f7806a;
    public final boolean[] b;
    public final g c;
    public final Object d;
    public final v[] e;

    public i(m mVar, boolean[] zArr, g gVar, Object obj, v[] vVarArr) {
        this.f7806a = mVar;
        this.b = zArr;
        this.c = gVar;
        this.d = obj;
        this.e = vVarArr;
    }

    public boolean a(i iVar) {
        if (iVar == null || iVar.c.f7804a != this.c.f7804a) {
            return false;
        }
        for (int i = 0; i < this.c.f7804a; i++) {
            if (!a(iVar, i)) {
                return false;
            }
        }
        return true;
    }

    public boolean a(i iVar, int i) {
        return iVar != null && this.b[i] == iVar.b[i] && y.a(this.c.a(i), iVar.c.a(i)) && y.a(this.e[i], iVar.e[i]);
    }
}
