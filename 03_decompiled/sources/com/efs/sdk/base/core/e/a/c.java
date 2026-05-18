package com.efs.sdk.base.core.e.a;

import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.util.Log;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class c extends a {
    private static boolean c(com.efs.sdk.base.core.d.b bVar) {
        if (!bVar.b()) {
            com.efs.sdk.base.core.d.a aVar = bVar.f4080a;
            if ((1 != aVar.b || bVar.b.f4081a) && 1 != aVar.c) {
                return false;
            }
        }
        return true;
    }

    @Override // com.efs.sdk.base.core.e.a.a
    public final void a(com.efs.sdk.base.core.d.b bVar) {
        if (c(bVar)) {
            b(bVar);
            return;
        }
        byte[] a2 = com.efs.sdk.base.core.util.c.a(bVar.c);
        if (a2 == null) {
            Log.w("efs.base", "gzip error");
            b(bVar);
        } else {
            bVar.a(a2);
            bVar.a(Constants.CP_GZIP);
            b(bVar);
        }
    }
}
