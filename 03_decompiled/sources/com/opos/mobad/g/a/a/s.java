package com.opos.mobad.g.a.a;

import com.opos.mobad.ad.b;
import com.opos.mobad.c.a.d;
import java.util.HashMap;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class s<T extends com.opos.mobad.ad.b, P> extends h<T> implements q<T, P> {

    /* renamed from: a, reason: collision with root package name */
    final HashMap<Integer, List<P>> f8272a;

    public s(String str, int i, com.opos.mobad.g.a.c.a aVar, List<d.a> list, d.a aVar2, long j, com.opos.mobad.g.a.b.c<T> cVar, b.a aVar3) {
        super(str, i, aVar, list, aVar2, j, cVar, aVar3);
        this.f8272a = new HashMap<>();
    }

    @Override // com.opos.mobad.g.a.a.q
    public List<P> g() {
        return this.f8272a.remove(Integer.valueOf(i()));
    }

    @Override // com.opos.mobad.g.a.a.h
    public boolean g(int i) {
        return this.f8272a.containsKey(Integer.valueOf(i));
    }
}
