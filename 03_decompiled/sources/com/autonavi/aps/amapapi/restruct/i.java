package com.autonavi.aps.amapapi.restruct;

import android.content.Context;
import android.os.Handler;
import com.amap.api.col.p0003nsl.rr;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class i extends a<rr> {
    public i(Context context, String str, Handler handler) {
        super(context, str, handler);
    }

    @Override // com.autonavi.aps.amapapi.restruct.a
    public final /* bridge */ /* synthetic */ void a(rr rrVar, long j) {
        a2(rrVar, j);
    }

    @Override // com.autonavi.aps.amapapi.restruct.a
    public final /* synthetic */ String b(rr rrVar) {
        return a(rrVar);
    }

    @Override // com.autonavi.aps.amapapi.restruct.a
    public final /* synthetic */ int c(rr rrVar) {
        return b2(rrVar);
    }

    @Override // com.autonavi.aps.amapapi.restruct.a
    public final /* synthetic */ long d(rr rrVar) {
        return c2(rrVar);
    }

    private static String a(rr rrVar) {
        return rrVar == null ? "" : rrVar.a();
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static int b2(rr rrVar) {
        if (rrVar == null) {
            return -113;
        }
        return rrVar.c;
    }

    /* renamed from: c, reason: avoid collision after fix types in other method */
    private static long c2(rr rrVar) {
        if (rrVar == null) {
            return 0L;
        }
        return rrVar.f;
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(rr rrVar, long j) {
        if (rrVar != null) {
            rrVar.f = j;
        }
    }

    @Override // com.autonavi.aps.amapapi.restruct.a
    public final long b() {
        return com.autonavi.aps.amapapi.config.a.e;
    }

    @Override // com.autonavi.aps.amapapi.restruct.a
    public final long c() {
        return com.autonavi.aps.amapapi.config.a.f;
    }
}
