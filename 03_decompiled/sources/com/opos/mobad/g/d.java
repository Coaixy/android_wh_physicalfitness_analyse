package com.opos.mobad.g;

import android.app.Activity;
import android.content.Context;
import com.opos.mobad.ad.c;
import com.opos.mobad.ad.d.g;
import com.opos.mobad.ad.d.j;
import com.opos.mobad.ad.d.n;
import com.opos.mobad.ad.d.o;
import com.opos.mobad.ad.d.s;
import com.opos.mobad.c.a.d;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class d extends c.b {

    /* renamed from: a, reason: collision with root package name */
    private final List<d.a> f8341a;
    private final d.a b;
    private final b c;
    private final long d;
    private com.opos.mobad.g.a.e.a e;

    public d(com.opos.mobad.g.a.e.a aVar, List<d.a> list, d.a aVar2, long j, b bVar) {
        this.e = aVar;
        this.f8341a = list;
        this.b = aVar2;
        this.c = bVar;
        this.d = j;
    }

    @Override // com.opos.mobad.ad.c
    public com.opos.mobad.ad.a.b a(Activity activity, String str, String str2, boolean z, com.opos.mobad.ad.a.a aVar, com.opos.mobad.ad.a.c cVar) {
        return new com.opos.mobad.g.a.a(activity, str, this.e, false, aVar, cVar, this.f8341a, this.b, this.d, this.c);
    }

    @Override // com.opos.mobad.ad.c
    public void b() {
    }

    @Override // com.opos.mobad.ad.c
    public c.a a(Context context) {
        return new c.a(true, "");
    }

    @Override // com.opos.mobad.ad.c
    public com.opos.mobad.ad.c.a a(Activity activity, String str, String str2, com.opos.mobad.ad.c.e eVar, com.opos.mobad.ad.c.b bVar) {
        return new com.opos.mobad.g.a.d(activity, str, this.e, bVar, this.f8341a, this.b, this.d, this.c, eVar);
    }

    @Override // com.opos.mobad.ad.c
    public com.opos.mobad.ad.c.c a(Activity activity, String str, String str2, boolean z, com.opos.mobad.ad.c.d dVar) {
        return new com.opos.mobad.g.a.e(activity, str, this.e, dVar, z, this.f8341a, this.b, this.d, this.c);
    }

    @Override // com.opos.mobad.ad.c
    public com.opos.mobad.ad.d.c a(Context context, String str, String str2, com.opos.mobad.ad.d.f fVar) {
        return null;
    }

    @Override // com.opos.mobad.ad.c
    public g a(Context context, String str, String str2, int i, int i2, j jVar, com.opos.mobad.ad.privacy.a aVar) {
        return new com.opos.mobad.g.a.f(context, str, this.e, jVar, this.f8341a, this.b, this.d, this.c, aVar);
    }

    @Override // com.opos.mobad.ad.c
    public n a(Context context, s sVar, String str, String str2, o oVar) {
        return new com.opos.mobad.g.a.g(context, sVar, str, this.e, oVar, this.f8341a, this.b, this.d, this.c);
    }

    @Override // com.opos.mobad.ad.c
    public com.opos.mobad.ad.e.a a(Context context, String str, String str2, boolean z, com.opos.mobad.ad.e.b bVar) {
        return new com.opos.mobad.g.a.j(context, str, this.e, bVar, z, this.f8341a, this.b, this.d, this.c);
    }

    @Override // com.opos.mobad.ad.c
    public com.opos.mobad.ad.f.a a(Context context, String str, String str2, com.opos.mobad.ad.f.f fVar, com.opos.mobad.ad.f.c cVar) {
        return null;
    }

    @Override // com.opos.mobad.ad.c
    public com.opos.mobad.ad.f.b a(Activity activity, String str, String str2, com.opos.mobad.ad.f.f fVar, com.opos.mobad.ad.f.c cVar) {
        return null;
    }

    @Override // com.opos.mobad.ad.c
    public void a(Context context, String str, String str2, String str3, boolean z, com.opos.mobad.ad.g gVar) {
    }
}
