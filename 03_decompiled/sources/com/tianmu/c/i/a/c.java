package com.tianmu.c.i.a;

import android.text.TextUtils;
import com.tianmu.biz.utils.n;
import com.tianmu.c.h.e.g;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c implements com.tianmu.c.i.c.a {

    /* renamed from: a, reason: collision with root package name */
    private final String f10647a;
    private final String b;
    private String c;
    private String d;
    private final String e;
    private String h;
    protected String j;
    private Map<String, com.tianmu.c.i.b.c> g = new HashMap();
    private long k = 0;
    private long l = 0;
    private boolean m = false;
    private long n = 0;
    private long o = 1000;
    private int i = -2;
    private com.tianmu.c.i.b.b f = new com.tianmu.c.i.b.b(this);

    public class a implements g<com.tianmu.c.h.d.b> {

        /* renamed from: a, reason: collision with root package name */
        final String f10648a;
        final c b;

        public a(c cVar, String str) {
            this.b = cVar;
            this.f10648a = str;
        }

        @Override // com.tianmu.c.h.e.g
        public void a() {
            this.b.f.a(this.f10648a, 0L);
        }

        @Override // com.tianmu.c.h.e.g
        public void a(com.tianmu.c.h.d.b bVar) {
            this.b.f.a(this.f10648a, bVar.l());
        }
    }

    public c(String str, String str2, String str3, String str4, String str5) {
        this.h = str;
        this.f10647a = str2;
        this.c = str3;
        this.b = str4;
        this.e = str5;
    }

    public String b() {
        return this.j;
    }

    public long c() {
        return this.l;
    }

    public String d() {
        return this.h;
    }

    public String e() {
        return this.f10647a;
    }

    public String f() {
        return this.d;
    }

    public com.tianmu.c.i.b.c g() {
        Map<String, com.tianmu.c.i.b.c> map;
        String str = this.j;
        if (str == null || (map = this.g) == null) {
            return null;
        }
        return map.get(str);
    }

    public long h() {
        return this.k;
    }

    public int i() {
        return this.i;
    }

    public void j() {
        a(4);
    }

    public void k() {
        a(0);
        List<String> a2 = com.tianmu.c.i.d.a.b().a();
        if (TextUtils.isEmpty(this.j) || a2.contains(this.j)) {
            return;
        }
        a2.add(this.j);
        com.tianmu.c.i.b.c g = g();
        if (g != null) {
            g.e();
        }
    }

    public void l() {
        this.i = -1;
        n.a(a(this.b, ".tianmu.action.download.failed"), this.j, this.c);
        Map<String, com.tianmu.c.i.b.c> map = this.g;
        if (map == null || map.size() <= 0) {
            return;
        }
        try {
            Iterator<Map.Entry<String, com.tianmu.c.i.b.c>> it = this.g.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().a();
            }
            this.g.clear();
            this.f = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void m() {
        com.tianmu.c.i.b.c g = g();
        if (g != null) {
            g.c();
        }
        com.tianmu.biz.utils.g.a(d(), false);
    }

    private void d(String str) {
        this.j = str;
        Map<String, com.tianmu.c.i.b.c> map = this.g;
        if (map == null || str == null || map.get(str) != null) {
            return;
        }
        this.g.put(str, new com.tianmu.c.i.b.c(str));
    }

    private void e(String str) {
        com.tianmu.c.i.b.b bVar = this.f;
        if (bVar != null) {
            bVar.a(str);
        } else {
            a(-1);
        }
    }

    public String a() {
        return this.c;
    }

    public void b(long j) {
        this.k = j;
    }

    public void c(String str) {
        if (com.tianmu.biz.utils.g.a(!TextUtils.isEmpty(f()) ? f() : a(), str)) {
            com.tianmu.c.i.b.c g = g();
            if (g != null) {
                g.b();
            }
            a(3);
            return;
        }
        int i = this.i;
        if (3 == i || 1 == i) {
            a(-2);
            a("", true, this.j, true);
        }
    }

    private static String a(String str, String str2) {
        return str + str2;
    }

    public void b(String str) {
        this.d = str;
        a(1);
        com.tianmu.c.i.b.c g = g();
        if (g != null) {
            g.d();
        }
    }

    private void a(int i) {
        String str;
        String str2;
        String str3;
        String str4;
        this.i = i;
        if (i == -1) {
            str = this.b;
            str2 = ".tianmu.action.download.failed";
        } else {
            if (i != 0) {
                if (i == 1) {
                    File a2 = com.tianmu.biz.utils.g.a(d());
                    if (a2 == null) {
                        return;
                    }
                    if (!a2.exists()) {
                        a(-1);
                        return;
                    } else {
                        str3 = this.b;
                        str4 = ".tianmu.action.download.success";
                    }
                } else {
                    if (i == 2) {
                        n.a(a(this.b, ".tianmu.action.download.installed"), this.j, this.c, this.d);
                        if (this.m) {
                            c(this.e);
                            return;
                        }
                        return;
                    }
                    if (i == 3) {
                        str3 = this.b;
                        str4 = ".tianmu.action.download.opened";
                    } else {
                        if (i != 4) {
                            return;
                        }
                        str = this.b;
                        str2 = ".tianmu.action.download.pause";
                    }
                }
                n.a(a(str3, str4), this.j, this.c, this.d);
                return;
            }
            str = this.b;
            str2 = ".tianmu.action.download.loading";
        }
        n.a(a(str, str2), this.j, this.c);
    }

    public static void b(String str, String str2, String str3) {
        n.a(a(str, ".tianmu.action.download.failed"), str2, str3);
    }

    public void a(long j) {
        this.l = j;
    }

    public void a(long j, long j2) {
        if (System.currentTimeMillis() - this.n > this.o) {
            n.a(a(this.b, ".tianmu.action.download.progress.update"), j, j2, this.j, this.c);
            this.n = System.currentTimeMillis();
        }
        if (j >= j2) {
            n.a(a(this.b, ".tianmu.action.download.progress.update"), j, j2, this.j, this.c);
        }
    }

    public void a(String str) {
        if (this.f != null) {
            com.tianmu.c.h.f.a.a().a(new a(this, str), this.c);
        } else {
            a(-1);
        }
    }

    public static void a(String str, String str2, String str3) {
        n.a(a(str, ".tianmu.action.download.stop"), str2, str3);
    }

    public void a(String str, boolean z, String str2) {
        e(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0069, code lost:
    
        if (r7 != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006b, code lost:
    
        c(r3.e);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0070, code lost:
    
        com.tianmu.biz.utils.n.a(a(r3.b, ".tianmu.action.download.installed"), r3.j, r3.c, r3.d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0082, code lost:
    
        if (r7 != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0091, code lost:
    
        if (r5 != false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0093, code lost:
    
        a(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0097, code lost:
    
        r4 = a(r3.b, ".tianmu.action.download.idel");
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ac, code lost:
    
        if (r5 != false) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.lang.String r4, boolean r5, java.lang.String r6, boolean r7) {
        /*
            r3 = this;
            r3.d(r6)
            r3.m = r7
            int r6 = r3.i()
            r0 = 3
            r1 = 2
            if (r1 == r6) goto L26
            int r6 = r3.i()
            if (r0 == r6) goto L26
            java.lang.String r6 = r3.c
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            if (r6 != 0) goto L26
            java.lang.String r6 = r3.c
            android.content.Intent r6 = com.tianmu.biz.utils.g.c(r6)
            if (r6 == 0) goto L26
            r3.a(r1)
        L26:
            int r6 = r3.i()
            r2 = 1
            if (r2 != r6) goto L5b
            if (r5 == 0) goto L4b
            java.lang.String r4 = r3.h
            java.io.File r4 = com.tianmu.biz.utils.g.a(r4)
            if (r4 == 0) goto L42
            boolean r4 = r4.exists()
            if (r4 != 0) goto L3e
            goto L42
        L3e:
            r3.m()
            goto L4b
        L42:
            java.lang.String r4 = "文件不存在或已被删除"
            com.tianmu.biz.utils.d1.a(r4)
            r3.l()
        L4b:
            java.lang.String r4 = r3.b
            java.lang.String r5 = ".tianmu.action.download.success"
            java.lang.String r4 = a(r4, r5)
        L53:
            java.lang.String r5 = r3.j
            java.lang.String r6 = r3.c
            com.tianmu.biz.utils.n.a(r4, r5, r6)
            goto Laf
        L5b:
            java.lang.String r2 = ".tianmu.action.download.installed"
            if (r1 != r6) goto L80
            java.lang.String r1 = r3.a()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L80
            if (r7 == 0) goto L70
        L6b:
            java.lang.String r4 = r3.e
            r3.c(r4)
        L70:
            java.lang.String r4 = r3.b
            java.lang.String r4 = a(r4, r2)
            java.lang.String r5 = r3.j
            java.lang.String r6 = r3.c
            java.lang.String r7 = r3.d
            com.tianmu.biz.utils.n.a(r4, r5, r6, r7)
            goto Laf
        L80:
            if (r0 != r6) goto L85
            if (r7 == 0) goto L70
            goto L6b
        L85:
            r7 = -1
            if (r7 != r6) goto L8c
            r3.l()
            goto Laf
        L8c:
            r7 = -2
            java.lang.String r0 = ".tianmu.action.download.idel"
            if (r7 != r6) goto L9e
            if (r5 == 0) goto L97
        L93:
            r3.a(r4)
            goto Laf
        L97:
            java.lang.String r4 = r3.b
            java.lang.String r4 = a(r4, r0)
            goto L53
        L9e:
            if (r6 != 0) goto La9
            if (r5 == 0) goto Laf
            java.lang.String r4 = "下载中..."
            com.tianmu.biz.utils.f0.c(r4)
            goto Laf
        La9:
            r7 = 4
            if (r7 != r6) goto Laf
            if (r5 == 0) goto L97
            goto L93
        Laf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.c.i.a.c.a(java.lang.String, boolean, java.lang.String, boolean):void");
    }
}
