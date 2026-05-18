package com.opos.mobad;

import android.app.Activity;
import android.content.Context;
import com.opos.mobad.ad.c;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class p extends c.b {

    /* renamed from: a, reason: collision with root package name */
    private com.opos.mobad.cmn.func.a f8573a;
    private AtomicBoolean b;
    private m c;

    @Override // com.opos.mobad.ad.c
    public com.opos.mobad.ad.a.b a(Activity activity, String str, String str2, boolean z, com.opos.mobad.ad.a.a aVar, com.opos.mobad.ad.a.c cVar) {
        b b;
        if (this.b.get() && (b = b(activity)) != null) {
            return new com.opos.mobad.a.d(activity, b, str2, z, this.f8573a, cVar, null, null);
        }
        return null;
    }

    public b b(Context context) {
        return d.a().b(context);
    }

    @Override // com.opos.mobad.ad.c
    public c.a a(Context context) {
        return new c.a(true, "");
    }

    @Override // com.opos.mobad.ad.c
    public void b() {
        if (this.b.compareAndSet(true, false)) {
            this.c.a();
        }
    }

    @Override // com.opos.mobad.ad.c
    public com.opos.mobad.ad.c.a a(Activity activity, String str, String str2, com.opos.mobad.ad.c.e eVar, com.opos.mobad.ad.c.b bVar) {
        return new com.opos.mobad.oversea.a(bVar);
    }

    @Override // com.opos.mobad.ad.c
    public com.opos.mobad.ad.c.c a(Activity activity, String str, String str2, boolean z, com.opos.mobad.ad.c.d dVar) {
        return new com.opos.mobad.oversea.b(dVar);
    }

    @Override // com.opos.mobad.ad.c
    public com.opos.mobad.ad.d.c a(Context context, String str, String str2, com.opos.mobad.ad.d.f fVar) {
        return new com.opos.mobad.oversea.c(fVar);
    }

    @Override // com.opos.mobad.ad.c
    public com.opos.mobad.ad.d.g a(Context context, String str, String str2, int i, int i2, com.opos.mobad.ad.d.j jVar, com.opos.mobad.ad.privacy.a aVar) {
        b b;
        if (this.b.get() && (b = b(com.opos.mobad.service.a.a(context))) != null) {
            return new com.opos.mobad.k.d(b, str2, this.f8573a, jVar, null, null);
        }
        return null;
    }

    @Override // com.opos.mobad.ad.c
    public com.opos.mobad.ad.d.n a(Context context, com.opos.mobad.ad.d.s sVar, String str, String str2, com.opos.mobad.ad.d.o oVar) {
        b b;
        if (this.b.get() && (b = b(com.opos.mobad.service.a.a(context))) != null) {
            return new com.opos.mobad.k.e(b, str2, sVar, this.f8573a, oVar, null, null);
        }
        return null;
    }

    @Override // com.opos.mobad.ad.c
    public com.opos.mobad.ad.e.a a(Context context, String str, String str2, boolean z, com.opos.mobad.ad.e.b bVar) {
        return new com.opos.mobad.oversea.d(bVar);
    }

    @Override // com.opos.mobad.ad.c
    public com.opos.mobad.ad.f.a a(Context context, String str, String str2, com.opos.mobad.ad.f.f fVar, com.opos.mobad.ad.f.c cVar) {
        return null;
    }

    @Override // com.opos.mobad.ad.c
    public com.opos.mobad.ad.f.b a(Activity activity, String str, String str2, com.opos.mobad.ad.f.f fVar, com.opos.mobad.ad.f.c cVar) {
        return new com.opos.mobad.oversea.e(cVar);
    }

    @Override // com.opos.mobad.ad.c
    public void a(Context context, String str, String str2, String str3, boolean z, com.opos.mobad.ad.g gVar) {
        if (this.b.compareAndSet(false, true)) {
            this.c.a(context, str);
            d.a().a(context);
            com.opos.mobad.cmn.service.a.a().a(this.f8573a, (com.opos.mobad.activity.webview.a) null);
            gVar.a();
        }
    }
}
