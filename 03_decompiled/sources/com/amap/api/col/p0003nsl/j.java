package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.autonavi.aps.amapapi.security.a;
import com.autonavi.aps.amapapi.storage.b;
import com.igexin.push.config.c;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class j {
    static b b;
    static oe e;
    static long g;

    /* renamed from: a, reason: collision with root package name */
    String f2793a = null;
    b c = null;
    b d = null;
    long f = 0;
    boolean h = false;
    private Context i;

    public j(Context context) {
        this.i = context.getApplicationContext();
    }

    private void e() {
        if (b == null || com.autonavi.aps.amapapi.utils.j.b() - g > c.g) {
            b f = f();
            g = com.autonavi.aps.amapapi.utils.j.b();
            if (f == null || !com.autonavi.aps.amapapi.utils.j.a(f.a())) {
                return;
            }
            b = f;
        }
    }

    private b f() {
        Throwable th;
        b bVar;
        oe oeVar;
        byte[] b2;
        byte[] b3;
        String str = null;
        if (this.i == null) {
            return null;
        }
        a();
        try {
            oeVar = e;
        } catch (Throwable th2) {
            th = th2;
            bVar = null;
        }
        if (oeVar == null) {
            return null;
        }
        List b4 = oeVar.b("_id=1", b.class);
        if (b4 == null || b4.size() <= 0) {
            bVar = null;
        } else {
            bVar = (b) b4.get(0);
            try {
                byte[] b5 = mk.b(bVar.c());
                String str2 = (b5 == null || b5.length <= 0 || (b3 = a.b(b5, this.f2793a)) == null || b3.length <= 0) ? null : new String(b3, "UTF-8");
                byte[] b6 = mk.b(bVar.b());
                if (b6 != null && b6.length > 0 && (b2 = a.b(b6, this.f2793a)) != null && b2.length > 0) {
                    str = new String(b2, "UTF-8");
                }
                bVar.a(str);
                str = str2;
            } catch (Throwable th3) {
                th = th3;
                com.autonavi.aps.amapapi.utils.b.a(th, "LastLocationManager", "readLastFix");
                return bVar;
            }
        }
        if (!TextUtils.isEmpty(str)) {
            AMapLocation aMapLocation = new AMapLocation("");
            com.autonavi.aps.amapapi.utils.b.a(aMapLocation, new JSONObject(str));
            if (com.autonavi.aps.amapapi.utils.j.b(aMapLocation)) {
                bVar.a(aMapLocation);
            }
        }
        return bVar;
    }

    public final void a() {
        if (this.h) {
            return;
        }
        try {
            if (this.f2793a == null) {
                this.f2793a = a.a("MD5", mj.k());
            }
            if (e == null) {
                e = new oe(this.i, oe.a((Class<? extends od>) com.autonavi.aps.amapapi.storage.c.class));
            }
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "LastLocationManager", "<init>:DBOperation");
        }
        this.h = true;
    }

    public final AMapLocation b() {
        e();
        b bVar = b;
        if (bVar != null && com.autonavi.aps.amapapi.utils.j.a(bVar.a())) {
            return b.a();
        }
        return null;
    }

    public final void c() {
        try {
            d();
            this.f = 0L;
            this.h = false;
            this.c = null;
            this.d = null;
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "LastLocationManager", "destroy");
        }
    }

    public final void d() {
        b bVar;
        String str;
        try {
            a();
            b bVar2 = this.c;
            if (bVar2 != null && com.autonavi.aps.amapapi.utils.j.a(bVar2.a()) && e != null && (bVar = this.c) != this.d && bVar.d() == 0) {
                String str2 = this.c.a().toStr();
                String b2 = this.c.b();
                this.d = this.c;
                if (TextUtils.isEmpty(str2)) {
                    str = null;
                } else {
                    String b3 = mk.b(a.a(str2.getBytes("UTF-8"), this.f2793a));
                    str = TextUtils.isEmpty(b2) ? null : mk.b(a.a(b2.getBytes("UTF-8"), this.f2793a));
                    r4 = b3;
                }
                if (TextUtils.isEmpty(r4)) {
                    return;
                }
                b bVar3 = new b();
                bVar3.b(r4);
                bVar3.a(com.autonavi.aps.amapapi.utils.j.b());
                bVar3.a(str);
                e.a(bVar3, "_id=1");
                this.f = com.autonavi.aps.amapapi.utils.j.b();
                b bVar4 = b;
                if (bVar4 != null) {
                    bVar4.a(com.autonavi.aps.amapapi.utils.j.b());
                }
            }
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "LastLocationManager", "saveLastFix");
        }
    }

    public final boolean a(AMapLocation aMapLocation, String str) {
        if (this.i != null && aMapLocation != null && com.autonavi.aps.amapapi.utils.j.a(aMapLocation) && aMapLocation.getLocationType() != 2 && !aMapLocation.isMock() && !aMapLocation.isFixLastLocation()) {
            b bVar = new b();
            bVar.a(aMapLocation);
            if (aMapLocation.getLocationType() == 1) {
                bVar.a((String) null);
            } else {
                bVar.a(str);
            }
            try {
                b = bVar;
                g = com.autonavi.aps.amapapi.utils.j.b();
                this.c = bVar;
                b bVar2 = this.d;
                if (bVar2 != null && com.autonavi.aps.amapapi.utils.j.a(bVar2.a(), bVar.a()) <= 500.0f) {
                    return false;
                }
                if (com.autonavi.aps.amapapi.utils.j.b() - this.f > 30000) {
                    return true;
                }
            } catch (Throwable th) {
                com.autonavi.aps.amapapi.utils.b.a(th, "LastLocationManager", "setLastFix");
            }
        }
        return false;
    }

    public final AMapLocation a(AMapLocation aMapLocation, String str, long j) {
        boolean a2;
        if (aMapLocation == null || aMapLocation.getErrorCode() == 0 || aMapLocation.getLocationType() == 1 || aMapLocation.getErrorCode() == 7) {
            return aMapLocation;
        }
        try {
            e();
            b bVar = b;
            if (bVar != null && bVar.a() != null) {
                if (TextUtils.isEmpty(str)) {
                    long b2 = com.autonavi.aps.amapapi.utils.j.b() - b.d();
                    a2 = b2 >= 0 && b2 <= j;
                    aMapLocation.setTrustedLevel(3);
                } else {
                    a2 = com.autonavi.aps.amapapi.utils.j.a(b.b(), str);
                    aMapLocation.setTrustedLevel(2);
                }
                if (!a2) {
                    return aMapLocation;
                }
                AMapLocation a3 = b.a();
                try {
                    a3.setLocationType(9);
                    a3.setFixLastLocation(true);
                    a3.setLocationDetail(aMapLocation.getLocationDetail());
                    return a3;
                } catch (Throwable th) {
                    th = th;
                    aMapLocation = a3;
                    com.autonavi.aps.amapapi.utils.b.a(th, "LastLocationManager", "fixLastLocation");
                    return aMapLocation;
                }
            }
            return aMapLocation;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
