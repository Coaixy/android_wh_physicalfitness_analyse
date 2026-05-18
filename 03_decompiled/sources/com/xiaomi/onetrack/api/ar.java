package com.xiaomi.onetrack.api;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.analytics.ITrack;
import com.xiaomi.onetrack.Configuration;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ar {
    private static final int h = 1;
    private static final int i = 2;
    private static volatile ar k;
    private volatile ITrack d;
    private b j;
    private static final String c = ijiami_1011.s.s.s.d(new byte[]{98, 82, Ascii.SYN, 65, 88, 2, 4, 38, 93, 94, 89, 3, 82, 67, 41, 86, 95, 0, 6, 0, SignedBytes.MAX_POWER_OF_TWO}, "17d71a");

    /* renamed from: a, reason: collision with root package name */
    public static final String f11887a = ijiami_1011.s.s.s.d(new byte[]{80, 14, 93, Ascii.FS, 88, 10, Ascii.DC4, 12, Ascii.FS, 81, 89, 7, 95, Ascii.CAN, 68, 91, 86, 16}, "3a025c");
    public static final String b = ijiami_1011.s.s.s.d(new byte[]{85, 92, 8, Ascii.FS, 93, 15, Ascii.DC4, 12, Ascii.FS, 81, 89, 7, 90, 74, 17, 91, 83, Ascii.NAK, 79, 10, 92, 85, 67, Ascii.DC4, 87, 80, 14, Ascii.FS, Byte.MAX_VALUE, 8, 4, 49, SignedBytes.MAX_POWER_OF_TWO, 81, 84, 13, 101, 86, Ascii.ETB, 68, 89, 5, 4}, "63e20f");
    private static String l = ijiami_1011.s.s.s.d(new byte[]{93, 12, 83, 68, 19, 0, 2, 14, 109, 67, 82, Ascii.DC4, 68, 11, 85, 85, 62, 2, 14, 11, 92, 85, 84, Ascii.DC2}, "2b60aa");
    private AtomicBoolean e = new AtomicBoolean(false);
    private AtomicBoolean f = new AtomicBoolean(false);
    private AtomicBoolean m = new AtomicBoolean(false);
    private ServiceConnection n = new ServiceConnection() { // from class: com.xiaomi.onetrack.api.ServiceConnectionManager$1
        @Override // android.content.ServiceConnection
        public void onBindingDied(ComponentName componentName) {
            Context context;
            ServiceConnection serviceConnection;
            try {
                try {
                    context = ar.this.g;
                    serviceConnection = ar.this.n;
                    context.unbindService(serviceConnection);
                } catch (Exception e) {
                    com.xiaomi.onetrack.util.p.a(ijiami_1011.s.s.s.d(new byte[]{100, 82, 68, Ascii.ETB, 10, 6, 4, 38, 93, 94, 89, 3, 84, 67, 123, 0, 13, 4, 6, 0, SignedBytes.MAX_POWER_OF_TWO}, "776ace"), ijiami_1011.s.s.s.d(new byte[]{11, 87, 113, 90, 89, 1, 8, 11, 85, 116, 94, 3, 0, 3, 19}, "d9337e") + e.toString());
                }
                ar.this.c();
            } catch (Throwable th) {
                com.xiaomi.onetrack.util.p.a(ijiami_1011.s.s.s.d(new byte[]{96, 86, 66, Ascii.DC2, 90, 82, 4, 38, 93, 94, 89, 3, 80, 71, 125, 5, 93, 80, 6, 0, SignedBytes.MAX_POWER_OF_TWO}, "330d31"), ijiami_1011.s.s.s.d(new byte[]{10, 11, 32, 8, 87, 87, 8, 11, 85, 116, 94, 3, 1, 69, Ascii.SYN, 9, 75, 92, Ascii.SYN, 4, 80, 92, 82, 92}, "eeba93") + th.getMessage());
            }
        }

        @Override // android.content.ServiceConnection
        public void onNullBinding(ComponentName componentName) {
            try {
                ar.this.c();
            } catch (Throwable th) {
                com.xiaomi.onetrack.util.p.a(ijiami_1011.s.s.s.d(new byte[]{101, 92, 70, Ascii.DC2, 81, 87, 4, 38, 93, 94, 89, 3, 85, 77, 121, 5, 86, 85, 6, 0, SignedBytes.MAX_POWER_OF_TWO}, "694d84"), ijiami_1011.s.s.s.d(new byte[]{13, 10, 123, 70, 90, 95, 35, 12, 92, 84, 94, 8, 5, 68, 65, 91, 68, 92, Ascii.SYN, 4, 80, 92, 82, 92}, "bd5363") + th.getMessage());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            AtomicBoolean atomicBoolean;
            AtomicBoolean atomicBoolean2;
            AtomicBoolean atomicBoolean3;
            AtomicBoolean atomicBoolean4;
            ITrack iTrack;
            int i2 = 0;
            try {
                ar.this.d = ITrack.Stub.asInterface(iBinder);
                atomicBoolean = ar.this.f;
                atomicBoolean.set(true);
                atomicBoolean2 = ar.this.e;
                atomicBoolean2.set(false);
                ar.this.g();
                String d = ijiami_1011.s.s.s.d(new byte[]{107, 6, 69, 70, 15, 86, 4, 38, 93, 94, 89, 3, 91, Ascii.ETB, 122, 81, 8, 84, 6, 0, SignedBytes.MAX_POWER_OF_TWO}, "8c70f5");
                StringBuilder sb = new StringBuilder();
                sb.append(ijiami_1011.s.s.s.d(new byte[]{12, 91, 99, 85, 70, Ascii.NAK, 8, 6, 87, 115, 88, 8, 13, 80, 83, 68, 81, 7, 65, 69, 95, 115, 88, 8, 13, 80, 83, 68, 93, 13, 6, 69}, "c5004c"));
                atomicBoolean3 = ar.this.e;
                sb.append(atomicBoolean3);
                sb.append(ijiami_1011.s.s.s.d(new byte[]{68, 91, 36, 94, 95, 7, 51, 0, 65, 69, 91, Ascii.DC2, 94}, "d6f71c"));
                atomicBoolean4 = ar.this.f;
                sb.append(atomicBoolean4);
                sb.append(ijiami_1011.s.s.s.d(new byte[]{Ascii.SYN, 89, 123, 44, 8, 86, 53, Ascii.ETB, 83, 83, 92, 53, 83, 70, 68, 10, 5, 86, 65}, "642cf3"));
                iTrack = ar.this.d;
                if (iTrack != null) {
                    i2 = 1;
                }
                sb.append(i2);
                sb.append(ijiami_1011.s.s.s.d(new byte[]{16, Ascii.NAK, 94, 85, 8}, "0e712f"));
                sb.append(Process.myPid());
                sb.append(ijiami_1011.s.s.s.d(new byte[]{66, Ascii.DC2, 81, 80, 15}, "bf845c"));
                sb.append(Process.myTid());
                com.xiaomi.onetrack.util.p.a(d, sb.toString());
            } catch (Throwable th) {
                ar.this.c();
                com.xiaomi.onetrack.util.p.a(ijiami_1011.s.s.s.d(new byte[]{107, 92, Ascii.DC4, 66, 93, 80, 4, 38, 93, 94, 89, 3, 91, 77, 43, 85, 90, 82, 6, 0, SignedBytes.MAX_POWER_OF_TWO}, "89f443"), ijiami_1011.s.s.s.d(new byte[]{93, 11, 55, 6, 75, Ascii.NAK, 8, 6, 87, 115, 88, 8, 92, 0, 7, Ascii.ETB, 92, 7, 65, 17, 90, 66, 88, 17, 83, 7, 8, 6, 3}, "2edc9c") + th.getMessage());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            AtomicBoolean atomicBoolean;
            ITrack iTrack;
            int i2 = 0;
            try {
                ar.this.c();
                String d = ijiami_1011.s.s.s.d(new byte[]{55, 3, 74, Ascii.DC4, 15, 82, 4, 38, 93, 94, 89, 3, 7, Ascii.DC2, 117, 3, 8, 80, 6, 0, SignedBytes.MAX_POWER_OF_TWO}, "df8bf1");
                StringBuilder sb = new StringBuilder();
                sb.append(ijiami_1011.s.s.s.d(new byte[]{88, 15, 53, 3, 69, 78, 8, 6, 87, 116, 94, Ascii.NAK, 84, 14, 8, 8, 82, 91, Ascii.NAK, 0, 86, 10, Ascii.ETB, 70, 90, 34, 9, 8, 89, 93, 2, 17, 91, 94, 80, 70}, "7aff78"));
                atomicBoolean = ar.this.e;
                sb.append(atomicBoolean);
                sb.append(ijiami_1011.s.s.s.d(new byte[]{65, 91, 121, 46, 11, 86, 53, Ascii.ETB, 83, 83, 92, 53, 4, 68, 70, 8, 6, 86, 65}, "a60ae3"));
                iTrack = ar.this.d;
                if (iTrack != null) {
                    i2 = 1;
                }
                sb.append(i2);
                com.xiaomi.onetrack.util.p.a(d, sb.toString());
            } catch (Throwable th) {
                com.xiaomi.onetrack.util.p.a(ijiami_1011.s.s.s.d(new byte[]{48, 92, 69, 65, 92, 84, 4, 38, 93, 94, 89, 3, 0, 77, 122, 86, 91, 86, 6, 0, SignedBytes.MAX_POWER_OF_TWO}, "c97757"), ijiami_1011.s.s.s.d(new byte[]{93, 95, 97, 3, 17, 65, 8, 6, 87, 116, 94, Ascii.NAK, 81, 94, 92, 8, 6, 84, Ascii.NAK, 0, 86, 16, 67, 14, SignedBytes.MAX_POWER_OF_TWO, 94, 69, 7, 1, 91, 4, 95}, "212fc7") + th.getMessage());
            }
        }
    };
    private CopyOnWriteArrayList<a> o = new CopyOnWriteArrayList<>();
    private Context g = com.xiaomi.onetrack.f.a.b();

    public interface a {
        void a();
    }

    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == 1) {
                ar.this.f();
            } else if (i == 2) {
                ar.this.d();
            }
        }
    }

    private ar() {
        HandlerThread handlerThread = new HandlerThread(l);
        handlerThread.start();
        b bVar = new b(handlerThread.getLooper());
        this.j = bVar;
        bVar.sendEmptyMessage(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        this.d = null;
        this.f.set(false);
        this.e.set(false);
    }

    private void e() {
        this.e.set(true);
        try {
            Intent intent = new Intent();
            intent.setClassName(f11887a, b);
            boolean bindService = this.g.bindService(intent, this.n, 1);
            if (bindService) {
                this.f.set(true);
            } else {
                this.f.set(false);
                try {
                    this.g.unbindService(this.n);
                } catch (Throwable th) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB, 90, 3, 90, 86, 6, 50, 0, SignedBytes.MAX_POWER_OF_TWO, 70, 94, 5, 7, Ascii.DC4, 4, 2, 2, 66}, "b4a38b"));
                    sb.append(th.getMessage());
                }
            }
            com.xiaomi.onetrack.util.p.a(c, ijiami_1011.s.s.s.d(new byte[]{0, 93, 86, 7, 53, 0, 19, 19, 91, 83, 82, 92, 66, Ascii.DC4, 85, 32, 9, 11, 15, 0, 81, 68, 94, 8, 5, 14, Ascii.CAN}, "b48cfe") + this.e + ijiami_1011.s.s.s.d(new byte[]{16, 91, 12, 15, 82, 100, 4, Ascii.SYN, 71, 92, 67, 92}, "09ea66") + bindService);
        } catch (Throwable th2) {
            try {
                this.f.set(false);
                this.e.set(false);
                this.g.unbindService(this.n);
            } catch (Throwable th3) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(ijiami_1011.s.s.s.d(new byte[]{91, 91, 94, 80, 96, 86, 19, 19, 91, 83, 82, 70, 92, 3, 10, Ascii.DC4}, "920433"));
                sb2.append(th3.getMessage());
            }
            com.xiaomi.onetrack.util.p.b(c, ijiami_1011.s.s.s.d(new byte[]{82, 80, 91, 85, 96, 1, 19, 19, 91, 83, 82, 70, 85, 3, Ascii.NAK}, "09513d") + th2.getMessage());
        }
        this.e.set(false);
    }

    public static ar a() {
        if (k == null) {
            b();
        }
        return k;
    }

    public static void b() {
        if (k == null) {
            synchronized (ar.class) {
                try {
                    if (k == null) {
                        k = new ar();
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (!this.e.get() && !this.f.get() && this.d == null) {
            e();
            return;
        }
        String str = c;
        StringBuilder sb = new StringBuilder();
        sb.append(ijiami_1011.s.s.s.d(new byte[]{93, 12, Ascii.ETB, 76, 17, 0, 50, 0, SignedBytes.MAX_POWER_OF_TWO, 70, 94, 5, 93, 66, 9, 122, 12, 11, 15, 0, 81, 68, 94, 8, 95, 88, 68}, "8bd9ce"));
        sb.append(this.e.get());
        sb.append(ijiami_1011.s.s.s.d(new byte[]{67, 8, 121, 66, 115, 80, 15, 1, 97, 69, 84, 5, 6, Ascii.SYN, 67, 11}, "ce0119"));
        sb.append(this.f.get());
        sb.append(ijiami_1011.s.s.s.d(new byte[]{Ascii.CAN, 14, 37, 94, 4, 88, Ascii.CAN, 17, 91, 83, 68, 92, Ascii.CAN}, "8cd0e4"));
        sb.append(this.d == null ? 0 : 1);
        com.xiaomi.onetrack.util.p.a(str, sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        try {
            if (this.f.get()) {
                this.g.unbindService(this.n);
            }
        } catch (Throwable th) {
            com.xiaomi.onetrack.util.p.a(c, ijiami_1011.s.s.s.d(new byte[]{65, 13, 39, 15, 95, 6, 50, 0, SignedBytes.MAX_POWER_OF_TWO, 70, 94, 5, 81, 67, 49, 14, 67, 13, Ascii.SYN, 4, 80, 92, 82, 92, Ascii.DC4}, "4cef1b") + th.getMessage());
        }
        c();
        com.xiaomi.onetrack.util.p.a(c, ijiami_1011.s.s.s.d(new byte[]{77, 86, 114, 92, 8, 82, 50, 0, SignedBytes.MAX_POWER_OF_TWO, 70, 94, 5, 93, Ascii.CAN, 16, 88, 47, 69, 35, 12, 92, 84, 100, 19, 91, 91, 85, 70, Ascii.NAK, 12}, "8805f6") + this.f.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        Iterator<a> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public void a(int i2) {
        if (i2 == 2) {
            this.j.sendEmptyMessageDelayed(1, 5000L);
        } else if (this.j.hasMessages(1)) {
            this.j.removeMessages(1);
        }
    }

    public void a(a aVar) {
        if (this.o.contains(aVar)) {
            return;
        }
        this.o.add(aVar);
    }

    public void a(String str, String str2, String str3) {
        try {
            com.xiaomi.onetrack.util.p.a(c, ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB, 17, 7, 7, 8, 114, 0, 6, 90, 85, 115, 7, Ascii.ETB, 2, 92, 68, 2, 65, 17, 44, 86, 10}, "ccfdc1") + str + ijiami_1011.s.s.s.d(new byte[]{104, 3, SignedBytes.MAX_POWER_OF_TWO, 80, 88, 76, 47, 4, 95, 85, 13, 57, 83, 7, 66, 84, 12}, "7f6568") + str3);
            this.d.trackEvent(str, com.xiaomi.onetrack.f.a.e(), str2, str3);
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.b(c, ijiami_1011.s.s.s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 65, 5, 0, 88, 37, 0, 6, 90, 85, 115, 7, SignedBytes.MAX_POWER_OF_TWO, 82, 68, 6, 65, Ascii.DC4, 14, Ascii.ETB, 8}, "43dc3f") + e.toString());
        }
    }

    public boolean a(String str, String str2, Configuration configuration, boolean z) {
        if (this.e.get()) {
            return false;
        }
        if (this.d == null) {
            this.j.sendEmptyMessage(2);
            return false;
        }
        try {
            String appId = configuration.getAppId();
            if (z) {
                appId = configuration.getAdEventAppId();
            }
            this.d.trackEvent(appId, com.xiaomi.onetrack.f.a.e(), str, str2);
            return true;
        } catch (Throwable th) {
            f();
            com.xiaomi.onetrack.util.p.a(c, ijiami_1011.s.s.s.d(new byte[]{Ascii.DC2, Ascii.SYN, 4, 84, 82, 68, Ascii.NAK, 13, SignedBytes.MAX_POWER_OF_TWO, 95, SignedBytes.MAX_POWER_OF_TWO, 7, 4, 8, 0, 13, Ascii.EM}, "fde79d") + th.getMessage());
            return false;
        }
    }
}
