package com.xiaomi.onetrack.a;

import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.xiaomi.onetrack.f.b f11862a;
    public final /* synthetic */ a b;

    public b(a aVar, com.xiaomi.onetrack.f.b bVar) {
        this.b = aVar;
        this.f11862a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        List<com.xiaomi.onetrack.a.b.a> a2;
        com.xiaomi.onetrack.f.b bVar = this.f11862a;
        if ((bVar instanceof com.xiaomi.onetrack.a.b.b) && (a2 = ((com.xiaomi.onetrack.a.b.b) bVar).a()) != null && a2.size() > 0) {
            Iterator<com.xiaomi.onetrack.a.b.a> it = a2.iterator();
            while (it.hasNext()) {
                this.b.a(it.next());
            }
        }
        com.xiaomi.onetrack.a.c.b.a().b();
    }
}
