package com.kwad.sdk.m;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.kwad.sdk.m.a.b;
import com.kwad.sdk.utils.ab;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.i;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c {
    public static final String TAG = "Ranger_" + c.class.getSimpleName();
    private String value;

    public static class a {
        private static final c blR = new c(0);
    }

    public /* synthetic */ c(byte b) {
        this();
    }

    public static c Tz() {
        return a.blR;
    }

    public static /* synthetic */ com.kwad.sdk.m.b.a.d a(c cVar, String str, String str2) {
        return ap(str, str2);
    }

    @Nullable
    private static com.kwad.sdk.m.b.a.d ap(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        com.kwad.sdk.m.b.a.d dVar = new com.kwad.sdk.m.b.a.d();
        dVar.name = str;
        dVar.bmE = str2;
        return dVar;
    }

    private Object b(com.kwad.sdk.m.a.b bVar) {
        Class<?> cls;
        if (!bVar.bml.bmu) {
            if (bVar.bmg != null) {
                return a(bVar, false, (Class<?>) null);
            }
            return null;
        }
        try {
            if (TextUtils.isEmpty(bVar.bmh)) {
                Object obj = bVar.bmg;
                cls = obj != null ? obj.getClass() : null;
            } else {
                cls = Class.forName(bVar.bmh);
            }
            if (cls != null) {
                return a(bVar, true, cls);
            }
            return null;
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.w(TAG, Log.getStackTraceString(e));
            return null;
        }
    }

    private static String r(Object obj) {
        if (obj != null) {
            return String.valueOf(obj);
        }
        com.kwad.sdk.core.d.c.w(TAG, "value is null by ob null");
        return "";
    }

    public final void c(d dVar) {
        List<com.kwad.sdk.m.a.b> list;
        if (dVar == null || (list = dVar.blU) == null || list.isEmpty()) {
            return;
        }
        final List<com.kwad.sdk.m.a.b> list2 = dVar.blU;
        i.schedule(new bi() { // from class: com.kwad.sdk.m.c.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                ArrayList arrayList = new ArrayList();
                for (com.kwad.sdk.m.a.b bVar : list2) {
                    if (bVar != null && !TextUtils.isEmpty(bVar.bmk)) {
                        String str = bVar.bmk;
                        c cVar = c.this;
                        cVar.value = cVar.a(bVar);
                        c cVar2 = c.this;
                        com.kwad.sdk.m.b.a.d a2 = c.a(cVar2, str, cVar2.value);
                        if (a2 != null) {
                            arrayList.add(a2);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                com.kwad.sdk.m.b.a.e eVar = new com.kwad.sdk.m.b.a.e();
                eVar.bmF = arrayList;
                com.kwad.sdk.m.b.a.a(eVar);
            }
        }, 20L, TimeUnit.SECONDS);
    }

    private c() {
    }

    private static Object c(com.kwad.sdk.m.a.b bVar) {
        if (bVar.bmj) {
            try {
                return ab.c(Class.forName(bVar.bmh), bVar.bmi);
            } catch (Exception e) {
                com.kwad.sdk.core.d.c.w(TAG, Log.getStackTraceString(e));
            }
        } else {
            Object obj = bVar.bmg;
            if (obj != null) {
                return ab.getField(obj, bVar.bmi);
            }
        }
        return null;
    }

    public final String a(com.kwad.sdk.m.a.b bVar) {
        com.kwad.sdk.m.a.b bVar2 = bVar.bmm;
        if (bVar2 != null && !bVar2.TF()) {
            if (!TextUtils.isEmpty(bVar.bmi)) {
                bVar.bmm.bmg = c(bVar);
            } else {
                b.C0808b c0808b = bVar.bml;
                if (c0808b != null && !c0808b.TF()) {
                    bVar.bmm.bmg = b(bVar);
                }
            }
            return a(bVar.bmm);
        }
        if (!TextUtils.isEmpty(bVar.bmi)) {
            return r(c(bVar));
        }
        b.C0808b c0808b2 = bVar.bml;
        if (c0808b2 != null && !c0808b2.TF()) {
            return r(b(bVar));
        }
        com.kwad.sdk.core.d.c.d(TAG, "node.nodeClassName:" + bVar.bmh);
        return ab.classExists(bVar.bmh) ? "true" : "false";
    }

    private static Object a(com.kwad.sdk.m.a.b bVar, boolean z, Class<?> cls) {
        Object[] TI = bVar.bml.TI();
        if (TI == null || TI.length == 0) {
            if (z) {
                return ab.callStaticMethod(cls, bVar.bml.name, new Object[0]);
            }
            return ab.callMethod(bVar.bmg, bVar.bml.name, new Object[0]);
        }
        if (z) {
            return ab.callStaticMethod(cls, bVar.bml.name, TI);
        }
        return ab.callMethod(bVar.bmg, bVar.bml.name, TI);
    }
}
