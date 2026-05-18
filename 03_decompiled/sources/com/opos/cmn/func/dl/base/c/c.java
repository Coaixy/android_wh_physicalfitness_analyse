package com.opos.cmn.func.dl.base.c;

import android.content.Context;
import com.opos.cmn.func.a.a.d;
import com.opos.cmn.func.dl.base.c.d;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c implements d {

    /* renamed from: a, reason: collision with root package name */
    private com.opos.cmn.func.a.a.e f7449a;
    private Map<String, String> b = new HashMap();

    public static class a implements d.a {
        @Override // com.opos.cmn.func.dl.base.c.d.a
        public final d a() {
            return new c();
        }
    }

    @Override // com.opos.cmn.func.dl.base.c.d
    public final InputStream a() {
        com.opos.cmn.func.a.a.e eVar = this.f7449a;
        if (eVar != null) {
            return eVar.c;
        }
        return null;
    }

    @Override // com.opos.cmn.func.dl.base.c.d
    public final String b() {
        com.opos.cmn.func.a.a.e eVar = this.f7449a;
        return eVar != null ? eVar.b : "";
    }

    @Override // com.opos.cmn.func.dl.base.c.d
    public final void c() {
        com.opos.cmn.func.a.a.e eVar = this.f7449a;
        if (eVar != null) {
            eVar.a();
        }
    }

    @Override // com.opos.cmn.func.dl.base.c.d
    public final int d() {
        com.opos.cmn.func.a.a.e eVar = this.f7449a;
        if (eVar != null) {
            return eVar.f7407a;
        }
        return -1;
    }

    @Override // com.opos.cmn.func.dl.base.c.d
    public final long e() {
        com.opos.cmn.func.a.a.e eVar = this.f7449a;
        if (eVar != null) {
            return eVar.d;
        }
        return -1L;
    }

    @Override // com.opos.cmn.func.dl.base.c.d
    public final InputStream a(Context context, String str, b bVar) {
        Map<String, String> map = bVar.f7448a;
        if (map != null) {
            this.b.putAll(map);
        }
        this.f7449a = com.opos.cmn.func.a.a.b.a().a(context, new d.a().b(str).a(this.b).a("GET").a());
        return a();
    }

    @Override // com.opos.cmn.func.dl.base.c.d
    public final String a(String str) {
        com.opos.cmn.func.a.a.a aVar;
        com.opos.cmn.func.a.a.e eVar = this.f7449a;
        return (eVar == null || (aVar = eVar.f) == null) ? "" : aVar.a(str);
    }

    @Override // com.opos.cmn.func.dl.base.c.d
    public final void a(String str, String str2) {
        this.b.put(str, str2);
    }
}
