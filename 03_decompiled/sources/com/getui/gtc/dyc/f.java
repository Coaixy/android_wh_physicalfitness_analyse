package com.getui.gtc.dyc;

import com.getui.gtc.dyc.b.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private final e f4727a;
    private final g c;
    private final List<com.getui.gtc.dyc.b.c> d;
    private final Map<String, Object> e;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final f f4729a = new f();
    }

    private f() {
        this.f4727a = e.a();
        this.c = g.a();
        this.d = new ArrayList();
        this.e = new ConcurrentHashMap();
    }

    public static f a() {
        return a.f4729a;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025 A[Catch: all -> 0x0014, TRY_LEAVE, TryCatch #0 {all -> 0x0014, blocks: (B:3:0x0001, B:5:0x000d, B:11:0x0025, B:14:0x0016), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Map<java.lang.String, java.lang.String> a(final com.getui.gtc.dyc.b.b r5) {
        /*
            r4 = this;
            r0 = 0
            com.getui.gtc.dyc.e r1 = r4.f4727a     // Catch: java.lang.Throwable -> L14
            java.lang.String r2 = r5.b()     // Catch: java.lang.Throwable -> L14
            com.getui.gtc.dyc.h r1 = r1.a(r2)     // Catch: java.lang.Throwable -> L14
            if (r1 == 0) goto L16
            boolean r2 = r4.a(r5, r1)     // Catch: java.lang.Throwable -> L14
            if (r2 == 0) goto L22
            goto L16
        L14:
            r5 = move-exception
            goto L2a
        L16:
            com.getui.gtc.base.util.ScheduleQueue r2 = com.getui.gtc.base.util.ScheduleQueue.getInstance()     // Catch: java.lang.Throwable -> L14
            com.getui.gtc.dyc.f$1 r3 = new com.getui.gtc.dyc.f$1     // Catch: java.lang.Throwable -> L14
            r3.<init>()     // Catch: java.lang.Throwable -> L14
            r2.addSchedule(r3)     // Catch: java.lang.Throwable -> L14
        L22:
            if (r1 != 0) goto L25
            return r0
        L25:
            java.util.Map r5 = r1.f()     // Catch: java.lang.Throwable -> L14
            return r5
        L2a:
            com.getui.gtc.dyc.a.a.a.a(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.getui.gtc.dyc.f.a(com.getui.gtc.dyc.b.b):java.util.Map");
    }

    public Map<String, Map<String, String>> c() {
        HashMap<String, h> c = this.f4727a.c();
        if (c == null || c.size() <= 0) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, h> entry : c.entrySet()) {
            h value = entry.getValue();
            if (value.f() != null) {
                hashMap.put(entry.getKey(), value.f());
            }
        }
        return hashMap;
    }

    public void c(com.getui.gtc.dyc.b.c cVar) {
        synchronized (this.d) {
            this.d.remove(cVar);
        }
    }

    public Map<String, String> a(String str) {
        h a2 = this.f4727a.a(str);
        if (a2 == null) {
            return null;
        }
        return a2.f();
    }

    public void a(com.getui.gtc.dyc.b.c cVar) {
        synchronized (this.d) {
            try {
                if (!this.d.contains(cVar)) {
                    this.d.add(cVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(String str, Map<String, String> map) {
        h a2 = this.f4727a.a(str);
        Map<String, String> f = a2.f();
        f.clear();
        f.putAll(map);
        this.f4727a.a(str, a2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(b bVar, h hVar) {
        return (System.currentTimeMillis() - hVar.c() <= bVar.h() && bVar.g().equals(hVar.a()) && bVar.c().equals(hVar.e())) ? false : true;
    }
}
