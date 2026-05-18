package com.hihonor.hianalytics.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import com.acse.ottn.p3;
import com.hihonor.hianalytics.hnha.j2;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class j {

    public static class a extends Exception {
        public a(String str) {
            super(str);
        }
    }

    private static Object a(Class cls, String str, Class[] clsArr, Object[] objArr) {
        String str2;
        if (cls == null) {
            throw new a("class is null in invokeStaticFun");
        }
        if (clsArr == null) {
            if (objArr != null) {
                throw new a("paramsType is null, but params is not null");
            }
        } else {
            if (objArr == null) {
                throw new a("paramsType or params should be same");
            }
            if (clsArr.length != objArr.length) {
                throw new a("paramsType len:" + clsArr.length + " should equal params.len:" + objArr.length);
            }
        }
        try {
        } catch (NoSuchMethodException unused) {
            j2.g("HiAnalyticsStreamUtil", "invokeStaticFun2 cls.getMethod(),No Such Method !");
        }
        try {
            return cls.getMethod(str, clsArr).invoke(null, objArr);
        } catch (IllegalAccessException unused2) {
            str2 = "invokeStaticFun2 method invoke Exception!";
            j2.g("HiAnalyticsStreamUtil", str2);
            return null;
        } catch (IllegalArgumentException unused3) {
            str2 = "invokeStaticFun2 Illegal Argument!";
            j2.g("HiAnalyticsStreamUtil", str2);
            return null;
        } catch (InvocationTargetException unused4) {
            str2 = "invokeStaticFun2 Invocation Target Exception!";
            j2.g("HiAnalyticsStreamUtil", str2);
            return null;
        }
    }

    public static String b() {
        StringBuilder sb;
        String str;
        String a2 = a("com.hihonor.android.os.SystemPropertiesEx", "ro.build.display.id", "");
        if (TextUtils.isEmpty(a2)) {
            a2 = Build.DISPLAY;
            sb = new StringBuilder();
            str = "getSystemRomVer emptyWithDisplayRomVer=";
        } else {
            sb = new StringBuilder();
            str = "getSystemRomVer romVer= ";
        }
        sb.append(str);
        sb.append(SystemUtils.a(a2));
        j2.a("HiAnalyticsStreamUtil", sb.toString());
        return a2;
    }

    private static Object a(String str, String str2, Class[] clsArr, Object[] objArr) {
        String str3;
        try {
            return a(Class.forName(str), str2, clsArr, objArr);
        } catch (a unused) {
            str3 = "invokeStaticFun Static function call Exception ";
            j2.g("HiAnalyticsStreamUtil", str3);
            return null;
        } catch (ClassNotFoundException unused2) {
            str3 = "invokeStaticFun Not found class!";
            j2.g("HiAnalyticsStreamUtil", str3);
            return null;
        }
    }

    public static String b(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            String a2 = a("android.os.SystemProperties", str, str2);
            return TextUtils.isEmpty(a2) ? a("com.hihonor.android.os.SystemPropertiesEx", str, str2) : a2;
        }
        j2.g("HiAnalyticsStreamUtil", "getSystemProperty illegalProperty=" + str);
        return str2;
    }

    public static String a() {
        Context context = SystemUtils.getContext();
        String str = "";
        if (context == null) {
            j2.c("HiAnalyticsStreamUtil", "getNetworkType context null");
            return "";
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null) {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                    j2.c("HiAnalyticsStreamUtil", "getNetworkType illegalNetworkInfo=" + activeNetworkInfo);
                } else {
                    j2.a("HiAnalyticsStreamUtil", "getNetworkType netType=" + activeNetworkInfo.getType());
                    if (activeNetworkInfo.getType() == 1) {
                        str = "WIFI";
                    } else if (activeNetworkInfo.getType() == 0) {
                        String subtypeName = activeNetworkInfo.getSubtypeName();
                        int subtype = activeNetworkInfo.getSubtype();
                        j2.c("HiAnalyticsStreamUtil", "getNetworkType strSubTypeName=" + subtypeName + ",networkType=" + subtype);
                        str = a(subtype, subtypeName);
                    } else {
                        str = activeNetworkInfo.getType() == 16 ? "COMPANION_PROXY" : activeNetworkInfo.getType() == 9 ? "ETHERNET" : "OTHER_NETWORK_TYPE";
                    }
                }
            }
        } catch (Throwable th) {
            j2.c("HiAnalyticsStreamUtil", "getNetworkType failE=" + SystemUtils.getDesensitizedException(th));
        }
        return str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001f A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String a(int r0, java.lang.String r1) {
        /*
            switch(r0) {
                case 0: goto L25;
                case 1: goto L22;
                case 2: goto L22;
                case 3: goto L1f;
                case 4: goto L22;
                case 5: goto L1f;
                case 6: goto L1f;
                case 7: goto L22;
                case 8: goto L1f;
                case 9: goto L1f;
                case 10: goto L1f;
                case 11: goto L22;
                case 12: goto L1f;
                case 13: goto L1c;
                case 14: goto L1f;
                case 15: goto L1f;
                default: goto L3;
            }
        L3:
            java.lang.String r0 = "TD-SCDMA"
            boolean r0 = r1.equalsIgnoreCase(r0)
            if (r0 != 0) goto L1f
            java.lang.String r0 = "WCDMA"
            boolean r0 = r1.equalsIgnoreCase(r0)
            if (r0 != 0) goto L1f
            java.lang.String r0 = "CDMA2000"
            boolean r0 = r1.equalsIgnoreCase(r0)
            if (r0 == 0) goto L27
            goto L1f
        L1c:
            java.lang.String r1 = "4G"
            goto L27
        L1f:
            java.lang.String r1 = "3G"
            goto L27
        L22:
            java.lang.String r1 = "2G"
            goto L27
        L25:
            java.lang.String r1 = "UNKNOWN"
        L27:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.hianalytics.util.j.a(int, java.lang.String):java.lang.String");
    }

    public static String a(InputStream inputStream, int i) {
        c cVar = new c(i);
        byte[] bArr = new byte[i];
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                break;
            }
            cVar.a(bArr, read);
        }
        return cVar.b() == 0 ? "" : new String(cVar.a(), "UTF-8");
    }

    public static String a(String str, String str2) {
        return b(str, str2);
    }

    private static String a(String str, String str2, String str3) {
        Object a2 = a(str, p3.f, new Class[]{String.class, String.class}, new Object[]{str2, str3});
        return a2 != null ? (String) a2 : str3;
    }
}
