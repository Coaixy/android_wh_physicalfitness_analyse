package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Process;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.autonavi.aps.amapapi.utils.d;
import com.autonavi.aps.amapapi.utils.f;
import com.autonavi.aps.amapapi.utils.h;
import com.autonavi.aps.amapapi.utils.j;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.kuaishou.weapon.p0.t;
import com.umeng.socialize.net.dplus.CommonNetImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class e {
    static boolean g = false;
    Context e;
    private List<Messenger> w;
    private boolean o = false;
    private boolean p = false;

    /* renamed from: a, reason: collision with root package name */
    String f2550a = null;
    b b = null;
    private long q = 0;
    private long r = 0;
    private com.autonavi.aps.amapapi.model.a s = null;
    AMapLocation c = null;
    private long t = 0;
    private int u = 0;
    a d = null;
    private j v = null;
    com.autonavi.aps.amapapi.b f = null;
    HashMap<Messenger, Long> h = new HashMap<>();
    h i = null;
    long j = 0;
    long k = 0;
    private long x = 0;
    private HashMap<String, Boolean> y = new HashMap<>();
    String l = null;
    private boolean z = true;
    private String A = "";
    AMapLocationClientOption m = null;
    AMapLocationClientOption n = new AMapLocationClientOption();

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Removed duplicated region for block: B:56:0x0160 A[Catch: all -> 0x0076, TryCatch #0 {all -> 0x0076, blocks: (B:7:0x0059, B:12:0x0068, B:14:0x007b, B:16:0x0081, B:18:0x0099, B:20:0x009f, B:21:0x00b5, B:22:0x00c3, B:24:0x00c7, B:26:0x00cf, B:28:0x00db, B:29:0x00e4, B:31:0x00ec, B:33:0x00f8, B:34:0x0100, B:36:0x0104, B:38:0x010c, B:40:0x0118, B:42:0x012d, B:43:0x0133, B:44:0x0139, B:45:0x013f, B:46:0x014a, B:47:0x016a, B:55:0x0155, B:56:0x0160, B:70:0x0052), top: B:69:0x0052 }] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x005d  */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void handleMessage(android.os.Message r9) {
            /*
                Method dump skipped, instructions count: 398
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.3nsl.e.a.handleMessage(android.os.Message):void");
        }
    }

    public class b extends HandlerThread {
        public b(String str) {
            super(str);
        }

        @Override // android.os.HandlerThread
        public final void onLooperPrepared() {
            try {
                try {
                    e.this.v = new j(e.this.e);
                } catch (Throwable th) {
                    com.autonavi.aps.amapapi.utils.b.a(th, "APSManager$ActionThread", "init 2");
                }
                try {
                    com.autonavi.aps.amapapi.utils.a.b(e.this.e);
                    com.autonavi.aps.amapapi.utils.a.a(e.this.e);
                } catch (Throwable th2) {
                    com.autonavi.aps.amapapi.utils.b.a(th2, "APSManager$ActionThread", "init 3");
                }
                e.this.f = new com.autonavi.aps.amapapi.b(false);
                super.onLooperPrepared();
            } catch (Throwable th3) {
                com.autonavi.aps.amapapi.utils.b.a(th3, "APSManager$ActionThread", "onLooperPrepared");
            }
        }

        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                super.run();
            } catch (Throwable th) {
                com.autonavi.aps.amapapi.utils.b.a(th, "APSManager$ActionThread", "run");
            }
        }
    }

    public e(Context context) {
        this.e = null;
        this.e = context;
    }

    public static /* synthetic */ com.autonavi.aps.amapapi.model.a b(String str) {
        return a(10, str);
    }

    public static void e() {
        g = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (j.m(this.e)) {
            d.a();
            return;
        }
        try {
            com.autonavi.aps.amapapi.b bVar = this.f;
            if (bVar == null || bVar == null) {
                return;
            }
            bVar.a(this.d);
            this.f.g();
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "ApsServiceCore", "startColl");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        try {
            com.autonavi.aps.amapapi.utils.a.c(this.e);
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "ApsServiceCore", "doCallOtherSer");
        }
    }

    public final void c() {
        HashMap<String, Boolean> hashMap;
        if (this.f == null || (hashMap = this.y) == null || hashMap.isEmpty()) {
            return;
        }
        Iterator<Boolean> it = this.y.values().iterator();
        while (it.hasNext()) {
            if (it.next().booleanValue()) {
                this.f.a(true);
                return;
            }
        }
        this.f.a(false);
    }

    public final void d() {
        try {
            HashMap<Messenger, Long> hashMap = this.h;
            if (hashMap != null) {
                hashMap.clear();
                this.h = null;
            }
            try {
                List<Messenger> list = this.w;
                if (list != null) {
                    list.clear();
                }
            } catch (Throwable th) {
                com.autonavi.aps.amapapi.utils.b.a(th, "apm", "des1");
            }
            j jVar = this.v;
            if (jVar != null) {
                jVar.c();
                this.v = null;
            }
            this.o = false;
            this.p = false;
            this.f.e();
            a aVar = this.d;
            if (aVar != null) {
                aVar.removeCallbacksAndMessages(null);
            }
            this.d = null;
            b bVar = this.b;
            if (bVar != null) {
                try {
                    f.a(bVar, (Class<?>) HandlerThread.class, "quitSafely", new Object[0]);
                } catch (Throwable unused) {
                    this.b.quit();
                }
            }
            this.b = null;
            if (this.i != null && this.j != 0 && this.k != 0) {
                long b2 = j.b() - this.j;
                h.a(this.e, this.i.c(this.e), this.i.d(this.e), this.k, b2);
                this.i.e(this.e);
            }
            HashMap<String, Boolean> hashMap2 = this.y;
            if (hashMap2 != null) {
                hashMap2.clear();
                this.y = null;
            }
            h.a(this.e);
            nv.b();
            if (g) {
                Process.killProcess(Process.myPid());
            }
        } catch (Throwable th2) {
            com.autonavi.aps.amapapi.utils.b.a(th2, "apm", "tdest");
        }
    }

    public final Handler b() {
        return this.d;
    }

    private void b(Messenger messenger) {
        try {
            this.f.f();
            if (com.autonavi.aps.amapapi.utils.a.l()) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("installMockApp", true);
                a(messenger, 9, bundle);
            }
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "ApsServiceCore", "initAuth");
        }
    }

    public final void a() {
        try {
            this.i = new h();
            b bVar = new b("amapLocCoreThread");
            this.b = bVar;
            bVar.setPriority(5);
            this.b.start();
            this.d = new a(this.b.getLooper());
            this.w = new ArrayList();
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "ApsServiceCore", "onCreate");
        }
    }

    private static AMapLocationClientOption b(Bundle bundle) {
        AMapLocationClientOption aMapLocationClientOption = null;
        try {
            aMapLocationClientOption = com.autonavi.aps.amapapi.utils.b.a(bundle.getBundle("optBundle"));
            try {
                String string = bundle.getString(t.t);
                if (!TextUtils.isEmpty(string)) {
                    mj.a(string);
                }
            } catch (Throwable th) {
                com.autonavi.aps.amapapi.utils.b.a(th, "APSManager", "doLocation setUmidToken");
            }
        } catch (Throwable th2) {
            com.autonavi.aps.amapapi.utils.b.a(th2, "APSManager", "parseBundle");
        }
        return aMapLocationClientOption;
    }

    public final void a(Intent intent) {
        a aVar;
        if (!"true".equals(intent.getStringExtra(CommonNetImpl.AS)) || (aVar = this.d) == null) {
            return;
        }
        aVar.sendEmptyMessageDelayed(9, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Messenger messenger) {
        this.h.remove(messenger);
    }

    private static com.autonavi.aps.amapapi.model.a a(int i, String str) {
        try {
            com.autonavi.aps.amapapi.model.a aVar = new com.autonavi.aps.amapapi.model.a("");
            aVar.setErrorCode(i);
            aVar.setLocationDetail(str);
            return aVar;
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "ApsServiceCore", "newInstanceAMapLoc");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(17:26|27|(2:28|29)|(14:34|(1:36)(2:61|(1:63))|37|38|(1:40)|41|(1:43)|44|(2:46|47)(1:59)|48|49|(1:53)|55|56)|64|37|38|(0)|41|(0)|44|(0)(0)|48|49|(2:51|53)|55|56) */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0166, code lost:
    
        r13 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0167, code lost:
    
        com.autonavi.aps.amapapi.utils.b.a(r13, "ApsServiceCore", "fixLastLocation");
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x012b A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:4:0x0008, B:9:0x0010, B:11:0x0029, B:13:0x002f, B:16:0x004a, B:18:0x004f, B:20:0x007c, B:22:0x0089, B:24:0x0092, B:26:0x00a3, B:38:0x0123, B:40:0x012b, B:41:0x0131, B:43:0x0135, B:44:0x0140, B:46:0x0144, B:55:0x016c, B:58:0x0167, B:68:0x00fd, B:49:0x0153, B:51:0x0159, B:53:0x015d, B:29:0x00ac, B:31:0x00bc, B:34:0x00c6, B:36:0x00ce, B:37:0x00f0, B:61:0x00d8, B:63:0x00e1, B:64:0x00e9), top: B:3:0x0008, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0135 A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:4:0x0008, B:9:0x0010, B:11:0x0029, B:13:0x002f, B:16:0x004a, B:18:0x004f, B:20:0x007c, B:22:0x0089, B:24:0x0092, B:26:0x00a3, B:38:0x0123, B:40:0x012b, B:41:0x0131, B:43:0x0135, B:44:0x0140, B:46:0x0144, B:55:0x016c, B:58:0x0167, B:68:0x00fd, B:49:0x0153, B:51:0x0159, B:53:0x015d, B:29:0x00ac, B:31:0x00bc, B:34:0x00c6, B:36:0x00ce, B:37:0x00f0, B:61:0x00d8, B:63:0x00e1, B:64:0x00e9), top: B:3:0x0008, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0144 A[Catch: all -> 0x0047, TRY_LEAVE, TryCatch #2 {all -> 0x0047, blocks: (B:4:0x0008, B:9:0x0010, B:11:0x0029, B:13:0x002f, B:16:0x004a, B:18:0x004f, B:20:0x007c, B:22:0x0089, B:24:0x0092, B:26:0x00a3, B:38:0x0123, B:40:0x012b, B:41:0x0131, B:43:0x0135, B:44:0x0140, B:46:0x0144, B:55:0x016c, B:58:0x0167, B:68:0x00fd, B:49:0x0153, B:51:0x0159, B:53:0x015d, B:29:0x00ac, B:31:0x00bc, B:34:0x00c6, B:36:0x00ce, B:37:0x00f0, B:61:0x00d8, B:63:0x00e1, B:64:0x00e9), top: B:3:0x0008, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(android.os.Messenger r12, android.os.Bundle r13) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.e.b(android.os.Messenger, android.os.Bundle):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Bundle bundle) {
        try {
            if (this.o) {
                com.autonavi.aps.amapapi.b bVar = this.f;
                if (bVar != null) {
                    bVar.a();
                    return;
                }
                return;
            }
            com.autonavi.aps.amapapi.utils.b.a(this.e);
            if (bundle != null) {
                this.n = com.autonavi.aps.amapapi.utils.b.a(bundle.getBundle("optBundle"));
            }
            this.f.a(this.e);
            this.f.b();
            a(this.n);
            this.f.c();
            this.o = true;
            this.z = true;
            this.A = "";
            List<Messenger> list = this.w;
            if (list == null || list.size() <= 0) {
                return;
            }
            f();
        } catch (Throwable th) {
            this.z = false;
            th.printStackTrace();
            this.A = th.getMessage();
            com.autonavi.aps.amapapi.utils.b.a(th, "ApsServiceCore", "init");
        }
    }

    private void a(AMapLocationClientOption aMapLocationClientOption) {
        try {
            com.autonavi.aps.amapapi.b bVar = this.f;
            if (bVar != null) {
                bVar.a(aMapLocationClientOption);
            }
            if (aMapLocationClientOption != null) {
                g = aMapLocationClientOption.isKillProcess();
                if (this.m != null) {
                    if (aMapLocationClientOption.isOffset() != this.m.isOffset() || aMapLocationClientOption.isNeedAddress() != this.m.isNeedAddress() || aMapLocationClientOption.isLocationCacheEnable() != this.m.isLocationCacheEnable() || this.m.getGeoLanguage() != aMapLocationClientOption.getGeoLanguage()) {
                        this.r = 0L;
                    }
                    if (aMapLocationClientOption.isOffset() != this.m.isOffset() || this.m.getGeoLanguage() != aMapLocationClientOption.getGeoLanguage()) {
                        this.c = null;
                    }
                }
                this.m = aMapLocationClientOption;
            }
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "ApsServiceCore", "setExtra");
        }
    }

    private static void a(Messenger messenger, int i, Bundle bundle) {
        if (messenger != null) {
            try {
                Message obtain = Message.obtain();
                obtain.setData(bundle);
                obtain.what = i;
                messenger.send(obtain);
            } catch (Throwable th) {
                com.autonavi.aps.amapapi.utils.b.a(th, "ApsServiceCore", "sendMessage");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Messenger messenger, Bundle bundle) {
        if (bundle != null) {
            try {
                if (bundle.isEmpty() || this.p) {
                    return;
                }
                this.p = true;
                b(messenger);
            } catch (Throwable th) {
                com.autonavi.aps.amapapi.utils.b.a(th, "ApsServiceCore", "doInitAuth");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Messenger messenger, AMapLocation aMapLocation, String str, com.autonavi.aps.amapapi.a aVar) {
        Bundle bundle = new Bundle();
        bundle.setClassLoader(AMapLocation.class.getClassLoader());
        bundle.putParcelable("loc", aMapLocation);
        bundle.putString("nb", str);
        bundle.putParcelable("statics", aVar);
        this.h.put(messenger, Long.valueOf(j.b()));
        a(messenger, 1, bundle);
    }

    public final void b(Intent intent) {
        String stringExtra = intent.getStringExtra("a");
        if (!TextUtils.isEmpty(stringExtra)) {
            mg.a(this.e, stringExtra);
        }
        String stringExtra2 = intent.getStringExtra("b");
        this.f2550a = stringExtra2;
        mf.a(stringExtra2);
        String stringExtra3 = intent.getStringExtra(t.t);
        if (TextUtils.isEmpty(stringExtra3)) {
            return;
        }
        mj.a(stringExtra3);
    }

    public final void a(Messenger messenger, Bundle bundle, String str, int i) {
        AMapLocationClientOption b2;
        float f;
        AMapLocation aMapLocation;
        if (bundle != null) {
            try {
                if (bundle.isEmpty()) {
                    return;
                }
                double d = bundle.getDouble(com.umeng.analytics.pro.f.C);
                double d2 = bundle.getDouble("lon");
                float f2 = bundle.getFloat("radius");
                long j = bundle.getLong(CrashHianalyticsData.TIME);
                if ("FINE_LOC".equals(str)) {
                    if (i == 1) {
                        aMapLocation = new AMapLocation(GeocodeSearch.GPS);
                        aMapLocation.setLocationType(1);
                    } else if (i == 12) {
                        AMapLocation aMapLocation2 = new AMapLocation("network");
                        aMapLocation2.setLocationType(12);
                        aMapLocation = aMapLocation2;
                    } else {
                        aMapLocation = null;
                    }
                    aMapLocation.setLatitude(d);
                    aMapLocation.setLongitude(d2);
                    aMapLocation.setAccuracy(f2);
                    aMapLocation.setTime(j);
                    this.f.a(aMapLocation);
                }
                if (com.autonavi.aps.amapapi.utils.a.h() && (b2 = b(bundle)) != null && b2.isNeedAddress()) {
                    a(b2);
                    AMapLocation aMapLocation3 = this.c;
                    if (aMapLocation3 != null) {
                        f = j.a(new double[]{d, d2, aMapLocation3.getLatitude(), this.c.getLongitude()});
                        if (f < com.autonavi.aps.amapapi.utils.a.i() * 3) {
                            a(messenger, str, i);
                        }
                    } else {
                        f = -1.0f;
                    }
                    if (f == -1.0f || (f > com.autonavi.aps.amapapi.utils.a.i() && j.b() - this.x > com.autonavi.aps.amapapi.utils.a.j() * 1000)) {
                        a(bundle);
                        this.c = this.f.a(d, d2);
                        this.x = j.b();
                        AMapLocation aMapLocation4 = this.c;
                        if (aMapLocation4 == null || TextUtils.isEmpty(aMapLocation4.getAdCode())) {
                            return;
                        }
                        a(messenger, str, i);
                    }
                }
            } catch (Throwable th) {
                com.autonavi.aps.amapapi.utils.b.a(th, "ApsServiceCore", "doLocationGeo");
            }
        }
    }

    private void a(Messenger messenger, String str, int i) {
        Bundle bundle = new Bundle();
        bundle.setClassLoader(AMapLocation.class.getClassLoader());
        bundle.putInt("I_MAX_GEO_DIS", com.autonavi.aps.amapapi.utils.a.i() * 3);
        bundle.putInt("I_MIN_GEO_DIS", com.autonavi.aps.amapapi.utils.a.i());
        bundle.putParcelable("loc", this.c);
        if ("COARSE_LOC".equals(str)) {
            a(messenger, 103, bundle);
        } else if (i == 1) {
            a(messenger, 6, bundle);
        } else if (i == 12) {
            a(messenger, 18, bundle);
        }
    }

    public final boolean a(String str) {
        if (TextUtils.isEmpty(this.l)) {
            this.l = com.autonavi.aps.amapapi.utils.b.b(this.e);
        }
        return !TextUtils.isEmpty(str) && str.equals(this.l);
    }
}
