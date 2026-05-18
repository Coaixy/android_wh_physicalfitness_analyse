package com.opos.mobad.c.a;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.text.TextUtils;
import com.opos.cmn.func.a.a.d;
import com.opos.cmn.i.a;
import com.opos.mobad.c.a.c;
import com.opos.mobad.provider.strategy.PosInfo;
import com.opos.mobad.r.a.aa;
import com.opos.mobad.r.a.b;
import com.opos.mobad.r.a.g;
import com.opos.mobad.r.a.i;
import com.opos.mobad.r.a.j;
import com.opos.mobad.r.a.k;
import com.opos.mobad.r.a.l;
import com.opos.mobad.r.a.m;
import com.opos.mobad.r.a.n;
import com.opos.mobad.r.a.o;
import com.opos.mobad.r.a.p;
import com.opos.mobad.r.a.q;
import com.opos.mobad.r.a.r;
import com.opos.mobad.r.a.s;
import com.opos.mobad.r.a.t;
import com.opos.mobad.r.a.u;
import com.opos.mobad.r.a.v;
import com.opos.mobad.r.a.w;
import com.opos.mobad.r.a.z;
import com.opos.mobad.service.d.a;
import com.opos.mobad.service.e.d;
import defpackage.uj0;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public static final int f8028a = q.HORIZONTAL.getValue();
    public static final int b = q.VERTICAL.getValue();
    private Context c;
    private int d;
    private String e;
    private String f;
    private int g;
    private com.opos.mobad.c.a.c h;
    private com.opos.cmn.i.a i;
    private InterfaceC0917d m;
    private com.opos.mobad.c.d t;
    private Bundle v;
    private Integer j = null;
    private volatile c k = new c();
    private AtomicReference<Map<String, e>> l = new AtomicReference<>(null);
    private AtomicBoolean n = new AtomicBoolean(false);
    private long o = 0;
    private Map<String, String> p = new ConcurrentHashMap();
    private Map<String, String> q = new ConcurrentHashMap();
    private Map<String, String> r = new ConcurrentHashMap();
    private Map<String, String> s = new ConcurrentHashMap();
    private long u = -1;

    /* renamed from: com.opos.mobad.c.a.d$5, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass5 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8033a;

        static {
            int[] iArr = new int[l.values().length];
            f8033a = iArr;
            try {
                iArr[l.BIDDING_MODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8033a[l.PERCENTAGE_MODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8033a[l.UNKNOWN_MODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8033a[l.RANKER_MODE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public static final int f8034a = com.opos.mobad.r.a.e.UNION.getValue();
        public static final int b = com.opos.mobad.r.a.e.TT.getValue();
        public static final int c = com.opos.mobad.r.a.e.BD.getValue();
        public static final int d = com.opos.mobad.r.a.e.GDT.getValue();
        public static final int e = com.opos.mobad.r.a.e.MIX.getValue();
        public static final int f = com.opos.mobad.r.a.e.GG.getValue();
        public static final int g = com.opos.mobad.r.a.e.FB.getValue();
        public static final int h = com.opos.mobad.r.a.e.JD.getValue();
        public static final int i = com.opos.mobad.r.a.e.MTG.getValue();
        public static final int j = com.opos.mobad.r.a.e.PANGLE.getValue();
        public static final int k = com.opos.mobad.r.a.e.KS.getValue();
        public static final int l = com.opos.mobad.r.a.e.TOPON.getValue();
        public final int m;
        public final String n;
        public final long o;
        public final int p;
        public final int q;
        public final int r;
        public final int s;
        public final long t;
        private final float u;

        public a(int i2, String str, int i3, long j2, int i4, int i5) {
            this(i2, str, i3, j2, i4, i5, 0, 1.0f, 0L);
        }

        public float a() {
            float f2 = this.u;
            if (f2 < 0.0f || f2 > 1.0f) {
                return 0.8f;
            }
            return f2;
        }

        public String toString() {
            return "channel:" + this.m + ",posId:" + this.n + ",percnet:" + this.r + ",timeout:" + this.o + ",factor:" + this.u + ",ecpmFilterThreshold:" + this.t;
        }

        public a(int i2, String str, int i3, long j2, int i4, int i5, int i6, float f2, long j3) {
            this.m = i2;
            this.n = str;
            this.o = j2;
            this.p = i4;
            this.q = i5;
            this.r = i3;
            this.s = i6;
            this.u = f2;
            this.t = j3;
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final List<a> f8035a;
        public final a b;
        public final long c;
        public final long d;
        public final int e;

        public b(List<a> list, int i, a aVar, long j, long j2) {
            this.f8035a = list;
            this.b = aVar;
            this.c = j;
            this.d = j2;
            this.e = i;
        }

        public String toString() {
            return "DispatchChannelStrategy{channelList=" + this.f8035a + ", baseChannel=" + this.b + ", unionTimeout=" + this.c + ", strategyVersion=" + this.d + ", dispatch=" + this.e + '}';
        }

        public b(List<a> list, a aVar, long j, long j2) {
            this(list, 2, aVar, j, j2);
        }
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        private final Map<Integer, g> f8036a;
        private final com.opos.mobad.r.a.c b;
        private final long c;
        private final long d;
        private final long e;
        private final String f;
        private final Map<Integer, String> g;
        private final String h;
        private final String i;
        private final m j;

        public c() {
            this(null, null, Long.MIN_VALUE, Long.MIN_VALUE, 0L, "", null, "", "", null);
        }

        public c(List<g> list, com.opos.mobad.r.a.c cVar, long j, long j2, long j3, String str, List<r> list2, String str2, String str3, m mVar) {
            this.f8036a = new HashMap();
            if (list != null && list.size() > 0) {
                for (g gVar : list) {
                    if (d.b(gVar.e)) {
                        this.f8036a.put(Integer.valueOf(gVar.e.getValue()), gVar);
                    }
                }
            }
            this.b = cVar;
            this.c = j;
            this.d = j2;
            this.e = j3;
            this.f = str;
            this.g = a(list2);
            this.h = str2;
            this.i = str3;
            this.j = mVar;
        }

        private Map<Integer, String> a(List<r> list) {
            Integer num;
            HashMap hashMap = new HashMap();
            if (list != null && list.size() > 0) {
                for (r rVar : list) {
                    if (rVar != null && !TextUtils.isEmpty(rVar.f) && (num = rVar.e) != null) {
                        hashMap.put(num, rVar.f);
                    }
                }
            }
            return hashMap;
        }

        public boolean b() {
            com.opos.cmn.an.f.a.b("DispatchController", "current:" + System.currentTimeMillis() + ", enable:" + this.d);
            return System.currentTimeMillis() >= this.d;
        }

        public boolean a() {
            com.opos.cmn.an.f.a.b("DispatchController", "current:" + System.currentTimeMillis() + ", exp:" + this.c);
            return System.currentTimeMillis() >= this.c;
        }
    }

    /* renamed from: com.opos.mobad.c.a.d$d, reason: collision with other inner class name */
    public interface InterfaceC0917d {
        void a(boolean z);
    }

    public d(com.opos.mobad.c.d dVar) {
        this.t = dVar;
    }

    private void F() {
        com.opos.cmn.an.f.a.b("DispatchController", "readStrategyFromLocal");
        this.h.a(new c.b() { // from class: com.opos.mobad.c.a.d.2
            @Override // com.opos.mobad.c.a.c.b
            public void a() {
                com.opos.cmn.an.f.a.a("DispatchController", "read strategy local fail");
            }

            @Override // com.opos.mobad.c.a.c.b
            public void a(Bundle bundle) {
                d.this.a(bundle);
            }
        });
    }

    private void G() {
        this.i = new com.opos.cmn.i.a(new a.b() { // from class: com.opos.mobad.c.a.d.3
            @Override // com.opos.cmn.i.a.b
            public void a(a.InterfaceC0869a interfaceC0869a) {
                if (d.this.n.get() || !d.this.n.compareAndSet(false, true)) {
                    d.this.b(interfaceC0869a);
                } else {
                    d.this.a(interfaceC0869a);
                }
            }
        }, 30000, 300000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String H() {
        return "https://uapi.ads.heytapmobi.com/union/strategy/v3/select";
    }

    private void I() {
        if (this.c == null || !this.k.a() || this.i == null) {
            return;
        }
        com.opos.cmn.an.f.a.b("DispatchController", com.alipay.sdk.widget.d.n);
        this.i.a();
    }

    public boolean A() {
        return (z() & 1) == 1;
    }

    public boolean B() {
        return (z() & 2) == 2;
    }

    public boolean C() {
        return (z() & 64) == 64;
    }

    public boolean D() {
        return (z() & 128) == 128;
    }

    public String E() {
        return this.k == null ? "" : this.k.i;
    }

    public int a(String str) {
        q qVar;
        q qVar2;
        Map<String, e> map = this.l.get();
        if (map == null) {
            e g = g(str);
            if (g != null && (qVar2 = g.f8037a.t) != null) {
                return qVar2.getValue();
            }
        } else {
            e eVar = map.get(str);
            if (eVar != null && (qVar = eVar.f8037a.t) != null) {
                return qVar.getValue();
            }
        }
        return q.HORIZONTAL.getValue();
    }

    public String b(int i) {
        if (a.f8034a == i) {
            return this.e;
        }
        g gVar = (g) this.k.f8036a.get(Integer.valueOf(i));
        if (gVar == null) {
            return null;
        }
        return gVar.f;
    }

    public int d() {
        return ((this.k.b == null || this.k.b.q == null) ? com.opos.mobad.r.a.c.e : this.k.b.q).intValue();
    }

    public long g() {
        if (this.k != null) {
            return this.k.e;
        }
        return 0L;
    }

    public String h() {
        return this.k != null ? this.k.f : "";
    }

    public int i() {
        if (this.k.b == null || this.k.b.n == null) {
            return 30000;
        }
        return this.k.b.n.h.intValue();
    }

    public int j() {
        return ((this.k.b == null || this.k.b.n == null || this.k.b.n.i == null) ? com.opos.mobad.r.a.a.e : this.k.b.n.i).intValue();
    }

    public int k() {
        if (this.k.b == null || this.k.b.o == null) {
            return 30000;
        }
        return this.k.b.o.h.intValue();
    }

    public int l() {
        return ((this.k.b == null || this.k.b.o == null || this.k.b.o.i == null) ? com.opos.mobad.r.a.a.e : this.k.b.o.i).intValue();
    }

    public com.opos.mobad.c.a.a m() {
        return (this.k.b == null || this.k.b.u == null) ? new com.opos.mobad.c.a.a() : new com.opos.mobad.c.a.a(this.k.b.u);
    }

    public int n() {
        if (this.k.b == null || this.k.b.i == null) {
            return 30000;
        }
        return this.k.b.i.h.intValue();
    }

    public int o() {
        return ((this.k.b == null || this.k.b.i == null || this.k.b.i.i == null) ? com.opos.mobad.r.a.a.e : this.k.b.i.i).intValue();
    }

    public int p() {
        if (this.k.b == null || this.k.b.j == null) {
            return 30000;
        }
        return this.k.b.j.h.intValue();
    }

    public int q() {
        if (this.k.b == null || this.k.b.k == null) {
            return 30000;
        }
        return this.k.b.k.h.intValue();
    }

    public int r() {
        return ((this.k.b == null || this.k.b.k == null || this.k.b.k.i == null) ? com.opos.mobad.r.a.a.e : this.k.b.k.i).intValue();
    }

    public int s() {
        if (this.k.b == null || this.k.b.l == null) {
            return 30000;
        }
        return this.k.b.l.h.intValue();
    }

    public int t() {
        return ((this.k.b == null || this.k.b.l == null || this.k.b.l.i == null) ? com.opos.mobad.r.a.a.e : this.k.b.l.i).intValue();
    }

    public int u() {
        if (this.k.b == null || this.k.b.m == null) {
            return 30000;
        }
        return this.k.b.m.h.intValue();
    }

    public int v() {
        if (this.k.j != null) {
            return this.k.j.g.intValue();
        }
        return 0;
    }

    public int w() {
        if (this.k.j != null) {
            return this.k.j.f.intValue();
        }
        return 0;
    }

    public Map<Integer, String> x() {
        if (this.k == null) {
            return null;
        }
        return this.k.g;
    }

    public String y() {
        return this.k == null ? "" : this.k.h;
    }

    public int z() {
        if (this.k == null || this.k.b == null || this.k.b.t == null) {
            return 1;
        }
        return this.k.b.t.intValue();
    }

    private e g(String str) {
        Bundle bundle = this.v;
        if (bundle != null) {
            com.opos.cmn.an.f.a.b("DispatchController", "getCacheStrategy");
            PosInfo posInfo = (PosInfo) bundle.getParcelable(str);
            if (!TextUtils.isEmpty(str) && posInfo != null) {
                try {
                    return new e(posInfo.b, v.c.a(posInfo.f8608a));
                } catch (Exception e) {
                    com.opos.cmn.an.f.a.b("DispatchController", "decode pos fail" + str, e);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x0136, code lost:
    
        if (r5 != 2) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0138, code lost:
    
        r13 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x013a, code lost:
    
        r13 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0145, code lost:
    
        if (r5.s.booleanValue() != false) goto L80;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.opos.mobad.c.a.d.b a(java.lang.String r28, boolean r29) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.c.a.d.a(java.lang.String, boolean):com.opos.mobad.c.a.d$b");
    }

    public String c(int i) {
        g gVar = (g) this.k.f8036a.get(Integer.valueOf(i));
        if (gVar == null) {
            return null;
        }
        return gVar.g;
    }

    public boolean e() {
        if (this.k.b == null || this.k.b.r == null) {
            return true;
        }
        return this.k.b.r.booleanValue();
    }

    public boolean f() {
        if (this.k.b == null || this.k.b.s == null) {
            return true;
        }
        return this.k.b.s.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final a.InterfaceC0869a interfaceC0869a) {
        com.opos.cmn.an.j.b.b(new Runnable() { // from class: com.opos.mobad.c.a.d.4
            /* JADX WARN: Finally extract failed */
            @Override // java.lang.Runnable
            public void run() {
                w wVar;
                s.a c2 = new s.a().a(d.this.e).b(d.this.f).a(Integer.valueOf(d.this.d)).b(Integer.valueOf(d.this.g)).a(Long.valueOf(d.this.o)).c(d.this.c.getPackageName());
                try {
                    i.a g = new i.a().b(com.opos.mobad.service.e.b.n().f()).c(com.opos.cmn.f.c.b()).d(com.opos.mobad.service.d.a.a().g()).e(com.opos.mobad.service.d.a.a().h()).f(com.opos.mobad.service.d.a.a().i()).a(Boolean.valueOf(com.opos.mobad.service.d.a.a().k())).b(Boolean.valueOf(com.opos.mobad.service.d.a.a().e())).g(com.opos.mobad.service.d.a.a().m());
                    a.C0965a l = com.opos.mobad.service.d.a.a().l();
                    if (l != null) {
                        g.a(l.f8685a).a((Integer) 1);
                    } else {
                        g.a("");
                    }
                    j b2 = new j.a().a(g.b()).a(new k.a().c(com.opos.cmn.an.c.c.c()).a(com.opos.cmn.an.c.d.b()).b(com.opos.cmn.an.c.d.a()).b()).b(com.opos.cmn.an.c.a.a(d.this.c)).a(com.opos.cmn.an.c.c.a()).b();
                    n b3 = new n.a().a(Boolean.valueOf(com.opos.mobad.service.e.d.a().c())).b(com.opos.mobad.service.e.d.a().b()).a(com.opos.mobad.service.e.d.a().d()).b();
                    aa b4 = new aa.a().a(Boolean.valueOf(com.opos.mobad.service.e.d.a().e())).b(com.opos.mobad.service.e.d.a().g()).a(com.opos.mobad.service.e.d.a().f()).b();
                    p b5 = new p.a().a(Integer.valueOf(com.opos.cmn.i.i.a(d.this.c))).a(com.opos.cmn.i.i.b(d.this.c)).b();
                    String b6 = d.this.t.b().b();
                    int i = -1;
                    t tVar = null;
                    if (TextUtils.isEmpty(b6)) {
                        wVar = null;
                    } else {
                        w.a a2 = new w.a().a(b6);
                        int c3 = d.this.t.b().c();
                        a2.a(c3 != -1 ? c3 != 0 ? c3 != 1 ? z.UNKNOWN_STATUS : z.VIP : z.NORMAL : z.UNKNOWN_STATUS);
                        wVar = a2.b();
                        i = c3;
                    }
                    o.a a3 = new o.a().a(com.opos.cmn.a.a.b());
                    d.b l2 = com.opos.mobad.service.e.d.a().l();
                    if (l2 != null) {
                        c2.a(new b.a().a(l2.b).a(Integer.valueOf(l2.f8700a)).b());
                    }
                    try {
                        a3.b(com.opos.cmn.an.c.b.a());
                        a3.c(com.opos.cmn.an.c.b.b());
                    } catch (Exception unused) {
                        com.opos.cmn.an.f.a.b("DispatchController", "local fail");
                    }
                    s b7 = c2.a(b2).a(b3).a(b4).a(b5).a(a3.b()).b(Long.valueOf(d.this.g())).a(wVar).c(Long.valueOf(com.opos.mobad.s.c.a(d.this.c, "adCacheTime", 0L))).b();
                    com.opos.cmn.an.f.a.a("DispatchController", "refresh request", b7);
                    HashMap hashMap = new HashMap();
                    hashMap.put("Content-Type", "application/x-protobuf");
                    hashMap.put("Route-Data", com.opos.cmn.biz.a.e.a(d.this.c));
                    d.a b8 = new d.a().a(s.c.b((com.heytap.nearx.a.a.e<s>) b7)).a(hashMap).b(d.this.H());
                    b8.a("POST");
                    com.opos.cmn.func.a.a.e a4 = com.opos.cmn.func.a.a.b.a().a(d.this.c, b8.a());
                    if (a4 != null) {
                        try {
                            if (200 == a4.f7407a) {
                                try {
                                    tVar = t.c.a(a4.c);
                                } catch (Throwable th) {
                                    com.opos.cmn.an.f.a.a("DispatchController", "decode fail", th);
                                    d.this.t.e().b(th);
                                }
                                if (tVar == null) {
                                    com.opos.cmn.an.f.a.a("DispatchController", "get dispatch parse fail");
                                    interfaceC0869a.b();
                                    a4.a();
                                    return;
                                }
                                com.opos.cmn.an.f.a.a("DispatchController", "response dispatch strategy:", tVar);
                                d.this.a(tVar);
                                d.this.j = Integer.valueOf(i);
                                com.opos.mobad.service.b.b.a().a(d.this.x(), false);
                                com.opos.mobad.service.e.a(d.this.C());
                                interfaceC0869a.a();
                                a4.a();
                                return;
                            }
                        } catch (Throwable th2) {
                            if (a4 != null) {
                                a4.a();
                            }
                            throw th2;
                        }
                    }
                    com.opos.cmn.an.f.a.a("DispatchController", "get dispatch fail code:", a4);
                    if (a4 != null) {
                        a4.a();
                    }
                } catch (Throwable th3) {
                    com.opos.cmn.an.f.a.a("", "", th3);
                }
                interfaceC0869a.b();
            }
        });
    }

    public boolean c() {
        if (this.k.b == null || this.k.b.p == null) {
            return false;
        }
        return this.k.b.p.booleanValue();
    }

    public Point d(String str) {
        v vVar;
        Map<String, e> map = this.l.get();
        e g = map == null ? g(str) : map.get(str);
        if (g == null || (vVar = g.f8037a) == null || vVar.C == null || vVar.B == null) {
            return null;
        }
        return new Point(g.f8037a.C.intValue(), g.f8037a.B.intValue());
    }

    public boolean e(String str) {
        v vVar;
        Boolean bool;
        Map<String, e> map = this.l.get();
        e g = map == null ? g(str) : map.get(str);
        if (g == null || (vVar = g.f8037a) == null || (bool = vVar.D) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public boolean f(String str) {
        v vVar;
        Boolean bool;
        Map<String, e> map = this.l.get();
        e g = map == null ? g(str) : map.get(str);
        boolean booleanValue = v.p.booleanValue();
        return (g == null || (vVar = g.f8037a) == null || (bool = vVar.E) == null) ? booleanValue : bool.booleanValue();
    }

    public boolean c(String str) {
        Boolean bool;
        Map<String, e> map = this.l.get();
        e g = map == null ? g(str) : map.get(str);
        return (g == null || (bool = g.f8037a.A) == null) ? v.l.booleanValue() : bool.booleanValue();
    }

    public String d(int i) {
        if (a.i != i && a.l != i) {
            return "";
        }
        g gVar = (g) this.k.f8036a.get(Integer.valueOf(i));
        if (gVar == null) {
            return null;
        }
        return gVar.o;
    }

    public void a() {
        com.opos.cmn.i.a aVar;
        if (this.c == null || (aVar = this.i) == null) {
            return;
        }
        aVar.a();
    }

    public boolean b() {
        return this.k.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(com.opos.mobad.r.a.e eVar) {
        return eVar == com.opos.mobad.r.a.e.TT || eVar == com.opos.mobad.r.a.e.GDT || eVar == com.opos.mobad.r.a.e.UNION || eVar == com.opos.mobad.r.a.e.MIX || eVar == com.opos.mobad.r.a.e.FB || eVar == com.opos.mobad.r.a.e.GG || eVar == com.opos.mobad.r.a.e.JD || eVar == com.opos.mobad.r.a.e.MTG || eVar == com.opos.mobad.r.a.e.PANGLE || eVar == com.opos.mobad.r.a.e.KS || eVar == com.opos.mobad.r.a.e.TOPON;
    }

    public void a(Context context, String str, String str2, int i, int i2, long j) {
        this.c = context;
        this.e = str;
        this.f = str2;
        this.d = i;
        this.g = i2;
        this.o = j;
        this.h = new com.opos.mobad.c.a.c(context, str, str2);
        G();
        this.i.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Bundle bundle) {
        com.opos.cmn.an.f.a.a("DispatchController", "read local strategy size:" + bundle.size());
        this.v = bundle;
        HashMap hashMap = new HashMap();
        for (String str : bundle.keySet()) {
            PosInfo posInfo = (PosInfo) bundle.getParcelable(str);
            try {
                hashMap.put(str, new e(posInfo.b, v.c.a(posInfo.f8608a)));
            } catch (Exception e) {
                com.opos.cmn.an.f.a.b("DispatchController", "decode local fail", e);
            }
        }
        com.opos.cmn.an.f.a.b("DispatchController", "decode local strategy size:" + hashMap.size());
        if (uj0.OooO00o(this.l, null, hashMap)) {
            com.opos.cmn.an.f.a.b("DispatchController", "local strategy size:" + hashMap.size());
            InterfaceC0917d interfaceC0917d = this.m;
            if (interfaceC0917d != null) {
                interfaceC0917d.a(true);
            }
        }
        this.v = null;
    }

    public boolean b(String str) {
        Boolean bool;
        Map<String, e> map = this.l.get();
        e g = map == null ? g(str) : map.get(str);
        return (g == null || (bool = g.f8037a.z) == null) ? v.k.booleanValue() : bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final a.InterfaceC0869a interfaceC0869a) {
        com.opos.cmn.an.f.a.a("DispatchController", "init from local");
        this.h.a(new c.a() { // from class: com.opos.mobad.c.a.d.1
            @Override // com.opos.mobad.c.a.c.a
            public void a() {
                com.opos.cmn.an.f.a.a("DispatchController", "read app info local fail");
                interfaceC0869a.b();
                d.this.a();
            }

            @Override // com.opos.mobad.c.a.c.a
            public void a(u uVar, long j) {
                com.opos.cmn.an.f.a.a("DispatchController", "read app info local succ:", uVar);
                Long l = uVar.j;
                d.this.a(uVar.f, uVar.i, j, uVar.h.longValue(), l != null ? l.longValue() : 0L, uVar.k, uVar.l, uVar.m, uVar.n, uVar.o);
                com.opos.mobad.service.b.b.a().a(d.this.x(), true);
                com.opos.mobad.service.e.a(d.this.C());
                if (d.this.k != null && d.this.k.a()) {
                    d.this.b(interfaceC0869a);
                } else {
                    com.opos.cmn.an.f.a.a("DispatchController", "do not need to refresh");
                    interfaceC0869a.b();
                }
            }
        });
        F();
    }

    public void a(InterfaceC0917d interfaceC0917d) {
        this.m = interfaceC0917d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(t tVar) throws JSONException {
        if (tVar.f.intValue() != 0) {
            com.opos.cmn.an.f.a.b("DispatchController", "response fail ret:" + tVar.f + ",msg:" + tVar.g);
            return;
        }
        u uVar = tVar.h;
        if (uVar == null) {
            com.opos.cmn.an.f.a.b("DispatchController", "response data null");
            return;
        }
        Long l = uVar.j;
        long longValue = l != null ? l.longValue() : 0L;
        HashMap hashMap = new HashMap();
        for (v vVar : uVar.g) {
            hashMap.put(vVar.q, new e(longValue, vVar));
        }
        this.h.a(uVar, tVar.i.longValue());
        this.k = new c(uVar.f, uVar.i, tVar.i.longValue(), uVar.h.longValue(), longValue, uVar.k, uVar.l, uVar.m, uVar.n, uVar.o);
        a(hashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<g> list, com.opos.mobad.r.a.c cVar, long j, long j2, long j3, String str, List<r> list2, String str2, String str3, m mVar) {
        this.k = new c(list, cVar, j, j2, j3, str, list2, str2, str3, mVar);
        InterfaceC0917d interfaceC0917d = this.m;
        if (interfaceC0917d != null) {
            interfaceC0917d.a(true);
        }
    }

    private void a(Map<String, e> map) {
        com.opos.cmn.an.f.a.b("DispatchController", "refresh strategy size:" + map.size());
        this.l.set(map);
        InterfaceC0917d interfaceC0917d = this.m;
        if (interfaceC0917d != null) {
            interfaceC0917d.a(false);
        }
    }

    public boolean a(int i) {
        boolean a2 = i == a.b ? this.t.c().a() : i == a.d ? this.t.c().b() : i == a.f ? this.t.c().d() : i == a.g ? this.t.c().e() : i == a.i ? this.t.c().f() : i == a.h ? this.t.c().g() : i == a.j ? this.t.c().h() : i == 1001 ? this.t.c().i() : i == a.k ? this.t.c().j() : i == a.l ? this.t.c().k() : true;
        com.opos.cmn.an.f.a.b("DispatchController", "check enable:" + i + "," + a2);
        return a2;
    }
}
