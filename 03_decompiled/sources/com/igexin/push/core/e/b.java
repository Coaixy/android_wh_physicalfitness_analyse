package com.igexin.push.core.e;

import android.database.sqlite.SQLiteDatabase;
import com.igexin.push.g.r;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class b implements a {
    private static b b;

    /* renamed from: a, reason: collision with root package name */
    private Map<String, byte[]> f6144a = new HashMap();

    private b() {
    }

    private static b a() {
        if (b == null) {
            b = new b();
        }
        return b;
    }

    @Override // com.igexin.push.core.e.a
    public final void b(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // com.igexin.push.core.e.a
    public final void c(SQLiteDatabase sQLiteDatabase) {
    }

    private String a(byte[] bArr) {
        String a2;
        do {
            a2 = r.a();
        } while (this.f6144a.containsKey(a2));
        this.f6144a.put(a2, bArr);
        return a2;
    }

    @Override // com.igexin.push.core.e.a
    public final void a(SQLiteDatabase sQLiteDatabase) {
    }

    private synchronized byte[] a(String str) {
        byte[] bArr;
        bArr = this.f6144a.get(str);
        if (bArr != null) {
            this.f6144a.remove(str);
        }
        return bArr;
    }
}
