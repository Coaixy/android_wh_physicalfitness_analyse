package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.amap.api.col.p0003nsl.nw;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.HttpUrl;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class nc {

    /* renamed from: a, reason: collision with root package name */
    private Context f3002a;
    private mr b;
    private boolean c = true;
    private boolean d = false;
    private boolean e = true;
    private boolean f = false;
    private List<String> g = new ArrayList();
    private ne h = new ne((byte) 0);
    private ne i = new ne();
    private nw.a j = new nw.a() { // from class: com.amap.api.col.3nsl.nc.1
        @Override // com.amap.api.col.3nsl.nw.a
        public final void a(int i) {
            if (i > 0 && nc.a(nc.this) != null) {
                ((nd) nc.this.d().f).a(i);
                nc.a(nc.this, "error", String.valueOf(((nd) nc.this.d().f).b()));
                nc.a(nc.this).postDelayed(new Runnable() { // from class: com.amap.api.col.3nsl.nc.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        nc.this.c(false);
                    }
                }, 660000L);
            }
        }
    };
    private nw.a k = new nw.a() { // from class: com.amap.api.col.3nsl.nc.2
        @Override // com.amap.api.col.3nsl.nw.a
        public final void a(int i) {
            if (i <= 0) {
                return;
            }
            ((nd) nc.this.f().f).a(i);
            nc.a(nc.this, "info", String.valueOf(((nd) nc.this.f().f).b()));
            if (nc.a(nc.this) == null) {
                return;
            }
            nc.a(nc.this).postDelayed(new Runnable() { // from class: com.amap.api.col.3nsl.nc.2.1
                @Override // java.lang.Runnable
                public final void run() {
                    nc.this.d(false);
                }
            }, 660000L);
        }
    };
    private Handler l = null;
    private pe m = null;
    private pe n = null;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public static Map<String, nc> f3007a = new HashMap();
    }

    private nc(mr mrVar) {
        this.b = mrVar;
    }

    public static nc a(mr mrVar) {
        if (mrVar == null || TextUtils.isEmpty(mrVar.a())) {
            return null;
        }
        if (a.f3007a.get(mrVar.a()) == null) {
            a.f3007a.put(mrVar.a(), new nc(mrVar));
        }
        return a.f3007a.get(mrVar.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public pe f() {
        pe peVar = this.m;
        if (peVar != null) {
            return peVar;
        }
        g();
        return this.m;
    }

    private pe g() {
        if (this.f3002a == null) {
            return null;
        }
        pe peVar = new pe();
        this.m = peVar;
        peVar.f3086a = h();
        pe peVar2 = this.m;
        peVar2.b = 512000000L;
        peVar2.d = 12500;
        peVar2.c = "1";
        peVar2.h = -1;
        peVar2.i = "inlkey";
        long a2 = a("info");
        this.m.f = new nd(this.f, new pz(this.f3002a, this.d), a2, 30000000);
        pe peVar3 = this.m;
        peVar3.g = null;
        return peVar3;
    }

    private String h() {
        Context context = this.f3002a;
        if (context == null) {
            return null;
        }
        return a(context, "CAF9B6B99962BF5C2264824231D7A40C", this.b);
    }

    private String i() {
        Context context = this.f3002a;
        if (context == null) {
            return null;
        }
        return a(context, "CB5E100E5A9A3E7F6D1FD97512215282", this.b);
    }

    private boolean c() {
        return this.f3002a != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(boolean z) {
        pe c = c(nb.f3001a);
        if (z) {
            ((nd) c.f).a(z);
        }
        Context context = this.f3002a;
        if (context == null) {
            return;
        }
        nw.a(context, c, this.k);
    }

    private pe e() {
        if (this.f3002a == null) {
            return null;
        }
        pe peVar = new pe();
        this.n = peVar;
        peVar.f3086a = i();
        pe peVar2 = this.n;
        peVar2.b = 512000000L;
        peVar2.d = 12500;
        peVar2.c = "1";
        peVar2.h = -1;
        peVar2.i = "elkey";
        long a2 = a("error");
        this.n.f = new nd(true, new pz(this.f3002a, this.d), a2, 10000000);
        pe peVar3 = this.n;
        peVar3.g = null;
        return peVar3;
    }

    public final void b() {
        a();
        this.f3002a = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(boolean z) {
        pe c = c(nb.b);
        if (z) {
            ((nd) c.f).a(z);
        }
        Context context = this.f3002a;
        if (context == null) {
            return;
        }
        nw.a(context, c, this.j);
    }

    private ne b(int i) {
        if (i == nb.b) {
            return this.i;
        }
        return this.h;
    }

    public final void a(Context context) {
        this.f3002a = context.getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public pe d() {
        pe peVar = this.n;
        if (peVar != null) {
            return peVar;
        }
        e();
        return this.n;
    }

    public final void a(Context context, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f3002a = context.getApplicationContext();
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = z4;
        this.g = null;
    }

    private void b(boolean z) {
        c(z);
        d(z);
    }

    private pe c(int i) {
        if (i == nb.b) {
            if (this.n == null) {
                this.n = d();
            }
            return this.n;
        }
        if (this.m == null) {
            this.m = f();
        }
        return this.m;
    }

    public final void a(boolean z, boolean z2, boolean z3, boolean z4, List<String> list) {
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = z4;
        this.g = list;
        e();
        g();
    }

    public final void a(boolean z) {
        if (c()) {
            b(z);
        }
    }

    public final void a(nb nbVar) {
        if (c() && this.c && nb.a(nbVar) && nbVar != null) {
            List<String> list = this.g;
            if (list != null && list.size() != 0) {
                for (int i = 0; i < this.g.size(); i++) {
                    if (!TextUtils.isEmpty(this.g.get(i)) && nbVar.b().contains(this.g.get(i))) {
                        return;
                    }
                }
            }
            if (this.e || nbVar.a() != nb.f3001a) {
                ne b = b(nbVar.a());
                if (b.a(nbVar.b())) {
                    String a2 = nb.a(b.a());
                    if (this.f3002a == null || TextUtils.isEmpty(a2) || HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(a2)) {
                        return;
                    }
                    nw.a(this.f3002a, this.b, nbVar.c(), c(nbVar.a()), a2);
                    b(false);
                    b.b();
                }
                b.a(nbVar);
            }
        }
    }

    public final void a() {
        if (c()) {
            a(nb.b);
            a(nb.f3001a);
        }
    }

    private void a(int i) {
        Context context;
        ne b = b(i);
        String a2 = nb.a(b.a());
        if (TextUtils.isEmpty(a2) || HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(a2) || (context = this.f3002a) == null) {
            return;
        }
        nw.a(context, this.b, nb.a(i), c(i), a2);
        b.b();
    }

    private long a(String str) {
        try {
            String format = new SimpleDateFormat("yyyyMMdd").format(new Date());
            return Long.parseLong(nf.a(this.b).a(this.f3002a, "", "", format + str));
        } catch (Throwable unused) {
            return 0L;
        }
    }

    private static String a(Context context, String str, mr mrVar) {
        String b;
        if (context == null) {
            return null;
        }
        if (mrVar != null) {
            try {
                if (!TextUtils.isEmpty(mrVar.a())) {
                    b = mn.b(mrVar.a());
                    StringBuilder sb = new StringBuilder();
                    sb.append(context.getFilesDir().getAbsolutePath());
                    String str2 = File.separator;
                    sb.append(str2);
                    sb.append("EBDEC84EF205FEA2DF0719DEB822869E");
                    sb.append(str2);
                    sb.append(str);
                    sb.append(str2);
                    sb.append(b);
                    return sb.toString();
                }
            } catch (Throwable unused) {
                return null;
            }
        }
        b = "a";
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.getFilesDir().getAbsolutePath());
        String str22 = File.separator;
        sb2.append(str22);
        sb2.append("EBDEC84EF205FEA2DF0719DEB822869E");
        sb2.append(str22);
        sb2.append(str);
        sb2.append(str22);
        sb2.append(b);
        return sb2.toString();
    }

    public static /* synthetic */ Handler a(nc ncVar) {
        Context context = ncVar.f3002a;
        if (context == null || context == null) {
            return null;
        }
        if (ncVar.l == null) {
            ncVar.l = new Handler(ncVar.f3002a.getMainLooper());
        }
        return ncVar.l;
    }

    public static /* synthetic */ void a(nc ncVar, String str, String str2) {
        try {
            String format = new SimpleDateFormat("yyyyMMdd").format(new Date());
            nf.a(ncVar.b).a(ncVar.f3002a, "", "", format + str, str2);
        } catch (Throwable unused) {
        }
    }
}
