package com.opos.cmn.func.a.b;

import android.content.Context;
import com.opos.cmn.an.g.f;
import com.opos.cmn.an.g.h;
import com.opos.cmn.func.a.a.a.g;
import com.opos.cmn.func.a.a.e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a implements f {
    private volatile g b;

    /* renamed from: a, reason: collision with root package name */
    private HashMap<Long, Long> f7409a = new HashMap<>();
    private Object c = new Object();
    private Object d = new Object();

    /* renamed from: com.opos.cmn.func.a.b.a$a, reason: collision with other inner class name */
    public class RunnableC0861a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.opos.cmn.func.a.a.d f7410a;
        final /* synthetic */ Context b;
        final /* synthetic */ com.opos.cmn.an.g.f c;
        final /* synthetic */ com.opos.cmn.func.a.a.c d;
        final /* synthetic */ a e;

        @Override // java.lang.Runnable
        public void run() {
            long a2 = h.a();
            this.e.a(this.f7410a.e, a2);
            try {
                try {
                    com.opos.cmn.func.a.a.e a3 = this.e.a(h.a(this.b, a2, this.c), a2);
                    StringBuilder sb = new StringBuilder();
                    sb.append("onResponse,");
                    sb.append(a3 == null ? com.igexin.push.core.b.m : a3.toString());
                    com.opos.cmn.an.f.a.a("AdNetHttpImpl", sb.toString());
                    com.opos.cmn.func.a.a.c cVar = this.d;
                    if (cVar != null) {
                        if (a3 == null) {
                            cVar.a(new Exception("response is null"));
                        } else {
                            cVar.a(a3);
                        }
                    }
                    this.e.a(this.f7410a.e);
                    if (a3 != null) {
                        return;
                    }
                } catch (Exception e) {
                    com.opos.cmn.an.f.a.c("AdNetHttpImpl", "", e);
                    com.opos.cmn.func.a.a.c cVar2 = this.d;
                    if (cVar2 != null) {
                        cVar2.a(new Exception(e.getMessage()));
                    }
                    this.e.a(this.f7410a.e);
                    if (0 != 0) {
                        return;
                    }
                }
                try {
                    h.a(a2);
                    com.opos.cmn.an.f.a.b("AdNetHttpImpl", "netResponse == null, NetTool.shutDown");
                } catch (Exception unused) {
                }
            } catch (Throwable th) {
                this.e.a(this.f7410a.e);
                if (0 == 0) {
                    try {
                        h.a(a2);
                        com.opos.cmn.an.f.a.b("AdNetHttpImpl", "netResponse == null, NetTool.shutDown");
                    } catch (Exception unused2) {
                    }
                }
                throw th;
            }
        }
    }

    public static class b<K, V> extends HashMap<K, V> {
        private b() {
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public V get(Object obj) {
            String str;
            if (obj == null) {
                return null;
            }
            String str2 = (String) obj;
            Iterator<Map.Entry<K, V>> it = entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = null;
                    break;
                }
                Map.Entry<K, V> next = it.next();
                if (str2.equalsIgnoreCase((String) next.getKey())) {
                    str = (String) next.getValue();
                    break;
                }
            }
            if (str != null) {
                return (V) str;
            }
            return null;
        }

        public /* synthetic */ b(RunnableC0861a runnableC0861a) {
            this();
        }
    }

    public static class c implements com.opos.cmn.func.a.a.a {

        /* renamed from: a, reason: collision with root package name */
        private Map<String, String> f7411a;

        public c(Map<String, String> map) {
            this.f7411a = map;
        }

        @Override // com.opos.cmn.func.a.a.a
        public String a(String str) {
            Map<String, String> map;
            if (str == null || (map = this.f7411a) == null || map.size() == 0) {
                return null;
            }
            for (Map.Entry<String, String> entry : this.f7411a.entrySet()) {
                if (str.equalsIgnoreCase(entry.getKey())) {
                    return entry.getValue();
                }
            }
            return null;
        }
    }

    private com.opos.cmn.an.g.f b(Context context, com.opos.cmn.func.a.a.d dVar) {
        if (dVar == null) {
            return null;
        }
        com.opos.cmn.func.a.a.d a2 = com.opos.cmn.func.a.b.a.c.a(context, dVar);
        f.a aVar = new f.a();
        aVar.b(a2.b);
        Map<String, String> map = a2.c;
        if (map != null) {
            aVar.a(map);
        }
        if (a2.f7405a == "GET") {
            aVar.a("GET");
        }
        if (a2.f7405a == "POST") {
            aVar.a("POST");
        }
        byte[] bArr = a2.d;
        if (bArr != null) {
            aVar.a(bArr);
        }
        aVar.a(this.b.f7402a);
        aVar.b(this.b.b);
        aVar.a(this.b.d);
        aVar.a(this.b.c);
        return aVar.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0057, code lost:
    
        if (r2 == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0059, code lost:
    
        com.opos.cmn.an.g.h.a(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006a, code lost:
    
        com.opos.cmn.an.f.a.b("AdNetHttpImpl", "netResponse == null, NetTool.shutDown");
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0067, code lost:
    
        if (r2 != null) goto L28;
     */
    @Override // com.opos.cmn.func.a.b.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.opos.cmn.func.a.a.e a(android.content.Context r9, com.opos.cmn.func.a.a.d r10) {
        /*
            r8 = this;
            java.lang.String r0 = "netResponse == null, NetTool.shutDown"
            java.lang.String r1 = "AdNetHttpImpl"
            r2 = 0
            if (r10 == 0) goto L7c
            if (r9 != 0) goto Lb
            goto L7c
        Lb:
            long r3 = com.opos.cmn.an.g.h.a()
            android.content.Context r9 = r9.getApplicationContext()     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            r8.a(r9, r2)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            java.lang.String r5 = r10.toString()     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            com.opos.cmn.an.f.a.a(r1, r5)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            com.opos.cmn.an.g.f r5 = r8.b(r9, r10)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            if (r5 == 0) goto L52
            long r6 = r10.e     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            r8.a(r6, r3)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            com.opos.cmn.an.g.g r9 = com.opos.cmn.an.g.h.a(r9, r3, r5)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            com.opos.cmn.func.a.a.e r2 = r8.a(r9, r3)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            r9.<init>()     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            java.lang.String r5 = "onResponse,"
            r9.append(r5)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            if (r2 != 0) goto L3f
            java.lang.String r5 = "null"
            goto L43
        L3f:
            java.lang.String r5 = r2.toString()     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
        L43:
            r9.append(r5)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            com.opos.cmn.an.f.a.a(r1, r9)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L50
            goto L52
        L4e:
            r9 = move-exception
            goto L6e
        L50:
            r9 = move-exception
            goto L5d
        L52:
            long r9 = r10.e
            r8.a(r9)
            if (r2 != 0) goto L6d
        L59:
            com.opos.cmn.an.g.h.a(r3)     // Catch: java.lang.Exception -> L6d
            goto L6a
        L5d:
            java.lang.String r5 = "execSync fail"
            com.opos.cmn.an.f.a.c(r1, r5, r9)     // Catch: java.lang.Throwable -> L4e
            long r9 = r10.e
            r8.a(r9)
            if (r2 != 0) goto L6d
            goto L59
        L6a:
            com.opos.cmn.an.f.a.b(r1, r0)     // Catch: java.lang.Exception -> L6d
        L6d:
            return r2
        L6e:
            long r5 = r10.e
            r8.a(r5)
            if (r2 != 0) goto L7b
            com.opos.cmn.an.g.h.a(r3)     // Catch: java.lang.Exception -> L7b
            com.opos.cmn.an.f.a.b(r1, r0)     // Catch: java.lang.Exception -> L7b
        L7b:
            throw r9
        L7c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.cmn.func.a.b.a.a(android.content.Context, com.opos.cmn.func.a.a.d):com.opos.cmn.func.a.a.e");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.opos.cmn.func.a.b.a$a] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.opos.cmn.func.a.a.e$a] */
    public com.opos.cmn.func.a.a.e a(com.opos.cmn.an.g.g gVar, long j) {
        ?? r0 = 0;
        r0 = 0;
        if (gVar == null) {
            return null;
        }
        Map<String, String> map = gVar.e;
        if (map != null) {
            try {
                map.remove(null);
                b bVar = new b(r0);
                try {
                    for (Map.Entry<String, String> entry : gVar.e.entrySet()) {
                        bVar.put(entry.getKey(), entry.getValue());
                    }
                } catch (Exception unused) {
                }
                r0 = bVar;
            } catch (Exception unused2) {
            }
        }
        return new e.a().a(gVar.f7257a).a(gVar.b).a(gVar.d).a(r0).a(new c(gVar.e)).a(gVar.c).b(j).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Long a(long j) {
        try {
            synchronized (this.c) {
                try {
                    Long l = this.f7409a.get(Long.valueOf(j));
                    if (l == null) {
                        return null;
                    }
                    this.f7409a.remove(Long.valueOf(j));
                    return l;
                } finally {
                }
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("AdNetHttpImpl", "removeRequestFromMap fail", (Throwable) e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j, long j2) {
        synchronized (this.c) {
            this.f7409a.put(Long.valueOf(j), Long.valueOf(j2));
        }
    }

    @Override // com.opos.cmn.func.a.b.d
    public void a(Context context) {
        a(context, (g) null);
    }

    private void a(Context context, g gVar) {
        if (this.b == null) {
            synchronized (this.d) {
                try {
                    if (this.b == null) {
                        if (gVar == null) {
                            this.b = com.opos.cmn.func.a.b.a.c.a(context);
                        } else {
                            this.b = gVar;
                        }
                    }
                } finally {
                }
            }
        }
    }
}
