package com.tianmu.e.r.q.b0;

import android.util.Log;
import com.tianmu.e.p.a;
import com.tianmu.e.r.q.b0.a;
import java.io.File;
import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class e implements a {

    /* renamed from: a, reason: collision with root package name */
    private final File f10917a;
    private final long b;
    private com.tianmu.e.p.a c;
    private final c d = new c();
    private final j e = new j();

    @Deprecated
    public e(File file, long j) {
        this.f10917a = file;
        this.b = j;
    }

    private com.tianmu.e.p.a a() {
        com.tianmu.e.p.a aVar;
        synchronized (this) {
            try {
                if (this.c == null) {
                    this.c = com.tianmu.e.p.a.a(this.f10917a, 1, 1, this.b);
                }
                aVar = this.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    public static a a(File file, long j) {
        return new e(file, j);
    }

    @Override // com.tianmu.e.r.q.b0.a
    public File a(com.tianmu.e.r.h hVar) {
        String a2 = this.e.a(hVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Get: Obtained: ");
            sb.append(a2);
            sb.append(" for for Key: ");
            sb.append(hVar);
        }
        try {
            a.e b = a().b(a2);
            if (b != null) {
                return b.a(0);
            }
        } catch (IOException unused) {
        }
        return null;
    }

    @Override // com.tianmu.e.r.q.b0.a
    public void a(com.tianmu.e.r.h hVar, a.b bVar) {
        String a2 = this.e.a(hVar);
        this.d.a(a2);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Put: Obtained: ");
                sb.append(a2);
                sb.append(" for for Key: ");
                sb.append(hVar);
            }
            try {
                com.tianmu.e.p.a a3 = a();
                if (a3.b(a2) == null) {
                    a.c a4 = a3.a(a2);
                    if (a4 == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: " + a2);
                    }
                    try {
                        if (bVar.a(a4.a(0))) {
                            a4.c();
                        }
                        a4.b();
                    } catch (Throwable th) {
                        a4.b();
                        throw th;
                    }
                }
            } catch (IOException unused) {
            }
        } finally {
            this.d.b(a2);
        }
    }
}
