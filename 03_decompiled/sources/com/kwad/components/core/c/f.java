package com.kwad.components.core.c;

import com.kwad.sdk.core.response.model.AdResultData;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f {
    private Map<Integer, AdResultData> OF = new ConcurrentHashMap();
    private AtomicInteger OG = new AtomicInteger(0);
    private Map<Integer, h> OH = new ConcurrentHashMap();
    private AtomicInteger OI = new AtomicInteger(0);

    public static class a {
        static f OJ = new f();
    }

    public static f oE() {
        return a.OJ;
    }

    public final int a(h hVar) {
        int incrementAndGet = this.OI.incrementAndGet();
        this.OH.put(Integer.valueOf(incrementAndGet), hVar);
        return incrementAndGet;
    }

    public final AdResultData d(int i, boolean z) {
        AdResultData adResultData = this.OF.get(Integer.valueOf(i));
        this.OF.remove(Integer.valueOf(i));
        return adResultData;
    }

    public final h e(int i, boolean z) {
        h hVar = this.OH.get(Integer.valueOf(i));
        this.OH.remove(Integer.valueOf(i));
        return hVar;
    }

    public final int l(AdResultData adResultData) {
        if (adResultData == null) {
            return 0;
        }
        int incrementAndGet = this.OG.incrementAndGet();
        this.OF.put(Integer.valueOf(incrementAndGet), adResultData);
        return incrementAndGet;
    }
}
