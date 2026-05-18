package cn.fly.tools.xcrash;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.m;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.ResHelper;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public final class XCrash {
    private static String appId = null;
    private static String appVersion = null;
    private static boolean initialized = false;
    private static String logDir;
    private static final cn.fly.tools.xcrash.a LOGGER = new cn.fly.tools.xcrash.a();
    public static String nativeLibDir = null;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        String f1566a = null;
        String b = null;
        int c = 5000;
        int d = 0;
        int e = 128;
        boolean f = true;
        boolean g = true;
        int h = 10;
        int i = 10;
        int j = 10;
        int k = 30;
        boolean l = false;
        boolean m = false;
        boolean n = true;
        int o = 0;
        String[] p = null;
        ICrashCallback q = null;
        boolean r = true;
        boolean s = true;
        int t = 10;
        ICrashCallback u = null;

        public a a(String str) {
            this.f1566a = str;
            return this;
        }

        public a b(String str) {
            this.b = str;
            return this;
        }

        public a c(int i) {
            if (i < 0) {
                i = 0;
            }
            this.e = i;
            return this;
        }

        public a d(int i) {
            if (i < 1) {
                i = 1;
            }
            this.h = i;
            return this;
        }

        public a e(int i) {
            this.i = i;
            return this;
        }

        public a f(int i) {
            this.j = i;
            return this;
        }

        public a g(int i) {
            this.k = i;
            return this;
        }

        public a h(int i) {
            if (i < 0) {
                i = 0;
            }
            this.o = i;
            return this;
        }

        public a i(int i) {
            if (i < 1) {
                i = 1;
            }
            this.t = i;
            return this;
        }

        public a a(int i) {
            if (i < 0) {
                i = 0;
            }
            this.c = i;
            return this;
        }

        public a b(int i) {
            if (i < 0) {
                i = 0;
            }
            this.d = i;
            return this;
        }

        public a a(boolean z) {
            this.g = z;
            return this;
        }

        public a b(boolean z) {
            this.s = z;
            return this;
        }

        public a a(ICrashCallback iCrashCallback) {
            this.u = iCrashCallback;
            return this;
        }
    }

    private XCrash() {
    }

    public static Class<?> fC(String str) throws Throwable {
        if (NativeHandler.nrInited()) {
            return NativeHandler.fC(str);
        }
        return null;
    }

    public static Object get0(Object obj, String str, boolean z, String str2) throws Throwable {
        if (NativeHandler.nrInited()) {
            return NativeHandler.get0(obj, str, z, str2);
        }
        return null;
    }

    public static String getAppId() {
        return appId;
    }

    public static String getAppVersion() {
        return appVersion;
    }

    public static String getLogDir() {
        return logDir;
    }

    public static cn.fly.tools.xcrash.a getLogger() {
        return LOGGER;
    }

    public static int init(Context context) {
        return init(context, null);
    }

    public static Object inv0(Object obj, String str, boolean z, String str2, String[] strArr, Object... objArr) throws Throwable {
        if (NativeHandler.nrInited()) {
            return NativeHandler.inv0(obj, str, z, str2, strArr, objArr);
        }
        return null;
    }

    public static boolean nrInited() {
        return NativeHandler.nrInited();
    }

    public static void set0(Object obj, String str, boolean z, String str2, Object obj2) throws Throwable {
        if (NativeHandler.nrInited()) {
            NativeHandler.set0(obj, str, z, str2, obj2);
        }
    }

    public static synchronized int init(Context context, a aVar) {
        synchronized (XCrash.class) {
            try {
                if (initialized) {
                    return 0;
                }
                initialized = true;
                if (context == null) {
                    return -1;
                }
                Context applicationContext = context.getApplicationContext();
                Context context2 = applicationContext != null ? applicationContext : context;
                if (aVar == null) {
                    aVar = new a();
                }
                String packageName = context2.getPackageName();
                appId = packageName;
                if (TextUtils.isEmpty(packageName)) {
                    appId = m.a("007*fiOg3gjBg*fmhi g");
                }
                if (TextUtils.isEmpty(aVar.f1566a)) {
                    aVar.f1566a = FlySDK.SDK_VERSION_NAME;
                }
                appVersion = aVar.f1566a;
                nativeLibDir = context2.getApplicationInfo().nativeLibraryDir;
                if (TextUtils.isEmpty(aVar.b)) {
                    String str = context2.getFilesDir() + m.a("001n") + "fvv/fly_tombstones";
                    ResHelper.checkAndCreateDir(str);
                    aVar.b = str;
                }
                logDir = aVar.b;
                Process.myPid();
                DH.SyncMtd.getCurrentProcessName();
                b.a().a(aVar.b, aVar.h, aVar.t, aVar.d, aVar.e, aVar.c);
                int initialize = aVar.r ? NativeHandler.getInstance().initialize(context2, appId, aVar.f1566a, aVar.b, aVar.r, aVar.s, aVar.u) : 0;
                b.a().b();
                return initialize;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
