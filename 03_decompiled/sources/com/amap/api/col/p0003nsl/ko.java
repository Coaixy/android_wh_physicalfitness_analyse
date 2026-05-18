package com.amap.api.col.p0003nsl;

import com.amap.api.col.p0003nsl.kn;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class ko {

    /* renamed from: a, reason: collision with root package name */
    private boolean f2831a = true;
    private long b = 86400;
    private int c = 10;
    private long d = 0;
    private final LinkedHashMap<kn.b, Object> e = new LinkedHashMap<>();
    private final Object f = new Object();
    private final LinkedHashMap<kn.b, Object> g = new LinkedHashMap<>();
    private final Object h = new Object();
    private ArrayList<String> i = new ArrayList<>();

    public ko(String... strArr) {
        a(strArr);
    }

    private void a(String... strArr) {
        this.d = System.currentTimeMillis();
        this.e.clear();
        this.i.clear();
        for (String str : strArr) {
            if (str != null) {
                this.i.add(str);
            }
        }
    }

    public Object b(LinkedHashMap<kn.b, Object> linkedHashMap, kn.b bVar) {
        if (linkedHashMap == null || bVar == null) {
            return null;
        }
        return linkedHashMap.get(bVar);
    }

    public Object c(LinkedHashMap<kn.b, Object> linkedHashMap, kn.b bVar) {
        if (linkedHashMap == null || bVar == null) {
            return null;
        }
        return linkedHashMap.remove(bVar);
    }

    private void b(kn.b bVar, Object obj) {
        synchronized (this.f) {
            a();
            b();
            this.e.put(bVar, obj);
        }
    }

    public boolean a(LinkedHashMap<kn.b, Object> linkedHashMap, kn.b bVar) {
        if (linkedHashMap == null || bVar == null) {
            return false;
        }
        return linkedHashMap.containsKey(bVar);
    }

    private void b() {
        long currentTimeMillis = System.currentTimeMillis();
        if ((currentTimeMillis - this.d) / 1000 > this.b) {
            this.e.clear();
            this.d = currentTimeMillis;
        }
    }

    public final kn.c a(kn.b bVar) {
        if (!this.f2831a || bVar == null || !b(bVar)) {
            return null;
        }
        b();
        synchronized (this.f) {
            try {
                if (a(this.e, bVar)) {
                    return new kn.c(b(this.e, bVar), true);
                }
                synchronized (this.h) {
                    if (a(this.g, bVar)) {
                        while (!a(this.e, bVar) && a(this.g, bVar)) {
                            try {
                                this.h.wait(1000L);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                    } else {
                        this.g.put(bVar, null);
                    }
                }
                return new kn.c(b(this.e, bVar), false);
            } finally {
            }
        }
    }

    public final boolean b(kn.b bVar) {
        if (bVar != null && bVar.f2829a != null) {
            Iterator<String> it = this.i.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next != null && bVar.f2829a.contains(next)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void a(kn.b bVar, Object obj) {
        if (this.f2831a && bVar != null && b(bVar)) {
            b(bVar, obj);
            synchronized (this.h) {
                c(this.g, bVar);
                this.h.notify();
            }
        }
    }

    private void a() {
        kn.b bVar;
        int size = this.e.size();
        if (size <= 0 || size < this.c) {
            return;
        }
        Iterator<kn.b> it = this.e.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                bVar = null;
                break;
            } else {
                bVar = it.next();
                if (bVar != null) {
                    break;
                }
            }
        }
        c(this.e, bVar);
    }

    public void a(kn.a aVar) {
        if (aVar != null) {
            this.f2831a = aVar.a();
            this.b = aVar.b();
            this.c = aVar.c();
        }
    }
}
