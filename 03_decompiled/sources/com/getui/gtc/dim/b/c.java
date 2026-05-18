package com.getui.gtc.dim.b;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class c {
    private static final List<String> b = Arrays.asList("dim-2-1-21-5", "dim-2-1-21-3", "dim-2-1-21-2", "dim-2-1-21-1");

    /* renamed from: a, reason: collision with root package name */
    private final Map<String, h> f4687a;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final c f4688a = new c(0);
    }

    private c() {
        this.f4687a = new ConcurrentHashMap();
    }

    public static c a() {
        return a.f4688a;
    }

    public /* synthetic */ c(byte b2) {
        this();
    }

    public final h a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        h hVar = this.f4687a.get(str);
        if (hVar != null) {
            Object obj = hVar.f4698a;
            if (obj instanceof List) {
                List list = (List) obj;
                return new h(list.isEmpty() ? Collections.emptyList() : new ArrayList(list), hVar.b);
            }
        }
        return hVar;
    }

    public final void a(String str, Object obj, long j) {
        if (f.h(str)) {
            com.getui.gtc.dim.e.b.a(str + " skip dim ram cache = " + obj);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (j <= 0) {
            j = System.currentTimeMillis();
        }
        h hVar = new h(obj, j);
        com.getui.gtc.dim.e.b.a(str + " update dim ram cache = " + obj);
        this.f4687a.put(str, hVar);
    }
}
