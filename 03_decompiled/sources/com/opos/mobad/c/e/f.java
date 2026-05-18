package com.opos.mobad.c.e;

import com.opos.mobad.c.e.c;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class f<T extends c> implements d<T> {

    /* renamed from: a, reason: collision with root package name */
    private List<d<T>> f8048a;

    public f(List<d<T>> list) {
        this.f8048a = list;
    }

    @Override // com.opos.mobad.c.e.d
    public boolean a(T t) {
        List<d<T>> list = this.f8048a;
        if (list == null || list.size() <= 0) {
            return true;
        }
        Iterator<d<T>> it = this.f8048a.iterator();
        while (it.hasNext()) {
            if (it.next().a(t)) {
                return true;
            }
        }
        return false;
    }
}
