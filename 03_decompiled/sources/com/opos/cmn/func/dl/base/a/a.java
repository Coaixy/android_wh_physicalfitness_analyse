package com.opos.cmn.func.dl.base.a;

import android.content.Context;
import com.opos.cmn.func.dl.base.exception.DlException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a {
    private static final String c = "a";

    /* renamed from: a, reason: collision with root package name */
    b f7431a;
    Context b;

    /* renamed from: com.opos.cmn.func.dl.base.a.a$a, reason: collision with other inner class name */
    public static class C0864a {

        /* renamed from: a, reason: collision with root package name */
        String f7432a;
        String b;
        String c;
        long d;
        boolean e;
        boolean f = false;
    }

    public a(b bVar) {
        this.f7431a = bVar;
        this.b = bVar.f7438a;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00fd A[Catch: all -> 0x0083, Exception -> 0x0086, DlException -> 0x0089, TryCatch #1 {Exception -> 0x0086, blocks: (B:18:0x0054, B:20:0x0073, B:22:0x007b, B:23:0x0082, B:25:0x008c, B:26:0x0095, B:27:0x0096, B:29:0x00a2, B:31:0x00ab, B:32:0x00b0, B:34:0x00b6, B:37:0x00c3, B:38:0x00ca, B:39:0x00cb, B:42:0x00e7, B:44:0x00fd, B:45:0x0107, B:63:0x00db), top: B:17:0x0054, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00db A[Catch: all -> 0x0083, Exception -> 0x0086, DlException -> 0x0089, TryCatch #1 {Exception -> 0x0086, blocks: (B:18:0x0054, B:20:0x0073, B:22:0x007b, B:23:0x0082, B:25:0x008c, B:26:0x0095, B:27:0x0096, B:29:0x00a2, B:31:0x00ab, B:32:0x00b0, B:34:0x00b6, B:37:0x00c3, B:38:0x00ca, B:39:0x00cb, B:42:0x00e7, B:44:0x00fd, B:45:0x0107, B:63:0x00db), top: B:17:0x0054, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.opos.cmn.func.dl.base.a.a.C0864a a() {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.cmn.func.dl.base.a.a.a():com.opos.cmn.func.dl.base.a.a$a");
    }

    public final void a(boolean z) {
        b bVar = this.f7431a;
        if (z) {
            bVar.n = true;
        }
        if (!z && !bVar.n && !bVar.q.i && com.opos.cmn.an.h.c.a.c(this.b)) {
            throw new DlException(1013);
        }
    }
}
