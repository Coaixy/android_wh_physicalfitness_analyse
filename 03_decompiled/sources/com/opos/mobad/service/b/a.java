package com.opos.mobad.service.b;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private Map<Integer, String> f8660a = new ConcurrentHashMap();
    private Map<Integer, String> b = new ConcurrentHashMap();
    private Map<Integer, String> c = new ConcurrentHashMap();

    public void a(int i, String str) {
        Map<Integer, String> map = this.b;
        if (map == null) {
            return;
        }
        map.put(Integer.valueOf(i), str);
    }

    public String b(int i) {
        Map<Integer, String> map = this.f8660a;
        return (!a(i) || map == null) ? "" : map.get(Integer.valueOf(i));
    }

    public void a(Map<Integer, String> map, boolean z) {
        if (map == null || map.size() <= 0) {
            com.opos.cmn.an.f.a.a("Dynamic-Config", "refreshStrategy dynamic but null map");
            return;
        }
        this.f8660a = new ConcurrentHashMap(map);
        this.b = new ConcurrentHashMap();
        this.c = new ConcurrentHashMap();
        if (z) {
            return;
        }
        com.opos.cmn.an.f.a.b("Dynamic-Config", "refreshStrategy map = " + this.f8660a);
    }

    public Map<Integer, String> b() {
        return this.f8660a;
    }

    public boolean a() {
        Map<Integer, String> map = this.f8660a;
        com.opos.cmn.an.f.a.b("Dynamic-Config", "checkConfigEnable ", map);
        return a(map);
    }

    public void b(int i, String str) {
        Map<Integer, String> map = this.c;
        if (map == null) {
            return;
        }
        map.put(Integer.valueOf(i), str);
    }

    public boolean a(int i) {
        Map<Integer, String> map = this.f8660a;
        return map != null && map.containsKey(Integer.valueOf(i));
    }

    private boolean a(Map<Integer, String> map) {
        return map != null && map.size() > 0;
    }
}
