package com.kwad.components.core.webview.tachikoma;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class h {
    private final Map<String, HashMap<Integer, String>> arN = new ConcurrentHashMap();
    private Map<String, Integer> arO = new ConcurrentSkipListMap();
    private int arP = 0;

    public static class a {
        private static final h arQ = new h();
    }

    private static int bH(String str) {
        return ((str.length() * 2) + 44) / 1024;
    }

    private void bW(int i) {
        try {
            if (this.arP + i > com.kwad.sdk.core.config.e.a(com.kwad.sdk.core.config.c.aPk)) {
                ArrayList arrayList = new ArrayList();
                Iterator<Map.Entry<String, Integer>> it = this.arO.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<String, Integer> next = it.next();
                    arrayList.add(next.getKey());
                    this.arP -= next.getValue().intValue();
                    it.remove();
                    if (this.arP <= com.kwad.sdk.core.config.e.a(com.kwad.sdk.core.config.c.aPk) - i) {
                        break;
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    this.arN.remove((String) it2.next());
                }
            }
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTrace(th);
        }
    }

    private void s(String str, String str2) {
        int bH = bH(str2);
        this.arP += bH;
        this.arO.put(str, Integer.valueOf(bH));
    }

    public static h yJ() {
        return a.arQ;
    }

    public final void b(String str, int i, String str2) {
        if (TextUtils.isEmpty(str2) || com.kwad.sdk.core.config.e.a(com.kwad.sdk.core.config.c.aPk) == 0) {
            return;
        }
        if (this.arN.containsKey(str)) {
            HashMap<Integer, String> hashMap = this.arN.get(str);
            if (hashMap != null && hashMap.containsKey(Integer.valueOf(i))) {
                return;
            } else {
                this.arN.remove(str);
            }
        }
        bW(bH(str2));
        HashMap<Integer, String> hashMap2 = new HashMap<>();
        hashMap2.put(Integer.valueOf(i), str2);
        this.arN.put(str, hashMap2);
        s(str, str2);
    }

    public final String o(String str, int i) {
        HashMap<Integer, String> hashMap;
        return (com.kwad.sdk.core.config.e.a(com.kwad.sdk.core.config.c.aPk) != 0 && this.arN.containsKey(str) && (hashMap = this.arN.get(str)) != null && hashMap.containsKey(Integer.valueOf(i))) ? hashMap.get(Integer.valueOf(i)) : "";
    }
}
