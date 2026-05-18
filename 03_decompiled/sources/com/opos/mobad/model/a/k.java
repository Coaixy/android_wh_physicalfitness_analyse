package com.opos.mobad.model.a;

import android.content.Context;
import com.opos.mobad.b.a.ab;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class k implements com.opos.mobad.model.b.e<com.opos.mobad.b.a.b> {
    @Override // com.opos.mobad.model.b.e
    public void a(com.opos.mobad.b bVar, com.opos.mobad.b.a.b bVar2, int i) {
        Context applicationContext;
        if (bVar == null || (applicationContext = bVar.b().getApplicationContext()) == null || !com.opos.cmn.an.h.c.a.e(bVar.b())) {
            return;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        b.a(bVar, bVar2, (Set<com.opos.mobad.model.c.e>) hashSet, false, (com.opos.mobad.model.e.m) null);
        b.a(bVar, bVar2.aj, (Set<com.opos.mobad.model.c.e>) hashSet, false, (com.opos.mobad.model.e.m) null);
        b.a(bVar, bVar2.ai, (Set<com.opos.mobad.model.c.e>) hashSet, false, (com.opos.mobad.model.e.m) null);
        List<ab> list = bVar2.D;
        if (list != null && list.size() >= 0 && bVar2.D.get(0) != null) {
            b.a(bVar, bVar2.D.get(0), hashSet, hashSet2, false, null);
            ab abVar = bVar2.D.get(0);
            if (i == 5 && b.a(abVar)) {
                com.opos.mobad.model.utils.d.a(applicationContext, abVar);
            }
        }
        com.opos.cmn.an.f.a.b("resLoader", "fm:" + hashSet.size() + ",om:" + hashSet2.size());
        if (hashSet.size() > 0) {
            com.opos.cmn.an.f.a.b("resLoader", "resource result:" + new com.opos.mobad.model.e.e(applicationContext).a(hashSet, null));
        }
    }
}
