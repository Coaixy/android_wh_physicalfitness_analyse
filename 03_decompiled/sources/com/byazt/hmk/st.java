package com.byazt.hmk;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import com.alibaba.idst.nui.FileUtil;
import com.byazt.hd.ax;
import com.byazt.hv.dm;
import com.byazt.hv.f;
import com.byazt.hv.jf;
import com.byazt.hv.z;
import com.byazt.id.lg;
import com.byazt.id.v;
import com.byazt.iv.qj;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.iv.y;
import com.byazt.ku.eb;
import com.byazt.ku.mi;
import com.byazt.ku.re;
import com.byazt.nt.PluginConstants;
import com.cdo.oaps.ad.OapsKey;
import com.hihonor.adsdk.base.mediation.adn.AdnConfig;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import com.uc.crashsdk.export.LogType;
import com.umeng.analytics.pro.bm;
import java.lang.reflect.Field;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 977, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static String st;

    private static void ix(final Context context) {
        mi.st(new re() { // from class: com.byazt.hmk.st.1
            @Override // com.byazt.ku.re
            public boolean st(final Throwable th, final Thread thread) {
                try {
                    v.ix.mi(com.byazt.oz.st.st);
                    if (!st.ix(th, null)) {
                        return false;
                    }
                    com.byazt.id.mi.ix(new lg("tt_crash_handle") { // from class: com.byazt.hmk.st.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            y.st().st(thread, th, st.st);
                        }
                    });
                    return true;
                } catch (Throwable unused) {
                    return false;
                }
            }

            @Override // com.byazt.ku.re
            public boolean st() {
                try {
                    return st.ix(null, Looper.getMainLooper().getThread());
                } catch (Throwable unused) {
                    return false;
                }
            }
        });
        boolean z = false;
        boolean z2 = new SecureRandom().nextInt(10) == 0;
        Context applicationContext = context.getApplicationContext();
        eb ebVar = new eb() { // from class: com.byazt.hmk.st.2
            @Override // com.byazt.ku.eb
            public Map<String, Integer> eb() {
                return null;
            }

            @Override // com.byazt.ku.eb
            public String ix() {
                String l = f.l();
                return TextUtils.isEmpty(l) ? "0" : l;
            }

            @Override // com.byazt.ku.eb
            public String k() {
                return null;
            }

            @Override // com.byazt.ku.eb
            public String l() {
                return com.byazt.hv.re.st().k();
            }

            @Override // com.byazt.ku.eb
            public Map<String, Object> mi() {
                HashMap hashMap = new HashMap();
                String i = dm.iy().i();
                if (TextUtils.isEmpty(i)) {
                    i = String.valueOf(com.byazt.hv.re.st().re());
                }
                hashMap.put("host_appid", i);
                hashMap.put("sdk_version", "7.4.2.1");
                hashMap.put(PluginConstants.KEY_PLUGIN_VERSION, "7.4.2.1");
                hashMap.put("channel", z.re());
                hashMap.put("sdk_api_version", z.eb);
                return hashMap;
            }

            @Override // com.byazt.ku.eb
            public List<String> re() {
                return null;
            }

            @Override // com.byazt.ku.eb
            public Map<String, Object> st() {
                HashMap hashMap = new HashMap();
                String iy = com.byazt.iv.v.iy();
                if (TextUtils.isEmpty(iy)) {
                    iy = f.l();
                }
                if (!TextUtils.isEmpty(iy)) {
                    hashMap.put("device_id", iy);
                }
                hashMap.put(OapsKey.KEY_ACTIVE_CODE, com.byazt.fa.re.l(context));
                hashMap.put("aid", com.byazt.hv.re.st().re());
                hashMap.put("app_name", com.byazt.hv.re.st().mi());
                String sl = uh.sl();
                if (!TextUtils.isEmpty(sl)) {
                    hashMap.put("app_version", sl);
                }
                String v = uh.v();
                if (!TextUtils.isEmpty(v)) {
                    hashMap.put("version_code", v);
                    try {
                        hashMap.put("update_version_code", Integer.valueOf(v));
                    } catch (Exception e) {
                        hashMap.put("update_version_code", 0);
                        e.getMessage();
                    }
                }
                hashMap.put(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME, "7.4.2.1");
                hashMap.put("sdk_api_version", z.eb);
                hashMap.put("device_platform", "android");
                hashMap.put("os", "Android");
                String ix = com.byazt.iv.v.ix();
                hashMap.put(bm.ai, ix);
                hashMap.put("device_mode", ix);
                hashMap.put("rom", qj.st());
                hashMap.put("cpu_abi", Build.CPU_ABI);
                hashMap.put(bm.F, Build.BRAND);
                hashMap.put("channel", z.re());
                hashMap.put("language", Locale.getDefault().getLanguage());
                hashMap.put("os_api", String.valueOf(Build.VERSION.SDK_INT));
                try {
                    String str = Build.VERSION.RELEASE;
                    if (str != null && str.length() > 10) {
                        str = str.substring(0, 10);
                    }
                    hashMap.put("os_version", str);
                } catch (Exception unused) {
                }
                hashMap.put("openudid", com.byazt.iv.v.st());
                hashMap.put("dpi", String.valueOf(tp.dm(context)));
                hashMap.put("resolution", tp.k(context) + "*" + tp.eb(context));
                return hashMap;
            }
        };
        boolean z3 = (jf.ix().aq() & 2) == 0;
        if (z2 && (jf.ix().aq() & 1) == 0) {
            z = true;
        }
        mi.st(applicationContext, ebVar, z3, z);
        com.byazt.hd.lg.st().postDelayed(new Runnable() { // from class: com.byazt.hmk.st.3
            @Override // java.lang.Runnable
            public void run() {
                if (!dm.iy().wy()) {
                    mi.st();
                }
                if (com.byazt.kb.st.l()) {
                    return;
                }
                boolean dw = jf.ix().dw();
                boolean st2 = st.st();
                if (dw && st2) {
                    mi.st(new com.byazt.g.ix() { // from class: com.byazt.hmk.st.3.1
                    });
                }
            }
        }, 5000L);
    }

    private static String k() {
        Function<SparseArray<Object>, Object> an;
        try {
            an = dm.iy().an();
        } catch (Throwable unused) {
        }
        if (an == null) {
            return null;
        }
        Object apply = an.apply(com.byazt.kz.k.st().st(8).st(String.class).st(0, "com.byted.pangle").ix());
        if (apply instanceof String) {
            return (String) apply;
        }
        return null;
    }

    public static void st(Context context) {
        ix(context);
    }

    private static void st(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr == null || stackTraceElementArr.length == 0) {
            return;
        }
        try {
            Function<SparseArray<Object>, Object> an = dm.iy().an();
            SparseArray<Object> sparseArray = new SparseArray<>();
            sparseArray.put(-99999987, 17);
            String[] strArr = (String[]) an.apply(sparseArray);
            if (strArr != null && strArr.length != 0) {
                Field declaredField = StackTraceElement.class.getDeclaredField("declaringClass");
                declaredField.setAccessible(true);
                for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                    if (stackTraceElement != null) {
                        String className = stackTraceElement.getClassName();
                        if (!TextUtils.isEmpty(className) && !className.startsWith(LogType.JAVA_TYPE) && !className.startsWith("android") && !className.startsWith("org")) {
                            com.byazt.od.st stVar = (com.byazt.od.st) Class.forName(className).getAnnotation(com.byazt.od.st.class);
                            int[] st2 = stVar != null ? stVar.st() : null;
                            if (st2 != null) {
                                StringBuilder sb = new StringBuilder();
                                char[] charArray = strArr[strArr.length - 1].toCharArray();
                                for (int i = 0; i < st2.length; i++) {
                                    int i2 = st2[i];
                                    if (i2 >= 0 && i2 < strArr.length) {
                                        sb.append(st(charArray, strArr[i2]));
                                        if (i != st2.length - 1) {
                                            sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
                                        }
                                    }
                                    ax.ix("NpthUtils", "nameIndex error:" + i2 + ", length:" + strArr.length);
                                }
                                declaredField.set(stackTraceElement, sb.toString());
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            com.byazt.vl.ax.st().st("report", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean ix(Throwable th, Thread thread) {
        StackTraceElement[] stackTrace;
        String str;
        if (dm.iy().wy()) {
            return false;
        }
        if (th != null) {
            stackTrace = th.getStackTrace();
        } else {
            stackTrace = thread != null ? thread.getStackTrace() : null;
        }
        if (z.k >= 7400) {
            SparseArray<Object> sparseArray = new SparseArray<>();
            sparseArray.put(-99999987, 16);
            Class cls = (Class) dm.iy().an().apply(sparseArray);
            if (cls != null) {
                st = st(cls);
            }
            str = st(st.class);
            st(stackTrace);
        } else {
            str = null;
        }
        String arrays = Arrays.toString(stackTrace);
        boolean z = arrays.contains("com.byazt.ei") || arrays.contains("com.byazt.rh") || arrays.contains("com.bykv.vk") || arrays.contains("com.byted.csj.ext_impl") || arrays.contains("com.bytedance.adsdk") || arrays.contains("com.bytedance.msdk") || arrays.contains("com.bytedance.sdk.gromore") || arrays.contains("com.bytedance.sdk.openadsdk.mediation") || arrays.contains("bykvm") || arrays.contains("com.byakv") || arrays.contains("com.byazt");
        if (!z && !TextUtils.isEmpty(st)) {
            z = arrays.contains(st);
        }
        if (!z && !TextUtils.isEmpty(str)) {
            z = arrays.contains(str);
        }
        if (!z) {
            return false;
        }
        Map<String, String> ix = com.byazt.hv.k.st().ix();
        if (ix != null) {
            if (arrays.contains("com.byazt.aji")) {
                ix.put("express", "true");
            }
            if (arrays.contains(com.byazt.qd.st.class.getPackage().getName()) || arrays.contains("com.bytedance.sdk.openadsdk.live") || arrays.contains("com.bykv.vk.openvk.live")) {
                ix.put("live_sdk", "true");
            }
            if (!arrays.contains("com.bytedance.msdk") && !arrays.contains("com.bytedance.sdk.gromore") && !arrays.contains("com.bytedance.sdk.openadsdk.mediation") && !arrays.contains("bykvm")) {
                ix.put(AdnConfig.a.hnadsd, "false");
            } else {
                ix.put(AdnConfig.a.hnadsd, "true");
            }
            String k = z.l ? k() : null;
            if (!TextUtils.isEmpty(k)) {
                ix.put("second_plugin_version", k);
            }
            mi.st(com.byazt.hv.k.st().ix());
        }
        return true;
    }

    public static boolean st() {
        int i;
        try {
            String gh = jf.ix().gh();
            if (!TextUtils.isEmpty(gh) && gh.contains(";")) {
                String[] split = gh.split(";");
                if (split.length != 2) {
                    return true;
                }
                String str = split[0];
                String str2 = split[1];
                Long l = -1L;
                try {
                    l = Long.valueOf(Long.valueOf(str).longValue() * 60000);
                    i = Integer.valueOf(str2).intValue();
                } catch (Exception e) {
                    ax.ix("apm", "error", e.getMessage());
                    i = -1;
                }
                if (l.longValue() >= 0 && i >= 0 && i <= 60) {
                    if (l.longValue() == 0 || i == 0 || l.longValue() / i < 5000) {
                        return false;
                    }
                    String ix = ix();
                    StringBuilder sb = new StringBuilder();
                    long currentTimeMillis = System.currentTimeMillis();
                    if (TextUtils.isEmpty(ix)) {
                        sb.append(currentTimeMillis);
                        st(sb.toString());
                        return true;
                    }
                    String[] split2 = ix.split(";");
                    int length = split2.length;
                    if (length >= i && length != 0) {
                        boolean z = currentTimeMillis - Long.valueOf(split2[0]).longValue() > l.longValue();
                        int i2 = length - i;
                        for (int i3 = i2; i3 < length; i3++) {
                            String str3 = split2[i3];
                            if (i3 != i2 && !TextUtils.isEmpty(str3)) {
                                sb.append(str3);
                                sb.append(";");
                            }
                        }
                        sb.append(currentTimeMillis);
                        st(sb.toString());
                        return z;
                    }
                    for (String str4 : split2) {
                        sb.append(str4);
                        sb.append(";");
                    }
                    sb.append(currentTimeMillis);
                    st(sb.toString());
                    return true;
                }
            }
            return true;
        } catch (Exception e2) {
            ax.st(e2);
            return true;
        }
    }

    public static String ix() {
        return com.byazt.eb.k.st().l("sp_apm_record", "");
    }

    public static void st(String str) {
        com.byazt.eb.k.st().ix("sp_apm_record", str);
    }

    private static String st(Class cls) {
        if (cls == null) {
            return null;
        }
        String name = cls.getPackage().getName();
        if (name.startsWith("com.bytedance.sdk")) {
            return name;
        }
        String[] split = name.split("\\.");
        if (split.length <= 3) {
            return name;
        }
        return split[0] + FileUtil.FILE_EXTENSION_SEPARATOR + split[1];
    }

    private static String st(char[] cArr, String str) {
        if (str == null) {
            return null;
        }
        if (cArr.length == 0) {
            return str;
        }
        char[] charArray = str.toCharArray();
        int length = cArr.length;
        for (int i = 0; i < charArray.length; i++) {
            charArray[i] = (char) (charArray[i] ^ cArr[i % length]);
        }
        return new String(charArray);
    }
}
