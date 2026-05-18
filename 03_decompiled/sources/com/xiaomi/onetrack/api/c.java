package com.xiaomi.onetrack.api;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.OneTrack;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static final String f11892a = ijiami_1011.s.s.s.d(new byte[]{38, 65, 87, 84, 86, 86, 0, Ascii.SYN, 70, 125, 86, 8, 5, 84, 93, 71}, "d38525");
    private static String b = ijiami_1011.s.s.s.d(new byte[]{14, 92, 83, 69, SignedBytes.MAX_POWER_OF_TWO, 82, 2, 14, 109, 82, 69, 9, 0, 86, 85, 80, 65, 71, 62, 8, 83, 94, 86, 1, 4, SignedBytes.MAX_POWER_OF_TWO}, "a26123");
    private static volatile c c = null;
    private static final int e = 10;
    private static final int f = 100;
    private static final int g = 101;
    private static volatile boolean h = false;
    private static volatile boolean j = false;
    private Handler d;
    private CopyOnWriteArrayList<j> i = new CopyOnWriteArrayList<>();
    private AtomicBoolean k = new AtomicBoolean(false);
    private boolean l = false;
    private boolean m = false;
    private BroadcastReceiver n = new d(this);
    private BroadcastReceiver o = new e(this);

    public class a extends Handler {
        private a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            boolean a2;
            if (message == null) {
                return;
            }
            int i = message.what;
            if (i == 100 || i == 101) {
                try {
                    c.this.a(i);
                } catch (Exception e) {
                    com.xiaomi.onetrack.util.p.a(ijiami_1011.s.s.s.d(new byte[]{112, 67, 9, 85, 1, 86, 0, Ascii.SYN, 70, 125, 86, 8, 83, 86, 3, 70}, "21f4e5"), ijiami_1011.s.s.s.d(new byte[]{68, 81, 69, 85, 7, 12, 51, 0, 81, 85, 94, 16, 82, SignedBytes.MAX_POWER_OF_TWO, Ascii.ETB, 85, 26, 1, 4, Ascii.NAK, 70, 89, 88, 8, 13, Ascii.DC2}, "7270bb"), e);
                }
            }
            if (message.what == 10) {
                if (c.this.k.get()) {
                    try {
                        if (OneTrack.isRestrictGetNetworkInfo()) {
                            a2 = com.xiaomi.onetrack.b.n.c();
                            com.xiaomi.onetrack.b.n.b(!a2);
                        } else {
                            a2 = com.xiaomi.onetrack.g.c.a();
                            com.xiaomi.onetrack.b.n.b(a2);
                        }
                        com.xiaomi.onetrack.util.p.a(ijiami_1011.s.s.s.d(new byte[]{118, 71, 10, 84, 6, 7, 0, Ascii.SYN, 70, 125, 86, 8, 85, 82, 0, 71}, "45e5bd"), ijiami_1011.s.s.s.d(new byte[]{122, 15, 89, Ascii.GS, Ascii.CAN, 14, 15, 0, Ascii.DC2, 95, 81, 70, 84, 13, 89, 11, 79, 4, 5, 69, 124, 85, 67, 17, 90, 19, 94, 45, 86, 7, 14, 69, 8}, "5a5d8a") + OneTrack.isRestrictGetNetworkInfo() + ijiami_1011.s.s.s.d(new byte[]{17, Ascii.ESC, 11, 81, 77, 69, 14, Ascii.ETB, 89, 16, 68, Ascii.DC2, 80, 67, 16, 71, Ascii.EM, 81, 9, 4, 92, 87, 82, 2, Ascii.GS, Ascii.ETB, 12, 71, 119, 87, Ascii.NAK, Ascii.DC2, 93, 66, 92, 37, 94, 89, 11, 81, 90, 70, 4, 1, 8, 16}, "17e492") + com.xiaomi.onetrack.b.n.c());
                        if (a2) {
                            if (c.this.l) {
                                com.xiaomi.onetrack.a.c.b.a().a(com.xiaomi.onetrack.b.n.c());
                            }
                            if (c.this.m) {
                                com.xiaomi.onetrack.c.s.a().a(com.xiaomi.onetrack.b.n.c());
                            }
                        }
                    } catch (Throwable th) {
                        com.xiaomi.onetrack.util.p.b(ijiami_1011.s.s.s.d(new byte[]{112, 71, 86, 4, 92, 1, 0, Ascii.SYN, 70, 125, 86, 8, 83, 82, 92, Ascii.ETB}, "259e8b"), ijiami_1011.s.s.s.d(new byte[]{124, 124, 107, 97, 117, 126, 36, 58, 112, 98, 120, 39, 117, 122, 121, 97, 96, 102, 47, 32, 102, 111, 101, 35, 114, 124, 113, 100, 113, 107, 65, 17, 90, 66, 88, 17, 80, 91, 84, 87, 14}, "198249") + th.getMessage());
                    }
                }
                c.this.k.set(true);
            }
        }

        public /* synthetic */ a(c cVar, Looper looper, d dVar) {
            this(looper);
        }
    }

    private c() {
        try {
            HandlerThread handlerThread = new HandlerThread(b);
            handlerThread.start();
            this.d = new a(this, handlerThread.getLooper(), null);
        } catch (Throwable unused) {
        }
    }

    private void g() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(ijiami_1011.s.s.s.d(new byte[]{86, 88, 7, 75, 95, 88, 5, 75, 91, 94, 67, 3, 89, 66, 77, 88, 83, 69, 8, 10, 92, Ascii.RS, 100, 37, 101, 115, 38, 119, 111, 126, 47}, "76c901"));
        intentFilter.addAction(ijiami_1011.s.s.s.d(new byte[]{83, 86, 5, 17, 92, 93, 5, 75, 91, 94, 67, 3, 92, 76, 79, 2, 80, SignedBytes.MAX_POWER_OF_TWO, 8, 10, 92, Ascii.RS, 100, 37, 96, 125, 36, 45, 108, 123, 39, 35}, "28ac34"));
        com.xiaomi.onetrack.f.a.b().registerReceiver(this.n, intentFilter);
        com.xiaomi.onetrack.util.p.a(f11892a);
        ijiami_1011.s.s.s.d(new byte[]{65, 80, 4, 89, 66, 71, 4, Ascii.ETB, Ascii.DC2, 67, 84, Ascii.DC4, 86, 80, 13, 16, 67, 86, 2, 0, 91, 70, 82, Ascii.DC4}, "35c013");
    }

    private void h() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(ijiami_1011.s.s.s.d(new byte[]{81, 10, 6, 68, 89, 91, 5, 75, 92, 85, 67, 72, 83, 11, 12, 88, Ascii.CAN, 113, 46, 43, 124, 117, 116, 50, 121, 50, 43, 98, 111, 109, 34, 45, 115, 126, 112, 35}, "0db662"));
        com.xiaomi.onetrack.f.a.b().registerReceiver(this.o, intentFilter);
        com.xiaomi.onetrack.util.p.a(f11892a);
        ijiami_1011.s.s.s.d(new byte[]{75, 81, 87, 12, 74, 70, 4, Ascii.ETB, Ascii.DC2, 94, 82, Ascii.DC2, Ascii.EM, 70, 85, 6, 92, 91, Ascii.ETB, 0, SignedBytes.MAX_POWER_OF_TWO}, "940e92");
    }

    public void c() {
        this.l = true;
    }

    public void d() {
        this.m = true;
    }

    public void e() {
        if (h) {
            return;
        }
        h = true;
        try {
            g();
        } catch (Throwable unused) {
            h = false;
        }
    }

    public void f() {
        if (j) {
            return;
        }
        j = true;
        boolean b2 = com.xiaomi.onetrack.g.c.b();
        com.xiaomi.onetrack.util.p.a(f11892a, ijiami_1011.s.s.s.d(new byte[]{119, 80, Ascii.NAK, 69, 94, 80, Ascii.NAK, Ascii.DC2, 93, 66, 92, 70, 67, 65, 0, 17, 69, 70, 65, 3, 93, 66, Ascii.ETB, Ascii.DC2, 88, 80, 65, 3, 89, 71, Ascii.DC2, 17, Ascii.DC2, 68, 94, 11, 85, Ascii.EM, 65, 12, 67, 123, 4, 17, 69, 95, 69, 13, 115, 90, 15, 11, 85, 86, Ascii.NAK, 0, 86, 10, Ascii.ETB}, "05ae05") + b2);
        com.xiaomi.onetrack.b.n.b(b2);
        try {
            h();
        } catch (Throwable unused) {
            j = false;
        }
    }

    public static c a() {
        if (c == null) {
            b();
        }
        return c;
    }

    public static void b() {
        if (c == null) {
            synchronized (c.class) {
                try {
                    if (c == null) {
                        c = new c();
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        boolean z;
        Iterator<j> it = this.i.iterator();
        while (it.hasNext()) {
            j next = it.next();
            if (i == 100) {
                z = true;
            } else if (i == 101) {
                z = false;
            }
            next.a(z);
        }
    }

    public void a(j jVar) {
        if (this.i.contains(jVar)) {
            return;
        }
        this.i.add(jVar);
    }
}
