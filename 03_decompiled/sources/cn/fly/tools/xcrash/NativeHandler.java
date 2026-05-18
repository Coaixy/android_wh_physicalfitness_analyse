package cn.fly.tools.xcrash;

import android.content.Context;
import android.text.TextUtils;
import cn.fly.commons.x;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
class NativeHandler {
    private ICrashCallback crashCallback;
    private boolean crashRethrow;
    private Context ctx;
    private static final NativeHandler INSTANCE = new NativeHandler();
    private static AtomicBoolean libLoaded = new AtomicBoolean(false);
    private static AtomicBoolean nrInited = new AtomicBoolean(false);
    private static volatile boolean flagNrInit = false;
    private static volatile boolean initNativeLibOk = false;

    private NativeHandler() {
    }

    private static void crashCallback(String str, String str2, boolean z, boolean z2, String str3) {
        if (!TextUtils.isEmpty(str)) {
            XCrash.getLogger().a("NCRASH", "isMainThread " + z2 + " tn " + str3);
            if (!TextUtils.isEmpty(str3)) {
                String stacktraceByThreadName = getStacktraceByThreadName(z2, str3);
                if (!TextUtils.isEmpty(stacktraceByThreadName)) {
                    c.a(str, "java stacktrace", stacktraceByThreadName);
                }
            }
        }
        ICrashCallback iCrashCallback = getInstance().crashCallback;
        if (iCrashCallback != null) {
            try {
                iCrashCallback.onCrash(str, str2);
            } catch (Exception e) {
                XCrash.getLogger().a("NCRASH", "NH native crash callback.onCrash failed", e);
            }
        }
    }

    public static native Class<?> fC(String str) throws Throwable;

    public static native Object get0(Object obj, String str, boolean z, String str2) throws Throwable;

    public static NativeHandler getInstance() {
        return INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0039, code lost:
    
        if (r2.getName().contains(r6) == false) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String getStacktraceByThreadName(boolean r5, java.lang.String r6) {
        /*
            java.util.Map r0 = java.lang.Thread.getAllStackTraces()     // Catch: java.lang.Exception -> L2d
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Exception -> L2d
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Exception -> L2d
        Lc:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Exception -> L2d
            if (r1 == 0) goto L70
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Exception -> L2d
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Exception -> L2d
            java.lang.Object r2 = r1.getKey()     // Catch: java.lang.Exception -> L2d
            java.lang.Thread r2 = (java.lang.Thread) r2     // Catch: java.lang.Exception -> L2d
            if (r5 == 0) goto L2f
            java.lang.String r3 = r2.getName()     // Catch: java.lang.Exception -> L2d
            java.lang.String r4 = "main"
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Exception -> L2d
            if (r3 != 0) goto L3b
            goto L2f
        L2d:
            r5 = move-exception
            goto L65
        L2f:
            if (r5 != 0) goto Lc
            java.lang.String r2 = r2.getName()     // Catch: java.lang.Exception -> L2d
            boolean r2 = r2.contains(r6)     // Catch: java.lang.Exception -> L2d
            if (r2 == 0) goto Lc
        L3b:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L2d
            r5.<init>()     // Catch: java.lang.Exception -> L2d
            java.lang.Object r6 = r1.getValue()     // Catch: java.lang.Exception -> L2d
            java.lang.StackTraceElement[] r6 = (java.lang.StackTraceElement[]) r6     // Catch: java.lang.Exception -> L2d
            int r0 = r6.length     // Catch: java.lang.Exception -> L2d
            r1 = 0
        L48:
            if (r1 >= r0) goto L60
            r2 = r6[r1]     // Catch: java.lang.Exception -> L2d
            java.lang.String r3 = "    at "
            r5.append(r3)     // Catch: java.lang.Exception -> L2d
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> L2d
            r5.append(r2)     // Catch: java.lang.Exception -> L2d
            java.lang.String r2 = "\n"
            r5.append(r2)     // Catch: java.lang.Exception -> L2d
            int r1 = r1 + 1
            goto L48
        L60:
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Exception -> L2d
            return r5
        L65:
            cn.fly.tools.xcrash.a r6 = cn.fly.tools.xcrash.XCrash.getLogger()
            java.lang.String r0 = "NCRASH"
            java.lang.String r1 = "NH gsb failed"
            r6.b(r0, r1, r5)
        L70:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.tools.xcrash.NativeHandler.getStacktraceByThreadName(boolean, java.lang.String):java.lang.String");
    }

    public static native Object inv0(Object obj, String str, boolean z, String str2, String[] strArr, Object... objArr) throws Throwable;

    public static boolean isInitNativeLibOk() {
        if (libLoaded.compareAndSet(false, true)) {
            try {
                if (isObfuscated()) {
                    throw new RuntimeException("[HH] minifyed");
                }
                System.loadLibrary("fntvcrash");
                initNativeLibOk = true;
            } catch (Throwable th) {
                XCrash.getLogger().b("NCRASH", "[HH] NH init failed -2 t " + th);
            }
        }
        return initNativeLibOk;
    }

    private static boolean isObfuscated() {
        return !TextUtils.equals(x.b("033bdNckde3fSdbck;h,cjcj3f$ehckdh5b2ci]cHehUgVckdf:ch5chccTeWejUcdEcbMfe.ci"), NativeHandler.class.getName());
    }

    private static native int nativeInit(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z, boolean z2);

    private static native void nativeNotifyJavaCrashed();

    public static native boolean nrInit() throws Throwable;

    public static boolean nrInited() {
        if (isInitNativeLibOk() && nrInited.compareAndSet(false, true)) {
            try {
                flagNrInit = nrInit();
            } catch (Throwable unused) {
                XCrash.getLogger().b("NCRASH", "[HH] NH nrInit failed -2");
                flagNrInit = false;
            }
        }
        return flagNrInit;
    }

    public static native void set0(Object obj, String str, boolean z, String str2, Object obj2) throws Throwable;

    private static void traceCallback(String str, String str2) {
        TextUtils.isEmpty(str);
    }

    private static void traceCallbackBeforeDump() {
        FlyLog.getInstance().d("W anr not initialized", new Object[0]);
    }

    public int initialize(Context context, String str, String str2, String str3, boolean z, boolean z2, ICrashCallback iCrashCallback) {
        if (!isInitNativeLibOk()) {
            return -2;
        }
        this.ctx = context;
        this.crashRethrow = z2;
        this.crashCallback = iCrashCallback;
        try {
            if (nativeInit(DH.SyncMtd.getOSVersionIntForFly(), DH.SyncMtd.getOSVersionName(), cn.fly.tools.b.c.a(context).d().D(), DH.SyncMtd.getManufacturerForFly(), DH.SyncMtd.getBrandForFly(), cn.fly.tools.b.c.a(context).d().n(), cn.fly.tools.b.c.a(context).d().l(), str, str2, context.getApplicationInfo().nativeLibraryDir, str3, z, z2) == 0) {
                return 0;
            }
            XCrash.getLogger().b("NCRASH", "NH init failed");
            return -3;
        } catch (Throwable th) {
            XCrash.getLogger().b("NCRASH", "NH init failed", th);
            return -3;
        }
    }

    public void notifyJavaCrashed() {
        if (initNativeLibOk) {
            nativeNotifyJavaCrashed();
        }
    }
}
