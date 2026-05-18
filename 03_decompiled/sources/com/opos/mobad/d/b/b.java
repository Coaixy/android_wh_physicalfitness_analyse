package com.opos.mobad.d.b;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.acse.ottn.f2;
import com.alipay.sdk.widget.d;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.igexin.push.config.c;
import com.opos.mobad.d.c.a;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class b {
    private static b b;
    private Context d;
    private volatile CountDownLatch g;
    private volatile LocationManager h;
    private volatile a i;
    private volatile long j;
    private volatile a k;
    private HandlerThread m;
    private Handler n;
    private LocationListener c = new LocationListener() { // from class: com.opos.mobad.d.b.b.1
        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            com.opos.cmn.an.f.a.a(f2.f1968a, "location onLocationChanged location");
            if (location != null) {
                b.this.a(location);
                CountDownLatch countDownLatch = b.this.g;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
            }
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
            StringBuilder sb = new StringBuilder();
            sb.append("LocationListener onProviderDisabled provider=");
            if (str == null) {
                str = com.igexin.push.core.b.m;
            }
            sb.append(str);
            com.opos.cmn.an.f.a.a(f2.f1968a, sb.toString());
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
            StringBuilder sb = new StringBuilder();
            sb.append("LocationListener onProviderEnabled provider=");
            if (str == null) {
                str = com.igexin.push.core.b.m;
            }
            sb.append(str);
            com.opos.cmn.an.f.a.a(f2.f1968a, sb.toString());
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i, Bundle bundle) {
            StringBuilder sb = new StringBuilder();
            sb.append("LocationListener onStatusChanged provider=");
            String str2 = com.igexin.push.core.b.m;
            if (str == null) {
                str = com.igexin.push.core.b.m;
            }
            sb.append(str);
            sb.append(",status=");
            sb.append(i);
            sb.append(",extras=");
            if (bundle != null) {
                str2 = bundle.toString();
            }
            sb.append(str2);
            com.opos.cmn.an.f.a.a(f2.f1968a, sb.toString());
        }
    };

    /* renamed from: a, reason: collision with root package name */
    Application.ActivityLifecycleCallbacks f8193a = new AnonymousClass4();
    private a.b l = new a.b(Integer.MAX_VALUE, 30000);
    private a.c f = new a.c() { // from class: com.opos.mobad.d.b.b.2
        @Override // com.opos.mobad.d.c.a.c
        public void a(final a.InterfaceC0931a interfaceC0931a) {
            com.opos.cmn.an.j.b.d(new Runnable() { // from class: com.opos.mobad.d.b.b.2.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        b.this.a(interfaceC0931a);
                    } catch (Exception e) {
                        com.opos.cmn.an.f.a.c(f2.f1968a, "init fail", e);
                    }
                }
            });
        }
    };
    private a.c e = new a.c() { // from class: com.opos.mobad.d.b.b.3
        @Override // com.opos.mobad.d.c.a.c
        public void a(final a.InterfaceC0931a interfaceC0931a) {
            com.opos.cmn.an.j.b.d(new Runnable() { // from class: com.opos.mobad.d.b.b.3.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        b.this.b(interfaceC0931a);
                    } catch (Exception e) {
                        com.opos.cmn.an.f.a.c(f2.f1968a, "locate fail", e);
                    }
                }
            });
        }
    };

    /* renamed from: com.opos.mobad.d.b.b$4, reason: invalid class name */
    public class AnonymousClass4 implements Application.ActivityLifecycleCallbacks {
        private AtomicInteger b = new AtomicInteger(0);
        private Runnable c = new Runnable() { // from class: com.opos.mobad.d.b.b.4.1
            @Override // java.lang.Runnable
            @SuppressLint({"MissingPermission"})
            public void run() {
                boolean z;
                int i = AnonymousClass4.this.b.get();
                boolean z2 = false;
                if (i < 0) {
                    AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                    z = anonymousClass4.a(b.this.d);
                } else {
                    z = i != 0;
                }
                if (!z) {
                    try {
                        if (b.this.g != null) {
                            b.this.g.countDown();
                        }
                        if (b.this.h != null && b.this.f()) {
                            b.this.h.removeUpdates(b.this.c);
                            z2 = true;
                        }
                    } catch (Throwable th) {
                        com.opos.cmn.an.f.a.d(f2.f1968a, "onActivityStopped error,", th);
                    }
                }
                com.opos.cmn.an.f.a.b(f2.f1968a, "onActivityStopped,mCount=" + i + ",isFront=" + z + ",doRemove=" + z2);
            }
        };

        public AnonymousClass4() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@NonNull Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@NonNull Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(@NonNull Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@NonNull Activity activity) {
            com.opos.cmn.an.f.a.b(f2.f1968a, "onActivityStarted,mActivityCount=" + this.b.incrementAndGet());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@NonNull Activity activity) {
            this.b.decrementAndGet();
            Handler handler = b.this.n;
            if (handler == null) {
                return;
            }
            handler.removeCallbacks(this.c);
            handler.post(this.c);
        }

        public boolean a(Context context) {
            if (context == null) {
                return true;
            }
            try {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
                    if (runningAppProcessInfo.processName.equals(context.getPackageName())) {
                        return runningAppProcessInfo.importance == 100;
                    }
                }
            } catch (Throwable th) {
                com.opos.cmn.an.f.a.d(f2.f1968a, "isAppBackground error", th);
            }
            return true;
        }
    }

    private b() {
    }

    public static b a() {
        b bVar = b;
        if (bVar != null) {
            return bVar;
        }
        synchronized (b.class) {
            try {
                if (b == null) {
                    b = new b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return b;
    }

    @SuppressLint({"MissingPermission"})
    private void e() {
        LocationManager g = g();
        if (g != null && i()) {
            com.opos.cmn.an.f.a.b(f2.f1968a, "location net");
            g.requestLocationUpdates("network", 10000L, 1.0f, this.c, Looper.getMainLooper());
            this.g = new CountDownLatch(1);
            try {
                try {
                    this.g.await(10000L, TimeUnit.MILLISECONDS);
                } catch (Exception e) {
                    com.opos.cmn.an.f.a.c(f2.f1968a, "await fail", e);
                }
            } finally {
                g.removeUpdates(this.c);
            }
        }
    }

    private LocationManager g() {
        Context context;
        if (this.h == null && (context = this.d) != null) {
            this.h = (LocationManager) context.getSystemService("location");
        }
        return this.h;
    }

    private boolean h() {
        try {
            return g().isProviderEnabled(GeocodeSearch.GPS);
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a(f2.f1968a, "", (Throwable) e);
            return false;
        }
    }

    private boolean i() {
        try {
            return g().isProviderEnabled("network");
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a(f2.f1968a, "", (Throwable) e);
            return false;
        }
    }

    private a b(Location location) {
        return new a(location.getLatitude(), location.getLongitude(), location.getElapsedRealtimeNanos());
    }

    @SuppressLint({"MissingPermission"})
    private void d() {
        LocationManager g = g();
        if (g != null && h()) {
            com.opos.cmn.an.f.a.b(f2.f1968a, "location gps");
            this.j = SystemClock.elapsedRealtime();
            g.requestLocationUpdates(GeocodeSearch.GPS, 60000L, 1.0f, this.c, Looper.getMainLooper());
            this.g = new CountDownLatch(1);
            try {
                try {
                    this.g.await(60000L, TimeUnit.MILLISECONDS);
                } catch (Exception e) {
                    com.opos.cmn.an.f.a.c(f2.f1968a, "await fail", e);
                }
            } finally {
                g.removeUpdates(this.c);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f() {
        return this.d.checkCallingOrSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0 && this.d.checkCallingOrSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0;
    }

    public double[] c() {
        double[] dArr = {0.0d, 0.0d};
        if (this.d == null) {
            return dArr;
        }
        a aVar = this.i;
        a aVar2 = this.k;
        if (a(aVar) || a(aVar2)) {
            this.l.a(this.e);
        }
        return !a(aVar) ? a(aVar, dArr) : !a(aVar2) ? a(aVar2, dArr) : (aVar == null || aVar2 == null || aVar2.a() <= aVar.a() + 300000000000L) ? aVar != null ? a(aVar, dArr) : aVar2 != null ? a(aVar2, dArr) : dArr : a(aVar2, dArr);
    }

    public void a(Context context) {
        if (context != null && this.d == null) {
            synchronized (this) {
                try {
                    if (this.d == null) {
                        Context applicationContext = context.getApplicationContext();
                        this.d = applicationContext;
                        ((Application) applicationContext).registerActivityLifecycleCallbacks(this.f8193a);
                        HandlerThread handlerThread = new HandlerThread("LocationManagerThread");
                        this.m = handlerThread;
                        handlerThread.start();
                        this.n = new Handler(this.m.getLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.l.a(this.f);
        }
    }

    @SuppressLint({"MissingPermission"})
    public void b() {
        if (this.d == null) {
            return;
        }
        com.opos.cmn.an.f.a.b(f2.f1968a, d.q);
        try {
            LocationManager g = f() ? g() : null;
            ((Application) this.d).unregisterActivityLifecycleCallbacks(this.f8193a);
            this.d = null;
            CountDownLatch countDownLatch = this.g;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
            if (g != null) {
                g.removeUpdates(this.c);
            }
            HandlerThread handlerThread = this.m;
            if (handlerThread != null) {
                handlerThread.quit();
                this.m = null;
                this.n = null;
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c(f2.f1968a, "", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Location location) {
        if (GeocodeSearch.GPS.equals(location.getProvider())) {
            a aVar = this.i;
            if (aVar == null || aVar.a() < location.getElapsedRealtimeNanos()) {
                this.i = b(location);
            }
        } else if ("network".equals(location.getProvider())) {
            a aVar2 = this.k;
            if (aVar2 == null || aVar2.a() < location.getElapsedRealtimeNanos()) {
                this.k = b(location);
            }
        } else {
            com.opos.cmn.an.f.a.a(f2.f1968a, "location with unexpected provider");
        }
        com.opos.cmn.an.f.a.b(f2.f1968a, "reset location:" + this.i + "," + this.k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(a.InterfaceC0931a interfaceC0931a) {
        if (this.d == null) {
            interfaceC0931a.b();
            return;
        }
        if (!f()) {
            interfaceC0931a.b();
            return;
        }
        if (a(this.k)) {
            e();
            interfaceC0931a.a();
        } else {
            if (this.d == null) {
                interfaceC0931a.b();
                return;
            }
            if (a(this.i) && this.j + c.g < SystemClock.elapsedRealtime()) {
                d();
            }
            interfaceC0931a.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public void a(a.InterfaceC0931a interfaceC0931a) {
        if (this.d == null) {
            interfaceC0931a.b();
            return;
        }
        if (!f()) {
            com.opos.cmn.an.f.a.b(f2.f1968a, "init but not permission");
            interfaceC0931a.b();
            return;
        }
        LocationManager g = g();
        if (g == null) {
            interfaceC0931a.b();
            return;
        }
        Location lastKnownLocation = g.getLastKnownLocation("network");
        if (lastKnownLocation != null) {
            a(lastKnownLocation);
        }
        interfaceC0931a.a();
    }

    private static final boolean a(a aVar) {
        return aVar == null || SystemClock.elapsedRealtimeNanos() - aVar.a() > 300000000000L;
    }

    private double[] a(a aVar, double[] dArr) {
        dArr[0] = ((int) (aVar.b() * 10000.0d)) / 10000.0d;
        dArr[1] = ((int) (aVar.c() * 10000.0d)) / 10000.0d;
        return dArr;
    }
}
