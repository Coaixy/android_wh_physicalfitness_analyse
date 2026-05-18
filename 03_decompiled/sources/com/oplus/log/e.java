package com.oplus.log;

import android.text.TextUtils;
import com.oplus.log.core.e;
import com.oplus.log.core.h;
import com.oplus.log.core.i;
import com.oplus.log.core.m;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e implements d {

    /* renamed from: a, reason: collision with root package name */
    private com.oplus.log.core.b f7155a = null;

    @Override // com.oplus.log.d
    public final void a() {
        h hVar;
        try {
            com.oplus.log.core.d dVar = this.f7155a.f7131a;
            if (dVar == null) {
                throw new RuntimeException("Please initialize Logan first");
            }
            if (TextUtils.isEmpty(dVar.b) || (hVar = dVar.d) == null) {
                return;
            }
            hVar.b();
        } catch (Exception e) {
            if (b.c()) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.oplus.log.d
    public final void a(com.oplus.log.core.c cVar) {
        try {
            com.oplus.log.core.b bVar = new com.oplus.log.core.b();
            this.f7155a = bVar;
            bVar.a(cVar);
            if (b.c()) {
                this.f7155a.a(new i() { // from class: com.oplus.log.e.1
                    @Override // com.oplus.log.core.i
                    public final void a(String str, int i) {
                        StringBuilder sb = new StringBuilder("loganProtocolStatus: ");
                        sb.append(str);
                        sb.append(",");
                        sb.append(i);
                    }
                });
            }
        } catch (Throwable th) {
            if (b.c()) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.oplus.log.d
    public final void a(e.b bVar) {
        try {
            this.f7155a.a(bVar);
        } catch (Exception e) {
            if (b.c()) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.oplus.log.d
    public final void a(String str, String str2, byte b, int i) {
        try {
            com.oplus.log.core.d dVar = this.f7155a.f7131a;
            if (dVar == null) {
                throw new RuntimeException("Please initialize Logan first");
            }
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            com.oplus.log.core.e eVar = new com.oplus.log.core.e();
            eVar.f7135a = e.a.f7136a;
            m mVar = new m();
            String name = Thread.currentThread().getName();
            long id = Thread.currentThread().getId();
            mVar.f7145a = str;
            mVar.c = str2;
            mVar.b = b;
            mVar.f = System.currentTimeMillis();
            mVar.g = i;
            mVar.d = id;
            mVar.e = name;
            eVar.c = mVar;
            if (dVar.f7134a.size() < dVar.c) {
                dVar.f7134a.add(eVar);
                h hVar = dVar.d;
                if (hVar != null) {
                    hVar.a();
                }
            }
        } catch (Exception e) {
            if (b.c()) {
                e.printStackTrace();
            }
        }
    }
}
