package com.oplus.log.core;

import android.text.TextUtils;
import com.oplus.log.core.e;
import java.text.SimpleDateFormat;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d {
    public String b;
    public long c;
    public h d;
    private String e;
    private String f;
    private long g;
    private long h;
    private long i;
    private String j;
    private String k;

    /* renamed from: a, reason: collision with root package name */
    public ConcurrentLinkedQueue<e> f7134a = new ConcurrentLinkedQueue<>();
    private SimpleDateFormat l = new SimpleDateFormat("yyyy-MM-dd");

    public d(c cVar) {
        byte[] bArr;
        if (TextUtils.isEmpty(cVar.f7132a) || TextUtils.isEmpty(cVar.b) || (bArr = cVar.h) == null || cVar.i == null) {
            throw new NullPointerException("config's param is invalid");
        }
        this.b = cVar.b;
        this.e = cVar.f7132a;
        this.f = cVar.c;
        this.g = cVar.e;
        this.i = cVar.g;
        this.h = cVar.d;
        this.c = cVar.f;
        this.j = new String(bArr);
        this.k = new String(cVar.i);
        if (this.d == null) {
            h hVar = new h(this.f7134a, this.e, this.b, this.g, this.h, this.i, this.j, this.k, this.f);
            this.d = hVar;
            hVar.setName("logan-thread");
            this.d.start();
        }
    }

    public final void a(e.b bVar) {
        if (TextUtils.isEmpty(this.b)) {
            return;
        }
        e eVar = new e();
        eVar.f7135a = e.a.c;
        eVar.b = bVar;
        this.f7134a.add(eVar);
        h hVar = this.d;
        if (hVar != null) {
            hVar.a();
        }
    }

    public final void a(i iVar) {
        this.d.f7138a = iVar;
    }
}
