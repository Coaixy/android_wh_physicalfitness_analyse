package com.getui.gtc.a.a;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.provider.Settings;
import android.text.TextUtils;
import com.getui.gtc.base.GtcProvider;
import com.getui.gtc.base.util.CommonUtil;
import com.getui.gtc.base.util.ScheduleQueue;
import com.gtups.sdk.core.ErrorCode;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    private static int f4637a = -1;
    private static String b = null;
    private static String c = "";

    public static class a implements InvocationHandler {
        private a() {
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            final o oVar;
            if (!"onResult".equalsIgnoreCase(method.getName()) || objArr == null) {
                return null;
            }
            try {
                if (objArr.length <= 0) {
                    return null;
                }
                String str = (String) objArr[0];
                JSONObject jSONObject = new JSONObject(str);
                com.getui.gtc.i.c.a.d("ct prelg result: ".concat(String.valueOf(str)));
                jSONObject.optInt("result", -1);
                JSONObject optJSONObject = jSONObject.optJSONObject("data");
                if (optJSONObject != null) {
                    oVar = l.b(optJSONObject.optString("number"));
                } else {
                    com.getui.gtc.i.c.a.d("ct prelg error.");
                    oVar = new o(-9);
                }
                ScheduleQueue.getInstance().addSchedule(new Runnable() { // from class: com.getui.gtc.a.a.l.a.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.getui.gtc.a.g.a(3, oVar);
                    }
                });
                return null;
            } catch (Throwable th) {
                com.getui.gtc.i.c.a.c(th);
                return null;
            }
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    public static class b implements InvocationHandler {
        private b() {
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            final o oVar;
            if (!"onResult".equalsIgnoreCase(method.getName()) || objArr == null) {
                return null;
            }
            try {
                if (objArr.length <= 0) {
                    return null;
                }
                String str = (String) objArr[0];
                JSONObject jSONObject = new JSONObject(str);
                com.getui.gtc.i.c.a.d("cu prelg result: ".concat(String.valueOf(str)));
                int optInt = jSONObject.optInt(ErrorCode.RESULT_CODE, -1);
                JSONObject optJSONObject = jSONObject.optJSONObject("resultData");
                if (optInt != 0 || optJSONObject == null) {
                    oVar = new o(-9, l.c, "");
                } else {
                    String optString = optJSONObject.optString("mobile", "");
                    oVar = new o(TextUtils.isEmpty(optString) ? -9 : 0, l.c, optString);
                }
                ScheduleQueue.getInstance().addSchedule(new Runnable() { // from class: com.getui.gtc.a.a.l.b.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.getui.gtc.a.g.a(2, oVar);
                    }
                });
                return null;
            } catch (Throwable th) {
                com.getui.gtc.i.c.a.c(th);
                return null;
            }
        }

        public /* synthetic */ b(byte b) {
            this();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:11:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int a(android.content.Context r6) {
        /*
            r0 = 4
            java.lang.String r1 = "phone"
            java.lang.Object r6 = r6.getSystemService(r1)     // Catch: java.lang.Exception -> L3b
            android.telephony.TelephonyManager r6 = (android.telephony.TelephonyManager) r6     // Catch: java.lang.Exception -> L3b
            java.lang.String r6 = r6.getSimOperator()     // Catch: java.lang.Exception -> L3b
            java.lang.String r1 = "PM operator "
            java.lang.String r2 = java.lang.String.valueOf(r6)     // Catch: java.lang.Exception -> L3b
            java.lang.String r1 = r1.concat(r2)     // Catch: java.lang.Exception -> L3b
            com.getui.gtc.i.c.a.d(r1)     // Catch: java.lang.Exception -> L3b
            int r1 = r6.hashCode()     // Catch: java.lang.Exception -> L3b
            r2 = 49679479(0x2f60c77, float:3.6153606E-37)
            r3 = 1
            r4 = 2
            r5 = 3
            if (r1 == r2) goto L90
            r2 = 49679502(0x2f60c8e, float:3.6153657E-37)
            if (r1 == r2) goto L85
            switch(r1) {
                case 49679470: goto L7b;
                case 49679471: goto L71;
                case 49679472: goto L67;
                case 49679473: goto L5d;
                case 49679474: goto L53;
                case 49679475: goto L48;
                case 49679476: goto L3e;
                case 49679477: goto L30;
                default: goto L2e;
            }     // Catch: java.lang.Exception -> L3b
        L2e:
            goto L9a
        L30:
            java.lang.String r1 = "46007"
            boolean r6 = r6.equals(r1)     // Catch: java.lang.Exception -> L3b
            if (r6 == 0) goto L9a
            r6 = r5
            goto L9b
        L3b:
            r6 = move-exception
            goto La5
        L3e:
            java.lang.String r1 = "46006"
            boolean r6 = r6.equals(r1)     // Catch: java.lang.Exception -> L3b
            if (r6 == 0) goto L9a
            r6 = 5
            goto L9b
        L48:
            java.lang.String r1 = "46005"
            boolean r6 = r6.equals(r1)     // Catch: java.lang.Exception -> L3b
            if (r6 == 0) goto L9a
            r6 = 8
            goto L9b
        L53:
            java.lang.String r1 = "46004"
            boolean r6 = r6.equals(r1)     // Catch: java.lang.Exception -> L3b
            if (r6 == 0) goto L9a
            r6 = r4
            goto L9b
        L5d:
            java.lang.String r1 = "46003"
            boolean r6 = r6.equals(r1)     // Catch: java.lang.Exception -> L3b
            if (r6 == 0) goto L9a
            r6 = 7
            goto L9b
        L67:
            java.lang.String r1 = "46002"
            boolean r6 = r6.equals(r1)     // Catch: java.lang.Exception -> L3b
            if (r6 == 0) goto L9a
            r6 = r3
            goto L9b
        L71:
            java.lang.String r1 = "46001"
            boolean r6 = r6.equals(r1)     // Catch: java.lang.Exception -> L3b
            if (r6 == 0) goto L9a
            r6 = r0
            goto L9b
        L7b:
            java.lang.String r1 = "46000"
            boolean r6 = r6.equals(r1)     // Catch: java.lang.Exception -> L3b
            if (r6 == 0) goto L9a
            r6 = 0
            goto L9b
        L85:
            java.lang.String r1 = "46011"
            boolean r6 = r6.equals(r1)     // Catch: java.lang.Exception -> L3b
            if (r6 == 0) goto L9a
            r6 = 9
            goto L9b
        L90:
            java.lang.String r1 = "46009"
            boolean r6 = r6.equals(r1)     // Catch: java.lang.Exception -> L3b
            if (r6 == 0) goto L9a
            r6 = 6
            goto L9b
        L9a:
            r6 = -1
        L9b:
            switch(r6) {
                case 0: goto La3;
                case 1: goto La3;
                case 2: goto La3;
                case 3: goto La3;
                case 4: goto La1;
                case 5: goto La1;
                case 6: goto La1;
                case 7: goto L9f;
                case 8: goto L9f;
                case 9: goto L9f;
                default: goto L9e;
            }
        L9e:
            goto La4
        L9f:
            r0 = r5
            goto La4
        La1:
            r0 = r4
            goto La4
        La3:
            r0 = r3
        La4:
            return r0
        La5:
            com.getui.gtc.i.c.a.c(r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.getui.gtc.a.a.l.a(android.content.Context):int");
    }

    public static int b() {
        try {
            try {
                Class.forName(new String(c.a("Y24uY29tLmNoaW5hdGVsZWNvbS5hY2NvdW50LnNkay4=")) + "CtAuth");
                f4637a = 1;
                return 1;
            } catch (Throwable unused) {
                Class.forName(new String(c.a("Y24uY29tLmNoaW5hdGVsZWNvbS5hY2NvdW50LmFwaS4=")) + "CtAuth");
                f4637a = 2;
                return 2;
            }
        } catch (Throwable unused2) {
            f4637a = -1;
            return -1;
        }
    }

    public static boolean c() {
        String str;
        int b2;
        try {
            str = new String(c.a("Y24uY29tLmNoaW5hdGVsZWNvbS5hY2NvdW50LmFwaS4="));
            b2 = b();
        } catch (Throwable th) {
            com.getui.gtc.i.c.a.c(th);
        }
        if (b2 == 1) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("a");
            return !TextUtils.isEmpty((String) Class.forName(sb.toString()).getField("a").get(null));
        }
        if (b2 != 2) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("CtAuth");
        return !TextUtils.isEmpty((String) Class.forName(sb2.toString()).getField("mAppId").get(null));
    }

    public static boolean d() {
        try {
            if (b == null) {
                return false;
            }
            Class<?> cls = Class.forName(b + ".UniAccountHelper");
            Object invoke = cls.getMethod("getInstance", null).invoke(null, null);
            Field declaredField = cls.getDeclaredField("mContext");
            declaredField.setAccessible(true);
            return ((Context) declaredField.get(invoke)) != null;
        } catch (Throwable th) {
            com.getui.gtc.i.c.a.c(th);
            return false;
        }
    }

    public static o e() {
        String str;
        Throwable th;
        int i;
        try {
            Class<?> cls = Class.forName(b + ".UniAccountHelper");
            c = (String) cls.getMethod("getSdkVersion", null).invoke(cls.getMethod("getInstance", null).invoke(null, null), null);
            str = (String) Class.forName(b + ".f.h").getMethod("c", null).invoke(null, null);
        } catch (Throwable th2) {
            str = "";
            th = th2;
        }
        try {
            i = TextUtils.isEmpty(str) ? -4 : 0;
        } catch (Throwable th3) {
            th = th3;
            com.getui.gtc.i.c.a.c(th);
            i = -5;
            return new o(i, c, str);
        }
        return new o(i, c, str);
    }

    public static void f() {
        Method method;
        try {
            String str = b + ".UniAccountHelper";
            String str2 = b + ".ResultListener";
            com.getui.gtc.i.c.a.d("strUniAccountHelper: " + str + ", strResultListener: " + str2);
            Class<?> cls = Class.forName(str);
            Method method2 = cls.getMethod("getInstance", null);
            Class<?> cls2 = Class.forName(str2);
            try {
                method = cls.getMethod("preGetToken", Integer.TYPE, cls2);
            } catch (Throwable unused) {
                method = cls.getMethod("login", Integer.TYPE, cls2);
            }
            method.invoke(method2.invoke(null, null), 5000, Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, new b((byte) 0)));
        } catch (Throwable th) {
            com.getui.gtc.i.c.a.c(th);
            com.getui.gtc.a.g.a(2, new o(-9));
        }
    }

    public static void g() {
        try {
            String str = new String(c.a("Y24uY29tLmNoaW5hdGVsZWNvbS5hY2NvdW50LnNkay4="));
            String str2 = new String(c.a("Y24uY29tLmNoaW5hdGVsZWNvbS5hY2NvdW50LmFwaS4="));
            String str3 = str2 + "CtSetting";
            com.getui.gtc.i.c.a.d("prefixOfficial: " + str + ", prefixCustom: " + str2);
            if (f4637a != 1) {
                str = str2;
            }
            Class<?> cls = Class.forName(str + "CtAuth");
            Class<?> cls2 = Class.forName(str3);
            Class<?> cls3 = Class.forName(str + "ResultListener");
            cls.getMethod("requestPreLogin", cls2, cls3).invoke(cls.getMethod("getInstance", null).invoke(null, null), null, Proxy.newProxyInstance(cls3.getClassLoader(), new Class[]{cls3}, new a((byte) 0)));
        } catch (Throwable th) {
            com.getui.gtc.i.c.a.c(th);
            com.getui.gtc.a.g.a(3, new o(-9));
        }
    }

    private static boolean i() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces == null) {
                return false;
            }
            Iterator it = Collections.list(networkInterfaces).iterator();
            while (it.hasNext()) {
                NetworkInterface networkInterface = (NetworkInterface) it.next();
                if (networkInterface.isUp() && networkInterface.getInterfaceAddresses().size() != 0 && ("tun0".equals(networkInterface.getName()) || "ppp0".equals(networkInterface.getName()))) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            com.getui.gtc.i.c.a.c(th);
            return false;
        }
    }

    public static boolean a() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) GtcProvider.context().getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isAvailable();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0076 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.getui.gtc.a.a.o b(java.lang.String r7) {
        /*
            java.lang.String r0 = ""
            int r1 = com.getui.gtc.a.a.l.f4637a
            r2 = -1
            if (r1 != r2) goto Le
            com.getui.gtc.a.a.o r7 = new com.getui.gtc.a.a.o
            r0 = -3
            r7.<init>(r0)
            return r7
        Le:
            r1 = 0
            java.lang.String r2 = new java.lang.String     // Catch: java.lang.Throwable -> L4a
            java.lang.String r3 = "Y24uY29tLmNoaW5hdGVsZWNvbS5hY2NvdW50LmFwaS4="
            byte[] r3 = com.getui.gtc.a.a.c.a(r3)     // Catch: java.lang.Throwable -> L4a
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L4a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4a
            r3.<init>()     // Catch: java.lang.Throwable -> L4a
            r3.append(r2)     // Catch: java.lang.Throwable -> L4a
            java.lang.String r2 = "ClientUtils"
            r3.append(r2)     // Catch: java.lang.Throwable -> L4a
            java.lang.String r2 = r3.toString()     // Catch: java.lang.Throwable -> L4a
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch: java.lang.Throwable -> L4a
            java.lang.String r3 = "getSdkVersion"
            java.lang.reflect.Method r3 = r2.getMethod(r3, r1)     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r3 = r3.invoke(r1, r1)     // Catch: java.lang.Throwable -> L4a
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L4a
            java.lang.String r4 = "getApiVersion"
            java.lang.reflect.Method r2 = r2.getMethod(r4, r1)     // Catch: java.lang.Throwable -> L48
            java.lang.Object r2 = r2.invoke(r1, r1)     // Catch: java.lang.Throwable -> L48
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L48
            goto L50
        L48:
            r2 = move-exception
            goto L4c
        L4a:
            r2 = move-exception
            r3 = r0
        L4c:
            com.getui.gtc.i.c.a.c(r2)
            r2 = r0
        L50:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r3)
            java.lang.String r3 = ","
            r4.append(r3)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            java.lang.String r3 = new java.lang.String
            java.lang.String r4 = "Y24uY29tLmNoaW5hdGVsZWNvbS5hY2NvdW50LnNkay5hLmE="
            byte[] r4 = com.getui.gtc.a.a.c.a(r4)
            r3.<init>(r4)
            boolean r4 = android.text.TextUtils.isEmpty(r7)
            r5 = -7
            if (r4 == 0) goto L97
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch: java.lang.Throwable -> L93
            java.lang.String r4 = "a"
            java.lang.reflect.Method r4 = r3.getMethod(r4, r1)     // Catch: java.lang.Throwable -> L93
            java.lang.String r6 = "c"
            java.lang.reflect.Method r3 = r3.getMethod(r6, r1)     // Catch: java.lang.Throwable -> L93
            java.lang.Object r4 = r4.invoke(r1, r1)     // Catch: java.lang.Throwable -> L93
            java.lang.Object r1 = r3.invoke(r4, r1)     // Catch: java.lang.Throwable -> L93
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L93
            r5 = -6
            r7 = r1
            goto L97
        L93:
            r1 = move-exception
            com.getui.gtc.i.c.a.c(r1)
        L97:
            java.lang.String r1 = "以本机号码登录"
            boolean r1 = r1.equalsIgnoreCase(r7)
            if (r1 == 0) goto La1
            goto La2
        La1:
            r0 = r7
        La2:
            com.getui.gtc.a.a.o r7 = new com.getui.gtc.a.a.o
            r7.<init>(r5, r2, r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.getui.gtc.a.a.l.b(java.lang.String):com.getui.gtc.a.a.o");
    }

    private static boolean c(Context context) {
        try {
            if (!CommonUtil.isAppForeground()) {
                Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                return registerReceiver == null || registerReceiver.getExtras() == null || registerReceiver.getExtras().getInt("plugged") == 2;
            }
            boolean z = Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", 0) > 0;
            Intent registerReceiver2 = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (registerReceiver2 != null && registerReceiver2.getExtras() != null) {
                return z && registerReceiver2.getExtras().getInt("plugged") == 2;
            }
            return true;
        } catch (Throwable th) {
            com.getui.gtc.i.c.a.c(th);
        }
        return true;
    }

    public static boolean a(String str) {
        if (!TextUtils.isEmpty(str) && !"none".equalsIgnoreCase(str)) {
            for (String str2 : str.split(",")) {
                try {
                    Class.forName(str2 + ".UniAccountHelper");
                    b = str2;
                    return true;
                } catch (Throwable th) {
                    com.getui.gtc.i.c.a.c(th);
                }
            }
        }
        return false;
    }

    public static boolean b(Context context) {
        try {
            if (i()) {
                return false;
            }
            String language = Locale.getDefault().getLanguage();
            if (!TextUtils.isEmpty(language) && language.equals("zh")) {
                String country = Locale.getDefault().getCountry();
                if (TextUtils.isEmpty(country) || !country.equals("CN") || CommonUtil.isAppDebugEnable()) {
                    return false;
                }
                return !c(context);
            }
            return false;
        } catch (Throwable th) {
            com.getui.gtc.i.c.a.c(th);
            return false;
        }
    }
}
