package com.amap.api.col.p0003nsl;

import android.os.Build;
import android.text.TextUtils;
import com.igexin.assist.control.xiaomi.XmSystemUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class nr {

    /* renamed from: a, reason: collision with root package name */
    private static volatile nq f3026a;
    private static Properties b;

    private nr() {
    }

    public static nq a() {
        if (f3026a == null) {
            synchronized (nr.class) {
                try {
                    if (f3026a == null) {
                        nq a2 = a(Build.MANUFACTURER);
                        if ("".equals(a2.a())) {
                            Iterator it = Arrays.asList(nq.MIUI.a(), nq.Flyme.a(), nq.RH.a(), nq.ColorOS.a(), nq.FuntouchOS.a(), nq.SmartisanOS.a(), nq.AmigoOS.a(), nq.Sense.a(), nq.LG.a(), nq.Google.a(), nq.NubiaUI.a()).iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    a2 = nq.Other;
                                    break;
                                }
                                nq a3 = a((String) it.next());
                                if (!"".equals(a3.a())) {
                                    a2 = a3;
                                    break;
                                }
                            }
                        }
                        f3026a = a2;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                } finally {
                }
            }
        }
        return f3026a;
    }

    private static boolean b(nq nqVar) {
        String b2 = b("ro.flyme.published");
        String b3 = b("ro.meizu.setupwizard.flyme");
        if (TextUtils.isEmpty(b2) && TextUtils.isEmpty(b3)) {
            return false;
        }
        String b4 = b("ro.build.display.id");
        a(nqVar, b4);
        nqVar.b(b4);
        return true;
    }

    private static boolean c(nq nqVar) {
        String b2 = b("ro.build.version.emui");
        if (TextUtils.isEmpty(b2)) {
            return false;
        }
        a(nqVar, b2);
        nqVar.b(b2);
        return true;
    }

    private static boolean d(nq nqVar) {
        String b2 = b("ro.build.version.opporom");
        if (TextUtils.isEmpty(b2)) {
            return false;
        }
        a(nqVar, b2);
        nqVar.b(b2);
        return true;
    }

    private static boolean e(nq nqVar) {
        String b2 = b("ro.vivo.os.build.display.id");
        if (TextUtils.isEmpty(b2)) {
            return false;
        }
        a(nqVar, b2);
        nqVar.b(b2);
        return true;
    }

    private static boolean f(nq nqVar) {
        String b2 = b("ro.smartisan.version");
        if (TextUtils.isEmpty(b2)) {
            return false;
        }
        a(nqVar, b2);
        nqVar.b(b2);
        return true;
    }

    private static boolean g(nq nqVar) {
        String b2 = b("ro.build.display.id");
        if (TextUtils.isEmpty(b2) || !b2.matches("amigo([\\d.]+)[a-zA-Z]*")) {
            return false;
        }
        a(nqVar, b2);
        nqVar.b(b2);
        return true;
    }

    private static boolean h(nq nqVar) {
        String b2 = b("ro.letv.release.version");
        if (TextUtils.isEmpty(b2)) {
            return false;
        }
        a(nqVar, b2);
        nqVar.b(b2);
        return true;
    }

    private static boolean i(nq nqVar) {
        String b2 = b("ro.build.sense.version");
        if (TextUtils.isEmpty(b2)) {
            return false;
        }
        a(nqVar, b2);
        nqVar.b(b2);
        return true;
    }

    private static boolean j(nq nqVar) {
        String b2 = b("sys.lge.lgmdm_version");
        if (TextUtils.isEmpty(b2)) {
            return false;
        }
        a(nqVar, b2);
        nqVar.b(b2);
        return true;
    }

    private static boolean k(nq nqVar) {
        if (!"android-google".equals(b("ro.com.google.clientidbase"))) {
            return false;
        }
        String b2 = b("ro.build.version.release");
        nqVar.a(Build.VERSION.SDK_INT);
        nqVar.b(b2);
        return true;
    }

    private static boolean l(nq nqVar) {
        String b2 = b("ro.build.nubia.rom.code");
        if (TextUtils.isEmpty(b2)) {
            return false;
        }
        a(nqVar, b2);
        nqVar.b(b2);
        return true;
    }

    private static String c(String str) {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ".concat(String.valueOf(str))).getInputStream()), 1024);
            try {
                String readLine = bufferedReader.readLine();
                bufferedReader.close();
                try {
                    bufferedReader.close();
                } catch (IOException unused) {
                }
                return readLine;
            } catch (IOException unused2) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException unused3) {
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (IOException unused5) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static String b(String str) {
        Properties properties = b;
        String str2 = null;
        if (properties != null) {
            str2 = properties.getProperty("[" + str + "]", null);
        }
        if (TextUtils.isEmpty(str2)) {
            return c(str);
        }
        return str2.replace("[", "").replace("]", "");
    }

    private static nq a(String str) {
        if (str != null && str.length() > 0) {
            nq nqVar = nq.MIUI;
            if (str.equalsIgnoreCase(nqVar.a())) {
                if (a(nqVar)) {
                    return nqVar;
                }
            } else {
                nq nqVar2 = nq.Flyme;
                if (str.equalsIgnoreCase(nqVar2.a())) {
                    if (b(nqVar2)) {
                        return nqVar2;
                    }
                } else {
                    nq nqVar3 = nq.RH;
                    if (str.equalsIgnoreCase(nqVar3.a())) {
                        if (c(nqVar3)) {
                            return nqVar3;
                        }
                    } else {
                        nq nqVar4 = nq.ColorOS;
                        if (str.equalsIgnoreCase(nqVar4.a())) {
                            if (d(nqVar4)) {
                                return nqVar4;
                            }
                        } else {
                            nq nqVar5 = nq.FuntouchOS;
                            if (str.equalsIgnoreCase(nqVar5.a())) {
                                if (e(nqVar5)) {
                                    return nqVar5;
                                }
                            } else {
                                nq nqVar6 = nq.SmartisanOS;
                                if (str.equalsIgnoreCase(nqVar6.a())) {
                                    if (f(nqVar6)) {
                                        return nqVar6;
                                    }
                                } else {
                                    nq nqVar7 = nq.AmigoOS;
                                    if (str.equalsIgnoreCase(nqVar7.a())) {
                                        if (g(nqVar7)) {
                                            return nqVar7;
                                        }
                                    } else {
                                        nq nqVar8 = nq.EUI;
                                        if (str.equalsIgnoreCase(nqVar8.a())) {
                                            if (h(nqVar8)) {
                                                return nqVar8;
                                            }
                                        } else {
                                            nq nqVar9 = nq.Sense;
                                            if (str.equalsIgnoreCase(nqVar9.a())) {
                                                if (i(nqVar9)) {
                                                    return nqVar9;
                                                }
                                            } else {
                                                nq nqVar10 = nq.LG;
                                                if (str.equalsIgnoreCase(nqVar10.a())) {
                                                    if (j(nqVar10)) {
                                                        return nqVar10;
                                                    }
                                                } else {
                                                    nq nqVar11 = nq.Google;
                                                    if (str.equalsIgnoreCase(nqVar11.a())) {
                                                        if (k(nqVar11)) {
                                                            return nqVar11;
                                                        }
                                                    } else {
                                                        nq nqVar12 = nq.NubiaUI;
                                                        if (str.equalsIgnoreCase(nqVar12.a()) && l(nqVar12)) {
                                                            return nqVar12;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return nq.Other;
        }
        return nq.Other;
    }

    private static boolean a(nq nqVar) {
        if (TextUtils.isEmpty(b(XmSystemUtils.KEY_VERSION_MIUI))) {
            return false;
        }
        String b2 = b("ro.build.version.incremental");
        a(nqVar, b2);
        nqVar.b(b2);
        return true;
    }

    private static void a(nq nqVar, String str) {
        Matcher matcher = Pattern.compile("([\\d.]+)[^\\d]*").matcher(str);
        if (matcher.find()) {
            try {
                String group = matcher.group(1);
                nqVar.a(group);
                nqVar.a(Integer.parseInt(group.split("\\.")[0]));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
