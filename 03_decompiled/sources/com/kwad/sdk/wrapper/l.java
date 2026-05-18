package com.kwad.sdk.wrapper;

import android.content.Context;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ar;
import com.kwad.sdk.utils.bi;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class l {
    private static a bsU;
    private static final AtomicBoolean mHasInit = new AtomicBoolean(false);

    @KsJson
    public static class a extends com.kwad.sdk.core.response.a.a {
        public List<String> bsW;
        public List<C0818a> bsX;

        @KsJson
        /* renamed from: com.kwad.sdk.wrapper.l$a$a, reason: collision with other inner class name */
        public static class C0818a extends com.kwad.sdk.core.response.a.a {
            public String bsY;
            public String bsZ;
        }
    }

    public static void Ol() {
        if (mHasInit.getAndSet(true)) {
            return;
        }
        com.kwad.sdk.utils.i.execute(new bi() { // from class: com.kwad.sdk.wrapper.l.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                a unused = l.bsU = new a();
                try {
                    l.bsU.parseJson((JSONObject) ((com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class)).getAppConfigData(null, new com.kwad.sdk.g.b<JSONObject, JSONObject>() { // from class: com.kwad.sdk.wrapper.l.1.1
                        private static JSONObject p(JSONObject jSONObject) {
                            if (jSONObject == null) {
                                return null;
                            }
                            jSONObject.optJSONObject("wrapperBlackConfig");
                            return null;
                        }

                        @Override // com.kwad.sdk.g.b
                        public final /* synthetic */ JSONObject apply(JSONObject jSONObject) {
                            return p(jSONObject);
                        }
                    }));
                } catch (Throwable unused2) {
                }
            }
        });
    }

    public static boolean eJ(Context context) {
        a aVar = bsU;
        if (aVar == null || ar.R(aVar.bsW) || ar.R(bsU.bsX) || !a(context, bsU)) {
            return false;
        }
        for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
            if (a(stackTraceElement, bsU)) {
                return true;
            }
        }
        return false;
    }

    private static boolean a(Context context, a aVar) {
        String name = context.getClass().getName();
        Iterator it = new CopyOnWriteArrayList(aVar.bsW).iterator();
        while (it.hasNext()) {
            if (ar.a((String) it.next(), name)) {
                com.kwad.sdk.core.d.c.d("WrapperBlackHelper", "isBlackClass");
                return true;
            }
        }
        return false;
    }

    private static boolean a(StackTraceElement stackTraceElement, a aVar) {
        String className = stackTraceElement.getClassName();
        String methodName = stackTraceElement.getMethodName();
        for (a.C0818a c0818a : new CopyOnWriteArrayList(aVar.bsX)) {
            String str = c0818a.bsY;
            String str2 = c0818a.bsZ;
            if (ar.a(str, className) && ar.a(str2, methodName)) {
                com.kwad.sdk.core.d.c.d("WrapperBlackHelper", "isBlackMethod");
                return true;
            }
        }
        return false;
    }
}
