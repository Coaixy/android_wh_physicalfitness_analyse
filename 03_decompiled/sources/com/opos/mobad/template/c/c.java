package com.opos.mobad.template.c;

import android.content.Context;
import com.opos.mobad.template.a;
import com.opos.mobad.template.c.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c<T extends d> implements d {

    /* renamed from: a, reason: collision with root package name */
    protected final List<T> f8790a;

    public static class a<T> {

        /* renamed from: a, reason: collision with root package name */
        private List<T> f8791a = new ArrayList();

        public a a(T t) throws NullPointerException {
            if (t == null) {
                throw new NullPointerException("iCreator is null");
            }
            this.f8791a.add(t);
            return this;
        }
    }

    public c(a<T> aVar) {
        this.f8790a = ((a) aVar).f8791a;
    }

    @Override // com.opos.mobad.template.c.d
    public com.opos.mobad.template.a a(Context context, int i, com.opos.mobad.template.l.a aVar, a.InterfaceC0977a interfaceC0977a, com.opos.mobad.d.a aVar2) {
        List<T> list = this.f8790a;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            com.opos.mobad.template.a a2 = it.next().a(context, i, aVar, interfaceC0977a, aVar2);
            if (a2 != null) {
                return a2;
            }
        }
        return null;
    }
}
