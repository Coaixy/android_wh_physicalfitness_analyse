package com.amap.api.col.p0003nsl;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.text.TextUtils;
import com.amap.api.fence.GeoFence;
import com.amap.api.fence.GeoFenceListener;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.location.DPoint;
import com.autonavi.aps.amapapi.utils.h;
import com.autonavi.aps.amapapi.utils.j;
import com.google.android.exoplayer2.ExoPlayer;
import com.huawei.openalliance.ad.constant.ba;
import com.umeng.analytics.pro.bm;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

@SuppressLint({"NewApi"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class a {
    private static boolean A = false;
    Context b;

    /* renamed from: a, reason: collision with root package name */
    h f2444a = null;
    PendingIntent c = null;
    String d = null;
    GeoFenceListener e = null;
    private Object z = new Object();
    volatile int f = 1;
    ArrayList<GeoFence> g = new ArrayList<>();
    c h = null;
    Object i = new Object();
    Object j = new Object();
    HandlerC0080a k = null;
    b l = null;
    volatile boolean m = false;
    volatile boolean n = false;
    volatile boolean o = false;
    com.amap.api.col.p0003nsl.b p = null;
    com.amap.api.col.p0003nsl.c q = null;
    AMapLocationClient r = null;
    volatile AMapLocation s = null;
    long t = 0;
    AMapLocationClientOption u = null;
    int v = 0;
    AMapLocationListener w = new AMapLocationListener() { // from class: com.amap.api.col.3nsl.a.1
        /* JADX WARN: Removed duplicated region for block: B:15:0x005e A[Catch: all -> 0x009a, TryCatch #0 {all -> 0x009a, blocks: (B:2:0x0000, B:6:0x0007, B:9:0x000e, B:11:0x001b, B:13:0x0025, B:15:0x005e, B:17:0x0067, B:19:0x0072, B:20:0x0084, B:22:0x008e, B:25:0x0035), top: B:1:0x0000 }] */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0067 A[Catch: all -> 0x009a, TryCatch #0 {all -> 0x009a, blocks: (B:2:0x0000, B:6:0x0007, B:9:0x000e, B:11:0x001b, B:13:0x0025, B:15:0x005e, B:17:0x0067, B:19:0x0072, B:20:0x0084, B:22:0x008e, B:25:0x0035), top: B:1:0x0000 }] */
        @Override // com.amap.api.location.AMapLocationListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onLocationChanged(com.amap.api.location.AMapLocation r13) {
            /*
                r12 = this;
                com.amap.api.col.3nsl.a r0 = com.amap.api.col.p0003nsl.a.this     // Catch: java.lang.Throwable -> L9a
                boolean r0 = r0.y     // Catch: java.lang.Throwable -> L9a
                if (r0 == 0) goto L7
                return
            L7:
                com.amap.api.col.3nsl.a r0 = com.amap.api.col.p0003nsl.a.this     // Catch: java.lang.Throwable -> L9a
                boolean r0 = r0.o     // Catch: java.lang.Throwable -> L9a
                if (r0 != 0) goto Le
                return
            Le:
                com.amap.api.col.3nsl.a r0 = com.amap.api.col.p0003nsl.a.this     // Catch: java.lang.Throwable -> L9a
                r0.s = r13     // Catch: java.lang.Throwable -> L9a
                r0 = 1
                r1 = 0
                r3 = 0
                r4 = 8
                r5 = 0
                if (r13 == 0) goto L5a
                int r6 = r13.getErrorCode()     // Catch: java.lang.Throwable -> L9a
                int r7 = r13.getErrorCode()     // Catch: java.lang.Throwable -> L9a
                if (r7 != 0) goto L35
                com.amap.api.col.3nsl.a r13 = com.amap.api.col.p0003nsl.a.this     // Catch: java.lang.Throwable -> L9a
                long r7 = com.autonavi.aps.amapapi.utils.j.b()     // Catch: java.lang.Throwable -> L9a
                r13.t = r7     // Catch: java.lang.Throwable -> L9a
                com.amap.api.col.3nsl.a r13 = com.amap.api.col.p0003nsl.a.this     // Catch: java.lang.Throwable -> L9a
                r7 = 5
                r13.a(r7, r3, r1)     // Catch: java.lang.Throwable -> L9a
                r13 = r0
                goto L5c
            L35:
                java.lang.String r7 = "定位失败"
                int r8 = r13.getErrorCode()     // Catch: java.lang.Throwable -> L9a
                java.lang.String r9 = r13.getErrorInfo()     // Catch: java.lang.Throwable -> L9a
                java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9a
                java.lang.String r11 = "locationDetail:"
                r10.<init>(r11)     // Catch: java.lang.Throwable -> L9a
                java.lang.String r13 = r13.getLocationDetail()     // Catch: java.lang.Throwable -> L9a
                r10.append(r13)     // Catch: java.lang.Throwable -> L9a
                java.lang.String r13 = r10.toString()     // Catch: java.lang.Throwable -> L9a
                java.lang.String[] r13 = new java.lang.String[]{r13}     // Catch: java.lang.Throwable -> L9a
                com.amap.api.col.p0003nsl.a.a(r7, r8, r9, r13)     // Catch: java.lang.Throwable -> L9a
            L58:
                r13 = r5
                goto L5c
            L5a:
                r6 = r4
                goto L58
            L5c:
                if (r13 == 0) goto L67
                com.amap.api.col.3nsl.a r13 = com.amap.api.col.p0003nsl.a.this     // Catch: java.lang.Throwable -> L9a
                r13.v = r5     // Catch: java.lang.Throwable -> L9a
                r0 = 6
                r13.a(r0, r3, r1)     // Catch: java.lang.Throwable -> L9a
                return
            L67:
                android.os.Bundle r13 = new android.os.Bundle     // Catch: java.lang.Throwable -> L9a
                r13.<init>()     // Catch: java.lang.Throwable -> L9a
                com.amap.api.col.3nsl.a r1 = com.amap.api.col.p0003nsl.a.this     // Catch: java.lang.Throwable -> L9a
                boolean r1 = r1.m     // Catch: java.lang.Throwable -> L9a
                if (r1 != 0) goto L84
                com.amap.api.col.3nsl.a r1 = com.amap.api.col.p0003nsl.a.this     // Catch: java.lang.Throwable -> L9a
                r2 = 7
                r1.b(r2)     // Catch: java.lang.Throwable -> L9a
                java.lang.String r1 = "interval"
                r2 = 2000(0x7d0, double:9.88E-321)
                r13.putLong(r1, r2)     // Catch: java.lang.Throwable -> L9a
                com.amap.api.col.3nsl.a r1 = com.amap.api.col.p0003nsl.a.this     // Catch: java.lang.Throwable -> L9a
                r1.a(r4, r13, r2)     // Catch: java.lang.Throwable -> L9a
            L84:
                com.amap.api.col.3nsl.a r1 = com.amap.api.col.p0003nsl.a.this     // Catch: java.lang.Throwable -> L9a
                int r2 = r1.v     // Catch: java.lang.Throwable -> L9a
                int r2 = r2 + r0
                r1.v = r2     // Catch: java.lang.Throwable -> L9a
                r0 = 3
                if (r2 < r0) goto L9a
                java.lang.String r0 = "location_errorcode"
                r13.putInt(r0, r6)     // Catch: java.lang.Throwable -> L9a
                com.amap.api.col.3nsl.a r0 = com.amap.api.col.p0003nsl.a.this     // Catch: java.lang.Throwable -> L9a
                r1 = 1002(0x3ea, float:1.404E-42)
                r0.a(r1, r13)     // Catch: java.lang.Throwable -> L9a
            L9a:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.a.AnonymousClass1.onLocationChanged(com.amap.api.location.AMapLocation):void");
        }
    };
    final int x = 3;
    volatile boolean y = false;

    /* renamed from: com.amap.api.col.3nsl.a$a, reason: collision with other inner class name */
    public class HandlerC0080a extends Handler {
        public HandlerC0080a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                switch (message.what) {
                    case 0:
                        a.this.b(message.getData());
                        break;
                    case 1:
                        a.this.c(message.getData());
                        break;
                    case 2:
                        a.this.e(message.getData());
                        break;
                    case 3:
                        a.this.d(message.getData());
                        break;
                    case 4:
                        a.this.f(message.getData());
                        break;
                    case 5:
                        a.this.e();
                        break;
                    case 6:
                        a aVar = a.this;
                        aVar.a(aVar.s);
                        break;
                    case 7:
                        a.this.d();
                        break;
                    case 8:
                        a.this.j(message.getData());
                        break;
                    case 9:
                        a.this.a(message.getData());
                        break;
                    case 10:
                        a.this.c();
                        break;
                    case 11:
                        a.this.h(message.getData());
                        break;
                    case 12:
                        a.this.g(message.getData());
                        break;
                    case 13:
                        a.this.g();
                        break;
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static class b extends HandlerThread {
        public b(String str) {
            super(str);
        }

        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                super.run();
            } catch (Throwable unused) {
            }
        }
    }

    public a(Context context) {
        this.b = null;
        try {
            this.b = context.getApplicationContext();
            j();
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "GeoFenceManger", "<init>");
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x002c -> B:12:0x0031). Please report as a decompilation issue!!! */
    private void j() {
        if (!this.o) {
            this.o = true;
        }
        if (this.n) {
            return;
        }
        try {
            if (Looper.myLooper() == null) {
                this.h = new c(this.b.getMainLooper());
            } else {
                this.h = new c();
            }
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "GeoFenceManger", "init 1");
        }
        try {
            b bVar = new b("fenceActionThread");
            this.l = bVar;
            bVar.setPriority(5);
            this.l.start();
            this.k = new HandlerC0080a(this.l.getLooper());
        } catch (Throwable th2) {
            com.autonavi.aps.amapapi.utils.b.a(th2, "GeoFenceManger", "init 2");
        }
        try {
            this.p = new com.amap.api.col.p0003nsl.b(this.b);
            this.q = new com.amap.api.col.p0003nsl.c();
            this.u = new AMapLocationClientOption();
            AMapLocationClient aMapLocationClient = new AMapLocationClient(this.b);
            this.r = aMapLocationClient;
            aMapLocationClient.setLocationListener(this.w);
            if (this.f2444a == null) {
                this.f2444a = new h();
            }
        } catch (Throwable th3) {
            com.autonavi.aps.amapapi.utils.b.a(th3, "GeoFenceManger", "initBase");
        }
        this.n = true;
        try {
            String str = this.d;
            if (str != null && this.c == null) {
                a(str);
            }
        } catch (Throwable th4) {
            com.autonavi.aps.amapapi.utils.b.a(th4, "GeoFenceManger", "init 4");
        }
        if (A) {
            return;
        }
        A = true;
        h.a(this.b, "O020", (JSONObject) null);
    }

    private boolean k() {
        ArrayList<GeoFence> arrayList = this.g;
        if (arrayList == null || arrayList.isEmpty()) {
            return true;
        }
        Iterator<GeoFence> it = this.g.iterator();
        while (it.hasNext()) {
            if (it.next().isAble()) {
                return false;
            }
        }
        return true;
    }

    private void l() {
        try {
            synchronized (this.j) {
                try {
                    c cVar = this.h;
                    if (cVar != null) {
                        cVar.removeCallbacksAndMessages(null);
                    }
                    this.h = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            com.autonavi.aps.amapapi.utils.b.a(th2, "GeoFenceManager", "destroyResultHandler");
        }
    }

    private void m() {
        try {
            synchronized (this.i) {
                try {
                    HandlerC0080a handlerC0080a = this.k;
                    if (handlerC0080a != null) {
                        handlerC0080a.removeCallbacksAndMessages(null);
                    }
                    this.k = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            com.autonavi.aps.amapapi.utils.b.a(th2, "GeoFenceManager", "destroyActionHandler");
        }
    }

    private void n() {
        if (this.y || this.k == null) {
            return;
        }
        if (p()) {
            a(6, (Bundle) null, 0L);
            a(5, (Bundle) null, 0L);
        } else {
            b(7);
            a(7, (Bundle) null, 0L);
        }
    }

    private void o() {
        try {
            if (this.m) {
                b(8);
            }
            AMapLocationClient aMapLocationClient = this.r;
            if (aMapLocationClient != null) {
                aMapLocationClient.stopLocation();
            }
            this.m = false;
        } catch (Throwable unused) {
        }
    }

    private boolean p() {
        return this.s != null && j.a(this.s) && j.b() - this.t < 10000;
    }

    public final PendingIntent a(String str) {
        synchronized (this.z) {
            try {
                Intent intent = new Intent(str);
                intent.setPackage(mf.c(this.b));
                if (Build.VERSION.SDK_INT < 31 || this.b.getApplicationInfo().targetSdkVersion < 31) {
                    this.c = PendingIntent.getBroadcast(this.b, 0, intent, 0);
                } else {
                    this.c = PendingIntent.getBroadcast(this.b, 0, intent, 33554432);
                }
                this.d = str;
                ArrayList<GeoFence> arrayList = this.g;
                if (arrayList != null && !arrayList.isEmpty()) {
                    Iterator<GeoFence> it = this.g.iterator();
                    while (it.hasNext()) {
                        GeoFence next = it.next();
                        next.setPendingIntent(this.c);
                        next.setPendingIntentAction(this.d);
                    }
                }
            } finally {
                return this.c;
            }
        }
        return this.c;
    }

    public final void b(Bundle bundle) {
        String str;
        try {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            String str2 = "";
            int i = 1;
            if (bundle != null && !bundle.isEmpty()) {
                DPoint dPoint = (DPoint) bundle.getParcelable("centerPoint");
                str = bundle.getString(GeoFence.BUNDLE_KEY_CUSTOMID);
                if (dPoint != null) {
                    if (dPoint.getLatitude() <= 90.0d && dPoint.getLatitude() >= -90.0d && dPoint.getLongitude() <= 180.0d && dPoint.getLongitude() >= -180.0d) {
                        GeoFence a2 = a(bundle, false);
                        i = c(a2);
                        if (i == 0) {
                            arrayList.add(a2);
                        }
                        Bundle bundle2 = new Bundle();
                        bundle2.putInt("errorCode", i);
                        bundle2.putParcelableArrayList("resultList", arrayList);
                        bundle2.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str);
                        a(1000, bundle2);
                    }
                    a("添加围栏失败", 1, "经纬度错误，传入的纬度：" + dPoint.getLatitude() + "传入的经度:" + dPoint.getLongitude(), new String[0]);
                    Bundle bundle22 = new Bundle();
                    bundle22.putInt("errorCode", i);
                    bundle22.putParcelableArrayList("resultList", arrayList);
                    bundle22.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str);
                    a(1000, bundle22);
                }
                str2 = str;
            }
            str = str2;
            Bundle bundle222 = new Bundle();
            bundle222.putInt("errorCode", i);
            bundle222.putParcelableArrayList("resultList", arrayList);
            bundle222.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str);
            a(1000, bundle222);
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "GeoFenceManager", "doAddGeoFenceRound");
        }
    }

    public final void c(Bundle bundle) {
        GeoFence a2;
        try {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            String str = "";
            int i = 1;
            if (bundle != null && !bundle.isEmpty()) {
                ArrayList parcelableArrayList = bundle.getParcelableArrayList("pointList");
                String string = bundle.getString(GeoFence.BUNDLE_KEY_CUSTOMID);
                if (parcelableArrayList != null && parcelableArrayList.size() > 2 && (i = c((a2 = a(bundle, true)))) == 0) {
                    arrayList.add(a2);
                }
                str = string;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str);
            bundle2.putInt("errorCode", i);
            bundle2.putParcelableArrayList("resultList", arrayList);
            a(1000, bundle2);
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "GeoFenceManager", "doAddGeoFencePolygon");
        }
    }

    public final void d(Bundle bundle) {
        b(2, bundle);
    }

    public final void e(Bundle bundle) {
        b(1, bundle);
    }

    public final void f(Bundle bundle) {
        b(3, bundle);
    }

    public final void g(Bundle bundle) {
        if (bundle != null) {
            try {
                if (bundle.isEmpty()) {
                    return;
                }
                String string = bundle.getString("fid");
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                boolean z = bundle.getBoolean("ab", true);
                ArrayList<GeoFence> arrayList = this.g;
                if (arrayList != null && !arrayList.isEmpty()) {
                    Iterator<GeoFence> it = this.g.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        GeoFence next = it.next();
                        if (next.getFenceId().equals(string)) {
                            next.setAble(z);
                            break;
                        }
                    }
                }
                if (z) {
                    n();
                } else if (k()) {
                    g();
                }
            } catch (Throwable th) {
                com.autonavi.aps.amapapi.utils.b.a(th, "GeoFenceManager", "doSetGeoFenceAble");
            }
        }
    }

    public final void h(Bundle bundle) {
        try {
            if (this.g != null) {
                GeoFence geoFence = (GeoFence) bundle.getParcelable("fc");
                if (this.g.contains(geoFence)) {
                    this.g.remove(geoFence);
                }
                if (this.g.size() <= 0) {
                    c();
                } else {
                    n();
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final void i(Bundle bundle) {
        if (bundle != null) {
            try {
                if (bundle.isEmpty()) {
                    return;
                }
                int i = bundle.getInt("errorCode");
                ArrayList parcelableArrayList = bundle.getParcelableArrayList("resultList");
                if (parcelableArrayList == null) {
                    parcelableArrayList = new ArrayList();
                }
                String string = bundle.getString(GeoFence.BUNDLE_KEY_CUSTOMID);
                if (string == null) {
                    string = "";
                }
                GeoFenceListener geoFenceListener = this.e;
                if (geoFenceListener != null) {
                    geoFenceListener.onGeoFenceCreateFinished((ArrayList) parcelableArrayList.clone(), i, string);
                }
                if (i == 0) {
                    n();
                }
            } catch (Throwable th) {
                com.autonavi.aps.amapapi.utils.b.a(th, "GeoFenceManager", "resultAddGeoFenceFinished");
            }
        }
    }

    public class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                Bundle data = message.getData();
                switch (message.what) {
                    case 1000:
                        a.this.i(data);
                        return;
                    case 1001:
                        try {
                            a.this.b((GeoFence) data.getParcelable("geoFence"));
                            return;
                        } catch (Throwable th) {
                            th.printStackTrace();
                            return;
                        }
                    case 1002:
                        try {
                            a.this.c(data.getInt(GeoFence.BUNDLE_KEY_LOCERRORCODE));
                            return;
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                            return;
                        }
                    default:
                        return;
                }
            } catch (Throwable unused) {
            }
        }

        public c() {
        }
    }

    private void d(GeoFence geoFence) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("geoFence", geoFence);
        a(1001, bundle);
    }

    public final void e() {
        try {
            if (!this.y && j.a(this.s)) {
                float a2 = a(this.s, this.g);
                if (a2 == Float.MAX_VALUE) {
                    return;
                }
                if (a2 < 1000.0f) {
                    b(7);
                    Bundle bundle = new Bundle();
                    bundle.putLong(bm.aY, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
                    a(8, bundle, 500L);
                    return;
                }
                if (a2 < 5000.0f) {
                    o();
                    b(7);
                    a(7, (Bundle) null, 10000L);
                } else {
                    o();
                    b(7);
                    a(7, (Bundle) null, (long) (((a2 - 4000.0f) / 100.0f) * 1000.0f));
                }
            }
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "GeoFenceManager", "doCheckLocationPolicy");
        }
    }

    public final void f() {
        try {
            j();
            this.y = true;
            a(13, (Bundle) null, 0L);
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "GeoFenceManager", "pauseGeoFence");
        }
    }

    public final void d() {
        try {
            if (this.r != null) {
                o();
                this.u.setLocationCacheEnable(true);
                this.u.setNeedAddress(false);
                this.u.setOnceLocation(true);
                this.r.setLocationOption(this.u);
                this.r.startLocation();
            }
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "GeoFenceManager", "doStartOnceLocation");
        }
    }

    public final void h() {
        try {
            j();
            if (this.y) {
                this.y = false;
                n();
            }
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "GeoFenceManager", "resumeGeoFence");
        }
    }

    public final boolean i() {
        return this.y;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:17:0x001d A[PHI: r2
      0x001d: PHI (r2v3 int) = (r2v2 int), (r2v4 int) binds: [B:13:0x0015, B:15:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int d(int r5) {
        /*
            r0 = 0
            r1 = 1
            if (r5 == r1) goto L24
            r2 = 7
            if (r5 == r2) goto L24
            r3 = 4
            if (r5 == r3) goto L24
            r4 = 5
            if (r5 == r4) goto L24
            r4 = 16
            if (r5 == r4) goto L24
            r4 = 17
            if (r5 == r4) goto L24
            switch(r5) {
                case 10000: goto L23;
                case 10001: goto L1d;
                case 10002: goto L1d;
                case 10003: goto L21;
                case 10004: goto L21;
                case 10005: goto L21;
                case 10006: goto L21;
                case 10007: goto L1d;
                case 10008: goto L1d;
                case 10009: goto L1d;
                case 10010: goto L21;
                case 10011: goto L21;
                case 10012: goto L1d;
                case 10013: goto L1d;
                case 10014: goto L21;
                case 10015: goto L21;
                case 10016: goto L21;
                case 10017: goto L21;
                default: goto L18;
            }
        L18:
            r2 = 8
            switch(r5) {
                case 20000: goto L1f;
                case 20001: goto L1f;
                case 20002: goto L1f;
                case 20003: goto L1d;
                default: goto L1d;
            }
        L1d:
            r5 = r2
            goto L24
        L1f:
            r5 = r1
            goto L24
        L21:
            r5 = r3
            goto L24
        L23:
            r5 = r0
        L24:
            if (r5 == 0) goto L37
            java.lang.String r1 = "searchErrCode is "
            java.lang.String r2 = java.lang.String.valueOf(r5)
            java.lang.String r1 = r1.concat(r2)
            java.lang.String[] r0 = new java.lang.String[r0]
            java.lang.String r2 = "添加围栏失败"
            a(r2, r5, r1, r0)
        L37:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.a.d(int):int");
    }

    public final void g() {
        try {
            b(7);
            b(8);
            AMapLocationClient aMapLocationClient = this.r;
            if (aMapLocationClient != null) {
                aMapLocationClient.stopLocation();
            }
            this.m = false;
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "GeoFenceManager", "doPauseGeoFence");
        }
    }

    public final void a(int i) {
        try {
            j();
            if (i > 7 || i <= 0) {
                i = 1;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("activatesAction", i);
            a(9, bundle, 0L);
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "GeoFenceManager", "setActivateAction");
        }
    }

    public final void c() {
        if (this.n) {
            ArrayList<GeoFence> arrayList = this.g;
            if (arrayList != null) {
                arrayList.clear();
                this.g = null;
            }
            if (this.o) {
                return;
            }
            m();
            AMapLocationClient aMapLocationClient = this.r;
            if (aMapLocationClient != null) {
                aMapLocationClient.stopLocation();
                this.r.onDestroy();
            }
            this.r = null;
            b bVar = this.l;
            if (bVar != null) {
                bVar.quitSafely();
            }
            this.l = null;
            this.p = null;
            synchronized (this.z) {
                try {
                    PendingIntent pendingIntent = this.c;
                    if (pendingIntent != null) {
                        pendingIntent.cancel();
                    }
                    this.c = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            l();
            h hVar = this.f2444a;
            if (hVar != null) {
                hVar.b(this.b);
            }
            this.m = false;
            this.n = false;
        }
    }

    public final void a(Bundle bundle) {
        int i = 1;
        if (bundle != null) {
            try {
                i = bundle.getInt("activatesAction", 1);
            } catch (Throwable th) {
                com.autonavi.aps.amapapi.utils.b.a(th, "GeoFenceManager", "doSetActivatesAction");
                return;
            }
        }
        if (this.f != i) {
            ArrayList<GeoFence> arrayList = this.g;
            if (arrayList != null && !arrayList.isEmpty()) {
                Iterator<GeoFence> it = this.g.iterator();
                while (it.hasNext()) {
                    GeoFence next = it.next();
                    next.setStatus(0);
                    next.setEnterTime(-1L);
                }
            }
            n();
        }
        this.f = i;
    }

    private void b(int i, Bundle bundle) {
        String str;
        int i2;
        String str2;
        int i3;
        int i4;
        int i5;
        String a2;
        int d;
        Bundle bundle2 = new Bundle();
        try {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            if (bundle != null) {
                try {
                    if (!bundle.isEmpty()) {
                        List<GeoFence> arrayList2 = new ArrayList<>();
                        String string = bundle.getString(GeoFence.BUNDLE_KEY_CUSTOMID);
                        String string2 = bundle.getString(ba.q);
                        String string3 = bundle.getString("city");
                        String string4 = bundle.getString("poiType");
                        DPoint dPoint = (DPoint) bundle.getParcelable("centerPoint");
                        int i6 = bundle.getInt("searchSize", 10);
                        float f = bundle.getFloat("aroundRadius", 3000.0f);
                        if (!a(i, string2, string4, dPoint)) {
                            str2 = "errorCode";
                            i2 = 1;
                        } else {
                            Bundle bundle3 = new Bundle();
                            bundle3.putString(GeoFence.BUNDLE_KEY_CUSTOMID, string);
                            bundle3.putString("pendingIntentAction", this.d);
                            bundle3.putLong("expiration", -1L);
                            bundle3.putInt("activatesAction", this.f);
                            try {
                                if (i == 1) {
                                    str2 = "errorCode";
                                    i4 = 2;
                                    i5 = 3;
                                    bundle3.putFloat("fenceRadius", 1000.0f);
                                    a2 = this.p.a(this.b, "http://restsdk.amap.com/v3/place/text?", string2, string4, string3, String.valueOf(i6));
                                } else if (i != 2) {
                                    a2 = i != 3 ? null : this.p.a(this.b, "http://restsdk.amap.com/v3/config/district?", string2);
                                    str2 = "errorCode";
                                    i4 = 2;
                                    i5 = 3;
                                } else {
                                    double b2 = j.b(dPoint.getLatitude());
                                    double b3 = j.b(dPoint.getLongitude());
                                    int intValue = Float.valueOf(f).intValue();
                                    bundle3.putFloat("fenceRadius", 200.0f);
                                    str2 = "errorCode";
                                    i4 = 2;
                                    a2 = this.p.a(this.b, "http://restsdk.amap.com/v3/place/around?", string2, string4, String.valueOf(i6), String.valueOf(b2), String.valueOf(b3), String.valueOf(intValue));
                                    i5 = 3;
                                }
                                if (a2 != null) {
                                    int a3 = 1 == i ? com.amap.api.col.p0003nsl.c.a(a2, arrayList2, bundle3) : 0;
                                    if (i4 == i) {
                                        a3 = com.amap.api.col.p0003nsl.c.b(a2, arrayList2, bundle3);
                                    }
                                    if (i5 == i) {
                                        a3 = this.q.c(a2, arrayList2, bundle3);
                                    }
                                    if (a3 == 10000) {
                                        if (arrayList2.isEmpty()) {
                                            d = 16;
                                        } else {
                                            i2 = a(arrayList2);
                                            if (i2 == 0) {
                                                try {
                                                    arrayList.addAll(arrayList2);
                                                } catch (Throwable th) {
                                                    th = th;
                                                    str = str2;
                                                    try {
                                                        com.autonavi.aps.amapapi.utils.b.a(th, "GeoFenceManager", "doAddGeoFenceNearby");
                                                        bundle2.putInt(str, 8);
                                                        a(1000, bundle2);
                                                        return;
                                                    } catch (Throwable th2) {
                                                        bundle2.putInt(str, i2);
                                                        a(1000, bundle2);
                                                        throw th2;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        d = d(a3);
                                    }
                                    i2 = d;
                                } else {
                                    i2 = 4;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                str = "errorCode";
                                i2 = 0;
                                com.autonavi.aps.amapapi.utils.b.a(th, "GeoFenceManager", "doAddGeoFenceNearby");
                                bundle2.putInt(str, 8);
                                a(1000, bundle2);
                                return;
                            }
                        }
                        bundle2.putString(GeoFence.BUNDLE_KEY_CUSTOMID, string);
                        bundle2.putParcelableArrayList("resultList", arrayList);
                        i3 = i2;
                        bundle2.putInt(str2, i3);
                        a(1000, bundle2);
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            str2 = "errorCode";
            i3 = 1;
            bundle2.putInt(str2, i3);
            a(1000, bundle2);
        } catch (Throwable th5) {
            th = th5;
            str = "errorCode";
        }
    }

    public final void j(Bundle bundle) {
        try {
            if (this.r != null) {
                long j = ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
                if (bundle != null && !bundle.isEmpty()) {
                    j = bundle.getLong(bm.aY, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
                }
                this.u.setOnceLocation(false);
                this.u.setInterval(j);
                this.u.setLocationCacheEnable(true);
                this.u.setNeedAddress(false);
                this.r.setLocationOption(this.u);
                if (this.m) {
                    return;
                }
                this.r.stopLocation();
                this.r.startLocation();
                this.m = true;
            }
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "GeoFenceManager", "doStartContinueLocation");
        }
    }

    public final void a(GeoFenceListener geoFenceListener) {
        try {
            this.e = geoFenceListener;
        } catch (Throwable unused) {
        }
    }

    public final void a(AMapLocationClientOption aMapLocationClientOption) {
        try {
            this.u = aMapLocationClientOption.m18clone();
        } catch (Throwable unused) {
        }
    }

    public final void a(DPoint dPoint, float f, String str) {
        try {
            j();
            Bundle bundle = new Bundle();
            bundle.putParcelable("centerPoint", dPoint);
            bundle.putFloat("fenceRadius", f);
            bundle.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str);
            a(0, bundle, 0L);
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "GeoFenceManager", "addRoundGeoFence");
        }
    }

    public final void a(List<DPoint> list, String str) {
        try {
            j();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("pointList", new ArrayList<>(list));
            bundle.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str);
            a(1, bundle, 0L);
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "GeoFenceManager", "addPolygonGeoFence");
        }
    }

    private int c(GeoFence geoFence) {
        try {
            if (this.g == null) {
                this.g = new ArrayList<>();
            }
            if (this.g.contains(geoFence)) {
                return 17;
            }
            this.g.add(geoFence);
            return 0;
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "GeoFenceManager", "addGeoFence2List");
            a("添加围栏失败", 8, th.getMessage(), new String[0]);
            return 8;
        }
    }

    private GeoFence a(Bundle bundle, boolean z) {
        GeoFence geoFence = new GeoFence();
        ArrayList arrayList = new ArrayList();
        DPoint dPoint = new DPoint();
        if (z) {
            geoFence.setType(1);
            arrayList = bundle.getParcelableArrayList("pointList");
            if (arrayList != null) {
                dPoint = b(arrayList);
            }
            geoFence.setMaxDis2Center(b(dPoint, arrayList));
            geoFence.setMinDis2Center(a(dPoint, arrayList));
        } else {
            geoFence.setType(0);
            dPoint = (DPoint) bundle.getParcelable("centerPoint");
            if (dPoint != null) {
                arrayList.add(dPoint);
            }
            float f = bundle.getFloat("fenceRadius", 1000.0f);
            float f2 = f > 0.0f ? f : 1000.0f;
            geoFence.setRadius(f2);
            geoFence.setMinDis2Center(f2);
            geoFence.setMaxDis2Center(f2);
        }
        geoFence.setActivatesAction(this.f);
        geoFence.setCustomId(bundle.getString(GeoFence.BUNDLE_KEY_CUSTOMID));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(arrayList);
        geoFence.setPointList(arrayList2);
        geoFence.setCenter(dPoint);
        geoFence.setPendingIntentAction(this.d);
        geoFence.setExpiration(-1L);
        geoFence.setPendingIntent(this.c);
        StringBuilder sb = new StringBuilder();
        sb.append(com.amap.api.col.p0003nsl.c.a());
        geoFence.setFenceId(sb.toString());
        h hVar = this.f2444a;
        if (hVar != null) {
            hVar.a(this.b, 2);
        }
        return geoFence;
    }

    public final void c(int i) {
        try {
            if (this.b != null) {
                synchronized (this.z) {
                    try {
                        if (this.c == null) {
                            return;
                        }
                        Intent intent = new Intent();
                        intent.putExtras(a((GeoFence) null, (String) null, (String) null, 4, i));
                        this.c.send(this.b, 0, intent);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            com.autonavi.aps.amapapi.utils.b.a(th2, "GeoFenceManager", "resultRemindLocationError");
        }
    }

    public final List<GeoFence> b() {
        try {
            if (this.g == null) {
                this.g = new ArrayList<>();
            }
            return (ArrayList) this.g.clone();
        } catch (Throwable unused) {
            return new ArrayList();
        }
    }

    public final void a(String str, String str2, DPoint dPoint, float f, int i, String str3) {
        try {
            j();
            if (f <= 0.0f || f > 50000.0f) {
                f = 3000.0f;
            }
            if (i <= 0) {
                i = 10;
            }
            if (i > 25) {
                i = 25;
            }
            Bundle bundle = new Bundle();
            bundle.putString(ba.q, str);
            bundle.putString("poiType", str2);
            bundle.putParcelable("centerPoint", dPoint);
            bundle.putFloat("aroundRadius", f);
            bundle.putInt("searchSize", i);
            bundle.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str3);
            a(3, bundle, 0L);
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "GeoFenceManager", "addNearbyGeoFence");
        }
    }

    public final void b(int i) {
        try {
            synchronized (this.i) {
                try {
                    HandlerC0080a handlerC0080a = this.k;
                    if (handlerC0080a != null) {
                        handlerC0080a.removeMessages(i);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            com.autonavi.aps.amapapi.utils.b.a(th2, "GeoFenceManager", "removeActionHandlerMessage");
        }
    }

    public final void b(GeoFence geoFence) {
        try {
            synchronized (this.z) {
                try {
                    if (this.b != null) {
                        if (this.c == null && geoFence.getPendingIntent() == null) {
                            return;
                        }
                        Intent intent = new Intent();
                        intent.putExtras(a(geoFence, geoFence.getFenceId(), geoFence.getCustomId(), geoFence.getStatus(), 0));
                        String str = this.d;
                        if (str != null) {
                            intent.setAction(str);
                        }
                        intent.setPackage(mf.c(this.b));
                        if (geoFence.getPendingIntent() != null) {
                            geoFence.getPendingIntent().send(this.b, 0, intent);
                        } else {
                            this.c.send(this.b, 0, intent);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            com.autonavi.aps.amapapi.utils.b.a(th2, "GeoFenceManager", "resultTriggerGeoFence");
        }
    }

    public final void a(String str, String str2, String str3, int i, String str4) {
        try {
            j();
            if (i <= 0) {
                i = 10;
            }
            if (i > 25) {
                i = 25;
            }
            Bundle bundle = new Bundle();
            bundle.putString(ba.q, str);
            bundle.putString("poiType", str2);
            bundle.putString("city", str3);
            bundle.putInt("searchSize", i);
            bundle.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str4);
            a(2, bundle, 0L);
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "GeoFenceManager", "addKeywordGeoFence");
        }
    }

    public final void a(String str, String str2) {
        try {
            j();
            Bundle bundle = new Bundle();
            bundle.putString(ba.q, str);
            bundle.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str2);
            a(4, bundle, 0L);
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "GeoFenceManager", "addDistricetGeoFence");
        }
    }

    private static boolean a(int i, String str, String str2, DPoint dPoint) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (i != 1) {
            if (i == 2) {
                if (dPoint == null) {
                    return false;
                }
                if (dPoint.getLatitude() > 90.0d || dPoint.getLatitude() < -90.0d || dPoint.getLongitude() > 180.0d || dPoint.getLongitude() < -180.0d) {
                    a("添加围栏失败", 0, "经纬度错误，传入的纬度：" + dPoint.getLatitude() + "传入的经度:" + dPoint.getLongitude(), new String[0]);
                    return false;
                }
            }
        } else if (TextUtils.isEmpty(str2)) {
            return false;
        }
        return true;
    }

    private static DPoint b(List<DPoint> list) {
        DPoint dPoint = new DPoint();
        if (list == null) {
            return dPoint;
        }
        try {
            double d = 0.0d;
            double d2 = 0.0d;
            for (DPoint dPoint2 : list) {
                d += dPoint2.getLatitude();
                d2 += dPoint2.getLongitude();
            }
            return new DPoint(j.b(d / list.size()), j.b(d2 / list.size()));
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "GeoFenceUtil", "getPolygonCenter");
            return dPoint;
        }
    }

    public final void a() {
        try {
            this.o = false;
            a(10, (Bundle) null, 0L);
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "GeoFenceManager", "removeGeoFence");
        }
    }

    public static float b(DPoint dPoint, List<DPoint> list) {
        float f = Float.MIN_VALUE;
        if (dPoint != null && list != null && !list.isEmpty()) {
            Iterator<DPoint> it = list.iterator();
            while (it.hasNext()) {
                f = Math.max(f, j.a(dPoint, it.next()));
            }
        }
        return f;
    }

    public final boolean a(GeoFence geoFence) {
        try {
            ArrayList<GeoFence> arrayList = this.g;
            if (arrayList != null && !arrayList.isEmpty()) {
                if (!this.g.contains(geoFence)) {
                    return false;
                }
                if (this.g.size() == 1) {
                    this.o = false;
                }
                Bundle bundle = new Bundle();
                bundle.putParcelable("fc", geoFence);
                a(11, bundle, 0L);
                return true;
            }
            this.o = false;
            a(10, (Bundle) null, 0L);
            return true;
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "GeoFenceManager", "removeGeoFence(GeoFence)");
            return false;
        }
    }

    private static boolean b(AMapLocation aMapLocation, List<DPoint> list) {
        if (list.size() < 3) {
            return false;
        }
        return com.autonavi.aps.amapapi.utils.b.a(new DPoint(aMapLocation.getLatitude(), aMapLocation.getLongitude()), list);
    }

    private static boolean b(AMapLocation aMapLocation, GeoFence geoFence) {
        boolean z = false;
        try {
            if (a(aMapLocation, geoFence)) {
                if (geoFence.getEnterTime() == -1) {
                    if (geoFence.getStatus() != 1) {
                        geoFence.setEnterTime(j.b());
                        geoFence.setStatus(1);
                        return true;
                    }
                } else if (geoFence.getStatus() != 3 && j.b() - geoFence.getEnterTime() > 600000) {
                    geoFence.setStatus(3);
                    return true;
                }
            } else if (geoFence.getStatus() != 2) {
                try {
                    geoFence.setStatus(2);
                    geoFence.setEnterTime(-1L);
                    z = true;
                } catch (Throwable th) {
                    th = th;
                    z = true;
                    com.autonavi.aps.amapapi.utils.b.a(th, "Utils", "isFenceStatusChanged");
                    return z;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return z;
    }

    public final void a(String str, boolean z) {
        try {
            j();
            Bundle bundle = new Bundle();
            bundle.putString("fid", str);
            bundle.putBoolean("ab", z);
            a(12, bundle, 0L);
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "GeoFenceManager", "setGeoFenceAble");
        }
    }

    private int a(List<GeoFence> list) {
        try {
            if (this.g == null) {
                this.g = new ArrayList<>();
            }
            Iterator<GeoFence> it = list.iterator();
            while (it.hasNext()) {
                c(it.next());
            }
            return 0;
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "GeoFenceManager", "addGeoFenceList");
            a("添加围栏失败", 8, th.getMessage(), new String[0]);
            return 8;
        }
    }

    public final void a(int i, Bundle bundle, long j) {
        try {
            synchronized (this.i) {
                try {
                    HandlerC0080a handlerC0080a = this.k;
                    if (handlerC0080a != null) {
                        Message obtainMessage = handlerC0080a.obtainMessage();
                        obtainMessage.what = i;
                        obtainMessage.setData(bundle);
                        this.k.sendMessageDelayed(obtainMessage, j);
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "GeoFenceManager", "sendActionHandlerMessage");
        }
    }

    public final void a(int i, Bundle bundle) {
        try {
            synchronized (this.j) {
                try {
                    c cVar = this.h;
                    if (cVar != null) {
                        Message obtainMessage = cVar.obtainMessage();
                        obtainMessage.what = i;
                        obtainMessage.setData(bundle);
                        this.h.sendMessage(obtainMessage);
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "GeoFenceManager", "sendResultHandlerMessage");
        }
    }

    private static Bundle a(GeoFence geoFence, String str, String str2, int i, int i2) {
        Bundle bundle = new Bundle();
        if (str == null) {
            str = "";
        }
        bundle.putString(GeoFence.BUNDLE_KEY_FENCEID, str);
        bundle.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str2);
        bundle.putInt("event", i);
        bundle.putInt(GeoFence.BUNDLE_KEY_LOCERRORCODE, i2);
        bundle.putParcelable(GeoFence.BUNDLE_KEY_FENCE, geoFence);
        return bundle;
    }

    public final void a(AMapLocation aMapLocation) {
        ArrayList<GeoFence> arrayList;
        try {
            if (this.y || (arrayList = this.g) == null || arrayList.isEmpty() || aMapLocation == null || aMapLocation.getErrorCode() != 0) {
                return;
            }
            Iterator<GeoFence> it = this.g.iterator();
            while (it.hasNext()) {
                GeoFence next = it.next();
                if (next.isAble() && b(aMapLocation, next) && a(next, this.f)) {
                    next.setCurrentLocation(aMapLocation);
                    d(next);
                }
            }
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "GeoFenceManager", "doCheckFence");
        }
    }

    private static float a(AMapLocation aMapLocation, List<GeoFence> list) {
        float f = Float.MAX_VALUE;
        if (aMapLocation != null && aMapLocation.getErrorCode() == 0 && list != null && !list.isEmpty()) {
            DPoint dPoint = new DPoint(aMapLocation.getLatitude(), aMapLocation.getLongitude());
            for (GeoFence geoFence : list) {
                if (geoFence.isAble()) {
                    float a2 = j.a(dPoint, geoFence.getCenter());
                    if (a2 > geoFence.getMinDis2Center() && a2 < geoFence.getMaxDis2Center()) {
                        return 0.0f;
                    }
                    if (a2 > geoFence.getMaxDis2Center()) {
                        f = Math.min(f, a2 - geoFence.getMaxDis2Center());
                    }
                    if (a2 < geoFence.getMinDis2Center()) {
                        f = Math.min(f, geoFence.getMinDis2Center() - a2);
                    }
                }
            }
        }
        return f;
    }

    public static float a(DPoint dPoint, List<DPoint> list) {
        float f = Float.MAX_VALUE;
        if (dPoint != null && list != null && !list.isEmpty()) {
            Iterator<DPoint> it = list.iterator();
            while (it.hasNext()) {
                f = Math.min(f, j.a(dPoint, it.next()));
            }
        }
        return f;
    }

    private static boolean a(AMapLocation aMapLocation, DPoint dPoint, float f) {
        return j.a(new double[]{dPoint.getLatitude(), dPoint.getLongitude(), aMapLocation.getLatitude(), aMapLocation.getLongitude()}) <= f;
    }

    private static boolean a(AMapLocation aMapLocation, GeoFence geoFence) {
        boolean z = false;
        try {
            if (j.a(aMapLocation) && geoFence != null && geoFence.getPointList() != null && !geoFence.getPointList().isEmpty()) {
                int type = geoFence.getType();
                if (type != 0) {
                    if (type != 1) {
                        if (type != 2) {
                            if (type != 3) {
                            }
                        }
                    }
                    Iterator<List<DPoint>> it = geoFence.getPointList().iterator();
                    while (it.hasNext()) {
                        if (b(aMapLocation, it.next())) {
                            z = true;
                        }
                    }
                }
                if (a(aMapLocation, geoFence.getCenter(), geoFence.getRadius())) {
                    return true;
                }
            }
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "Utils", "isInGeoFence");
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
    
        if (r4.getStatus() == 3) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean a(com.amap.api.fence.GeoFence r4, int r5) {
        /*
            r0 = r5 & 1
            r1 = 1
            r2 = 0
            if (r0 != r1) goto L10
            int r0 = r4.getStatus()     // Catch: java.lang.Throwable -> Le
            if (r0 != r1) goto L10
            r2 = r1
            goto L10
        Le:
            r4 = move-exception
            goto L28
        L10:
            r0 = r5 & 2
            r3 = 2
            if (r0 != r3) goto L1c
            int r0 = r4.getStatus()     // Catch: java.lang.Throwable -> Le
            if (r0 != r3) goto L1c
            r2 = r1
        L1c:
            r0 = 4
            r5 = r5 & r0
            if (r5 != r0) goto L30
            int r4 = r4.getStatus()     // Catch: java.lang.Throwable -> Le
            r5 = 3
            if (r4 != r5) goto L30
            goto L31
        L28:
            java.lang.String r5 = "Utils"
            java.lang.String r0 = "remindStatus"
            com.autonavi.aps.amapapi.utils.b.a(r4, r5, r0)
            goto L32
        L30:
            r1 = r2
        L31:
            r2 = r1
        L32:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.a.a(com.amap.api.fence.GeoFence, int):boolean");
    }

    public static void a(String str, int i, String str2, String... strArr) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("===========================================\n");
        stringBuffer.append("              " + str + "                ");
        stringBuffer.append("\n");
        stringBuffer.append("-------------------------------------------\n");
        stringBuffer.append("errorCode:".concat(String.valueOf(i)));
        stringBuffer.append("\n");
        stringBuffer.append("错误信息:".concat(String.valueOf(str2)));
        stringBuffer.append("\n");
        if (strArr.length > 0) {
            for (String str3 : strArr) {
                stringBuffer.append(str3);
                stringBuffer.append("\n");
            }
        }
        stringBuffer.append("===========================================\n");
    }
}
