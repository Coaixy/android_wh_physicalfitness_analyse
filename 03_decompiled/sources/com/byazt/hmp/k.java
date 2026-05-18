package com.byazt.hmp;

import android.content.Context;
import com.byazt.hv.jf;
import com.byazt.tmb.zw;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 157, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k {
    public final Map<Class, st> st = new HashMap();

    private <T extends st> T ix(Class<T> cls) {
        try {
            return cls.newInstance();
        } catch (Throwable unused) {
            try {
                Constructor<T> declaredConstructor = cls.getDeclaredConstructor(zw.class, Context.class);
                declaredConstructor.setAccessible(true);
                return declaredConstructor.newInstance(null, null);
            } catch (Throwable unused2) {
                return null;
            }
        }
    }

    public l st(zw zwVar, Context context, com.byazt.rv.k kVar, boolean z) {
        l lVar = new l(kVar);
        com.byazt.nc.st stVar = new com.byazt.nc.st(zwVar, context);
        this.st.put(com.byazt.nc.st.class, stVar);
        ix ixVar = new ix(zwVar, context);
        this.st.put(ix.class, ixVar);
        com.byazt.sn.st st = st(zwVar, context);
        this.st.put(com.byazt.sn.st.class, st);
        com.byazt.cbt.st stVar2 = new com.byazt.cbt.st(zwVar, context);
        this.st.put(com.byazt.cbt.st.class, stVar2);
        com.byazt.cbt.l lVar2 = new com.byazt.cbt.l(zwVar, context);
        this.st.put(com.byazt.cbt.l.class, lVar2);
        lVar.st(lVar2);
        lVar.st(stVar);
        lVar.st(ixVar);
        if (jf.ix().i()) {
            lVar.st(stVar2);
            lVar.st(st);
        } else {
            lVar.st(st);
            lVar.st(stVar2);
        }
        return lVar;
    }

    private com.byazt.sn.st st(zw zwVar, Context context) {
        com.byazt.sn.l lVar = new com.byazt.sn.l();
        lVar.st(zwVar);
        lVar.st(context);
        return lVar;
    }

    public <T extends st> T st(Class<T> cls) {
        T t = (T) this.st.get(cls);
        return t == null ? (T) ix(cls) : t;
    }
}
