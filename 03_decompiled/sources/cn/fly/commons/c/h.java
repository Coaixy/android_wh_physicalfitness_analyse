package cn.fly.commons.c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    protected final Context f1212a;
    protected final String b;
    private boolean c = false;
    private String d = null;
    private int e = 0;

    public class a implements ServiceConnection {

        /* renamed from: a, reason: collision with root package name */
        boolean f1213a;
        private final BlockingQueue<IBinder> c;

        private a() {
            this.f1213a = false;
            this.c = new LinkedBlockingQueue();
        }

        public IBinder a(long j) throws InterruptedException {
            if (this.f1213a) {
                throw new IllegalStateException();
            }
            this.f1213a = true;
            BlockingQueue<IBinder> blockingQueue = this.c;
            if (j <= 0) {
                j = 1500;
            }
            return blockingQueue.poll(j, TimeUnit.MILLISECONDS);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.c.put(iBinder);
            } catch (Throwable unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        String f1214a;
    }

    public h(Context context) {
        this.f1212a = context;
        this.b = context.getPackageName();
    }

    private synchronized void e() {
        try {
            if (this.c) {
                return;
            }
            if (a(a())) {
                this.c = true;
            } else if (this.e >= 4) {
                this.c = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public Intent a() {
        return null;
    }

    public b b() {
        return null;
    }

    public long c() {
        return (((this.e - 1) * 2) + 2) * 1000;
    }

    public synchronized String d() {
        e();
        return this.d;
    }

    public b a(IBinder iBinder) {
        return null;
    }

    public synchronized void a(String str) {
        if (str != null) {
            if (!Pattern.compile("^[0fF\\-]+").matcher(str).matches()) {
                this.d = str;
            }
        }
    }

    private synchronized boolean a(Intent intent) {
        boolean z;
        b b2;
        z = true;
        this.e++;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            b2 = b();
            if (b2 == null) {
                b2 = a(this.f1212a, intent);
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
        if (b2 != null) {
            this.d = b2.f1214a;
            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
            FlyLog.getInstance().d("oa use time: " + elapsedRealtime2, new Object[0]);
        }
        z = false;
        long elapsedRealtime22 = SystemClock.elapsedRealtime() - elapsedRealtime;
        FlyLog.getInstance().d("oa use time: " + elapsedRealtime22, new Object[0]);
        return z;
    }

    public String a(String str, IBinder iBinder, String str2, int i, String... strArr) {
        Parcel parcel;
        Parcel parcel2;
        try {
            parcel = Parcel.obtain();
            try {
                parcel2 = Parcel.obtain();
            } catch (Throwable th) {
                th = th;
                parcel2 = null;
            }
        } catch (Throwable th2) {
            th = th2;
            parcel = null;
            parcel2 = null;
        }
        try {
            parcel.writeInterfaceToken(str2);
            if (strArr != null && strArr.length > 0) {
                for (String str3 : strArr) {
                    parcel.writeString(str3);
                }
            }
            iBinder.transact(i, parcel, parcel2, 0);
            parcel2.readException();
            String readString = parcel2.readString();
            try {
                parcel2.recycle();
                parcel.recycle();
            } catch (Throwable unused) {
            }
            return readString;
        } catch (Throwable th3) {
            th = th3;
            try {
                FlyLog.getInstance().d("getStringValue: " + str + " failed! " + th.getMessage(), new Object[0]);
                if (parcel2 != null) {
                    try {
                        parcel2.recycle();
                    } catch (Throwable unused2) {
                        return null;
                    }
                }
                return null;
            } finally {
                if (parcel2 != null) {
                    try {
                        parcel2.recycle();
                    } catch (Throwable unused3) {
                    }
                }
                if (parcel != null) {
                    parcel.recycle();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005b A[Catch: all -> 0x005e, TRY_LEAVE, TryCatch #5 {all -> 0x005e, blocks: (B:34:0x0056, B:29:0x005b), top: B:33:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0056 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int a(java.lang.String r4, android.os.IBinder r5, java.lang.String r6, int r7) {
        /*
            r3 = this;
            r0 = 0
            r1 = 0
            android.os.Parcel r2 = android.os.Parcel.obtain()     // Catch: java.lang.Throwable -> L23 android.os.RemoteException -> L26
            android.os.Parcel r1 = android.os.Parcel.obtain()     // Catch: java.lang.Throwable -> L1e android.os.RemoteException -> L20
            r2.writeInterfaceToken(r6)     // Catch: java.lang.Throwable -> L1e android.os.RemoteException -> L20
            r5.transact(r7, r2, r1, r0)     // Catch: java.lang.Throwable -> L1e android.os.RemoteException -> L20
            r1.readException()     // Catch: java.lang.Throwable -> L1e android.os.RemoteException -> L20
            int r4 = r1.readInt()     // Catch: java.lang.Throwable -> L1e android.os.RemoteException -> L20
            r1.recycle()     // Catch: java.lang.Throwable -> L1d
            r2.recycle()     // Catch: java.lang.Throwable -> L1d
        L1d:
            return r4
        L1e:
            r4 = move-exception
            goto L54
        L20:
            r5 = r1
            r1 = r2
            goto L27
        L23:
            r4 = move-exception
            r2 = r1
            goto L54
        L26:
            r5 = r1
        L27:
            cn.fly.tools.log.NLog r6 = cn.fly.tools.FlyLog.getInstance()     // Catch: java.lang.Throwable -> L51
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L51
            r7.<init>()     // Catch: java.lang.Throwable -> L51
            java.lang.String r2 = "getIntValue: "
            r7.append(r2)     // Catch: java.lang.Throwable -> L51
            r7.append(r4)     // Catch: java.lang.Throwable -> L51
            java.lang.String r4 = " failed! (remoteException)"
            r7.append(r4)     // Catch: java.lang.Throwable -> L51
            java.lang.String r4 = r7.toString()     // Catch: java.lang.Throwable -> L51
            java.lang.Object[] r7 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L51
            r6.d(r4, r7)     // Catch: java.lang.Throwable -> L51
            if (r5 == 0) goto L4b
            r5.recycle()     // Catch: java.lang.Throwable -> L50
        L4b:
            if (r1 == 0) goto L50
            r1.recycle()     // Catch: java.lang.Throwable -> L50
        L50:
            return r0
        L51:
            r4 = move-exception
            r2 = r1
            r1 = r5
        L54:
            if (r1 == 0) goto L59
            r1.recycle()     // Catch: java.lang.Throwable -> L5e
        L59:
            if (r2 == 0) goto L5e
            r2.recycle()     // Catch: java.lang.Throwable -> L5e
        L5e:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.commons.c.h.a(java.lang.String, android.os.IBinder, java.lang.String, int):int");
    }

    private b a(Context context, Intent intent) throws Throwable {
        boolean bindService;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            a aVar = new a();
            try {
                if (DH.SyncMtd.getOSVersionIntForFly() >= 34) {
                    bindService = context.bindService(intent, aVar, 513);
                } else {
                    bindService = context.bindService(intent, aVar, 1);
                }
                if (intent == null || !bindService) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("bind service ");
                    sb.append(intent == null ? com.igexin.push.core.b.m : intent.getComponent());
                    sb.append(" failed!");
                    throw new Throwable(sb.toString());
                }
                long c = c();
                FlyLog.getInstance().d("wte " + c, new Object[0]);
                IBinder a2 = aVar.a(c());
                if (a2 == null) {
                    throw new Throwable("get binder " + intent.getComponent() + " failed!");
                }
                b a3 = a(a2);
                try {
                    context.unbindService(aVar);
                } catch (Throwable th) {
                    FlyLog.getInstance().d(th);
                }
                return a3;
            } catch (Throwable th2) {
                try {
                    context.unbindService(aVar);
                } catch (Throwable th3) {
                    FlyLog.getInstance().d(th3);
                }
                throw th2;
            }
        }
        throw new Throwable("unable to invoke in main thread!");
    }
}
