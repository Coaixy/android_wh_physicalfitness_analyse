package com.opos.mobad.c;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.opos.mobad.r.a.i;
import com.opos.mobad.r.a.j;
import com.opos.mobad.r.a.k;
import com.opos.mobad.r.a.y;
import com.opos.mobad.service.d.a;
import com.opos.mobad.service.g.b;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.FutureTask;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private InterfaceC0916a f8016a;
    private String b;
    private int c = 0;
    private Map<Integer, Long> d = new ConcurrentHashMap();
    private Map<Integer, FutureTask<Integer>> e = new ConcurrentHashMap();
    private d f;

    /* renamed from: com.opos.mobad.c.a$a, reason: collision with other inner class name */
    public interface InterfaceC0916a {
        void a(int i);
    }

    public a(d dVar) {
        this.f = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.opos.mobad.service.g.b.C0970b<com.opos.mobad.r.a.y> b(android.content.Context r4, java.lang.String r5) {
        /*
            r3 = this;
            com.opos.mobad.r.a.w$a r0 = new com.opos.mobad.r.a.w$a
            r0.<init>()
            java.lang.String r1 = r3.b
            com.opos.mobad.r.a.w$a r0 = r0.a(r1)
            int r1 = r3.c
            r2 = -1
            if (r1 == r2) goto L15
            if (r1 == 0) goto L1e
            r2 = 1
            if (r1 == r2) goto L1b
        L15:
            com.opos.mobad.r.a.z r1 = com.opos.mobad.r.a.z.UNKNOWN_STATUS
        L17:
            r0.a(r1)
            goto L21
        L1b:
            com.opos.mobad.r.a.z r1 = com.opos.mobad.r.a.z.VIP
            goto L17
        L1e:
            com.opos.mobad.r.a.z r1 = com.opos.mobad.r.a.z.NORMAL
            goto L17
        L21:
            com.opos.mobad.r.a.x$a r1 = new com.opos.mobad.r.a.x$a
            r1.<init>()
            com.opos.mobad.r.a.w r0 = r0.b()
            com.opos.mobad.r.a.x$a r0 = r1.a(r0)
            com.opos.mobad.r.a.j r1 = a(r4)
            com.opos.mobad.r.a.x$a r0 = r0.a(r1)
            com.opos.mobad.r.a.x$a r5 = r0.a(r5)
            java.lang.String r0 = r4.getPackageName()
            com.opos.mobad.r.a.x$a r5 = r5.b(r0)
            com.opos.mobad.r.a.x r5 = r5.b()
            byte[] r5 = r5.b()
            com.opos.mobad.c.a$2 r0 = new com.opos.mobad.c.a$2
            r0.<init>()
            java.lang.String r1 = "https://uapi.ads.heytapmobi.com/union/instant/vip/right"
            com.opos.mobad.service.g.b$b r4 = com.opos.mobad.service.g.b.a(r4, r1, r5, r0)
            if (r4 == 0) goto L5c
            T r5 = r4.c
            java.io.Serializable r5 = (java.io.Serializable) r5
            goto L5e
        L5c:
            java.lang.String r5 = "null"
        L5e:
            java.lang.String r0 = "getVIPResponse result="
            java.lang.Object[] r5 = new java.lang.Object[]{r0, r5}
            java.lang.String r0 = "AccountManager"
            com.opos.cmn.an.f.a.b(r0, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.c.a.b(android.content.Context, java.lang.String):com.opos.mobad.service.g.b$b");
    }

    public int a(int i) {
        return !b(i) ? 1 : 0;
    }

    public int c() {
        return this.c;
    }

    public int d() {
        return a(5);
    }

    private static final j a(Context context) {
        i.a g = new i.a().b(com.opos.mobad.service.e.b.n().f()).c(com.opos.cmn.f.c.b()).d(com.opos.mobad.service.d.a.a().g()).e(com.opos.mobad.service.d.a.a().h()).f(com.opos.mobad.service.d.a.a().i()).a(Boolean.valueOf(com.opos.mobad.service.d.a.a().k())).b(Boolean.valueOf(com.opos.mobad.service.d.a.a().e())).g(com.opos.mobad.service.d.a.a().m());
        a.C0965a l = com.opos.mobad.service.d.a.a().l();
        if (l != null) {
            g.a(l.f8685a).a((Integer) 1);
        } else {
            g.a("");
        }
        i b = g.b();
        return new j.a().a(b).a(new k.a().c(com.opos.cmn.an.c.c.c()).a(com.opos.cmn.an.c.d.b()).b(com.opos.cmn.an.c.d.a()).b()).b(com.opos.cmn.an.c.a.a(context)).a(com.opos.cmn.an.c.c.a()).b();
    }

    public String b() {
        return this.b;
    }

    private FutureTask<Integer> b(final Context context, final String str, final int i) {
        com.opos.cmn.an.f.a.b("AccountManager", "checkVIPAdInter posId=", str, ", adType=", Integer.valueOf(i));
        if (TextUtils.isEmpty(this.b) || this.c == 0) {
            return null;
        }
        Map<Integer, FutureTask<Integer>> map = this.e;
        if (map != null && map.containsKey(Integer.valueOf(i))) {
            return this.e.get(Integer.valueOf(i));
        }
        FutureTask<Integer> futureTask = new FutureTask<>(new Callable<Integer>() { // from class: com.opos.mobad.c.a.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer call() throws Exception {
                int a2;
                T t;
                b.C0970b b = a.this.b(context, str);
                if (a.this.e != null && a.this.e.containsKey(Integer.valueOf(i))) {
                    a.this.e.remove(Integer.valueOf(i));
                }
                if (b == null || b.f8710a != 200 || (t = b.c) == 0) {
                    a2 = a.this.a(i);
                } else if (((y) t).i.booleanValue()) {
                    a.this.d.put(Integer.valueOf(i), Long.valueOf(SystemClock.elapsedRealtime()));
                    a2 = 0;
                } else {
                    a2 = 1;
                }
                return Integer.valueOf(a2);
            }
        });
        com.opos.cmn.an.j.b.c(futureTask);
        this.e.put(Integer.valueOf(i), futureTask);
        return futureTask;
    }

    private boolean b(int i) {
        StringBuilder sb;
        String str;
        Long l = this.d.get(Integer.valueOf(i));
        if (l == null) {
            sb = new StringBuilder();
            str = "not available last right:";
        } else {
            if (SystemClock.elapsedRealtime() <= l.longValue() + 60000) {
                return true;
            }
            sb = new StringBuilder();
            str = "over limit time last right:";
        }
        sb.append(str);
        sb.append(i);
        com.opos.cmn.an.f.a.b("AccountManager", sb.toString());
        return false;
    }

    public FutureTask<Integer> a(Context context, String str) {
        return b(context, str, 5);
    }

    public FutureTask<Integer> a(Context context, String str, int i) {
        return b(context, str, i);
    }

    public void a() {
        this.b = null;
        this.c = 0;
        this.f8016a = null;
        this.d = new ConcurrentHashMap();
    }

    public void a(String str, int i, String str2, String str3, String str4, String str5, String str6) {
        com.opos.cmn.an.f.a.b("AccountManager", "vipExercise");
        this.f.d().a(str, str2, str3, str4, str5, str6, this.b);
        if (TextUtils.isEmpty(this.b) || this.f8016a == null) {
            return;
        }
        try {
            com.opos.cmn.an.f.a.b("AccountManager", "onVipExercise");
            this.f8016a.a(i);
        } catch (Throwable th) {
            com.opos.cmn.an.f.a.c("AccountManager", "onVipExercise fail", th);
        }
    }
}
