package com.hihonor.hianalytics.hnha;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class g1 {

    /* renamed from: a, reason: collision with root package name */
    protected String f5081a;
    protected String b;
    protected String c;
    protected String d;
    protected String e;
    protected String f;
    protected String g;
    protected String h;

    public String a() {
        return this.c;
    }

    public String b() {
        return this.d;
    }

    public String c() {
        return this.b;
    }

    public String d() {
        return this.f5081a;
    }

    public String e() {
        return this.g;
    }

    public String f() {
        return this.f;
    }

    public void a(String str) {
        this.c = str;
    }

    public static void a(Map<String, List<g1>> map, g1 g1Var, String str) {
        List<g1> list = map.get(str);
        if (list == null) {
            list = new ArrayList<>();
        }
        list.add(g1Var);
        map.put(str, list);
    }
}
