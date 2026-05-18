package com.igexin.push.c;

import android.annotation.SuppressLint;
import com.alibaba.idst.nui.FileUtil;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.igexin.push.c.b;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class e {
    private static final String e = "DT_DetectRunTask";
    private static final long f = 60;

    /* renamed from: a, reason: collision with root package name */
    Future<d> f6032a;
    d b;
    i c;
    boolean d;

    /* renamed from: com.igexin.push.c.e$1, reason: invalid class name */
    public class AnonymousClass1 implements Callable<d> {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // java.util.concurrent.Callable
        @SuppressLint({"NewApi"})
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public d call() {
            Thread.currentThread().hashCode();
            com.igexin.b.a.a().f5931a.getActiveCount();
            if (!Thread.currentThread().isInterrupted()) {
                Socket socket = null;
                try {
                    try {
                    } catch (Throwable th) {
                        th = th;
                        if (socket != null && !socket.isClosed()) {
                            try {
                                socket.close();
                            } catch (Exception e) {
                                com.igexin.c.a.c.a.a(e);
                            }
                        }
                        Thread.currentThread().hashCode();
                        com.igexin.b.a.a().f5931a.getActiveCount();
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
                if (Thread.currentThread().isInterrupted()) {
                    com.igexin.c.a.c.a.a(e.e, Thread.currentThread().getName() + " is interrupted ######");
                    Thread.currentThread().hashCode();
                    com.igexin.b.a.a().f5931a.getActiveCount();
                    return null;
                }
                synchronized (i.class) {
                }
                long currentTimeMillis = System.currentTimeMillis();
                String[] a2 = com.igexin.c.a.b.g.a(e.this.b.a());
                Socket socket2 = new Socket();
                try {
                    socket2.connect(new InetSocketAddress(a2[1], e.this.b.b), 2500);
                    long currentTimeMillis2 = System.currentTimeMillis();
                    String a3 = e.a(socket2.getInetAddress());
                    e.this.b.a("socket://" + a3 + ":" + e.this.b.b, currentTimeMillis2 - currentTimeMillis, currentTimeMillis2);
                    e.this.c();
                    com.igexin.c.a.c.a.a("DT_DetectRunTask|detect " + e.this.c() + "|time = " + e.this.b.c(), new Object[0]);
                    synchronized (i.class) {
                        try {
                            if (e.this.c != null && !Thread.currentThread().isInterrupted()) {
                                e eVar = e.this;
                                eVar.c.a(b.a.f6028a, eVar.b);
                            }
                            if (!socket2.isClosed()) {
                                try {
                                    socket2.close();
                                } catch (Exception e3) {
                                    e = e3;
                                    com.igexin.c.a.c.a.a(e);
                                    Thread.currentThread().hashCode();
                                    com.igexin.b.a.a().f5931a.getActiveCount();
                                    return e.this.b;
                                }
                            }
                        } finally {
                        }
                    }
                } catch (Exception e4) {
                    e = e4;
                    socket = socket2;
                    com.igexin.c.a.c.a.b(e.e, "|detect " + e.this.c() + "thread -->" + e.getMessage());
                    synchronized (i.class) {
                        try {
                            e eVar2 = e.this;
                            if (eVar2.c != null) {
                                eVar2.b.b();
                                e eVar3 = e.this;
                                eVar3.c.a(b.a.c, eVar3.b);
                            }
                            if (socket != null && !socket.isClosed()) {
                                try {
                                    socket.close();
                                } catch (Exception e5) {
                                    e = e5;
                                    com.igexin.c.a.c.a.a(e);
                                    Thread.currentThread().hashCode();
                                    com.igexin.b.a.a().f5931a.getActiveCount();
                                    return e.this.b;
                                }
                            }
                            Thread.currentThread().hashCode();
                            com.igexin.b.a.a().f5931a.getActiveCount();
                            return e.this.b;
                        } finally {
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    socket = socket2;
                    if (socket != null) {
                        socket.close();
                    }
                    Thread.currentThread().hashCode();
                    com.igexin.b.a.a().f5931a.getActiveCount();
                    throw th;
                }
                Thread.currentThread().hashCode();
                com.igexin.b.a.a().f5931a.getActiveCount();
            }
            return e.this.b;
        }
    }

    public static String a(InetAddress inetAddress) throws NoSuchMethodException {
        try {
            Method declaredMethod = Class.forName("java.net.InetAddress").getDeclaredMethod("holder", null);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(inetAddress, null);
            Field declaredField = invoke.getClass().getDeclaredField(com.hihonor.adsdk.base.g.j.e.a.G0);
            declaredField.setAccessible(true);
            int intValue = ((Integer) declaredField.get(invoke)).intValue();
            String str = ((intValue >>> 24) & 255) + FileUtil.FILE_EXTENSION_SEPARATOR + ((intValue >>> 16) & 255) + FileUtil.FILE_EXTENSION_SEPARATOR + ((intValue >>> 8) & 255) + FileUtil.FILE_EXTENSION_SEPARATOR + (intValue & 255);
            com.igexin.c.a.c.a.b(e, "i new Str: ".concat(String.valueOf(str)));
            return str;
        } catch (Throwable unused) {
            if (!com.igexin.push.config.d.Z) {
                throw new NoSuchMethodException("can't get ad by new method");
            }
            com.igexin.c.a.c.a.b(e, "get ad by original method");
            return inetAddress.getHostAddress();
        }
    }

    private d d() {
        return this.b;
    }

    private void e() {
        synchronized (i.class) {
            try {
                if (this.c != null) {
                    this.f6032a = com.igexin.b.a.a().f5931a.submit(new AnonymousClass1());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void f() {
        this.f6032a = com.igexin.b.a.a().f5931a.submit(new AnonymousClass1());
    }

    private void g() {
        try {
            Future<d> future = this.f6032a;
            if (future == null || future.isCancelled() || this.f6032a.isDone()) {
                return;
            }
            this.f6032a.cancel(true);
            this.f6032a = null;
        } catch (Exception e2) {
            com.igexin.c.a.c.a.a(e2);
        }
    }

    public final void a() {
        c();
        com.igexin.c.a.c.a.a("DT_DetectRunTask|stop " + c() + " task", new Object[0]);
        g();
    }

    public final void b() {
        a((i) null);
        g();
    }

    public final String c() {
        return this.b.a() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + this.b.f6031a;
    }

    private void a(d dVar) {
        this.b = dVar;
    }

    public final void a(i iVar) {
        synchronized (i.class) {
            this.c = iVar;
        }
    }

    private void a(boolean z) {
        this.d = z;
    }
}
