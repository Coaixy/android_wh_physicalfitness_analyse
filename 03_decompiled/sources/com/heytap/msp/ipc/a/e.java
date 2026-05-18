package com.heytap.msp.ipc.a;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.heytap.msp.ipc.annotation.IPCType;
import com.heytap.msp.ipc.common.exception.IPCBridgeException;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class e extends a {
    public e(Context context, com.heytap.msp.ipc.annotation.b bVar, Parcelable parcelable, Bundle bundle) {
        this(context, h.a(bVar), bVar.b(), bVar.c(), parcelable, bundle);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0089, code lost:
    
        if (r7 != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x008b, code lost:
    
        r7.release();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x009b, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0098, code lost:
    
        if (r7 == null) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.os.Bundle a(com.heytap.msp.ipc.b.c r6, com.heytap.msp.ipc.a.l r7, java.lang.Object[] r8) {
        /*
            r5 = this;
            java.lang.String r0 = "multi process --- call remote"
            java.lang.String r1 = "BaseProviderClient"
            com.heytap.msp.ipc.a.j.b(r1, r0)
            java.lang.String r0 = r6.b()
            android.os.Parcelable r2 = r6.c()
            int r3 = r6.d()
            android.os.Bundle r8 = com.heytap.msp.ipc.a.c.a(r0, r2, r3, r8)
            android.os.Bundle r0 = r5.j
            if (r0 == 0) goto L20
            java.lang.String r2 = "extras"
            r8.putBundle(r2, r0)
        L20:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "content://"
            r0.append(r2)
            java.lang.String r2 = r7.c
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            android.net.Uri r0 = android.net.Uri.parse(r0)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "uri:"
            r2.append(r3)
            java.lang.String r3 = r0.toString()
            r2.append(r3)
            java.lang.String r3 = ",bundle:"
            r2.append(r3)
            r2.append(r8)
            java.lang.String r2 = r2.toString()
            com.heytap.msp.ipc.a.j.b(r1, r2)
            r2 = 0
            android.content.Context r3 = r6.a()     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
            android.content.ContentResolver r3 = r3.getContentResolver()     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
            java.lang.String r7 = r7.c     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
            android.content.ContentProviderClient r7 = r3.acquireUnstableContentProviderClient(r7)     // Catch: java.lang.Throwable -> L8f java.lang.Exception -> L91
            if (r7 != 0) goto L78
            java.lang.String r6 = "acquireUnstableContentProviderClient error"
            r8 = 101010(0x18a92, float:1.41545E-40)
            android.os.Bundle r6 = com.heytap.msp.ipc.a.c.a(r8, r6)     // Catch: java.lang.Throwable -> L73 java.lang.Exception -> L76
        L71:
            r2 = r6
            goto L89
        L73:
            r6 = move-exception
            r2 = r7
            goto L9c
        L76:
            r6 = move-exception
            goto L93
        L78:
            android.content.Context r6 = r6.a()     // Catch: java.lang.Throwable -> L73 java.lang.Exception -> L76
            android.content.ContentResolver r6 = r6.getContentResolver()     // Catch: java.lang.Throwable -> L73 java.lang.Exception -> L76
            java.lang.String r3 = "dispatch"
            java.lang.String r4 = ""
            android.os.Bundle r6 = r6.call(r0, r3, r4, r8)     // Catch: java.lang.Throwable -> L73 java.lang.Exception -> L76
            goto L71
        L89:
            if (r7 == 0) goto L9b
        L8b:
            r7.release()
            goto L9b
        L8f:
            r6 = move-exception
            goto L9c
        L91:
            r6 = move-exception
            r7 = r2
        L93:
            java.lang.String r8 = "resolve error"
            com.heytap.msp.ipc.a.j.a(r1, r8, r6)     // Catch: java.lang.Throwable -> L73
            if (r7 == 0) goto L9b
            goto L8b
        L9b:
            return r2
        L9c:
            if (r2 == 0) goto La1
            r2.release()
        La1:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.msp.ipc.a.e.a(com.heytap.msp.ipc.b.c, com.heytap.msp.ipc.a.l, java.lang.Object[]):android.os.Bundle");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d7  */
    @Override // com.heytap.msp.ipc.a.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.os.Bundle b(android.content.Context r5, java.lang.String r6, android.os.Parcelable r7, int r8, java.lang.Object... r9) throws com.heytap.msp.ipc.common.exception.IPCBridgeException {
        /*
            r4 = this;
            java.lang.String r0 = "callRemote"
            java.lang.String r1 = "BaseProviderClient"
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
            r7 = 0
            java.util.concurrent.locks.ReentrantLock r8 = r4.d     // Catch: java.lang.InterruptedException -> Lb3
            boolean r8 = r8.tryLock()     // Catch: java.lang.InterruptedException -> Lb3
            if (r8 != 0) goto Lb5
            java.util.concurrent.locks.ReentrantLock r8 = r4.d     // Catch: java.lang.InterruptedException -> Lb3
            int r0 = r4.e     // Catch: java.lang.InterruptedException -> Lb3
            long r2 = (long) r0     // Catch: java.lang.InterruptedException -> Lb3
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.InterruptedException -> Lb3
            boolean r8 = r8.tryLock(r2, r0)     // Catch: java.lang.InterruptedException -> Lb3
            if (r8 == 0) goto Lad
            goto Lb5
        Lad:
            java.lang.String r5 = "lock fail"
            com.heytap.msp.ipc.a.j.b(r1, r5)     // Catch: java.lang.InterruptedException -> Lb3
            goto Ld0
        Lb3:
            r5 = move-exception
            goto Lbf
        Lb5:
            com.heytap.msp.ipc.a.l r7 = r4.a(r5)     // Catch: java.lang.InterruptedException -> Lb3
            java.util.concurrent.locks.ReentrantLock r5 = r4.d     // Catch: java.lang.InterruptedException -> Lb3
            r5.unlock()     // Catch: java.lang.InterruptedException -> Lb3
            goto Ld0
        Lbf:
            java.lang.String r8 = "lock"
            com.heytap.msp.ipc.a.j.a(r1, r8, r5)
            java.util.concurrent.locks.ReentrantLock r5 = r4.d     // Catch: java.lang.Exception -> Lca
            r5.unlock()     // Catch: java.lang.Exception -> Lca
            goto Ld0
        Lca:
            r5 = move-exception
            java.lang.String r8 = "unlock"
            com.heytap.msp.ipc.a.j.a(r1, r8, r5)
        Ld0:
            if (r7 == 0) goto Ld7
            android.os.Bundle r5 = r4.a(r6, r7, r9)
            return r5
        Ld7:
            com.heytap.msp.ipc.common.exception.IPCBridgeException r5 = new com.heytap.msp.ipc.common.exception.IPCBridgeException
            java.lang.String r6 = "No target found for all authority"
            r7 = 101001(0x18a89, float:1.41533E-40)
            r5.<init>(r6, r7)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.msp.ipc.a.e.b(android.content.Context, java.lang.String, android.os.Parcelable, int, java.lang.Object[]):android.os.Bundle");
    }

    @Override // com.heytap.msp.ipc.a.g
    public IPCType c() {
        return IPCType.PROVIDER;
    }

    public e(Context context, List<l> list, String str, String str2, Parcelable parcelable, Bundle bundle) {
        super(list, str, str2, parcelable, bundle);
        this.h = context.getApplicationContext() != null ? context.getApplicationContext() : context;
    }

    @Override // com.heytap.msp.ipc.a.a
    public /* bridge */ /* synthetic */ Object a(int i, Object[] objArr) throws IPCBridgeException {
        return super.a(i, objArr);
    }

    @Override // com.heytap.msp.ipc.a.a
    public Object a(Context context, String str, Parcelable parcelable, int i, Object... objArr) throws IPCBridgeException {
        j.b("BaseProviderClient", "callForResult method call");
        return super.a(context, str, parcelable, i, objArr);
    }

    @Override // com.heytap.msp.ipc.a.a
    public /* bridge */ /* synthetic */ void a(com.heytap.msp.ipc.c.a aVar) {
        super.a(aVar);
    }
}
