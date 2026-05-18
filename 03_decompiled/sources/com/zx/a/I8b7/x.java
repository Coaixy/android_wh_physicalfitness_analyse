package com.zx.a.I8b7;

import android.content.Context;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class x {

    /* renamed from: a, reason: collision with root package name */
    public static Map<Class<? extends e>, e> f12726a = new HashMap();

    public static void a(Context context, Class<? extends e> cls, Class<? extends f>... clsArr) throws IllegalAccessException, InstantiationException {
        Context applicationContext = context.getApplicationContext();
        e eVar = (e) ((HashMap) f12726a).get(cls);
        if (eVar == null) {
            eVar = cls.newInstance();
            ((HashMap) f12726a).put(cls, eVar);
        }
        for (Class<? extends f> cls2 : clsArr) {
            f fVar = eVar.f12628a.get(cls2);
            if (fVar == null) {
                fVar = cls2.newInstance();
                eVar.f12628a.put(cls2, fVar);
            }
            fVar.f12634a = eVar;
        }
        if (eVar.c.getAndSet(true)) {
            return;
        }
        eVar.b = new d(eVar, applicationContext, eVar.a(), null, eVar.c());
        Iterator<Class<? extends f>> it = eVar.f12628a.keySet().iterator();
        while (it.hasNext()) {
            eVar.f12628a.get(it.next()).getClass();
        }
    }

    public static <T extends f> T a(Class<? extends e> cls, Class<T> cls2) {
        e eVar = (e) ((HashMap) f12726a).get(cls);
        if (eVar != null) {
            T t = (T) eVar.f12628a.get(cls2);
            if (t != null) {
                return t;
            }
            StringBuilder a2 = q3.a("table ");
            a2.append(cls2.getSimpleName());
            a2.append(" has not been added to db ");
            a2.append(eVar.a());
            throw new RuntimeException(a2.toString());
        }
        StringBuilder a3 = q3.a("db ");
        a3.append(cls.getSimpleName());
        a3.append(" has not been initialized");
        throw new RuntimeException(a3.toString());
    }
}
