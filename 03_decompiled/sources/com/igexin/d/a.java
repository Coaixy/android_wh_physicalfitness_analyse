package com.igexin.d;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import com.google.android.exoplayer2.ExoPlayer;
import com.igexin.push.b.b;
import com.igexin.push.g.c;
import com.igexin.push.g.d;
import com.igexin.sdk.PushConsts;
import com.igexin.sdk.PushService;
import com.zx.sdk.api.ZXIDListener;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a implements InvocationHandler {
    private static String b = "ZxExecutor";
    private static volatile a c;

    /* renamed from: a, reason: collision with root package name */
    public Context f5990a;

    /* renamed from: com.igexin.d.a$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (a.c(a.this.f5990a)) {
                    a aVar = a.this;
                    a.a(aVar, aVar.f5990a);
                }
            } catch (Throwable th) {
                com.igexin.c.a.c.a.a(th);
            }
        }
    }

    /* renamed from: com.igexin.d.a$2, reason: invalid class name */
    public class AnonymousClass2 implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f5992a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        public AnonymousClass2(Context context, String str, String str2) {
            this.f5992a = context;
            this.b = str;
            this.c = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                Class cls = (Class) d.a(this.f5992a, PushService.class).second;
                if (cls != null) {
                    Intent intent = new Intent(this.f5992a, (Class<?>) cls);
                    intent.putExtra("action", PushConsts.ACTION_BROADCAST_UPLOAD_TYPE253);
                    intent.putExtra("id", this.b);
                    intent.putExtra("aid", this.c);
                    c.a(this.f5992a, intent);
                }
            } catch (Throwable th) {
                com.igexin.c.a.c.a.a(th);
            }
        }
    }

    private a() {
    }

    private void b(Context context) {
        this.f5990a = context.getApplicationContext();
        com.igexin.b.a.a().b().schedule(new AnonymousClass1(), ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean c(Context context) {
        b bVar;
        Cursor cursor = null;
        try {
            bVar = new b(context);
            try {
                cursor = bVar.a(com.igexin.push.core.b.X, new String[]{"value"}, "id = 79");
                if (cursor == null || !cursor.moveToFirst()) {
                    if (cursor != null) {
                        try {
                            cursor.close();
                        } catch (Throwable th) {
                            com.igexin.c.a.c.a.a(th);
                        }
                    }
                    bVar.close();
                    return false;
                }
                boolean parseBoolean = Boolean.parseBoolean(cursor.getString(0));
                try {
                    cursor.close();
                    bVar.close();
                } catch (Throwable th2) {
                    com.igexin.c.a.c.a.a(th2);
                }
                return parseBoolean;
            } catch (Throwable th3) {
                th = th3;
                if (cursor != null) {
                    try {
                        cursor.close();
                    } catch (Throwable th4) {
                        com.igexin.c.a.c.a.a(th4);
                        throw th;
                    }
                }
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            bVar = null;
        }
    }

    private void d(Context context) {
        try {
            Class<?> cls = Class.forName("com.zx.sdk.api.ZXManager");
            Object invoke = cls.getDeclaredMethod("newSDK", String.class).invoke(cls, com.igexin.push.a.r);
            Method declaredMethod = invoke.getClass().getDeclaredMethod("init", Context.class);
            Method declaredMethod2 = invoke.getClass().getDeclaredMethod("allowPermissionDialog", Boolean.TYPE);
            declaredMethod.invoke(invoke, context);
            declaredMethod2.invoke(invoke, Boolean.FALSE);
            invoke.getClass().getDeclaredMethod("getZXID", ZXIDListener.class).invoke(invoke, Proxy.newProxyInstance(a.class.getClassLoader(), new Class[]{ZXIDListener.class}, this));
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a A[Catch: all -> 0x00a8, TRY_LEAVE, TryCatch #0 {all -> 0x00a8, blocks: (B:3:0x0001, B:14:0x0031, B:16:0x0039, B:18:0x0046, B:19:0x005a, B:22:0x007f, B:23:0x0094, B:24:0x0016, B:27:0x0020), top: B:2:0x0001 }] */
    @Override // java.lang.reflect.InvocationHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object invoke(java.lang.Object r5, java.lang.reflect.Method r6, java.lang.Object[] r7) {
        /*
            r4 = this;
            r5 = 0
            java.lang.String r6 = r6.getName()     // Catch: java.lang.Throwable -> La8
            int r0 = r6.hashCode()     // Catch: java.lang.Throwable -> La8
            r1 = -530890460(0xffffffffe05b4124, float:-6.3195794E19)
            r2 = 0
            r3 = 1
            if (r0 == r1) goto L20
            r1 = 1116433148(0x428b6afc, float:69.708954)
            if (r0 == r1) goto L16
            goto L2a
        L16:
            java.lang.String r0 = "onFailed"
            boolean r6 = r6.equals(r0)     // Catch: java.lang.Throwable -> La8
            if (r6 == 0) goto L2a
            r6 = r3
            goto L2b
        L20:
            java.lang.String r0 = "onSuccess"
            boolean r6 = r6.equals(r0)     // Catch: java.lang.Throwable -> La8
            if (r6 == 0) goto L2a
            r6 = r2
            goto L2b
        L2a:
            r6 = -1
        L2b:
            if (r6 == 0) goto L5a
            if (r6 == r3) goto L31
            goto La8
        L31:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La8
            r6.<init>()     // Catch: java.lang.Throwable -> La8
            int r0 = r7.length     // Catch: java.lang.Throwable -> La8
        L37:
            if (r2 >= r0) goto L46
            r1 = r7[r2]     // Catch: java.lang.Throwable -> La8
            r6.append(r1)     // Catch: java.lang.Throwable -> La8
            java.lang.String r1 = ","
            r6.append(r1)     // Catch: java.lang.Throwable -> La8
            int r2 = r2 + 1
            goto L37
        L46:
            java.lang.String r7 = "ZxExecutor | "
            java.lang.String r0 = " get zxid failed code  msg = "
            java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch: java.lang.Throwable -> La8
            java.lang.String r6 = r0.concat(r6)     // Catch: java.lang.Throwable -> La8
            java.lang.Object[] r6 = new java.lang.Object[]{r6}     // Catch: java.lang.Throwable -> La8
            com.igexin.c.a.c.a.a(r7, r6)     // Catch: java.lang.Throwable -> La8
            goto La8
        L5a:
            r6 = r7[r2]     // Catch: java.lang.Throwable -> La8
            java.lang.String r7 = com.igexin.d.a.b     // Catch: java.lang.Throwable -> La8
            java.lang.String r0 = " get zxid success "
            java.lang.String r1 = java.lang.String.valueOf(r6)     // Catch: java.lang.Throwable -> La8
            java.lang.String r0 = r0.concat(r1)     // Catch: java.lang.Throwable -> La8
            com.igexin.c.a.c.a.b(r7, r0)     // Catch: java.lang.Throwable -> La8
            java.lang.Class<com.zx.sdk.api.ZXID> r7 = com.zx.sdk.api.ZXID.class
            java.lang.String r0 = "getAids"
            java.lang.reflect.Method r7 = r7.getDeclaredMethod(r0, r5)     // Catch: java.lang.Throwable -> La8
            java.lang.Object r7 = r7.invoke(r6, r5)     // Catch: java.lang.Throwable -> La8
            org.json.JSONObject r7 = (org.json.JSONObject) r7     // Catch: java.lang.Throwable -> La8
            boolean r0 = r7 instanceof org.json.JSONObject     // Catch: java.lang.Throwable -> La8
            java.lang.String r1 = ""
            if (r0 == 0) goto L94
            java.lang.String r0 = "venderAid"
            java.lang.String r1 = r7.optString(r0, r1)     // Catch: java.lang.Throwable -> La8
            java.lang.String r7 = com.igexin.d.a.b     // Catch: java.lang.Throwable -> La8
            java.lang.String r0 = " get aid success "
            java.lang.String r2 = java.lang.String.valueOf(r1)     // Catch: java.lang.Throwable -> La8
            java.lang.String r0 = r0.concat(r2)     // Catch: java.lang.Throwable -> La8
            com.igexin.c.a.c.a.b(r7, r0)     // Catch: java.lang.Throwable -> La8
        L94:
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> La8
            android.content.Context r7 = r4.f5990a     // Catch: java.lang.Throwable -> La8
            com.igexin.b.a r0 = com.igexin.b.a.a()     // Catch: java.lang.Throwable -> La8
            java.util.concurrent.ThreadPoolExecutor r0 = r0.f5931a     // Catch: java.lang.Throwable -> La8
            com.igexin.d.a$2 r2 = new com.igexin.d.a$2     // Catch: java.lang.Throwable -> La8
            r2.<init>(r7, r6, r1)     // Catch: java.lang.Throwable -> La8
            r0.execute(r2)     // Catch: java.lang.Throwable -> La8
        La8:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.igexin.d.a.invoke(java.lang.Object, java.lang.reflect.Method, java.lang.Object[]):java.lang.Object");
    }

    public static a a() {
        if (c == null) {
            synchronized (a.class) {
                try {
                    if (c == null) {
                        a aVar = new a();
                        c = aVar;
                        return aVar;
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public static /* synthetic */ void a(a aVar, Context context) {
        try {
            Class<?> cls = Class.forName("com.zx.sdk.api.ZXManager");
            Object invoke = cls.getDeclaredMethod("newSDK", String.class).invoke(cls, com.igexin.push.a.r);
            Method declaredMethod = invoke.getClass().getDeclaredMethod("init", Context.class);
            Method declaredMethod2 = invoke.getClass().getDeclaredMethod("allowPermissionDialog", Boolean.TYPE);
            declaredMethod.invoke(invoke, context);
            declaredMethod2.invoke(invoke, Boolean.FALSE);
            invoke.getClass().getDeclaredMethod("getZXID", ZXIDListener.class).invoke(invoke, Proxy.newProxyInstance(a.class.getClassLoader(), new Class[]{ZXIDListener.class}, aVar));
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
        }
    }

    private void a(String str, String str2, Context context) {
        com.igexin.b.a.a().f5931a.execute(new AnonymousClass2(context, str, str2));
    }
}
