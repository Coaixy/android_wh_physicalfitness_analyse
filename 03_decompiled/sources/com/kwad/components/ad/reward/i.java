package com.kwad.components.ad.reward;

import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class i {
    private Map<String, List<AdTemplate>> tA;

    public static class a {
        private static final i tB = new i(0);
    }

    public /* synthetic */ i(byte b) {
        this();
    }

    public static i hz() {
        return a.tB;
    }

    public final void G(String str) {
        this.tA.remove(str);
    }

    private i() {
        this.tA = new ConcurrentHashMap();
    }
}
