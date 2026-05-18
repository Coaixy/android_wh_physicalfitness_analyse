package cn.fly.commons.a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import cn.fly.commons.C1257r;
import cn.fly.commons.ac;
import cn.fly.commons.d;
import cn.fly.tools.FlyHandlerThread;
import cn.fly.tools.FlyLog;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class l implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    private static l f1160a = new l();
    private Handler b;

    private l() {
        String str;
        if (TextUtils.isEmpty("M-")) {
            str = null;
        } else {
            str = "M-H-" + a("004Dgdidilig");
        }
        this.b = FlyHandlerThread.newHandler(str, this);
    }

    public static l a() {
        return f1160a;
    }

    private boolean e() {
        return this.b != null;
    }

    public Handler b() {
        return this.b;
    }

    public Looper c() {
        Handler handler = this.b;
        if (handler != null) {
            return handler.getLooper();
        }
        return null;
    }

    public void d() {
        if (e()) {
            this.b.removeMessages(1002);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        c cVar;
        try {
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
        if (message.arg2 != -1 && !cn.fly.commons.c.e()) {
            Message obtain = Message.obtain();
            obtain.copyFrom(message);
            a(obtain, 60000L);
            return false;
        }
        int i = message.what;
        if (i != 1003 && i != 1004 && i != 1006) {
            if (i == 1002) {
                d.b bVar = (d.b) message.obj;
                if (bVar != null) {
                    if (!bVar.f1251a) {
                        bVar.f1251a = true;
                    }
                    ac.b.execute(bVar);
                    int i2 = message.arg1;
                    Message obtain2 = Message.obtain();
                    obtain2.what = 1002;
                    obtain2.obj = bVar;
                    obtain2.arg1 = i2;
                    a(obtain2, i2 * 1000);
                }
            } else {
                if (i != 1005 && i != 1007) {
                    if ((i >= 10000 || i < -10000) && (cVar = (c) message.obj) != null) {
                        cVar.j();
                    }
                }
                Runnable runnable = (Runnable) message.obj;
                if (runnable != null) {
                    ac.f1180a.execute(runnable);
                }
            }
            return false;
        }
        Runnable runnable2 = (Runnable) message.obj;
        if (runnable2 != null) {
            ac.b.execute(runnable2);
        }
        return false;
    }

    public <T extends c> void a(long j, T t, int i) {
        a(j, t, i, true);
    }

    public boolean b(long j, Runnable runnable) {
        return b(1005, j, runnable);
    }

    private boolean b(int i, long j, Runnable runnable) {
        Message obtain = Message.obtain();
        obtain.what = i;
        obtain.obj = runnable;
        a(obtain, j);
        return true;
    }

    public <T extends c> void a(long j, T t, int i, boolean z) {
        if (e()) {
            int a2 = a((l) t);
            if (i == 1) {
                this.b.removeMessages(a2);
            } else if (i == 2 && this.b.hasMessages(a2)) {
                return;
            }
            Message obtain = Message.obtain();
            obtain.what = a2;
            obtain.obj = t;
            if (!z) {
                obtain.arg2 = -1;
            }
            a(obtain, j * 1000);
        }
    }

    public void c(long j, Runnable runnable) {
        if (!e() || this.b.hasMessages(1007)) {
            return;
        }
        b(1007, j, runnable);
    }

    public boolean a(long j, Runnable runnable) {
        return a(1003, j * 1000, runnable);
    }

    public void a(long j, int i, d.b bVar) {
        Message obtain = Message.obtain();
        obtain.what = 1002;
        obtain.arg1 = i;
        obtain.obj = bVar;
        a(obtain, j * 1000);
    }

    private boolean a(int i, long j, Runnable runnable) {
        if (!e()) {
            return true;
        }
        if (this.b.hasMessages(i)) {
            return false;
        }
        b(i, j, runnable);
        return true;
    }

    private <T extends c> int a(T t) {
        int l = t.l();
        return l > 0 ? l + 10000 : l - 10000;
    }

    private void a(Message message, long j) {
        if (e()) {
            if (j > 0) {
                this.b.sendMessageDelayed(message, j);
            } else {
                this.b.sendMessage(message);
            }
        }
    }

    public static String a(String str) {
        return C1257r.a(str, 100);
    }
}
