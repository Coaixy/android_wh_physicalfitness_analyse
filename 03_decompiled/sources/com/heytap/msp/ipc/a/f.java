package com.heytap.msp.ipc.a;

import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.RemoteException;
import com.heytap.msp.ipc.annotation.IPCType;
import com.heytap.msp.ipc.common.exception.IPCBridgeException;
import com.huawei.openalliance.ad.constant.ba;
import com.opos.process.bridge.a;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class f extends com.heytap.msp.ipc.a.a {
    protected IBinder f;
    protected l g;
    private a l;
    private final a m;

    public interface a {
        void a(ComponentName componentName);

        void b(ComponentName componentName);
    }

    public f(Context context, com.heytap.msp.ipc.annotation.b bVar, Parcelable parcelable, Bundle bundle) {
        this(context, h.a(bVar), bVar.b(), bVar.c(), parcelable, bundle);
    }

    private Bundle a(com.heytap.msp.ipc.b.c cVar, Object[] objArr) throws IPCBridgeException {
        IBinder iBinder = this.f;
        if (iBinder == null) {
            j.c("BaseServiceClient", "baseBinder is NULL");
            return c.a(101005, "connect error");
        }
        com.opos.process.bridge.a a2 = a.AbstractBinderC1016a.a(iBinder);
        Bundle a3 = c.a(cVar.b(), cVar.c(), cVar.d(), objArr);
        Bundle bundle = this.j;
        if (bundle != null) {
            a3.putBundle(ba.M, bundle);
        }
        try {
            j.a("BaseServiceClient", "bundle:" + a3);
            return a2.a(a3);
        } catch (RemoteException e) {
            j.a("BaseServiceClient", "executeSync", e);
            throw new IPCBridgeException(e, 101007);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e8  */
    @Override // com.heytap.msp.ipc.a.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.os.Bundle b(android.content.Context r5, java.lang.String r6, android.os.Parcelable r7, int r8, java.lang.Object... r9) throws com.heytap.msp.ipc.common.exception.IPCBridgeException {
        /*
            r4 = this;
            java.lang.String r0 = "callRemote"
            java.lang.String r1 = "BaseServiceClient"
            com.heytap.msp.ipc.a.j.b(r1, r0)
            boolean r0 = com.heytap.msp.ipc.a.c.a(r9)
            if (r0 != 0) goto L17
            r5 = 101006(0x18a8e, float:1.4154E-40)
            java.lang.String r6 = "Invalid params"
            android.os.Bundle r5 = com.heytap.msp.ipc.a.c.a(r5, r6)
            return r5
        L17:
            com.heytap.msp.ipc.b.c$a r0 = new com.heytap.msp.ipc.b.c$a
            r0.<init>()
            com.heytap.msp.ipc.b.c$a r0 = r0.a(r5)
            java.lang.String r2 = r5.getPackageName()
            com.heytap.msp.ipc.b.c$a r0 = r0.a(r2)
            android.os.Bundle r2 = r4.j
            com.heytap.msp.ipc.b.c$a r0 = r0.a(r2)
            com.heytap.msp.ipc.b.c$a r6 = r0.b(r6)
            com.heytap.msp.ipc.b.c$a r6 = r6.a(r7)
            com.heytap.msp.ipc.b.c$a r6 = r6.a(r8)
            com.heytap.msp.ipc.b.c r6 = r6.a()
            java.lang.String r7 = "call clientMethodInterceptors"
            com.heytap.msp.ipc.a.j.a(r1, r7)
            java.util.List<com.heytap.msp.ipc.b.a> r7 = r4.k
            java.util.Iterator r7 = r7.iterator()
        L49:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L96
            java.lang.Object r8 = r7.next()
            com.heytap.msp.ipc.b.a r8 = (com.heytap.msp.ipc.b.a) r8
            com.heytap.msp.ipc.b.b r0 = r8.a(r6)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "clientMethodInterceptor --- interceptor:"
            r2.append(r3)
            java.lang.Class r8 = r8.getClass()
            java.lang.String r8 = r8.getName()
            r2.append(r8)
            java.lang.String r8 = ", result:"
            r2.append(r8)
            java.lang.String r8 = r0.toString()
            r2.append(r8)
            java.lang.String r8 = r2.toString()
            com.heytap.msp.ipc.a.j.a(r1, r8)
            boolean r8 = r0.c()
            if (r8 != 0) goto L88
            goto L49
        L88:
            com.heytap.msp.ipc.common.exception.IPCBridgeException r5 = new com.heytap.msp.ipc.common.exception.IPCBridgeException
            java.lang.String r6 = r0.b()
            int r7 = r0.a()
            r5.<init>(r6, r7)
            throw r5
        L96:
            android.os.IBinder r7 = r4.f
            if (r7 != 0) goto Lfb
            com.heytap.msp.ipc.a.l r7 = r4.g
            if (r7 != 0) goto Lf3
            java.lang.String r7 = "try to lock"
            com.heytap.msp.ipc.a.j.b(r1, r7)     // Catch: java.lang.InterruptedException -> Lbf
            java.util.concurrent.locks.ReentrantLock r7 = r4.d     // Catch: java.lang.InterruptedException -> Lbf
            boolean r7 = r7.tryLock()     // Catch: java.lang.InterruptedException -> Lbf
            if (r7 != 0) goto Lc1
            java.util.concurrent.locks.ReentrantLock r7 = r4.d     // Catch: java.lang.InterruptedException -> Lbf
            int r8 = r4.e     // Catch: java.lang.InterruptedException -> Lbf
            long r2 = (long) r8     // Catch: java.lang.InterruptedException -> Lbf
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.InterruptedException -> Lbf
            boolean r7 = r7.tryLock(r2, r8)     // Catch: java.lang.InterruptedException -> Lbf
            if (r7 == 0) goto Lb9
            goto Lc1
        Lb9:
            java.lang.String r7 = "lock fail"
            com.heytap.msp.ipc.a.j.b(r1, r7)     // Catch: java.lang.InterruptedException -> Lbf
            goto Lde
        Lbf:
            r7 = move-exception
            goto Lcd
        Lc1:
            com.heytap.msp.ipc.a.l r7 = r4.a(r5)     // Catch: java.lang.InterruptedException -> Lbf
            r4.g = r7     // Catch: java.lang.InterruptedException -> Lbf
            java.util.concurrent.locks.ReentrantLock r7 = r4.d     // Catch: java.lang.InterruptedException -> Lbf
            r7.unlock()     // Catch: java.lang.InterruptedException -> Lbf
            goto Lde
        Lcd:
            java.lang.String r8 = "lock"
            com.heytap.msp.ipc.a.j.a(r1, r8, r7)
            java.util.concurrent.locks.ReentrantLock r7 = r4.d     // Catch: java.lang.Exception -> Ld8
            r7.unlock()     // Catch: java.lang.Exception -> Ld8
            goto Lde
        Ld8:
            r7 = move-exception
            java.lang.String r8 = "unlock"
            com.heytap.msp.ipc.a.j.a(r1, r8, r7)
        Lde:
            com.heytap.msp.ipc.a.l r7 = r4.g
            if (r7 == 0) goto Le8
            java.lang.String r7 = "getBinder"
        Le4:
            com.heytap.msp.ipc.a.j.b(r1, r7)
            goto Lf6
        Le8:
            com.heytap.msp.ipc.common.exception.IPCBridgeException r5 = new com.heytap.msp.ipc.common.exception.IPCBridgeException
            java.lang.String r6 = "No target found for all targets"
            r7 = 101001(0x18a89, float:1.41533E-40)
            r5.<init>(r6, r7)
            throw r5
        Lf3:
            java.lang.String r7 = "getBinder use exist package & action"
            goto Le4
        Lf6:
            com.heytap.msp.ipc.a.l r7 = r4.g
            r4.a(r5, r7)
        Lfb:
            android.os.Bundle r5 = r4.a(r6, r9)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.msp.ipc.a.f.b(android.content.Context, java.lang.String, android.os.Parcelable, int, java.lang.Object[]):android.os.Bundle");
    }

    @Override // com.heytap.msp.ipc.a.g
    public IPCType c() {
        return IPCType.SERVICE;
    }

    public f(Context context, List<l> list, String str, String str2, Parcelable parcelable, Bundle bundle) {
        super(list, str, str2, parcelable, bundle);
        this.l = null;
        this.m = new a() { // from class: com.heytap.msp.ipc.a.f.1
            @Override // com.heytap.msp.ipc.a.f.a
            public void a(ComponentName componentName) {
                j.b("BaseServiceClient", "onServiceConnected:" + componentName);
                if (f.this.l != null) {
                    f.this.l.a(componentName);
                }
            }

            @Override // com.heytap.msp.ipc.a.f.a
            public void b(ComponentName componentName) {
                j.b("BaseServiceClient", "onServiceDisconnected:" + componentName);
                j.b("BaseServiceClient", "reset baseBinder to null");
                f fVar = f.this;
                fVar.f = null;
                if (fVar.l != null) {
                    f.this.l.b(componentName);
                }
                f.this.g = null;
            }
        };
        this.h = context.getApplicationContext() != null ? context.getApplicationContext() : context;
    }

    @Override // com.heytap.msp.ipc.a.a
    public /* bridge */ /* synthetic */ Object a(int i, Object[] objArr) throws IPCBridgeException {
        return super.a(i, objArr);
    }

    @Override // com.heytap.msp.ipc.a.a
    public Object a(Context context, String str, Parcelable parcelable, int i, Object... objArr) throws IPCBridgeException {
        j.b("BaseServiceClient", "callForResult method call");
        return super.a(context, str, parcelable, i, objArr);
    }

    private void a(Context context, l lVar) throws IPCBridgeException {
        if (this.f != null) {
            j.b("BaseServiceClient", "get Binder");
            return;
        }
        j.b("BaseServiceClient", "use package:" + lVar);
        this.f = b.a().a(context, b(lVar.b, a(), lVar.d, this.j), this.e, this.m);
    }

    @Override // com.heytap.msp.ipc.a.a
    public /* bridge */ /* synthetic */ void a(com.heytap.msp.ipc.c.a aVar) {
        super.a(aVar);
    }
}
