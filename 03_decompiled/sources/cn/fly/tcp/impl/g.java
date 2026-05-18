package cn.fly.tcp.impl;

import cn.fly.commons.o;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public static final String f1333a = o.a("004Xhgfidk=e");
    private static g b;
    private List<Map<String, Object>> c;

    private g() {
    }

    public static g a() {
        if (b == null) {
            synchronized (g.class) {
                try {
                    if (b == null) {
                        b = new g();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public boolean b() {
        List<Map<String, Object>> list = this.c;
        return (list == null || list.isEmpty()) ? false : true;
    }

    public List<Map<String, Object>> c() {
        return this.c;
    }

    public void b(Map<String, Object> map) {
        List<Map<String, Object>> list = this.c;
        if (list == null || !list.contains(map)) {
            return;
        }
        this.c.remove(map);
    }

    public void a(Map<String, Object> map) {
        if (this.c == null) {
            this.c = new ArrayList();
        }
        this.c.add(map);
    }
}
