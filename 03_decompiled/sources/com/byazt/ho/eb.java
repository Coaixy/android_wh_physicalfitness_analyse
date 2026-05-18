package com.byazt.ho;

import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.acse.ottn.n4;
import com.acse.ottn.p3;
import com.byazt.hd.ax;
import com.byazt.hx.mi;
import com.cdo.oaps.ad.af;
import com.huawei.openalliance.ad.constant.x;
import com.igexin.assist.control.xiaomi.XmSystemUtils;
import com.igexin.assist.util.AssistUtils;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.tencent.smtt.sdk.TbsListener;
import java.io.BufferedReader;
import java.io.InputStreamReader;

@com.byazt.od.st(st = {0, 1, 296, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb {
    public static Boolean dm = null;
    public static String eb = null;
    public static String ix = "";
    public static String k = "";
    public static String l;
    public static String mi;
    public static String re;
    public static String st;

    public static boolean ax() {
        q();
        return "V11".equals(mi);
    }

    public static String dm() {
        if (eb == null) {
            st("");
        }
        return eb;
    }

    public static boolean e() {
        if (dm == null) {
            dm = Boolean.valueOf(k.mi().equals(n4.f2076a));
        }
        return dm.booleanValue();
    }

    public static boolean eb() {
        f();
        return st(st);
    }

    public static boolean ek() {
        q();
        return "V12".equals(mi);
    }

    private static void f() {
        if (TextUtils.isEmpty(st)) {
            com.byazt.juy.l.y();
            st = com.byazt.oqj.eb.ix;
            k = "ro.build.version." + com.byazt.oqj.eb.l + "rom";
            ix = "com." + com.byazt.oqj.eb.l + ".market";
        }
    }

    public static boolean ix() {
        return st("MAGICUI");
    }

    public static boolean iy() {
        String str = Build.BRAND;
        if (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith(AssistUtils.BRAND_HON)) {
            return true;
        }
        String str2 = Build.MANUFACTURER;
        return !TextUtils.isEmpty(str2) && str2.toLowerCase().startsWith(AssistUtils.BRAND_HON);
    }

    public static boolean k() {
        return st("VIVO");
    }

    public static boolean l() {
        return st("MIUI");
    }

    public static String lg() {
        if (re == null) {
            st("");
        }
        return re;
    }

    public static String m() {
        if (l == null) {
            st("");
        }
        return l;
    }

    public static boolean mi() {
        return st("SAMSUNG");
    }

    private static void q() {
        if (mi == null) {
            try {
                mi = k(XmSystemUtils.KEY_VERSION_MIUI);
            } catch (Exception e) {
                ax.st(e);
            }
            String str = mi;
            if (str == null) {
                str = "";
            }
            mi = str;
        }
    }

    public static boolean re() {
        return st("FLYME");
    }

    @NonNull
    public static String sl() {
        String str = Build.DISPLAY;
        return str == null ? "" : str.trim();
    }

    public static boolean st() {
        return st("EMUI") || st("MAGICUI");
    }

    public static boolean t() {
        q();
        return "V10".equals(mi);
    }

    @NonNull
    public static String v() {
        String str = Build.MANUFACTURER;
        return str == null ? "" : str.trim();
    }

    public static String ix(String str) {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ".concat(String.valueOf(str))).getInputStream()), 1024);
        } catch (Throwable unused) {
            bufferedReader = null;
        }
        try {
            String readLine = bufferedReader.readLine();
            bufferedReader.close();
            com.byazt.eox.re.st(bufferedReader);
            return readLine;
        } catch (Throwable unused2) {
            com.byazt.eox.re.st(bufferedReader);
            return null;
        }
    }

    public static String k(String str) {
        if (com.byazt.ytr.st.ix().optBoolean("enable_reflect_system_properties", true)) {
            try {
                return l(str);
            } catch (Throwable th) {
                ax.st(th);
            }
        }
        return ix(str);
    }

    public static String l(String str) throws Throwable {
        return (String) Class.forName("android.os.SystemProperties").getMethod(p3.f, String.class).invoke(null, str);
    }

    public static boolean st(String str) {
        f();
        String str2 = eb;
        if (str2 != null) {
            return str2.equals(str);
        }
        String k2 = k(XmSystemUtils.KEY_VERSION_MIUI);
        re = k2;
        if (TextUtils.isEmpty(k2)) {
            String k3 = k("ro.build.version.emui");
            re = k3;
            if (TextUtils.isEmpty(k3)) {
                String k4 = k("ro.build.version.magic");
                re = k4;
                if (TextUtils.isEmpty(k4)) {
                    String k5 = k(k);
                    re = k5;
                    if (TextUtils.isEmpty(k5)) {
                        String k6 = k("ro.vivo.os.version");
                        re = k6;
                        if (TextUtils.isEmpty(k6)) {
                            String k7 = k("ro.smartisan.version");
                            re = k7;
                            if (TextUtils.isEmpty(k7)) {
                                String k8 = k("ro.gn.sv.version");
                                re = k8;
                                if (TextUtils.isEmpty(k8)) {
                                    String k9 = k("ro.lenovo.lvp.version");
                                    re = k9;
                                    if (!TextUtils.isEmpty(k9)) {
                                        eb = "LENOVO";
                                        l = "com.lenovo.leos.appstore";
                                    } else if (v().toUpperCase().contains("SAMSUNG")) {
                                        eb = "SAMSUNG";
                                        l = "com.sec.android.app.samsungapps";
                                    } else if (v().toUpperCase().contains("ZTE")) {
                                        eb = "ZTE";
                                        l = "zte.com.market";
                                    } else if (v().toUpperCase().contains("NUBIA")) {
                                        eb = "NUBIA";
                                        l = "cn.nubia.neostore";
                                    } else if (sl().toUpperCase().contains("FLYME")) {
                                        eb = "FLYME";
                                        l = PushConstants.STORE_PACKAGE_NAME;
                                        re = sl();
                                    } else if (v().toUpperCase().contains("ONEPLUS")) {
                                        eb = "ONEPLUS";
                                        re = k("ro.rom.version");
                                        if (mi.st(ix) >= 0) {
                                            l = ix;
                                        } else {
                                            l = af.e;
                                        }
                                    } else {
                                        eb = v().toUpperCase();
                                        l = "";
                                        re = "";
                                    }
                                } else {
                                    eb = "QIONEE";
                                    l = "com.gionee.aora.market";
                                }
                            } else {
                                eb = "SMARTISAN";
                                l = "com.smartisanos.appstore";
                            }
                        } else {
                            eb = "VIVO";
                            l = "com.bbk.appstore";
                        }
                    } else {
                        eb = st;
                        if (mi.st(ix) >= 0) {
                            l = ix;
                        } else {
                            l = af.e;
                        }
                    }
                } else {
                    eb = "MAGICUI";
                    l = "com.hihonor.appmarket";
                }
            } else {
                String str3 = iy() ? "MAGICUI" : "EMUI";
                eb = str3;
                if (TextUtils.equals(str3, "MAGICUI")) {
                    l = "com.hihonor.appmarket";
                } else {
                    l = x.af;
                }
            }
        } else {
            eb = "MIUI";
            l = "com.xiaomi.market";
            mi = re;
        }
        return eb.equals(str);
    }
}
