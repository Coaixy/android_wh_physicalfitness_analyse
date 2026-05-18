package cn.fly.tools.b;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Looper;
import android.text.TextUtils;
import cn.fly.commons.CSCenter;
import cn.fly.commons.a.l;
import cn.fly.commons.m;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.ReflectHelper;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class e {
    private static e b;

    /* renamed from: a, reason: collision with root package name */
    private Context f1385a;
    private Object c;
    private PackageManager d;
    private ConcurrentHashMap<String, Object> e = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, Integer> f = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, Long> g = new ConcurrentHashMap<>();

    private e(Context context) {
        this.f1385a = context;
        FlyLog.getInstance().d("[DH] def syi loaded", new Object[0]);
    }

    public static e a(Context context) {
        if (b == null) {
            synchronized (e.class) {
                try {
                    if (b == null) {
                        b = new e(context);
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public ResolveInfo b(Intent intent, int i) {
        if (cn.fly.commons.e.b()) {
            return (ResolveInfo) ReflectHelper.invokeInstanceMethod(this.f1385a.getPackageManager(), m.a("0153fl4h_hkfm.iWffShEhfCek,fkfffkDkMge"), new Object[]{intent, Integer.valueOf(i)}, new Class[]{Intent.class, Integer.TYPE}, null);
        }
        return null;
    }

    public int c() {
        if (DH.SyncMtd.getOSVersionIntForFly() < 24 || !DH.SyncMtd.checkPermission(m.a("035fgAfeflfmfkfefn^lhAflfhfkhkhkfkfm(g)fnilikhfhnfjinhmijgiikfjgnhehfheik"))) {
            return -1;
        }
        if (!CSCenter.getInstance().isPhoneStateDataEnable()) {
            return CSCenter.getInstance().getNetworkType();
        }
        if (this.c == null) {
            this.c = DH.SyncMtd.getSystemServiceSafe(m.a("005lj7fm1gh"));
        }
        return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(this.c, m.a("018Pgl:hkFhn%fkfRgi>hkShifmflgjhege<lh"), -1, new Object[0])).intValue();
    }

    public ApplicationInfo d() {
        return this.f1385a.getApplicationInfo();
    }

    public Object b(String str) {
        Object systemServiceSafe;
        if (cn.fly.commons.e.f() && cn.fly.tools.utils.e.a().a(str) && (systemServiceSafe = DH.SyncMtd.getSystemServiceSafe(m.a("008iXfm?efk$fkfmNg"))) != null) {
            return ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, m.a("020>gl-hkLhgAfQhk@k(keEgDfmhiBgUhgfmXefkMfkfm<g"), null, str);
        }
        return null;
    }

    public String a(String str) {
        return a(str, "");
    }

    public String a(String str, String str2) {
        Object invokeStaticMethodNoThrow = ReflectHelper.invokeStaticMethodNoThrow(ReflectHelper.importClassNoThrow(m.a("027fg5feflfmfkfefnfmhkfngngehk!kh6fhinflfmNlh1flVkQfk8h7hk"), null), m.a("003Ggl9hk"), str2, str);
        return invokeStaticMethodNoThrow != null ? String.valueOf(invokeStaticMethodNoThrow) : str2;
    }

    public int b() {
        if (!c.a(this.f1385a).d().e(m.a("035fgGfeflfmfkfefn7lhYflfhfkhkhkfkfm9gCfnilikhfhnfjinhmijgiikfjgnhehfheik"))) {
            return -1;
        }
        if (CSCenter.getInstance().isPhoneStateDataEnable()) {
            if (this.c == null) {
                this.c = DH.SyncMtd.getSystemServiceSafe(m.a("005lj8fm0gh"));
            }
            return ((Integer) ReflectHelper.invokeInstanceMethodNoThrow(this.c, m.a("014Xgl$hkJgi6hk*hifmflgjhegeAlh"), -1, new Object[0])).intValue();
        }
        return CSCenter.getInstance().getNetworkType();
    }

    public Enumeration<NetworkInterface> a() {
        try {
            return NetworkInterface.getNetworkInterfaces();
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
            return null;
        }
    }

    public List<ResolveInfo> a(Intent intent, int i) {
        if (cn.fly.commons.e.b()) {
            return (List) ReflectHelper.invokeInstanceMethod(this.f1385a.getPackageManager(), m.a("019=fgfiGhAflgegg(gkhgkJgn4hVflfffk9eh)hk"), new Object[]{intent, Integer.valueOf(i)}, new Class[]{Intent.class, Integer.TYPE}, null);
        }
        return null;
    }

    public Object a(String str, int i, boolean z) throws Throwable {
        if (this.d == null) {
            this.d = this.f1385a.getPackageManager();
        }
        if (z) {
            return DH.SyncMtd.invokeInstanceMethod(this.d, m.a("014_gl6hk[in-fe%gj2f+gl(h0ggZgAghfm"), new Object[]{str, Integer.valueOf(i)}, new Class[]{String.class, Integer.TYPE});
        }
        boolean equals = str.equals(DH.SyncMtd.getPackageName());
        if (!equals && !cn.fly.commons.e.b()) {
            return null;
        }
        if (DH.SyncMtd.getOSVersionIntForFly() > 25 && !equals) {
            Object a2 = j.a(this.f1385a, str, i);
            return a2 == null ? DH.SyncMtd.invokeInstanceMethod(this.d, m.a("0140gl4hk!in6fe'gjEfGglAhHgg3g2ghfm"), new Object[]{str, Integer.valueOf(i)}, new Class[]{String.class, Integer.TYPE}) : a2;
        }
        return DH.SyncMtd.invokeInstanceMethod(this.d, m.a("0143gl:hk>inPfe^gjPf.gl$h'gg2g ghfm"), new Object[]{str, Integer.valueOf(i)}, new Class[]{String.class, Integer.TYPE});
    }

    public void a(String str, long j, float f, Object obj) {
        if (cn.fly.commons.e.e()) {
            try {
                if (cn.fly.tools.utils.e.a().a(str)) {
                    Object systemServiceSafe = DH.SyncMtd.getSystemServiceSafe(m.a("008iQfm_efkBfkfmLg"));
                    Class<?> cls = Class.forName(m.a("033fg(feflfmfkfefnBi6fmAefkJfkfm?gUfnhgfmGefkQfkfm8g+hgfkhkRkhgh:fl"));
                    if (systemServiceSafe != null) {
                        ReflectHelper.invokeInstanceMethod(systemServiceSafe, m.a("022<flEhIfgfiJhAhk2kShgfmYefk?fkfmLg%gmEl[fe fkhKhk"), new Object[]{str, Long.valueOf(j), Float.valueOf(f), obj, l.a().c()}, new Class[]{String.class, Long.TYPE, Float.TYPE, cls, Looper.class});
                    }
                }
            } catch (Throwable th) {
                FlyLog.getInstance().w(th);
            }
        }
    }

    public Enumeration<InetAddress> a(NetworkInterface networkInterface) {
        return (Enumeration) ReflectHelper.invokeInstanceMethodNoThrow(networkInterface, m.a("016 glShk1gg[ghkEhffefefl1h;hkhk*hQhk"), null, new Object[0]);
    }

    public ApplicationInfo a(String str, int i) throws PackageManager.NameNotFoundException {
        if (this.d == null) {
            this.d = this.f1385a.getPackageManager();
        }
        if (TextUtils.equals(str, this.f1385a.getPackageName()) || cn.fly.commons.e.b()) {
            return this.d.getApplicationInfo(str, i);
        }
        return null;
    }
}
