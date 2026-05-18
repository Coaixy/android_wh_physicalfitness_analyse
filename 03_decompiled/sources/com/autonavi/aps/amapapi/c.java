package com.autonavi.aps.amapapi;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.wifi.WifiInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.core.view.MotionEventCompat;
import com.amap.api.col.p0003nsl.mf;
import com.amap.api.col.p0003nsl.mj;
import com.amap.api.col.p0003nsl.mk;
import com.amap.api.col.p0003nsl.ms;
import com.amap.api.col.p0003nsl.nt;
import com.amap.api.col.p0003nsl.nv;
import com.amap.api.col.p0003nsl.oj;
import com.amap.api.col.p0003nsl.oq;
import com.amap.api.col.p0003nsl.ot;
import com.amap.api.col.p0003nsl.pb;
import com.amap.api.col.p0003nsl.pe;
import com.amap.api.col.p0003nsl.pf;
import com.amap.api.col.p0003nsl.pl;
import com.amap.api.col.p0003nsl.pv;
import com.amap.api.col.p0003nsl.px;
import com.amap.api.col.p0003nsl.qc;
import com.amap.api.col.p0003nsl.qd;
import com.amap.api.col.p0003nsl.ql;
import com.amap.api.col.p0003nsl.qn;
import com.amap.api.col.p0003nsl.rh;
import com.amap.api.col.p0003nsl.rk;
import com.amap.api.col.p0003nsl.rq;
import com.amap.api.col.p0003nsl.rr;
import com.amap.api.col.p0003nsl.rv;
import com.amap.api.col.p0003nsl.rw;
import com.amap.api.col.p0003nsl.rx;
import com.autonavi.aps.amapapi.restruct.e;
import com.autonavi.aps.amapapi.restruct.h;
import com.autonavi.aps.amapapi.restruct.k;
import com.autonavi.aps.amapapi.utils.j;
import com.kuaishou.weapon.p0.t;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.KeyGenerator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class c implements rx {
    private static long k;

    /* renamed from: a, reason: collision with root package name */
    Context f3459a;
    rh d;
    pe e;
    private Handler g;
    private LocationManager h;
    private a i;
    private ArrayList<qn> f = new ArrayList<>();
    k b = null;
    e c = null;
    private volatile boolean j = false;

    public static class a implements LocationListener {

        /* renamed from: a, reason: collision with root package name */
        private c f3461a;

        public a(c cVar) {
            this.f3461a = cVar;
        }

        public final void a(c cVar) {
            this.f3461a = cVar;
        }

        @Override // android.location.LocationListener
        public final void onLocationChanged(Location location) {
            try {
                c cVar = this.f3461a;
                if (cVar != null) {
                    cVar.a(location);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderDisabled(String str) {
        }

        @Override // android.location.LocationListener
        public final void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public final void onStatusChanged(String str, int i, Bundle bundle) {
        }

        public final void a() {
            this.f3461a = null;
        }
    }

    public c(Context context) {
        this.f3459a = null;
        this.f3459a = context;
        pe peVar = new pe();
        this.e = peVar;
        pl.a(this.f3459a, peVar, nt.k, 100, 1024000, "0");
        pe peVar2 = this.e;
        int i = com.autonavi.aps.amapapi.utils.a.g;
        boolean z = com.autonavi.aps.amapapi.utils.a.e;
        int i2 = com.autonavi.aps.amapapi.utils.a.f;
        peVar2.f = new px(context, i, "kKey", new pv(context, z, i2, i2 * 10, "carrierLocKey"));
        this.e.e = new oj();
    }

    public static /* synthetic */ byte[] f() {
        return a(128);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        try {
            com.autonavi.aps.amapapi.utils.d.a();
            if (j.m(this.f3459a)) {
                com.autonavi.aps.amapapi.utils.d.a();
                return;
            }
            ArrayList<qn> arrayList = this.f;
            if (arrayList != null && arrayList.size() != 0) {
                ArrayList arrayList2 = new ArrayList();
                synchronized (this.f) {
                    arrayList2.addAll(this.f);
                    this.f.clear();
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] a2 = a(256);
                if (a2 == null) {
                    return;
                }
                byteArrayOutputStream.write(c(a2.length));
                byteArrayOutputStream.write(a2);
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    qn qnVar = (qn) it.next();
                    byte[] b2 = qnVar.b();
                    if (b2.length >= 10 && b2.length <= 65535) {
                        byte[] b3 = mk.b(a2, b2, ms.c());
                        byteArrayOutputStream.write(c(b3.length));
                        byteArrayOutputStream.write(b3);
                        byteArrayOutputStream.write(b(qnVar.a()));
                    }
                }
                pf.a(Long.toString(System.currentTimeMillis()), byteArrayOutputStream.toByteArray(), this.e);
            }
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "clm", "wtD");
        }
    }

    public final void d() {
        try {
            if (j.m(this.f3459a)) {
                com.autonavi.aps.amapapi.utils.d.a();
            } else {
                if (System.currentTimeMillis() - k < 60000) {
                    return;
                }
                qc.a().b(new b(2));
            }
        } catch (Throwable unused) {
        }
    }

    public final void e() {
        try {
            qc.a().b(new b(3));
        } catch (Throwable unused) {
        }
    }

    public class b extends qd {
        private int b;
        private Location c;

        public b(int i) {
            this.b = i;
        }

        private void a() {
            try {
                com.autonavi.aps.amapapi.utils.d.a();
                if (this.c != null && c.this.j) {
                    if (j.m(c.this.f3459a)) {
                        com.autonavi.aps.amapapi.utils.d.a();
                        return;
                    }
                    Bundle extras = this.c.getExtras();
                    int i = extras != null ? extras.getInt("satellites") : 0;
                    if (j.a(this.c, i)) {
                        return;
                    }
                    k kVar = c.this.b;
                    if (kVar != null && !kVar.s) {
                        kVar.f();
                    }
                    ArrayList<rr> a2 = c.this.b.a();
                    List<rk> a3 = c.this.c.a();
                    ql.a aVar = new ql.a();
                    rq rqVar = new rq();
                    rqVar.i = this.c.getAccuracy();
                    rqVar.f = this.c.getAltitude();
                    rqVar.d = this.c.getLatitude();
                    rqVar.h = this.c.getBearing();
                    rqVar.e = this.c.getLongitude();
                    rqVar.j = this.c.isFromMockProvider();
                    rqVar.f3128a = this.c.getProvider();
                    rqVar.g = this.c.getSpeed();
                    rqVar.l = (byte) i;
                    rqVar.b = System.currentTimeMillis();
                    rqVar.c = this.c.getTime();
                    rqVar.k = this.c.getTime();
                    aVar.f3116a = rqVar;
                    aVar.b = a2;
                    WifiInfo c = c.this.b.c();
                    if (c != null) {
                        aVar.c = rr.a(h.a(c));
                    }
                    aVar.d = k.z;
                    aVar.f = this.c.getTime();
                    aVar.g = (byte) mj.i(c.this.f3459a);
                    aVar.h = mj.n(c.this.f3459a);
                    aVar.e = c.this.b.l();
                    aVar.j = j.a(c.this.f3459a);
                    aVar.i = a3;
                    qn a4 = rh.a(aVar);
                    if (a4 == null) {
                        return;
                    }
                    synchronized (c.this.f) {
                        try {
                            c.this.f.add(a4);
                            if (c.this.f.size() >= 5) {
                                c.this.e();
                            }
                        } finally {
                        }
                    }
                    c.this.d();
                }
            } catch (Throwable th) {
                com.autonavi.aps.amapapi.utils.b.a(th, "cl", "coll");
            }
        }

        private void b() {
            com.autonavi.aps.amapapi.utils.d.a();
            if (j.m(c.this.f3459a)) {
                com.autonavi.aps.amapapi.utils.d.a();
                return;
            }
            oq oqVar = null;
            try {
                long unused = c.k = System.currentTimeMillis();
                if (c.this.e.f.d()) {
                    oqVar = oq.a(new File(c.this.e.f3086a), c.this.e.b);
                    ArrayList arrayList = new ArrayList();
                    byte[] f = c.f();
                    if (f == null) {
                        try {
                            oqVar.close();
                            return;
                        } catch (Throwable unused2) {
                            return;
                        }
                    }
                    List b = c.b(oqVar, c.this.e, arrayList, f);
                    if (b != null && b.size() != 0) {
                        c.this.e.f.a_(true);
                        if (rh.a(ms.b(rh.a(com.autonavi.aps.amapapi.security.a.a(f), mk.b(f, rh.a(), ms.c()), b)))) {
                            c.b(oqVar, arrayList);
                        }
                    }
                    try {
                        oqVar.close();
                        return;
                    } catch (Throwable unused3) {
                        return;
                    }
                }
                if (oqVar != null) {
                    try {
                        oqVar.close();
                    } catch (Throwable unused4) {
                    }
                }
            } catch (Throwable th) {
                try {
                    nv.c(th, "leg", "uts");
                    if (oqVar != null) {
                        try {
                            oqVar.close();
                        } catch (Throwable unused5) {
                        }
                    }
                } catch (Throwable th2) {
                    if (oqVar != null) {
                        try {
                            oqVar.close();
                        } catch (Throwable unused6) {
                        }
                    }
                    throw th2;
                }
            }
        }

        @Override // com.amap.api.col.p0003nsl.qd
        public final void runTask() {
            int i = this.b;
            if (i == 1) {
                a();
            } else if (i == 2) {
                b();
            } else if (i == 3) {
                c.this.g();
            }
        }

        public b(c cVar, Location location) {
            this(1);
            this.c = location;
        }
    }

    public final void b() {
        try {
            com.autonavi.aps.amapapi.utils.d.a();
            Handler handler = this.g;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.autonavi.aps.amapapi.c.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        k kVar;
                        try {
                            c cVar = c.this;
                            if (cVar.d == null || (kVar = cVar.b) == null) {
                                return;
                            }
                            rh.b(kVar.a());
                        } catch (Throwable th) {
                            com.autonavi.aps.amapapi.utils.b.a(th, "cl", "upwr");
                        }
                    }
                });
            }
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "cl", "upw");
        }
    }

    public final void c() {
        e eVar;
        try {
            com.autonavi.aps.amapapi.utils.d.a();
            if (this.d == null || (eVar = this.c) == null) {
                return;
            }
            rh.a(eVar.a());
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "cl", "upc");
        }
    }

    public final void a() {
        LocationManager locationManager;
        if (j.m(this.f3459a)) {
            com.autonavi.aps.amapapi.utils.d.a();
            return;
        }
        try {
            a aVar = this.i;
            if (aVar != null && (locationManager = this.h) != null) {
                locationManager.removeUpdates(aVar);
            }
            a aVar2 = this.i;
            if (aVar2 != null) {
                aVar2.a();
            }
            if (this.j) {
                g();
                this.b.a((c) null);
                this.c.a((c) null);
                this.c = null;
                this.b = null;
                this.g = null;
                this.j = false;
            }
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "clm", "stc");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(oq oqVar, List<String> list) {
        if (oqVar != null) {
            try {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    oqVar.c(it.next());
                }
                oqVar.close();
            } catch (Throwable th) {
                nv.c(th, t.p, "dlo");
            }
        }
    }

    private static byte[] c(int i) {
        return new byte[]{(byte) ((i & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8), (byte) (i & 255)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(9:15|16|17|18|19|20|(0)(3:30|31|(1:(2:34|35))(3:38|39|(10:43|(7:46|47|48|49|50|51|44)|69|70|71|72|73|74|75|(6:77|78|57|58|60|25)(0))(0)))|26|27) */
    /* JADX WARN: Can't wrap try/catch for region: R(9:99|100|101|(2:63|64)|(2:62|25)|57|58|60|25) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0039, code lost:
    
        if (r9 != null) goto L107;
     */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List<com.amap.api.col.p0003nsl.qn> b(com.amap.api.col.p0003nsl.oq r17, com.amap.api.col.p0003nsl.pe r18, java.util.List<java.lang.String> r19, byte[] r20) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autonavi.aps.amapapi.c.b(com.amap.api.col.3nsl.oq, com.amap.api.col.3nsl.pe, java.util.List, byte[]):java.util.List");
    }

    public final void a(e eVar, k kVar, Handler handler) {
        LocationManager locationManager;
        com.autonavi.aps.amapapi.utils.d.a();
        if (this.j || eVar == null || kVar == null || handler == null) {
            return;
        }
        if (j.m(this.f3459a)) {
            com.autonavi.aps.amapapi.utils.d.a();
            return;
        }
        this.j = true;
        this.c = eVar;
        this.b = kVar;
        kVar.a(this);
        this.c.a(this);
        this.g = handler;
        try {
            if (this.h == null) {
                this.h = (LocationManager) this.f3459a.getSystemService("location");
            }
            if (this.i == null) {
                this.i = new a(this);
            }
            this.i.a(this);
            a aVar = this.i;
            if (aVar != null && (locationManager = this.h) != null) {
                locationManager.requestLocationUpdates("passive", 1000L, -1.0f, aVar);
            }
            if (this.d == null) {
                rh rhVar = new rh("6.4.5", mf.f(this.f3459a), "S128DF1572465B890OE3F7A13167KLEI", mf.c(this.f3459a), this);
                this.d = rhVar;
                rhVar.a(mj.k()).b(mj.f(this.f3459a)).c(mj.a(this.f3459a)).d(mj.e(this.f3459a)).e(mj.n()).f(mj.f()).g(Build.MODEL).h(Build.MANUFACTURER).i(Build.BRAND).a(Build.VERSION.SDK_INT).j(Build.VERSION.RELEASE).a(rr.a(mj.h())).k(mj.h());
                rh.b();
            }
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "col", "init");
        }
    }

    private static byte[] b(int i) {
        return new byte[]{(byte) ((i >> 24) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 8) & 255), (byte) (i & 255)};
    }

    public final void a(Location location) {
        try {
            Handler handler = this.g;
            if (handler != null) {
                handler.post(new b(this, location));
            }
        } catch (Throwable th) {
            nv.c(th, "cl", "olcc");
        }
    }

    @Override // com.amap.api.col.p0003nsl.rx
    public final rw a(rv rvVar) {
        try {
            com.autonavi.aps.amapapi.trans.b bVar = new com.autonavi.aps.amapapi.trans.b();
            bVar.a(rvVar.b);
            bVar.a(rvVar.f3131a);
            bVar.a(rvVar.d);
            ot.a();
            pb a2 = ot.a(bVar);
            rw rwVar = new rw();
            rwVar.c = a2.f3083a;
            rwVar.b = a2.b;
            rwVar.f3132a = 200;
            return rwVar;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static byte[] a(int i) {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            if (keyGenerator == null) {
                return null;
            }
            keyGenerator.init(i);
            return keyGenerator.generateKey().getEncoded();
        } catch (Throwable unused) {
            return null;
        }
    }

    private static int a(byte[] bArr) {
        return ((bArr[0] & 255) << 24) | (bArr[3] & 255) | ((bArr[2] & 255) << 8) | ((bArr[1] & 255) << 16);
    }
}
