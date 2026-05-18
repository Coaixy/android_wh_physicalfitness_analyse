package com.amap.api.col.p0003nsl;

import android.app.Application;
import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.location.AMapLocationQualityReport;
import com.amap.api.location.APSService;
import com.amap.api.location.UmidtokenInfo;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.autonavi.aps.amapapi.utils.f;
import com.autonavi.aps.amapapi.utils.g;
import com.autonavi.aps.amapapi.utils.h;
import com.autonavi.aps.amapapi.utils.j;
import com.kuaishou.weapon.p0.t;
import com.yfanads.android.utils.YFAdsConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class d {
    private static boolean J = true;
    private static boolean L = false;
    private static AtomicBoolean N = new AtomicBoolean(false);
    public static volatile boolean g = false;
    private Context E;
    private g G;

    /* renamed from: a, reason: collision with root package name */
    com.autonavi.aps.amapapi.model.a f2523a;
    public c c;
    j l;
    Intent o;
    AMapLocationClientOption b = new AMapLocationClientOption();
    h d = null;
    private k F = null;
    private boolean H = false;
    private volatile boolean I = false;
    ArrayList<AMapLocationListener> e = new ArrayList<>();
    boolean f = false;
    public boolean h = true;
    public boolean i = true;
    public boolean j = true;
    public boolean k = true;
    Messenger m = null;
    Messenger n = null;
    int p = 0;
    private boolean K = true;
    b q = null;
    boolean r = false;
    AMapLocationClientOption.AMapLocationMode s = AMapLocationClientOption.AMapLocationMode.Hight_Accuracy;
    Object t = new Object();
    h u = null;
    boolean v = false;
    e w = null;
    private boolean M = false;
    private AMapLocationClientOption O = new AMapLocationClientOption();
    private i P = null;
    String x = null;
    private ServiceConnection Q = new ServiceConnection() { // from class: com.amap.api.col.3nsl.d.2
        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                d.this.m = new Messenger(iBinder);
                d.this.H = true;
                d.this.v = true;
            } catch (Throwable th) {
                com.autonavi.aps.amapapi.utils.b.a(th, "ALManager", "onServiceConnected");
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            d dVar = d.this;
            dVar.m = null;
            dVar.H = false;
        }
    };
    AMapLocationQualityReport y = null;
    boolean z = false;
    boolean A = false;
    private volatile boolean R = false;
    a B = null;
    String C = null;
    boolean D = false;

    /* renamed from: com.amap.api.col.3nsl.d$3, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2526a;

        static {
            int[] iArr = new int[AMapLocationClientOption.AMapLocationMode.values().length];
            f2526a = iArr;
            try {
                iArr[AMapLocationClientOption.AMapLocationMode.Battery_Saving.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2526a[AMapLocationClientOption.AMapLocationMode.Device_Sensors.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2526a[AMapLocationClientOption.AMapLocationMode.Hight_Accuracy.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0 */
        /* JADX WARN: Type inference failed for: r0v1 */
        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r0v8 */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            ?? r0 = 0;
            try {
                super.handleMessage(message);
                if (com.autonavi.aps.amapapi.utils.a.h) {
                    Log.e("AMapLocationClient", "SERVICE_NOT_AVAILABLE");
                }
                int i = message.what;
                if (i == 11) {
                    d.this.a(message.getData());
                    return;
                }
                if (i == 12) {
                    d.this.b(message);
                    return;
                }
                if (i == 16) {
                    d.this.c(message);
                    return;
                }
                if (i == 1011) {
                    d.this.a(14, (Bundle) null);
                    d.this.g();
                    return;
                }
                try {
                    switch (i) {
                        case 1002:
                            d.this.c((AMapLocationListener) message.obj);
                            break;
                        case 1003:
                            d.this.j();
                            d.this.a(13, (Bundle) null);
                            break;
                        case 1004:
                            d.this.l();
                            d.this.a(14, (Bundle) null);
                            break;
                        case 1005:
                            d.this.d((AMapLocationListener) message.obj);
                            break;
                        default:
                            switch (i) {
                                case 1014:
                                    d.this.a(message);
                                    break;
                                case 1015:
                                    d dVar = d.this;
                                    dVar.d.a(dVar.b);
                                    d.this.a(1025, (Object) null, 300000L);
                                    break;
                                case 1016:
                                    if (!j.m(d.this.E)) {
                                        if (!d.this.d.b()) {
                                            d.this.n();
                                            break;
                                        } else {
                                            d.this.a(1016, (Object) null, 1000L);
                                            break;
                                        }
                                    } else {
                                        com.autonavi.aps.amapapi.utils.d.a();
                                        d.this.r();
                                        break;
                                    }
                                case 1017:
                                    d.this.d.a();
                                    d.this.a(1025);
                                    break;
                                case 1018:
                                    d dVar2 = d.this;
                                    AMapLocationClientOption aMapLocationClientOption = (AMapLocationClientOption) message.obj;
                                    dVar2.b = aMapLocationClientOption;
                                    if (aMapLocationClientOption != null) {
                                        dVar2.s();
                                        break;
                                    }
                                    break;
                                default:
                                    switch (i) {
                                        case 1023:
                                            d.this.d(message);
                                            break;
                                        case 1024:
                                            d.this.e(message);
                                            break;
                                        case 1025:
                                            if (d.this.d.f()) {
                                                d.this.d.a();
                                                d dVar3 = d.this;
                                                dVar3.d.a(dVar3.b);
                                            }
                                            d.this.a(1025, (Object) null, 300000L);
                                            break;
                                        case 1026:
                                            com.autonavi.aps.amapapi.utils.d.b();
                                            d.this.G.a(d.this.b);
                                            break;
                                        case 1027:
                                            d.this.G.a();
                                            break;
                                        case 1028:
                                            d.this.g((AMapLocation) message.obj);
                                            break;
                                        case 1029:
                                            Bundle bundle = new Bundle();
                                            bundle.putString("objHash", Integer.toString(System.identityHashCode(this)));
                                            d.this.a(16, bundle);
                                            break;
                                        case 1030:
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putString("objHash", Integer.toString(System.identityHashCode(this)));
                                            d.this.a(17, bundle2);
                                            break;
                                        case 1031:
                                            if (d.this.b.isSysNetworkLocEnable()) {
                                                d.this.F.a(d.this.b);
                                                d.this.a(1033, (Object) null, 300000L);
                                                break;
                                            }
                                            break;
                                        case 1032:
                                            d.this.F.a();
                                            d.this.a(1033);
                                            break;
                                        case 1033:
                                            if (d.this.F.b()) {
                                                d.this.F.a();
                                                d.this.F.a(d.this.b);
                                            }
                                            d.this.a(1033, (Object) null, 300000L);
                                            break;
                                        case 1034:
                                            Bundle data = message.getData();
                                            AMapLocation aMapLocation = (AMapLocation) data.getParcelable("mapLoc");
                                            com.autonavi.aps.amapapi.a aVar = (com.autonavi.aps.amapapi.a) data.getParcelable("entity");
                                            data.getSerializable(YFAdsConst.REPORT_EX);
                                            d.this.a(aMapLocation, aVar);
                                            break;
                                    }
                            }
                    }
                } catch (Throwable th) {
                    r0 = message;
                    th = th;
                    if (r0 == 0) {
                        r0 = "handleMessage";
                    }
                    com.autonavi.aps.amapapi.utils.b.a(th, "AMapLocationManage$MHandlerr", r0);
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public static class b extends HandlerThread {

        /* renamed from: a, reason: collision with root package name */
        d f2528a;

        public b(String str, d dVar) {
            super(str);
            this.f2528a = dVar;
        }

        @Override // android.os.HandlerThread
        public final void onLooperPrepared() {
            try {
                this.f2528a.l.a();
                g.a(this.f2528a.E);
                this.f2528a.p();
                d dVar = this.f2528a;
                if (dVar != null && dVar.E != null) {
                    com.autonavi.aps.amapapi.utils.a.b(this.f2528a.E);
                    com.autonavi.aps.amapapi.utils.a.a(this.f2528a.E);
                }
                super.onLooperPrepared();
            } catch (Throwable unused) {
            }
        }

        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                super.run();
            } catch (Throwable unused) {
            }
        }
    }

    public d(Context context, Intent intent, Looper looper) {
        this.o = null;
        this.E = context;
        this.o = intent;
        b(looper);
    }

    private void k() {
        AMapLocation aMapLocation = new AMapLocation("");
        aMapLocation.setErrorCode(12);
        aMapLocation.setLocationDetail("定位权限被禁用,请授予应用定位权限 #1201");
        if (this.y == null) {
            this.y = new AMapLocationQualityReport();
        }
        AMapLocationQualityReport aMapLocationQualityReport = new AMapLocationQualityReport();
        this.y = aMapLocationQualityReport;
        aMapLocationQualityReport.setGpsStatus(4);
        this.y.setGPSSatellites(0);
        this.y.setLocationMode(this.b.getLocationMode());
        this.y.setWifiAble(j.g(this.E));
        this.y.setNetworkType(j.h(this.E));
        this.y.setNetUseTime(0L);
        aMapLocation.setLocationQualityReport(this.y);
        h.a((String) null, 2121);
        d(aMapLocation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        try {
            com.autonavi.aps.amapapi.utils.d.c();
            a(1025);
            a(1033);
            h hVar = this.d;
            if (hVar != null) {
                hVar.a();
            }
            k kVar = this.F;
            if (kVar != null) {
                kVar.a();
            }
            g gVar = this.G;
            if (gVar != null) {
                gVar.a();
            }
            a(1016);
            a(1030, (Object) null, 0L);
            this.I = false;
            this.p = 0;
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "ALManager", "stopLocation");
        }
    }

    private void m() {
        com.autonavi.aps.amapapi.model.a b2 = b(new com.autonavi.aps.amapapi.b(true));
        if (i()) {
            Bundle bundle = new Bundle();
            String str = (b2 == null || !(b2.getLocationType() == 2 || b2.getLocationType() == 4)) ? "0" : "1";
            bundle.putBundle("optBundle", com.autonavi.aps.amapapi.utils.b.a(this.b));
            bundle.putString("isCacheLoc", str);
            a(0, bundle);
            if (this.I) {
                a(13, (Bundle) null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        try {
            if (J || !(this.v || this.R)) {
                J = false;
                this.R = true;
                m();
            } else {
                try {
                    if (this.v && !a() && !this.A) {
                        this.A = true;
                        p();
                    }
                } catch (Throwable th) {
                    this.A = true;
                    com.autonavi.aps.amapapi.utils.b.a(th, "ALManager", "doLBSLocation reStartService");
                }
                if (i()) {
                    this.A = false;
                    Bundle bundle = new Bundle();
                    bundle.putBundle("optBundle", com.autonavi.aps.amapapi.utils.b.a(this.b));
                    bundle.putString(t.t, UmidtokenInfo.getUmidtoken());
                    if (!this.d.b()) {
                        a(1, bundle);
                    }
                }
            }
        } catch (Throwable th2) {
            try {
                com.autonavi.aps.amapapi.utils.b.a(th2, "ALManager", "doLBSLocation");
                try {
                    if (this.b.isOnceLocation()) {
                        return;
                    }
                    o();
                } catch (Throwable unused) {
                }
            } finally {
                try {
                    if (!this.b.isOnceLocation()) {
                        o();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
    }

    private void o() {
        if (this.b.getLocationMode() != AMapLocationClientOption.AMapLocationMode.Device_Sensors) {
            a(1016, (Object) null, this.b.getInterval() >= 1000 ? this.b.getInterval() : 1000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        try {
            if (this.n == null) {
                this.n = new Messenger(this.c);
            }
            a(q());
        } catch (Throwable unused) {
        }
    }

    private Intent q() {
        String str;
        if (this.o == null) {
            this.o = new Intent(this.E, (Class<?>) APSService.class);
        }
        try {
            str = !TextUtils.isEmpty(AMapLocationClientOption.getAPIKEY()) ? AMapLocationClientOption.getAPIKEY() : mf.f(this.E);
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "ALManager", "startServiceImpl p2");
            str = "";
        }
        this.o.putExtra("a", str);
        this.o.putExtra("b", mf.c(this.E));
        this.o.putExtra(t.t, UmidtokenInfo.getUmidtoken());
        return this.o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        try {
            StringBuilder sb = new StringBuilder();
            new com.autonavi.aps.amapapi.a().f("#2001");
            sb.append("模糊权限下不支持低功耗定位#2001");
            h.a((String) null, 2153);
            com.autonavi.aps.amapapi.model.a aVar = new com.autonavi.aps.amapapi.model.a("");
            aVar.setErrorCode(20);
            aVar.setLocationDetail(sb.toString());
            g(aVar);
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "ALManager", "apsLocation:callback");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        this.d.b(this.b);
        this.G.b(this.b);
        if (this.I && !this.b.getLocationMode().equals(this.s)) {
            l();
            j();
        }
        this.s = this.b.getLocationMode();
        if (this.u != null) {
            if (this.b.isOnceLocation()) {
                this.u.a(this.E, 0);
            } else {
                this.u.a(this.E, 1);
            }
            this.u.a(this.E, this.b);
        }
    }

    private boolean t() {
        int i;
        if (!j.j(this.E)) {
            return true;
        }
        try {
            i = f.b(((Application) this.E.getApplicationContext()).getBaseContext(), "checkSelfPermission", "android.permission.FOREGROUND_SERVICE");
        } catch (Throwable unused) {
            i = -1;
        }
        return i == 0;
    }

    public class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            c cVar;
            c cVar2;
            try {
                super.handleMessage(message);
                d dVar = d.this;
                if (dVar.r) {
                    return;
                }
                int i = message.what;
                if (i == 1) {
                    Message obtainMessage = dVar.B.obtainMessage();
                    obtainMessage.what = 11;
                    obtainMessage.setData(message.getData());
                    d.this.B.sendMessage(obtainMessage);
                    return;
                }
                if (i != 2) {
                    if (i != 17) {
                        if (i == 18) {
                            Bundle data = message.getData();
                            if (d.this.F != null) {
                                d.this.F.a(data);
                                return;
                            }
                            return;
                        }
                        switch (i) {
                            case 5:
                                Bundle data2 = message.getData();
                                data2.putBundle("optBundle", com.autonavi.aps.amapapi.utils.b.a(d.this.b));
                                d.this.a(10, data2);
                                break;
                            case 6:
                                Bundle data3 = message.getData();
                                h hVar = d.this.d;
                                if (hVar != null) {
                                    hVar.a(data3);
                                    break;
                                }
                                break;
                            case 7:
                                d.this.K = message.getData().getBoolean("ngpsAble");
                                break;
                            case 8:
                                h.a((String) null, 2141);
                                break;
                            case 9:
                                boolean unused = d.L = message.getData().getBoolean("installMockApp");
                                break;
                            case 10:
                                dVar.a((AMapLocation) message.obj);
                                break;
                            default:
                                switch (i) {
                                    case 13:
                                        com.autonavi.aps.amapapi.model.a aVar = dVar.f2523a;
                                        if (aVar == null) {
                                            AMapLocation aMapLocation = new AMapLocation("LBS");
                                            aMapLocation.setErrorCode(33);
                                            d.this.a(aMapLocation);
                                            break;
                                        } else {
                                            dVar.a(aVar);
                                            break;
                                        }
                                    case 14:
                                        Bundle data4 = message.getData();
                                        data4.putBundle("optBundle", com.autonavi.aps.amapapi.utils.b.a(d.this.b));
                                        d.this.a(18, data4);
                                        break;
                                    case 15:
                                        break;
                                    default:
                                        switch (i) {
                                            case 100:
                                                h.a((String) null, 2155);
                                                break;
                                            case 102:
                                                Bundle data5 = message.getData();
                                                data5.putBundle("optBundle", com.autonavi.aps.amapapi.utils.b.a(d.this.b));
                                                d.this.a(15, data5);
                                                break;
                                            case 103:
                                                Bundle data6 = message.getData();
                                                if (d.this.G != null) {
                                                    d.this.G.a(data6);
                                                    break;
                                                }
                                                break;
                                        }
                                        Message obtain = Message.obtain();
                                        obtain.what = 1028;
                                        obtain.obj = message.obj;
                                        d.this.B.sendMessage(obtain);
                                        if (d.this.O != null && d.this.O.getCacheCallBack() && (cVar2 = d.this.c) != null) {
                                            cVar2.removeMessages(13);
                                            break;
                                        }
                                        break;
                                }
                        }
                        return;
                    }
                    h.a((String) null, 2131);
                    Message obtain2 = Message.obtain();
                    obtain2.what = 16;
                    obtain2.obj = message.obj;
                    d.this.B.sendMessage(obtain2);
                    return;
                }
                Message obtain3 = Message.obtain();
                obtain3.what = 12;
                obtain3.obj = message.obj;
                d.this.B.sendMessage(obtain3);
                if (d.this.O == null || !d.this.O.getCacheCallBack() || (cVar = d.this.c) == null) {
                    return;
                }
                cVar.removeMessages(13);
            } catch (Throwable th) {
                com.autonavi.aps.amapapi.utils.b.a(th, "AmapLocationManager$MainHandler", 0 == 0 ? "handleMessage" : null);
            }
        }

        public c() {
        }
    }

    private void h() {
        synchronized (this.t) {
            try {
                a aVar = this.B;
                if (aVar != null) {
                    aVar.removeCallbacksAndMessages(null);
                }
                this.B = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean i() {
        boolean z = false;
        int i = 0;
        while (this.m == null) {
            try {
                Thread.sleep(100L);
                i++;
                if (i >= 50) {
                    break;
                }
            } catch (Throwable th) {
                com.autonavi.aps.amapapi.utils.b.a(th, "ALManager", "checkAPSManager");
            }
        }
        if (this.m == null) {
            Message obtain = Message.obtain();
            Bundle bundle = new Bundle();
            AMapLocation aMapLocation = new AMapLocation("");
            aMapLocation.setErrorCode(10);
            if (j.k(this.E.getApplicationContext())) {
                aMapLocation.setLocationDetail("启动ApsServcie失败#1001");
            } else {
                aMapLocation.setLocationDetail("请检查配置文件是否配置服务，并且manifest中service标签是否配置在application标签内#1003");
            }
            bundle.putParcelable("loc", aMapLocation);
            obtain.setData(bundle);
            obtain.what = 1;
            this.c.sendMessage(obtain);
        } else {
            z = true;
        }
        if (!z) {
            if (j.k(this.E.getApplicationContext())) {
                h.a((String) null, AMapException.CODE_AMAP_NEARBY_KEY_NOT_BIND);
            } else {
                h.a((String) null, 2103);
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void j() {
        try {
            int i = Build.VERSION.SDK_INT;
            if (i < 29) {
                if (!j.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19DT0FSU0VfTE9DQVRJT04=")) {
                    if (j.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O")) {
                    }
                    k();
                }
            }
            if ((i >= 31 || i < 29 || this.E.getApplicationInfo().targetSdkVersion < 29 || j.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O")) && ((i >= 31 || i < 29 || this.E.getApplicationInfo().targetSdkVersion >= 29 || j.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19DT0FSU0VfTE9DQVRJT04=") || j.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O")) && (i < 31 || j.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19DT0FSU0VfTE9DQVRJT04=") || j.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O")))) {
                if (this.b == null) {
                    this.b = new AMapLocationClientOption();
                }
                if (this.I) {
                    return;
                }
                this.I = true;
                com.autonavi.aps.amapapi.utils.d.c();
                long j = 0;
                a(1029, (Object) null, 0L);
                int i2 = AnonymousClass3.f2526a[this.b.getLocationMode().ordinal()];
                if (i2 == 1) {
                    a(1027, (Object) null, 0L);
                    a(1017, (Object) null, 0L);
                    a(1016, (Object) null, 0L);
                    a(1031, (Object) null, 0L);
                    return;
                }
                if (i2 == 2) {
                    if (j.m(this.E)) {
                        a(1016);
                        a(1017, (Object) null, 0L);
                        a(1032, (Object) null, 0L);
                        a(1026, (Object) null, 0L);
                        return;
                    }
                    a(1016);
                    a(1027, (Object) null, 0L);
                    a(1032, (Object) null, 0L);
                    a(1015, (Object) null, 0L);
                    return;
                }
                if (i2 == 3) {
                    if (j.m(this.E)) {
                        a(1016);
                        a(1017, (Object) null, 0L);
                        a(1032, (Object) null, 0L);
                        a(1026, (Object) null, 0L);
                        return;
                    }
                    a(1027, (Object) null, 0L);
                    a(1015, (Object) null, 0L);
                    if (this.b.isGpsFirst() && this.b.isOnceLocation()) {
                        j = this.b.getGpsFirstTimeout();
                    }
                    a(1016, (Object) null, j);
                    a(1031, (Object) null, j);
                }
                return;
            }
            k();
        } finally {
        }
    }

    public final void f() {
        try {
            i iVar = this.P;
            if (iVar != null) {
                iVar.b();
                this.P = null;
            }
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "ALManager", "stopAssistantLocation");
        }
    }

    public final void g() {
        a(12, (Bundle) null);
        this.h = true;
        this.j = true;
        this.i = true;
        this.k = true;
        this.H = false;
        this.v = false;
        l();
        h hVar = this.u;
        if (hVar != null) {
            hVar.b(this.E);
        }
        g.a(this.E).a();
        h.a(this.E);
        e eVar = this.w;
        if (eVar != null) {
            eVar.b().sendEmptyMessage(11);
        } else {
            ServiceConnection serviceConnection = this.Q;
            if (serviceConnection != null) {
                this.E.unbindService(serviceConnection);
            }
        }
        try {
            if (this.D) {
                this.E.stopService(q());
            }
        } catch (Throwable unused) {
        }
        this.D = false;
        ArrayList<AMapLocationListener> arrayList = this.e;
        if (arrayList != null) {
            arrayList.clear();
            this.e = null;
        }
        this.Q = null;
        h();
        b bVar = this.q;
        if (bVar != null) {
            try {
                f.a(bVar, (Class<?>) HandlerThread.class, "quitSafely", new Object[0]);
            } catch (Throwable unused2) {
                this.q.quit();
            }
        }
        this.q = null;
        c cVar = this.c;
        if (cVar != null) {
            cVar.removeCallbacksAndMessages(null);
        }
        j jVar = this.l;
        if (jVar != null) {
            jVar.c();
            this.l = null;
        }
    }

    public final void c() {
        try {
            a(1004, (Object) null, 0L);
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "ALManager", "stopLocation");
        }
    }

    public final void d() {
        try {
            i iVar = this.P;
            if (iVar != null) {
                iVar.b();
                this.P = null;
            }
            a(1011, (Object) null, 0L);
            this.r = true;
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "ALManager", "onDestroy");
        }
    }

    public final AMapLocation e() {
        AMapLocation aMapLocation = null;
        try {
            j jVar = this.l;
            if (jVar != null && (aMapLocation = jVar.b()) != null) {
                aMapLocation.setTrustedLevel(3);
            }
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "ALManager", "getLastKnownLocation");
        }
        return aMapLocation;
    }

    private void c(AMapLocation aMapLocation) {
        StringBuilder sb;
        if (aMapLocation != null) {
            try {
                String locationDetail = aMapLocation.getLocationDetail();
                if (TextUtils.isEmpty(locationDetail)) {
                    sb = new StringBuilder();
                } else {
                    sb = new StringBuilder(locationDetail);
                }
                boolean c2 = j.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF");
                boolean c3 = j.c(this.E, "WYW5kcm9pZC5wZXJtaXNzaW9uLkNIQU5HRV9XSUZJX1NUQVRF");
                boolean c4 = j.c(this.E, "WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19MT0NBVElPTl9FWFRSQV9DT01NQU5EUw==");
                boolean c5 = j.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU=");
                boolean c6 = j.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O");
                boolean c7 = j.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19DT0FSU0VfTE9DQVRJT04=");
                sb.append(c2 ? "#pm1" : "#pm0");
                sb.append(c3 ? "1" : "0");
                sb.append(c4 ? "1" : "0");
                sb.append(c5 ? "1" : "0");
                sb.append(c6 ? "1" : "0");
                sb.append(c7 ? "1" : "0");
                aMapLocation.setLocationDetail(sb.toString());
            } catch (Throwable unused) {
                com.autonavi.aps.amapapi.utils.d.b();
            }
        }
    }

    private void f(AMapLocation aMapLocation) {
        AMapLocation a2;
        if (aMapLocation == null) {
            return;
        }
        try {
            com.autonavi.aps.amapapi.storage.b bVar = j.b;
            if (bVar == null) {
                j jVar = this.l;
                a2 = jVar != null ? jVar.b() : null;
            } else {
                a2 = bVar.a();
            }
            h.a(a2, aMapLocation);
        } catch (Throwable unused) {
        }
    }

    private synchronized void e(AMapLocation aMapLocation) {
        if (aMapLocation == null) {
            try {
                aMapLocation = new AMapLocation("");
                aMapLocation.setErrorCode(8);
                aMapLocation.setLocationDetail("coarse amapLocation is null#2005");
            } catch (Throwable th) {
                com.autonavi.aps.amapapi.utils.b.a(th, "ALManager", "handlerCoarseLocation part2");
                return;
            }
        }
        if (this.y == null) {
            this.y = new AMapLocationQualityReport();
        }
        this.y.setLocationMode(this.b.getLocationMode());
        if (this.G != null) {
            this.y.setGPSSatellites(aMapLocation.getSatellites());
            this.y.setGpsStatus(this.G.b());
        }
        this.y.setWifiAble(j.g(this.E));
        this.y.setNetworkType(j.h(this.E));
        this.y.setNetUseTime(0L);
        this.y.setInstallHighDangerMockApp(L);
        aMapLocation.setLocationQualityReport(this.y);
        try {
            if (this.I) {
                h.a(this.E, aMapLocation);
                d(aMapLocation.m17clone());
                g.a(this.E).a(aMapLocation);
                g.a(this.E).b();
            }
        } catch (Throwable th2) {
            com.autonavi.aps.amapapi.utils.b.a(th2, "ALManager", "handlerCoarseLocation part");
        }
        if (this.r) {
            return;
        }
        if (this.G != null) {
            l();
        }
        a(14, (Bundle) null);
    }

    public final void b(AMapLocationListener aMapLocationListener) {
        try {
            a(1005, aMapLocationListener, 0L);
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "ALManager", "unRegisterLocationListener");
        }
    }

    private void d(AMapLocation aMapLocation) {
        Message obtainMessage = this.c.obtainMessage();
        obtainMessage.what = 10;
        obtainMessage.obj = aMapLocation;
        this.c.sendMessage(obtainMessage);
    }

    public final void b() {
        c cVar;
        try {
            if (this.O.getCacheCallBack() && (cVar = this.c) != null) {
                cVar.sendEmptyMessageDelayed(13, this.O.getCacheCallBackTime());
            }
        } catch (Throwable unused) {
        }
        try {
            a(1003, (Object) null, 0L);
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "ALManager", "startLocation");
        }
    }

    public final boolean a() {
        return this.H;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, Object obj, long j) {
        synchronized (this.t) {
            try {
                if (this.B != null) {
                    Message obtain = Message.obtain();
                    obtain.what = i;
                    if (obj instanceof Bundle) {
                        obtain.setData((Bundle) obj);
                    } else {
                        obtain.obj = obj;
                    }
                    this.B.sendMessageDelayed(obtain, j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(AMapLocationListener aMapLocationListener) {
        if (!this.e.isEmpty() && this.e.contains(aMapLocationListener)) {
            this.e.remove(aMapLocationListener);
        }
        if (this.e.isEmpty()) {
            l();
        }
    }

    private void b(Looper looper) {
        try {
            if (looper == null) {
                if (Looper.myLooper() == null) {
                    this.c = new c(this.E.getMainLooper());
                } else {
                    this.c = new c();
                }
            } else {
                this.c = new c(looper);
            }
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "ALManager", "init 1");
        }
        try {
            try {
                this.l = new j(this.E);
            } catch (Throwable th2) {
                com.autonavi.aps.amapapi.utils.b.a(th2, "ALManager", "init 2");
            }
            b bVar = new b("amapLocManagerThread", this);
            this.q = bVar;
            bVar.setPriority(5);
            this.q.start();
            this.B = a(this.q.getLooper());
        } catch (Throwable th3) {
            com.autonavi.aps.amapapi.utils.b.a(th3, "ALManager", "init 5");
        }
        try {
            this.d = new h(this.E, this.c);
            this.F = new k(this.E, this.c);
            this.G = new g(this.E, this.c);
        } catch (Throwable th4) {
            com.autonavi.aps.amapapi.utils.b.a(th4, "ALManager", "init 3");
        }
        if (this.u == null) {
            this.u = new h();
        }
        a(this.E);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(Message message) {
        if (message == null) {
            return;
        }
        try {
            Bundle data = message.getData();
            if (data == null) {
                return;
            }
            int i = data.getInt("i", 0);
            Notification notification = (Notification) data.getParcelable("h");
            Intent q = q();
            q.putExtra("i", i);
            q.putExtra("h", notification);
            q.putExtra("g", 1);
            a(q, true);
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "ALManager", "doEnableBackgroundLocation");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        synchronized (this.t) {
            try {
                a aVar = this.B;
                if (aVar != null) {
                    aVar.removeMessages(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(AMapLocationListener aMapLocationListener) {
        if (aMapLocationListener != null) {
            if (this.e == null) {
                this.e = new ArrayList<>();
            }
            if (this.e.contains(aMapLocationListener)) {
                return;
            }
            this.e.add(aMapLocationListener);
            return;
        }
        throw new IllegalArgumentException("listener参数不能为null");
    }

    private a a(Looper looper) {
        a aVar;
        synchronized (this.t) {
            aVar = new a(looper);
            this.B = aVar;
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Message message) {
        try {
            AMapLocation aMapLocation = (AMapLocation) message.obj;
            aMapLocation.getLongitude();
            aMapLocation.getLatitude();
            com.autonavi.aps.amapapi.utils.d.c();
            if (this.j && this.m != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("optBundle", com.autonavi.aps.amapapi.utils.b.a(this.b));
                a(0, bundle);
                if (this.I) {
                    a(13, (Bundle) null);
                }
                this.j = false;
            }
            if (this.M) {
                a(1034);
                a(aMapLocation, (com.autonavi.aps.amapapi.a) null);
            }
            a(1033);
            a(1033, (Object) null, 300000L);
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "ALManager", "resultNetworkLocationSuccess");
        }
    }

    public final void a(AMapLocationClientOption aMapLocationClientOption) {
        try {
            this.O = aMapLocationClientOption.m18clone();
            a(1018, aMapLocationClientOption.m18clone(), 0L);
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "ALManager", "setLocationOption");
        }
    }

    public final void a(AMapLocationListener aMapLocationListener) {
        try {
            a(1002, aMapLocationListener, 0L);
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "ALManager", "setLocationListener");
        }
    }

    private static void b(AMapLocation aMapLocation) {
        if (aMapLocation == null) {
            return;
        }
        try {
            if (2 == aMapLocation.getLocationType() || 4 == aMapLocation.getLocationType()) {
                long time = aMapLocation.getTime();
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis > time) {
                    aMapLocation.setTime(currentTimeMillis);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final void a(WebView webView) {
        if (this.P == null) {
            this.P = new i(this.E, webView);
        }
        this.P.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(AMapLocation aMapLocation) {
        try {
            if (this.i && this.m != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("optBundle", com.autonavi.aps.amapapi.utils.b.a(this.b));
                a(0, bundle);
                if (this.I) {
                    a(13, (Bundle) null);
                }
                this.i = false;
            }
            e(aMapLocation);
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "ALManager", "resultGpsLocationSuccess");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(Message message) {
        if (message == null) {
            return;
        }
        try {
            Bundle data = message.getData();
            if (data == null) {
                return;
            }
            boolean z = data.getBoolean(nt.j, true);
            Intent q = q();
            q.putExtra(nt.j, z);
            q.putExtra("g", 2);
            a(q, false);
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "ALManager", "doDisableBackgroundLocation");
        }
    }

    private static void a(final Context context) {
        if (N.compareAndSet(false, true)) {
            qc.a().b(new qd() { // from class: com.amap.api.col.3nsl.d.1
                @Override // com.amap.api.col.p0003nsl.qd
                public final void runTask() {
                    mj.l();
                    mj.a(context);
                    mj.f(context);
                }
            });
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:0|1|(26:2|3|4|5|(1:7)|9|10|(1:12)|14|15|16|17|(3:19|(2:21|(2:97|(2:99|(1:103)))(1:23))|104)(1:105)|24|(5:26|27|28|(2:30|(1:32))|34)(1:96)|(3:87|88|89)(1:36)|37|38|(1:42)|(3:44|45|(1:49))|51|52|(1:54)|55|(1:57)|(1:63))|65|66|67|(2:(0)|(1:93))) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.autonavi.aps.amapapi.model.a b(com.autonavi.aps.amapapi.b r14) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.d.b(com.autonavi.aps.amapapi.b):com.autonavi.aps.amapapi.model.a");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, Bundle bundle) {
        if (bundle == null) {
            try {
                bundle = new Bundle();
            } catch (Throwable th) {
                boolean z = (th instanceof IllegalStateException) && th.getMessage().contains("sending message to a Handler on a dead thread");
                if ((th instanceof RemoteException) || z) {
                    this.m = null;
                    this.H = false;
                }
                com.autonavi.aps.amapapi.utils.b.a(th, "ALManager", "sendLocMessage");
                return;
            }
        }
        if (TextUtils.isEmpty(this.x)) {
            this.x = com.autonavi.aps.amapapi.utils.b.b(this.E);
        }
        bundle.putString("c", this.x);
        Message obtain = Message.obtain();
        obtain.what = i;
        obtain.setData(bundle);
        obtain.replyTo = this.n;
        Messenger messenger = this.m;
        if (messenger != null) {
            messenger.send(obtain);
        }
    }

    private void a(Intent intent) {
        try {
            this.E.bindService(intent, this.Q, 1);
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "ALManager", "startServiceImpl");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AMapLocation aMapLocation) {
        try {
            if (aMapLocation.getErrorCode() != 0) {
                aMapLocation.setLocationType(0);
            }
            if (aMapLocation.getErrorCode() == 0) {
                double latitude = aMapLocation.getLatitude();
                double longitude = aMapLocation.getLongitude();
                if ((latitude == 0.0d && longitude == 0.0d) || latitude < -90.0d || latitude > 90.0d || longitude < -180.0d || longitude > 180.0d) {
                    h.a("errorLatLng", aMapLocation.toStr());
                    aMapLocation.setLocationType(0);
                    aMapLocation.setErrorCode(8);
                    aMapLocation.setLocationDetail("LatLng is error#0802");
                }
            }
            if (GeocodeSearch.GPS.equalsIgnoreCase(aMapLocation.getProvider()) || !this.d.b() || "network".equalsIgnoreCase(aMapLocation.getProvider()) || !this.F.c()) {
                aMapLocation.setAltitude(j.c(aMapLocation.getAltitude()));
                aMapLocation.setBearing(j.a(aMapLocation.getBearing()));
                aMapLocation.setSpeed(j.a(aMapLocation.getSpeed()));
                c(aMapLocation);
                b(aMapLocation);
                aMapLocation.getProvider();
                aMapLocation.getLongitude();
                aMapLocation.getLatitude();
                com.autonavi.aps.amapapi.utils.d.c();
                Iterator<AMapLocationListener> it = this.e.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().onLocationChanged(aMapLocation);
                    } catch (Throwable unused) {
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(AMapLocation aMapLocation, com.autonavi.aps.amapapi.a aVar) {
        try {
            com.autonavi.aps.amapapi.utils.d.c();
            if (aMapLocation == null) {
                aMapLocation = new AMapLocation("");
                aMapLocation.setErrorCode(8);
                aMapLocation.setLocationDetail("amapLocation is null#0801");
            }
            if (this.y == null) {
                this.y = new AMapLocationQualityReport();
            }
            this.y.setLocationMode(this.b.getLocationMode());
            h hVar = this.d;
            if (hVar != null) {
                this.y.setGPSSatellites(hVar.e());
                this.y.setGpsStatus(this.d.d());
            }
            this.y.setWifiAble(j.g(this.E));
            this.y.setNetworkType(j.h(this.E));
            if (aMapLocation.getLocationType() == 1 || GeocodeSearch.GPS.equalsIgnoreCase(aMapLocation.getProvider())) {
                this.y.setNetUseTime(0L);
            }
            if (aVar != null) {
                this.y.setNetUseTime(aVar.a());
            }
            this.y.setInstallHighDangerMockApp(L);
            aMapLocation.setLocationQualityReport(this.y);
            try {
                if (this.I) {
                    a(aMapLocation, this.C);
                    if (aVar != null) {
                        aVar.d(j.b());
                    }
                    h.a(this.E, aMapLocation, aVar);
                    h.a(this.E, aMapLocation);
                    d(aMapLocation.m17clone());
                    g.a(this.E).a(aMapLocation);
                    g.a(this.E).b();
                }
            } catch (Throwable th) {
                com.autonavi.aps.amapapi.utils.b.a(th, "ALManager", "handlerLocation part2");
            }
            if (this.r) {
                return;
            }
            if (this.b.isOnceLocation()) {
                l();
                a(14, (Bundle) null);
            }
        } catch (Throwable th2) {
            com.autonavi.aps.amapapi.utils.b.a(th2, "ALManager", "handlerLocation part3");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Message message) {
        try {
            AMapLocation aMapLocation = (AMapLocation) message.obj;
            aMapLocation.getLongitude();
            aMapLocation.getLatitude();
            com.autonavi.aps.amapapi.utils.d.c();
            if (this.h && this.m != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("optBundle", com.autonavi.aps.amapapi.utils.b.a(this.b));
                a(0, bundle);
                if (this.I) {
                    a(13, (Bundle) null);
                }
                this.h = false;
            }
            a(aMapLocation, (com.autonavi.aps.amapapi.a) null);
            a(1025);
            a(1025, (Object) null, 300000L);
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "ALManager", "resultGpsLocationSuccess");
        }
    }

    private void a(AMapLocation aMapLocation, String str) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("loc", aMapLocation);
        bundle.putString("lastLocNb", str);
        a(1014, bundle, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Message message) {
        try {
            Bundle data = message.getData();
            AMapLocation aMapLocation = (AMapLocation) data.getParcelable("loc");
            String string = data.getString("lastLocNb");
            f(aMapLocation);
            if (this.l.a(aMapLocation, string)) {
                this.l.d();
            }
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "ALManager", "doSaveLastLocation");
        }
    }

    private void a(com.autonavi.aps.amapapi.b bVar, com.autonavi.aps.amapapi.a aVar) {
        try {
            bVar.a(this.E);
            bVar.a(this.b);
            bVar.b(aVar);
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "ALManager", "initApsBase");
        }
    }

    private com.autonavi.aps.amapapi.model.a a(com.autonavi.aps.amapapi.b bVar, boolean z) {
        if (!this.b.isLocationCacheEnable()) {
            return null;
        }
        try {
            return bVar.b(z);
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "ALManager", "doFirstCacheLoc");
            return null;
        }
    }

    private static void a(com.autonavi.aps.amapapi.b bVar) {
        try {
            bVar.d();
            bVar.a(new AMapLocationClientOption().setNeedAddress(false));
            bVar.a(true, new com.autonavi.aps.amapapi.a());
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "ALManager", "apsLocation:doFirstNetLocate 2");
        }
    }

    private static void a(com.autonavi.aps.amapapi.b bVar, com.autonavi.aps.amapapi.model.a aVar) {
        if (aVar != null) {
            try {
                if (aVar.getErrorCode() == 0) {
                    bVar.b(aVar);
                }
            } catch (Throwable th) {
                com.autonavi.aps.amapapi.utils.b.a(th, "ALManager", "apsLocation:doFirstAddCache");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(android.os.Bundle r6) {
        /*
            r5 = this;
            r0 = 0
            if (r6 == 0) goto L53
            java.lang.Class<com.amap.api.location.AMapLocation> r1 = com.amap.api.location.AMapLocation.class
            java.lang.ClassLoader r1 = r1.getClassLoader()     // Catch: java.lang.Throwable -> L50
            r6.setClassLoader(r1)     // Catch: java.lang.Throwable -> L50
            java.lang.String r1 = "loc"
            android.os.Parcelable r1 = r6.getParcelable(r1)     // Catch: java.lang.Throwable -> L50
            com.amap.api.location.AMapLocation r1 = (com.amap.api.location.AMapLocation) r1     // Catch: java.lang.Throwable -> L50
            r1.getLongitude()     // Catch: java.lang.Throwable -> L50
            r1.getLatitude()     // Catch: java.lang.Throwable -> L50
            com.autonavi.aps.amapapi.utils.d.c()     // Catch: java.lang.Throwable -> L50
            java.lang.String r2 = "lbs"
            r1.setProvider(r2)     // Catch: java.lang.Throwable -> L50
            java.lang.String r2 = "nb"
            java.lang.String r2 = r6.getString(r2)     // Catch: java.lang.Throwable -> L50
            r5.C = r2     // Catch: java.lang.Throwable -> L50
            java.lang.String r2 = "statics"
            android.os.Parcelable r6 = r6.getParcelable(r2)     // Catch: java.lang.Throwable -> L50
            com.autonavi.aps.amapapi.a r6 = (com.autonavi.aps.amapapi.a) r6     // Catch: java.lang.Throwable -> L50
            int r2 = r1.getErrorCode()     // Catch: java.lang.Throwable -> L4e
            if (r2 != 0) goto L55
            com.amap.api.col.3nsl.h r2 = r5.d     // Catch: java.lang.Throwable -> L4e
            if (r2 == 0) goto L55
            r2.c()     // Catch: java.lang.Throwable -> L4e
            java.lang.String r2 = r1.getAdCode()     // Catch: java.lang.Throwable -> L4e
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L4e
            if (r2 != 0) goto L55
            com.amap.api.col.p0003nsl.h.y = r1     // Catch: java.lang.Throwable -> L4e
            com.amap.api.col.p0003nsl.k.y = r1     // Catch: java.lang.Throwable -> L4e
            goto L55
        L4e:
            r1 = move-exception
            goto L87
        L50:
            r1 = move-exception
            r6 = r0
            goto L87
        L53:
            r6 = r0
            r1 = r6
        L55:
            com.amap.api.col.3nsl.h r2 = r5.d     // Catch: java.lang.Throwable -> L4e
            if (r2 == 0) goto L5f
            java.lang.String r3 = r5.C     // Catch: java.lang.Throwable -> L4e
            com.amap.api.location.AMapLocation r1 = r2.a(r1, r3)     // Catch: java.lang.Throwable -> L4e
        L5f:
            com.amap.api.col.3nsl.k r2 = r5.F     // Catch: java.lang.Throwable -> L4e
            if (r2 == 0) goto L83
            boolean r2 = com.autonavi.aps.amapapi.utils.j.a(r1)     // Catch: java.lang.Throwable -> L4e
            if (r2 == 0) goto L7b
            com.amap.api.location.AMapLocationClientOption r2 = r5.b     // Catch: java.lang.Throwable -> L4e
            boolean r2 = r2.isNeedAddress()     // Catch: java.lang.Throwable -> L4e
            if (r2 == 0) goto L83
            java.lang.String r2 = r1.getAdCode()     // Catch: java.lang.Throwable -> L4e
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L4e
            if (r2 == 0) goto L83
        L7b:
            com.amap.api.col.3nsl.k r2 = r5.F     // Catch: java.lang.Throwable -> L4e
            java.lang.String r3 = r5.C     // Catch: java.lang.Throwable -> L4e
            com.amap.api.location.AMapLocation r1 = r2.a(r1, r3)     // Catch: java.lang.Throwable -> L4e
        L83:
            r4 = r1
            r1 = r0
            r0 = r4
            goto L8e
        L87:
            java.lang.String r2 = "AmapLocationManager"
            java.lang.String r3 = "resultLbsLocationSuccess"
            com.autonavi.aps.amapapi.utils.b.a(r1, r2, r3)
        L8e:
            boolean r2 = com.autonavi.aps.amapapi.utils.j.a(r0)
            if (r2 == 0) goto L9b
            r1 = 0
            r5.M = r1
            r5.a(r0, r6)
            return
        L9b:
            r2 = 1
            r5.M = r2
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r3 = "mapLoc"
            r2.putParcelable(r3, r0)
            java.lang.String r0 = "entity"
            r2.putParcelable(r0, r6)
            java.lang.String r6 = "ex"
            r2.putSerializable(r6, r1)
            r6 = 1034(0x40a, float:1.449E-42)
            r0 = 10000(0x2710, double:4.9407E-320)
            r5.a(r6, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.d.a(android.os.Bundle):void");
    }

    public final void a(int i, Notification notification) {
        if (i == 0 || notification == null) {
            return;
        }
        try {
            if (this.k && this.m != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("optBundle", com.autonavi.aps.amapapi.utils.b.a(this.b));
                a(0, bundle);
                this.k = false;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putInt("i", i);
            bundle2.putParcelable("h", notification);
            a(1023, bundle2, 0L);
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "ALManager", "disableBackgroundLocation");
        }
    }

    public final void a(boolean z) {
        try {
            Bundle bundle = new Bundle();
            bundle.putBoolean(nt.j, z);
            a(1024, bundle, 0L);
        } catch (Throwable th) {
            com.autonavi.aps.amapapi.utils.b.a(th, "ALManager", "disableBackgroundLocation");
        }
    }

    private void a(Intent intent, boolean z) {
        Context context = this.E;
        if (context != null) {
            if (z) {
                if (!t()) {
                    Log.e("amapapi", "-------------调用后台定位服务，缺少权限：android.permission.FOREGROUND_SERVICE--------------");
                    return;
                } else {
                    try {
                        this.E.getClass().getMethod("startForegroundService", Intent.class).invoke(this.E, intent);
                    } catch (Throwable unused) {
                        this.E.startService(intent);
                    }
                }
            } else {
                context.startService(intent);
            }
            this.D = true;
        }
    }
}
