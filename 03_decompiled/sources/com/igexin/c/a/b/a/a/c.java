package com.igexin.c.a.b.a.a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.igexin.c.a.b.a.a.d.AnonymousClass1;
import com.igexin.push.core.d;
import java.net.Socket;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class c extends Handler {

    /* renamed from: com.igexin.c.a.b.a.a.c$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5953a;

        static {
            int[] iArr = new int[j.a().length];
            f5953a = iArr;
            try {
                iArr[j.d - 1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5953a[j.e - 1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5953a[j.c - 1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5953a[j.f - 1] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5953a[j.g - 1] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5953a[j.f5965a - 1] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5953a[j.h - 1] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public c(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            int i = AnonymousClass1.f5953a[j.a()[message.what] - 1];
            if (i == 1) {
                d a2 = d.a();
                Socket socket = a2.f5954a;
                boolean z = (socket == null || socket.isClosed()) ? false : true;
                if (!z && a2.d == null) {
                    com.igexin.c.a.c.a.a("GS-M|disconnect = true, reconnect", new Object[0]);
                    a2.d = new b(a2.new AnonymousClass1());
                    com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) a2.d, true);
                    return;
                }
                com.igexin.c.a.c.a.a("GS-Mstart connect, isConnected = " + z + ", ctask = " + a2.d, new Object[0]);
                return;
            }
            if (i == 3) {
                d.a().a((Socket) message.obj);
                return;
            }
            if (i == 4) {
                d a3 = d.a();
                if (!a3.i() || a3.f) {
                    return;
                }
                a3.b();
                a3.f = true;
                return;
            }
            if (i == 5) {
                d a4 = d.a();
                a4.j();
                if ((a4.d == null && a4.c == null && a4.b == null) || a4.i()) {
                    a4.b();
                    return;
                } else {
                    a4.h();
                    return;
                }
            }
            if (i == 6) {
                d.a();
                com.igexin.push.core.d unused = d.a.f6125a;
                com.igexin.push.e.a.a(j.f5965a);
            } else {
                if (i != 7) {
                    return;
                }
                d a5 = d.a();
                com.igexin.c.a.c.a.b("GS-M", ((String) message.obj) + " write task response timeout");
                a5.c();
            }
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
        }
    }
}
