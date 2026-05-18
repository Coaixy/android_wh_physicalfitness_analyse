package com.kwad.components.core.c;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class g {
    private static volatile g OM;
    private ConcurrentHashMap<String, WeakReference<Object>> OL = new ConcurrentHashMap<>();

    private static String az(AdTemplate adTemplate) {
        return com.kwad.sdk.core.response.b.e.eF(adTemplate) + "-" + com.kwad.sdk.core.response.b.e.eW(adTemplate);
    }

    private static String b(i iVar) {
        return iVar.oz() + "-" + iVar.oO();
    }

    @NonNull
    public static g oF() {
        if (OM == null) {
            synchronized (g.class) {
                try {
                    if (OM == null) {
                        OM = new g();
                    }
                } finally {
                }
            }
        }
        return OM;
    }

    public final boolean a(i iVar) {
        String b = b(iVar);
        com.kwad.sdk.core.d.c.d("AdMemCachePool", "contains key: " + b);
        boolean z = false;
        if (!this.OL.containsKey(b)) {
            return false;
        }
        WeakReference<Object> weakReference = this.OL.get(b);
        if (weakReference != null && weakReference.get() != null) {
            z = true;
        }
        if (z) {
            com.kwad.sdk.core.d.c.d("AdMemCachePool", "contains ad: " + weakReference.get());
        }
        return z;
    }

    public final void add(Object obj) {
        if (obj instanceof com.kwad.components.core.internal.api.a) {
            this.OL.put(az(((com.kwad.components.core.internal.api.a) obj).getAdTemplate()), new WeakReference<>(obj));
        }
    }

    public final void ay(AdTemplate adTemplate) {
        this.OL.remove(az(adTemplate));
    }
}
