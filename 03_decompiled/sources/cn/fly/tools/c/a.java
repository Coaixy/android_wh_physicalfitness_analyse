package cn.fly.tools.c;

import android.content.Intent;
import android.os.Looper;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.CSCenter;
import cn.fly.commons.ae;
import cn.fly.commons.c;
import cn.fly.commons.x;
import cn.fly.tools.FlyLog;
import cn.fly.tools.b.d;
import com.alibaba.idst.nui.FileUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public static ThreadLocal<Boolean> f1470a = new ThreadLocal<>();
    public static ThreadLocal<Boolean> b = new ThreadLocal<>();
    public static ThreadLocal<Boolean> c = new ThreadLocal<>();
    private static volatile String e = null;
    private static final List<String> d = Arrays.asList("bgmdl", "bgmdlfly", "gmnft", "gmnftfly", "gbrd", "gbrdfly", "govsit", "govsitfly", "govsnm", "govsnmfly", "golgu", "gocnty", "galgu", "gtmne", "gsnmd", "gpgnm", "gpnmmt", "gpvsnm", "gpvsme", "cinmnps", "ckpmsi", "gaplcn", "gpgif", "gpgiffist", "gcrtpcnm", "gscpt", "cird", "cknavbl", "ipgist", "ckua", "ubenbl", "dvenbl", "vnmt", "iwpxy", "cx", "degb", "gdtlnktpfs", "gpgiffcin", "gpgifstrg", "gtaif", "gtaifprm", "rsaciy", "gsnmdfp", "gcrie", "gcriefce", "gcriefcestr", "gdvk", "gdvkfc", "godhm", "godm", "gmpfis");

    @b
    public static Object a(String str, ArrayList<Object> arrayList) {
        try {
            return b(str, arrayList);
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return null;
        }
    }

    private static Object b(String str, ArrayList<Object> arrayList) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        cn.fly.tools.b.a a2 = a(str);
        if ("gmpfis".equals(str)) {
            if (arrayList != null && arrayList.size() == 4) {
                return a2.b(((Boolean) arrayList.get(0)).booleanValue(), ((Integer) arrayList.get(1)).intValue(), (String) arrayList.get(2), ((Integer) arrayList.get(3)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("cird".equals(str)) {
            return Boolean.valueOf(a2.a());
        }
        if ("cx".equals(str)) {
            return Boolean.valueOf(a2.b());
        }
        if ("ckpd".equals(str)) {
            return Boolean.valueOf(a2.c());
        }
        if ("degb".equals(str)) {
            return Boolean.valueOf(a2.d());
        }
        if ("vnmt".equals(str)) {
            return Boolean.valueOf(a2.e());
        }
        if ("ckua".equals(str)) {
            return Boolean.valueOf(a2.f());
        }
        if ("dvenbl".equals(str)) {
            return Boolean.valueOf(a2.g());
        }
        if ("ubenbl".equals(str)) {
            return Boolean.valueOf(a2.h());
        }
        if ("iwpxy".equals(str)) {
            return Boolean.valueOf(a2.i());
        }
        if ("gavti".equals(str)) {
            return a2.j();
        }
        if ("gsimt".equals(str)) {
            return a2.a(false);
        }
        if ("gsimtfce".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return a2.a(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gbsi".equals(str)) {
            return a2.b(false);
        }
        if ("gbsifce".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return a2.b(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gcrie".equals(str)) {
            return a2.c(false);
        }
        if ("gcriefce".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return a2.c(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gcriefcestr".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return a2.d(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gcrnmfce".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return a2.e(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gcrnmfcestr".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return a2.f(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gcrnm".equals(str)) {
            return a2.e(false);
        }
        if ("gmivsn".equals(str)) {
            return a2.k();
        }
        if ("gmivsnfly".equals(str)) {
            return a2.l();
        }
        if ("bgmdl".equals(str)) {
            return a2.m();
        }
        if ("bgmdlfly".equals(str)) {
            return a2.n();
        }
        if ("gmnft".equals(str)) {
            return a2.o();
        }
        if ("gmnftfly".equals(str)) {
            return a2.p();
        }
        if ("gbrd".equals(str)) {
            return a2.q();
        }
        if ("gbrdfly".equals(str)) {
            return a2.r();
        }
        if ("gdvtp".equals(str)) {
            return a2.s();
        }
        if ("gtecloc".equals(str)) {
            return a2.t();
        }
        if ("gnbclin".equals(str)) {
            return a2.u();
        }
        if ("wmcwi".equals(str)) {
            return a2.g(false);
        }
        if ("wmcwifce".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return a2.g(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("govsit".equals(str)) {
            return Integer.valueOf(a2.w());
        }
        if ("govsitfly".equals(str)) {
            return Integer.valueOf(a2.x());
        }
        if ("govsnm".equals(str)) {
            return a2.y();
        }
        if ("govsnmfly".equals(str)) {
            return a2.z();
        }
        if ("golgu".equals(str)) {
            return a2.A();
        }
        if ("gocnty".equals(str)) {
            return a2.B();
        }
        if ("gcuin".equals(str)) {
            return a2.C();
        }
        if ("gabis".equals(str)) {
            return a2.D();
        }
        if ("gtydvin".equals(str)) {
            return a2.E();
        }
        if ("gqmkn".equals(str)) {
            return a2.F();
        }
        if ("gszin".equals(str)) {
            return a2.G();
        }
        if ("gmrin".equals(str)) {
            return a2.H();
        }
        if ("galgu".equals(str)) {
            return a2.I();
        }
        if ("gscsz".equals(str)) {
            return a2.J();
        }
        if ("gneyp".equals(str)) {
            return a2.h(false);
        }
        if ("gneypnw".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return a2.i(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gneypfce".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return a2.h(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gnktpfs".equals(str)) {
            return a2.K();
        }
        if ("gdtlnktpfs".equals(str)) {
            return a2.L();
        }
        if ("cknavbl".equals(str)) {
            return Boolean.valueOf(a2.j(false));
        }
        if ("cknavblfc".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return Boolean.valueOf(a2.j(((Boolean) arrayList.get(0)).booleanValue()));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gdntp".equals(str)) {
            return Integer.valueOf(a2.M());
        }
        if ("gdntpstr".equals(str)) {
            return Integer.valueOf(a2.N());
        }
        if ("gtmne".equals(str)) {
            return a2.O();
        }
        if ("gflv".equals(str)) {
            return a2.P();
        }
        if ("gbsbd".equals(str)) {
            return a2.Q();
        }
        if ("gbfspy".equals(str)) {
            return a2.R();
        }
        if ("gbplfo".equals(str)) {
            return a2.S();
        }
        if ("giads".equals(str)) {
            return a2.T();
        }
        if ("giadsstr".equals(str)) {
            return a2.U();
        }
        if ("gia".equals(str)) {
            if (!c.a(x.b("003cff")) || ae.b().h() == 42) {
                return new ArrayList();
            }
            if (arrayList != null && arrayList.size() == 1) {
                return a2.a(((Boolean) arrayList.get(0)).booleanValue(), false);
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("giafce".equals(str)) {
            if (!c.a(x.b("003cff")) || ae.b().h() == 42) {
                return new ArrayList();
            }
            if (arrayList != null && arrayList.size() == 2) {
                return a2.a(((Boolean) arrayList.get(0)).booleanValue(), ((Boolean) arrayList.get(1)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gal".equals(str)) {
            return (!c.a(x.b("003cff")) || ae.b().h() == 42) ? new ArrayList() : a2.V();
        }
        if ("gsl".equals(str)) {
            return (!c.a(x.b("003cff")) || ae.b().h() == 42) ? new ArrayList() : a2.W();
        }
        if ("glctn".equals(str)) {
            if (arrayList != null && arrayList.size() == 3) {
                return a2.a(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), ((Boolean) arrayList.get(2)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gstmpts".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return a2.a((String) arrayList.get(0));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gdvk".equals(str)) {
            return a2.X();
        }
        if ("gdvkfc".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return a2.k(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("ipgist".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return Boolean.valueOf(a2.b((String) arrayList.get(0)));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gscpt".equals(str)) {
            return a2.Y();
        }
        if ("gsnmd".equals(str)) {
            return a2.Z();
        }
        if ("gsnmdfp".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return a2.c((String) arrayList.get(0));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpgnm".equals(str)) {
            return a2.aa();
        }
        if ("gpnmmt".equals(str)) {
            return a2.ab();
        }
        if ("gpnmfp".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return a2.d((String) arrayList.get(0));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpvsnm".equals(str)) {
            return Integer.valueOf(a2.ac());
        }
        if ("gpvsme".equals(str)) {
            return a2.ad();
        }
        if ("cinmnps".equals(str)) {
            return Boolean.valueOf(a2.ae());
        }
        if ("gcrtpcnm".equals(str)) {
            return a2.af();
        }
        if ("ciafgd".equals(str)) {
            return Boolean.valueOf(a2.ag());
        }
        if ("ckpmsi".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return Boolean.valueOf(a2.e((String) arrayList.get(0)));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gaplcn".equals(str)) {
            return a2.ah();
        }
        if ("qritsvc".equals(str)) {
            if (arrayList != null && arrayList.size() == 2) {
                return a2.a((Intent) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("rsaciy".equals(str)) {
            if (arrayList != null && arrayList.size() == 2) {
                return a2.b((Intent) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpgif".equals(str)) {
            if (arrayList != null && arrayList.size() == 2) {
                return a2.a(false, 0, (String) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpgiffcin".equals(str)) {
            if (arrayList != null && arrayList.size() == 3) {
                return a2.a(((Boolean) arrayList.get(0)).booleanValue(), 0, (String) arrayList.get(1), ((Integer) arrayList.get(2)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpgifstrg".equals(str)) {
            if (arrayList != null && arrayList.size() == 3) {
                return a2.a(false, ((Integer) arrayList.get(0)).intValue(), (String) arrayList.get(1), ((Integer) arrayList.get(2)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpgiffist".equals(str)) {
            if (arrayList != null && arrayList.size() == 4) {
                return a2.a(((Boolean) arrayList.get(0)).booleanValue(), ((Integer) arrayList.get(1)).intValue(), (String) arrayList.get(2), ((Integer) arrayList.get(3)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gdvda".equals(str)) {
            return a2.ai();
        }
        if ("gdvdtnas".equals(str)) {
            return a2.aj();
        }
        if ("galtut".equals(str)) {
            return Long.valueOf(a2.ak());
        }
        if ("gcrup".equals(str)) {
            return a2.am();
        }
        if ("gcifm".equals(str)) {
            return a2.an();
        }
        if ("godm".equals(str)) {
            String ao = a2.ao();
            if (TextUtils.isEmpty(e)) {
                e = ae.b().b("key_ched_od", (String) null);
            }
            if (TextUtils.isEmpty(ao) || CSCenter.getInstance().invocationRecord().a()) {
                return TextUtils.isEmpty(e) ? ao : e;
            }
            if (TextUtils.equals(e, ao)) {
                return ao;
            }
            e = ao;
            ae.b().a("key_ched_od", ao);
            return ao;
        }
        if ("godhm".equals(str)) {
            return a2.ap();
        }
        if ("galdm".equals(str)) {
            return a2.aq();
        }
        if ("gtaif".equals(str)) {
            return a2.ar();
        }
        if ("gtaifok".equals(str)) {
            return a2.as();
        }
        if ("gtaifprm".equals(str)) {
            if (arrayList != null && arrayList.size() == 2) {
                return a2.a((String) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gtaifprmfce".equals(str)) {
            if (arrayList != null && arrayList.size() == 3) {
                return a2.a(((Boolean) arrayList.get(0)).booleanValue(), (String) arrayList.get(1), ((Integer) arrayList.get(2)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gtdrd".equals(str)) {
            return a2.at();
        }
        if ("gtbdt".equals(str)) {
            return Long.valueOf(a2.au());
        }
        if ("gtscnin".equals(str)) {
            return Double.valueOf(a2.av());
        }
        if ("gtscnppi".equals(str)) {
            return Integer.valueOf(a2.aw());
        }
        if ("ishmos".equals(str)) {
            return Boolean.valueOf(a2.ax());
        }
        if ("gthmosv".equals(str)) {
            return a2.ay();
        }
        if ("gthmosdtlv".equals(str)) {
            return a2.az();
        }
        if ("gthmpmst".equals(str)) {
            return Integer.valueOf(a2.aA());
        }
        if ("gthmepmst".equals(str)) {
            return Integer.valueOf(a2.aB());
        }
        if ("gtinnerlangmt".equals(str)) {
            return a2.aC();
        }
        if ("gtgramgendt".equals(str)) {
            return Integer.valueOf(a2.aD());
        }
        if ("ctedebbing".equals(str)) {
            return Boolean.valueOf(a2.aE());
        }
        if ("gtelcmefce".equals(str)) {
            if (arrayList != null && arrayList.size() == 4) {
                return a2.a(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), ((Boolean) arrayList.get(2)).booleanValue(), ((Boolean) arrayList.get(3)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gteacifo".equals(str)) {
            return a2.aF();
        }
        if ("gtdm".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return a2.l(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gtlstactme".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return Long.valueOf(a2.f((String) arrayList.get(0)));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpsavlb".equals(str)) {
            return Boolean.valueOf(a2.aG());
        }
        if ("isaut".equals(str)) {
            return Boolean.valueOf(a2.aH());
        }
        if ("gtscrpch".equals(str)) {
            return a2.aI();
        }
        if (!"gtrtmey".equals(str)) {
            FlyLog.getInstance().d("Not found: " + str, new Object[0]);
            return null;
        }
        if (arrayList != null && arrayList.size() == 1) {
            return a2.m(((Boolean) arrayList.get(0)).booleanValue());
        }
        throw new Throwable("array illegal: " + arrayList);
    }

    private static cn.fly.tools.b.a a(String str) {
        CountDownLatch d2;
        CountDownLatch d3;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            FlyLog.getInstance().w("WARNING: Call in main: key = " + str);
            b();
        }
        if (!(f1470a.get() == null ? false : f1470a.get().booleanValue())) {
            if (!d.contains(str) && !d.c() && (d3 = d.a(FlySDK.getContext()).d()) != null) {
                try {
                    FlyLog.getInstance().d("dhs_ivkr k: " + str + ", cdl: " + d3, new Object[0]);
                    d3.await(3500L, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    FlyLog.getInstance().d(th);
                }
            }
        } else {
            boolean booleanValue = b.get() == null ? false : b.get().booleanValue();
            boolean booleanValue2 = c.get() == null ? false : c.get().booleanValue();
            if (booleanValue) {
                FlyLog.getInstance().d("isGCFThread true", new Object[0]);
            }
            if (!booleanValue && !booleanValue2 && !d.c() && (d2 = d.a(FlySDK.getContext()).d()) != null) {
                try {
                    FlyLog.getInstance().d("dhs_ivkr_new k: " + str + ", cdl: " + d2, new Object[0]);
                    d2.await(3500L, TimeUnit.MILLISECONDS);
                } catch (Throwable th2) {
                    FlyLog.getInstance().d(th2);
                }
            }
        }
        return a();
    }

    private static cn.fly.tools.b.a a() {
        if (d.c()) {
            return cn.fly.tools.b.c.a(FlySDK.getContext()).e();
        }
        return cn.fly.tools.b.c.a(FlySDK.getContext()).c();
    }

    private static void b() {
        try {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            if (stackTrace != null) {
                String str = "";
                for (StackTraceElement stackTraceElement : stackTrace) {
                    if (stackTraceElement != null) {
                        str = str + stackTraceElement.getClassName() + FileUtil.FILE_EXTENSION_SEPARATOR + stackTraceElement.getMethodName() + "(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ")\n";
                    }
                }
                FlyLog.getInstance().d(str, new Object[0]);
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }
}
