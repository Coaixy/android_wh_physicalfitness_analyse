package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.amap.api.col.p0003nsl.bz;
import com.amap.api.col.p0003nsl.mo;
import com.amap.api.col.p0003nsl.ov;
import com.amap.api.maps.AMapException;
import com.amap.api.maps.MapsInitializer;
import java.io.File;
import java.io.IOException;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class bt implements ov.a {

    /* renamed from: a, reason: collision with root package name */
    bu f2495a;
    long d;
    bo f;
    a h;
    private Context i;
    private bz j;
    private String k;
    private pc l;
    private bp m;
    long b = 0;
    long c = 0;
    boolean e = true;
    long g = 0;
    private boolean n = false;

    public interface a {
        void c();
    }

    public static class b extends dc {

        /* renamed from: a, reason: collision with root package name */
        private final String f2496a;

        public b(String str) {
            this.f2496a = str;
        }

        @Override // com.amap.api.col.p0003nsl.pa
        public final String getIPV6URL() {
            return getURL();
        }

        @Override // com.amap.api.col.p0003nsl.pa
        public final Map<String, String> getRequestHead() {
            return null;
        }

        @Override // com.amap.api.col.p0003nsl.pa
        public final String getURL() {
            return this.f2496a;
        }

        @Override // com.amap.api.col.p0003nsl.pa
        public final boolean isSupportIPV6() {
            return false;
        }
    }

    public bt(bu buVar, String str, Context context, bz bzVar) throws IOException {
        this.f2495a = null;
        this.f = bo.a(context.getApplicationContext());
        this.f2495a = buVar;
        this.i = context;
        this.k = str;
        this.j = bzVar;
        d();
    }

    private void c() throws IOException {
        ca caVar = new ca(this.k);
        caVar.setConnectionTimeout(30000);
        caVar.setSoTimeout(30000);
        this.l = new pc(caVar, this.b, this.c, MapsInitializer.getProtocol() == 2);
        this.m = new bp(this.f2495a.b() + File.separator + this.f2495a.c(), this.b);
    }

    private void d() {
        File file = new File(this.f2495a.b() + this.f2495a.c());
        if (!file.exists()) {
            this.b = 0L;
            this.c = 0L;
            return;
        }
        this.e = false;
        this.b = file.length();
        try {
            long g = g();
            this.d = g;
            this.c = g;
        } catch (IOException unused) {
            bz bzVar = this.j;
            if (bzVar != null) {
                bzVar.a(bz.a.file_io_exception);
            }
        }
    }

    private boolean e() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f2495a.b());
        sb.append(File.separator);
        sb.append(this.f2495a.c());
        return new File(sb.toString()).length() >= 10;
    }

    private void f() throws AMapException {
        if (mg.f2957a != 1) {
            for (int i = 0; i < 3; i++) {
                try {
                    mg.a(this.i, dy.a(), "", (Map<String, String>) null);
                } catch (Throwable th) {
                    nv.c(th, "SiteFileFetch", "authOffLineDownLoad");
                    th.printStackTrace();
                }
                if (mg.f2957a == 1) {
                    return;
                }
            }
        }
    }

    private long g() throws IOException {
        Map<String, String> map;
        if (mo.a(this.i, dy.a()).f2985a != mo.c.SuccessCode) {
            return -1L;
        }
        String a2 = this.f2495a.a();
        try {
            oz.b();
            map = oz.d((pa) new b(a2), MapsInitializer.getProtocol() == 2);
        } catch (me e) {
            e.printStackTrace();
            map = null;
        }
        int i = -1;
        if (map != null) {
            for (String str : map.keySet()) {
                if ("Content-Length".equalsIgnoreCase(str)) {
                    i = Integer.parseInt(map.get(str));
                }
            }
        }
        return i;
    }

    private void h() {
        long currentTimeMillis = System.currentTimeMillis();
        if (this.f2495a == null || currentTimeMillis - this.g <= 500) {
            return;
        }
        i();
        this.g = currentTimeMillis;
        a(this.b);
    }

    private void i() {
        this.f.a(this.f2495a.e(), this.f2495a.d(), this.d, this.b, this.c);
    }

    public final void a() {
        try {
            if (!dy.d(this.i)) {
                bz bzVar = this.j;
                if (bzVar != null) {
                    bzVar.a(bz.a.network_exception);
                    return;
                }
                return;
            }
            f();
            if (mg.f2957a != 1) {
                bz bzVar2 = this.j;
                if (bzVar2 != null) {
                    bzVar2.a(bz.a.amap_exception);
                    return;
                }
                return;
            }
            if (!e()) {
                this.e = true;
            }
            if (this.e) {
                long g = g();
                this.d = g;
                if (g != -1 && g != -2) {
                    this.c = g;
                }
                this.b = 0L;
            }
            bz bzVar3 = this.j;
            if (bzVar3 != null) {
                bzVar3.m();
            }
            if (this.b >= this.c) {
                onFinish();
            } else {
                c();
                this.l.a(this);
            }
        } catch (AMapException e) {
            nv.c(e, "SiteFileFetch", "download");
            bz bzVar4 = this.j;
            if (bzVar4 != null) {
                bzVar4.a(bz.a.amap_exception);
            }
        } catch (IOException unused) {
            bz bzVar5 = this.j;
            if (bzVar5 != null) {
                bzVar5.a(bz.a.file_io_exception);
            }
        }
    }

    public final void b() {
        pc pcVar = this.l;
        if (pcVar != null) {
            pcVar.a();
        }
    }

    @Override // com.amap.api.col.3nsl.ov.a
    public final void onDownload(byte[] bArr, long j) {
        try {
            this.m.a(bArr);
            this.b = j;
            h();
        } catch (IOException e) {
            e.printStackTrace();
            nv.c(e, "fileAccessI", "fileAccessI.write(byte[] data)");
            bz bzVar = this.j;
            if (bzVar != null) {
                bzVar.a(bz.a.file_io_exception);
            }
            pc pcVar = this.l;
            if (pcVar != null) {
                pcVar.a();
            }
        }
    }

    @Override // com.amap.api.col.3nsl.ov.a
    public final void onException(Throwable th) {
        bp bpVar;
        this.n = true;
        b();
        bz bzVar = this.j;
        if (bzVar != null) {
            bzVar.a(bz.a.network_exception);
        }
        if ((th instanceof IOException) || (bpVar = this.m) == null) {
            return;
        }
        bpVar.a();
    }

    @Override // com.amap.api.col.3nsl.ov.a
    public final void onFinish() {
        h();
        bz bzVar = this.j;
        if (bzVar != null) {
            bzVar.n();
        }
        bp bpVar = this.m;
        if (bpVar != null) {
            bpVar.a();
        }
        a aVar = this.h;
        if (aVar != null) {
            aVar.c();
        }
    }

    @Override // com.amap.api.col.3nsl.ov.a
    public final void onStop() {
        if (this.n) {
            return;
        }
        bz bzVar = this.j;
        if (bzVar != null) {
            bzVar.o();
        }
        i();
    }

    private void a(long j) {
        bz bzVar;
        long j2 = this.d;
        if (j2 <= 0 || (bzVar = this.j) == null) {
            return;
        }
        bzVar.a(j2, j);
        this.g = System.currentTimeMillis();
    }

    public final void a(a aVar) {
        this.h = aVar;
    }
}
