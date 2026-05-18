package com.byazt.ku;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 158, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class mi {
    public static boolean ix = false;
    public static boolean k = false;
    public static boolean l = false;
    public static boolean st;

    public static synchronized void st(@NonNull Context context, @NonNull eb ebVar, boolean z, boolean z2) {
        synchronized (mi.class) {
            st(context, ebVar, z, false, z2);
        }
    }

    public static synchronized void st(@NonNull Context context, @NonNull eb ebVar, boolean z, boolean z2, boolean z3) {
        synchronized (mi.class) {
            st(context, ebVar, z, z, z2, z3);
        }
    }

    public static synchronized void st(@NonNull final Context context, @NonNull eb ebVar, boolean z, boolean z2, boolean z3, final boolean z4) {
        synchronized (mi.class) {
            try {
                if (st) {
                    return;
                }
                if (context == null) {
                    throw new IllegalArgumentException("context must be not null.");
                }
                if (ebVar != null) {
                    if (!(context instanceof Application)) {
                        context = context.getApplicationContext();
                    }
                    if (com.byazt.xe.st.l(context)) {
                        return;
                    }
                    dm.st(context, ebVar);
                    com.byazt.ud.eb.st(context);
                    if (z || z2) {
                        com.byazt.ub.st st2 = com.byazt.ub.st.st();
                        if (z) {
                            st2.st(new com.byazt.ub.l(context));
                        }
                        ix = true;
                    }
                    k = z3;
                    st = true;
                    l = z4;
                    com.byazt.j.mi.ix().post(new Runnable() { // from class: com.byazt.ku.mi.1
                        @Override // java.lang.Runnable
                        public void run() {
                            com.byazt.te.st.st().st(context);
                            com.byazt.yz.k.st(context);
                            if (z4) {
                                com.byazt.qg.re.st(context).st();
                            }
                        }
                    });
                    return;
                }
                throw new IllegalArgumentException("params must be not null.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Deprecated
    public static void st(String str) {
        if (dm.eb().st()) {
            com.byazt.ub.st.st(str);
        }
    }

    public static void st(re reVar) {
        dm.ix().st(reVar);
    }

    public static void st(Map<? extends String, ? extends String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        dm.ix().st(map);
    }

    public static void st(final com.byazt.g.ix ixVar) {
        com.byazt.j.mi.ix().post(new Runnable() { // from class: com.byazt.ku.mi.2
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.g.st.st(com.byazt.g.ix.this);
            }
        });
    }

    public static void st() {
        com.byazt.ub.st.ix();
    }
}
