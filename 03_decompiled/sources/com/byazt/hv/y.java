package com.byazt.hv;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import com.alibaba.idst.nui.FileUtil;
import com.byazt.nt.PluginConstants;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 26, 193})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class y {
    public Function<SparseArray<Object>, Object> dm;
    public static final y k = new y();
    public static int mi = -1;
    public static String lg = "ext_plugin";
    public volatile Function<SparseArray<Object>, Object> st = null;
    public volatile Function<SparseArray<Object>, Object> ix = null;
    public volatile Function<SparseArray<Object>, Object> l = null;
    public AtomicBoolean eb = new AtomicBoolean(false);
    public AtomicBoolean re = new AtomicBoolean(false);

    private y() {
    }

    private static String dm() {
        int i = z.k;
        return (i == 5001 || i == 5002) ? m() : lg();
    }

    public static int ix() {
        if (mi == -1) {
            mi = st().re().intValue();
        }
        return mi;
    }

    public static void l() {
        if (z.k < 5001) {
            return;
        }
        if (!jf.ix().vr()) {
            JSONObject ut = dm.iy().ut();
            if (ut != null) {
                ut.remove("com.byted.csj.ext");
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        Bundle st = st(dm.iy().i());
        if (st != null) {
            bundle.putBundle("com.byted.csj.ext", st);
        }
        dm.iy().st(bundle);
    }

    private static String lg() {
        return (String) dm.iy().an().apply(com.byazt.kz.k.st().st(8).st(String.class).st(0, "com.byted.csj.ext").ix());
    }

    private static String m() {
        try {
            Function<SparseArray<Object>, Object> an = dm.iy().an();
            JSONObject optJSONObject = dm.iy().ut().optJSONObject("com.byted.csj.ext");
            Object apply = an.apply(com.byazt.kz.k.st().st(6).st(Boolean.class).st(0, "com.byted.csj.ext").ix());
            if (!(apply != null ? ((Boolean) apply).booleanValue() : false)) {
                return optJSONObject == null ? "0.0.0.0" : (String) optJSONObject.opt(PluginConstants.KEY_PLUGIN_VERSION);
            }
            if (st().k()) {
                return v();
            }
            return null;
        } catch (Throwable th) {
            com.byazt.hd.ax.k(lg, "ignore:" + th.getMessage());
            com.byazt.hd.ax.st(th);
            return "0.0.0.0";
        }
    }

    private Function<SparseArray<Object>, Object> mi() {
        com.byazt.ad.l lVar = (com.byazt.ad.l) com.byazt.zx.l.st("pitaya");
        if (lVar == null || !lVar.isPitayaEnvAvailable()) {
            com.byazt.hd.ax.k(lg, "can use pitaya false");
            return null;
        }
        if (!k() || re().intValue() < 1100) {
            return null;
        }
        if (this.l == null) {
            synchronized (y.class) {
                try {
                    if (this.l == null) {
                        Function<SparseArray<Object>, Object> sl = sl();
                        if (sl != null) {
                            Object apply = sl.apply(com.byazt.kz.k.st().st(10003).st(Function.class).ix());
                            if (apply instanceof Function) {
                                this.l = (Function) apply;
                            }
                        }
                    }
                } catch (Throwable th) {
                    com.byazt.hd.ax.k(lg, "getBridge:" + th.getMessage());
                } finally {
                }
            }
        }
        return this.l;
    }

    private Integer re() {
        Function<SparseArray<Object>, Object> sl = sl();
        if (sl != null) {
            Object apply = sl.apply(com.byazt.kz.k.st().st(1004).st(Integer.class).ix());
            if (apply instanceof Integer) {
                return (Integer) apply;
            }
        }
        return -1;
    }

    private Function<SparseArray<Object>, Object> sl() {
        ClassLoader classLoader;
        try {
            if (this.dm == null && (classLoader = (ClassLoader) dm.iy().an().apply(com.byazt.kz.k.st().st(4).st(ClassLoader.class).st(0, "com.byted.csj.ext").ix())) != null) {
                this.dm = (Function) classLoader.loadClass("com.byted.csj.ext_impl.ServiceManager").getConstructor(null).newInstance(null);
            }
            return this.dm;
        } catch (Throwable th) {
            com.byazt.hd.ax.k(lg, "getServiceManager:" + th.getMessage());
            return null;
        }
    }

    public static y st() {
        return k;
    }

    private static String v() {
        try {
            Integer re = st().re();
            if (re.intValue() != -1) {
                return ix(re.intValue());
            }
            return null;
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
            return null;
        }
    }

    public com.byazt.er.st eb() {
        if (z.k >= 5001 && com.byazt.sp.ix.st(jf.ix().zw()) && k()) {
            return (com.byazt.er.st) com.byazt.zx.l.st("alog");
        }
        return null;
    }

    public boolean k() {
        try {
        } catch (Throwable th) {
            com.byazt.hd.ax.k(lg, "pit_ext_error:" + th.getMessage());
        }
        if (z.k < 5001 || !jf.ix().vr()) {
            return false;
        }
        if (this.eb.get()) {
            return true;
        }
        if (this.re.compareAndSet(false, true)) {
            final Function<SparseArray<Object>, Object> an = dm.iy().an();
            Object apply = an.apply(com.byazt.kz.k.st().st(6).st(Boolean.class).st(0, "com.byted.csj.ext").ix());
            if (apply != null ? ((Boolean) apply).booleanValue() : false) {
                Object apply2 = an.apply(com.byazt.kz.k.st().st(7).st(Boolean.class).st(0, "com.byted.csj.ext").ix());
                if (apply2 != null ? ((Boolean) apply2).booleanValue() : false) {
                    this.eb.set(true);
                    this.re.set(false);
                } else {
                    com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.hv.y.1
                        @Override // java.lang.Runnable
                        public void run() {
                            y.this.st(an, true);
                        }
                    });
                }
            } else {
                this.re.set(false);
            }
        }
        return false;
    }

    public Function<SparseArray<Object>, Object> st(int i) {
        try {
            if (z.st() && i == 10003) {
                return mi();
            }
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
        return null;
    }

    public static String ix(int i) {
        char[] charArray = String.valueOf(i).toCharArray();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            sb.append(charArray[i2]);
            if (i2 < charArray.length - 1) {
                sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
            }
        }
        String sb2 = sb.toString();
        if (i < 100 || i >= 1000) {
            return sb2;
        }
        return "0." + sb2;
    }

    private static Bundle st(String str) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("app_id", str);
            String dm = dm();
            if (TextUtils.isEmpty(dm)) {
                return null;
            }
            bundle.putString(PluginConstants.KEY_PLUGIN_VERSION, dm);
            bundle.putString("sdk_version", ix(z.re));
            return bundle;
        } catch (Throwable th) {
            com.byazt.hd.ax.k(lg, "error:" + th.getMessage());
            com.byazt.hd.ax.st(th);
            return null;
        }
    }

    public boolean st(Function<SparseArray<Object>, Object> function, boolean z) {
        try {
            if (this.eb.get()) {
                return true;
            }
            if (!z) {
                this.re.set(true);
            }
            Object apply = function.apply(com.byazt.kz.k.st().st(5).st(Boolean.class).st(0, "com.byted.csj.ext").ix());
            boolean booleanValue = apply != null ? ((Boolean) apply).booleanValue() : false;
            this.eb.set(booleanValue);
            this.re.set(false);
            return booleanValue;
        } catch (Throwable th) {
            com.byazt.hd.ax.k(lg, ":" + th.getMessage());
            return false;
        }
    }
}
