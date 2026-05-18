package com.kwad.components.core.q;

import androidx.annotation.NonNull;
import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.sdk.api.core.SpeedLimitApi;
import java.io.InputStream;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b {
    private static volatile b ajM = null;
    private static volatile int ajN = 204800;
    static volatile boolean ajO = true;
    static volatile boolean ajP = false;
    static volatile Set<c> ajQ = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));

    public static synchronized void a(c cVar) {
        synchronized (b.class) {
            if (ajQ.contains(cVar)) {
                ajQ.remove(cVar);
            }
        }
    }

    public static void f(boolean z, int i) {
        if (i > 0) {
            ajN = i * 1024;
        }
        ajO = z;
    }

    @InvokeBy(invokerClass = com.kwad.sdk.service.c.class, methodId = "initModeImplForInvoker")
    public static void register() {
        try {
            com.kwad.sdk.service.c.a(SpeedLimitApi.class, a.class);
        } catch (Throwable unused) {
        }
    }

    public static b we() {
        if (ajM == null) {
            synchronized (b.class) {
                try {
                    if (ajM == null) {
                        ajM = new b();
                    }
                } finally {
                }
            }
        }
        return ajM;
    }

    public static boolean wf() {
        return ajO;
    }

    public static int wg() {
        return ajN / 1024;
    }

    private static synchronized InputStream wrap(@NonNull InputStream inputStream) {
        c cVar;
        synchronized (b.class) {
            cVar = new c(inputStream, ajN / (ajQ.size() + 1));
            ajQ.add(cVar);
        }
        return cVar;
    }

    public static InputStream wrapInputStream(InputStream inputStream) {
        return wrap(inputStream);
    }

    public final synchronized int wh() {
        int i;
        i = 0;
        try {
            Iterator<c> it = ajQ.iterator();
            while (it.hasNext()) {
                i += (int) it.next().wi();
            }
        } catch (Exception unused) {
        }
        return i;
    }
}
