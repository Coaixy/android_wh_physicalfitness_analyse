package com.tianmu.c.d;

import android.os.Handler;
import com.tianmu.ad.listener.AdInfoSkipListener;
import com.tianmu.c.b.b.a;
import com.tianmu.c.b.b.b;
import com.tianmu.c.j.p;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class d<K extends p, T extends com.tianmu.c.b.b.b, R extends AdInfoSkipListener<T>, E extends com.tianmu.c.b.b.a<R>> extends c<K, T, R, E> implements AdInfoSkipListener<T> {
    public d(E e, Handler handler) {
        super(e, handler);
    }

    public abstract boolean a(p pVar);

    @Override // com.tianmu.ad.listener.AdInfoSkipListener
    public void onAdSkip(T t) {
        p pVar;
        if (t == null || c() == null || (pVar = (p) c().get(t)) == null || pVar.e() || a(pVar)) {
            return;
        }
        pVar.e(true);
        com.tianmu.c.c.g.a(d(), f(), "close", 1, g());
        if (!com.tianmu.biz.utils.d.a(e()) || e().getListener() == null) {
            return;
        }
        ((AdInfoSkipListener) e().getListener()).onAdSkip(t);
    }
}
