package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.amap.api.col.p0003nsl.t;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.mapcore.MapConfig;
import java.lang.ref.WeakReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class s extends Thread {
    private static int c = 0;
    private static int d = 3;
    private static long e = 30000;
    private static boolean g = false;

    /* renamed from: a, reason: collision with root package name */
    private WeakReference<Context> f3136a;
    private IAMapDelegate b;
    private a f = null;
    private Handler h = new Handler(Looper.getMainLooper()) { // from class: com.amap.api.col.3nsl.s.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            if (s.g) {
                return;
            }
            if (s.this.f == null) {
                s sVar = s.this;
                sVar.f = new a(sVar.b, s.this.f3136a == null ? null : (Context) s.this.f3136a.get());
            }
            dw.a().a(s.this.f);
        }
    };

    public static class a extends qd {

        /* renamed from: a, reason: collision with root package name */
        private WeakReference<IAMapDelegate> f3138a;
        private WeakReference<Context> b;
        private t c;

        public a(IAMapDelegate iAMapDelegate, Context context) {
            this.f3138a = null;
            this.b = null;
            this.f3138a = new WeakReference<>(iAMapDelegate);
            if (context != null) {
                this.b = new WeakReference<>(context);
            }
        }

        @Override // com.amap.api.col.p0003nsl.qd
        public final void runTask() {
            t.a d;
            WeakReference<Context> weakReference;
            try {
                if (s.g) {
                    return;
                }
                if (this.c == null && (weakReference = this.b) != null && weakReference.get() != null) {
                    this.c = new t(this.b.get(), "");
                }
                s.b();
                if (s.c > s.d) {
                    s.e();
                    a();
                    return;
                }
                t tVar = this.c;
                if (tVar == null || (d = tVar.d()) == null) {
                    return;
                }
                if (!d.d) {
                    a();
                }
                s.e();
            } catch (Throwable th) {
                nv.c(th, "authForPro", "loadConfigData_uploadException");
                ea.b(dz.e, "auth exception get data " + th.getMessage());
            }
        }

        private void a() {
            final IAMapDelegate iAMapDelegate;
            WeakReference<IAMapDelegate> weakReference = this.f3138a;
            if (weakReference == null || weakReference.get() == null || (iAMapDelegate = this.f3138a.get()) == null || iAMapDelegate.getMapConfig() == null) {
                return;
            }
            iAMapDelegate.queueEvent(new Runnable() { // from class: com.amap.api.col.3nsl.s.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    IAMapDelegate iAMapDelegate2 = iAMapDelegate;
                    if (iAMapDelegate2 == null || iAMapDelegate2.getMapConfig() == null) {
                        return;
                    }
                    MapConfig mapConfig = iAMapDelegate.getMapConfig();
                    mapConfig.setProFunctionAuthEnable(false);
                    if (mapConfig.isUseProFunction()) {
                        iAMapDelegate.setMapCustomEnable(mapConfig.isCustomStyleEnable(), true);
                        iAMapDelegate.reloadMapCustomStyle();
                        de.a(a.this.b == null ? null : (Context) a.this.b.get());
                    }
                }
            });
        }
    }

    public s(Context context, IAMapDelegate iAMapDelegate) {
        this.f3136a = null;
        if (context != null) {
            this.f3136a = new WeakReference<>(context);
        }
        this.b = iAMapDelegate;
        f();
    }

    public static /* synthetic */ int b() {
        int i = c;
        c = i + 1;
        return i;
    }

    public static /* synthetic */ boolean e() {
        g = true;
        return true;
    }

    private static void f() {
        c = 0;
        g = false;
    }

    private void g() {
        if (g) {
            return;
        }
        int i = 0;
        while (i <= d) {
            i++;
            this.h.sendEmptyMessageDelayed(0, i * e);
        }
    }

    @Override // java.lang.Thread
    public final void interrupt() {
        this.b = null;
        this.f3136a = null;
        Handler handler = this.h;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.h = null;
        this.f = null;
        f();
        super.interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            g();
        } catch (Throwable th) {
            nv.c(th, "AMapDelegateImpGLSurfaceView", "mVerfy");
            th.printStackTrace();
            ea.b(dz.e, "auth pro exception " + th.getMessage());
        }
    }
}
