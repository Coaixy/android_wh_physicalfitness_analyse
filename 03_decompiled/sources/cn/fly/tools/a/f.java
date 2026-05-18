package cn.fly.tools.a;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C1257r;
import cn.fly.commons.CSCenter;
import cn.fly.commons.x;
import cn.fly.tools.FlyLog;
import cn.fly.tools.log.NLog;
import cn.fly.tools.utils.DH;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.umeng.analytics.pro.aw;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private static f f1377a = null;
    private static long c = 0;
    private static String d = "not_inited";
    private static String e;
    private a b;

    private f(Context context) {
        String str;
        String str2;
        boolean c2;
        boolean a2;
        boolean b;
        boolean d2;
        boolean isDREnable;
        int i;
        int oSVersionIntForFly;
        boolean e2;
        boolean z;
        boolean z2;
        String str3 = "1";
        String f = f();
        try {
            c = System.currentTimeMillis();
            e = g();
            c2 = c();
            a2 = a();
            b = b();
            d2 = d();
            isDREnable = CSCenter.getInstance().isDREnable();
            i = cn.fly.tools.b.c.a(context).d().ar().targetSdkVersion;
            oSVersionIntForFly = DH.SyncMtd.getOSVersionIntForFly();
            e2 = C1257r.e();
            try {
                try {
                    z = true;
                    z2 = Looper.getMainLooper() == Looper.myLooper();
                } catch (Throwable th) {
                    th = th;
                    str2 = "inited";
                    str = "0";
                    str3 = "1";
                }
            } catch (Throwable th2) {
                th = th2;
                str2 = "inited";
                str = "0";
            }
        } catch (Throwable th3) {
            th = th3;
            str = "0";
            str2 = "inited";
        }
        try {
            a("inMa " + z2 + " 3nv " + c2 + " 3xu: " + b + ", 3xd: " + a2 + ", dre: " + isDREnable + ", obf: " + d2 + ", tar: " + i + ", api: " + oSVersionIntForFly + ", ovBklv: " + e2, f, "constructor", aw.f11210a);
            if (i < 30 || oSVersionIntForFly < 30) {
                a("2x", new String[0]);
                d = "29nm";
                this.b = new g();
            } else {
                a("3xx", new String[0]);
                if (!z2 && c2) {
                    a("30nv", new String[0]);
                    this.b = e.a();
                    d = "30nv";
                }
                if (this.b == null && isDREnable && a2) {
                    b bVar = new b();
                    if (bVar.a(context)) {
                        a("3xd", new String[0]);
                        d = "30df";
                        this.b = bVar;
                    }
                }
                if (!b || d2) {
                    z = false;
                }
                if (this.b == null && z) {
                    if (e2) {
                        d dVar = new d();
                        if (dVar.a(context)) {
                            a("36u", new String[0]);
                            d = "36us";
                            this.b = dVar;
                        }
                    } else {
                        c cVar = new c();
                        if (cVar.a(context)) {
                            a("3xu", new String[0]);
                            d = "30us";
                            this.b = cVar;
                        }
                    }
                }
            }
            if (this.b != null) {
                a("1", f, "constructor", "inited");
            } else {
                a("0", f, "constructor", "inited");
            }
        } catch (Throwable th4) {
            th = th4;
            str = "0";
            str3 = "1";
            str2 = "inited";
            if (this.b != null) {
                a(str3, f, "constructor", str2);
            } else {
                a(str, th, f, "constructor", str2);
            }
        }
    }

    private static void a(HashMap<String, Object> hashMap) {
    }

    private boolean c() {
        return ((Integer) cn.fly.commons.c.a("nv", 0)).intValue() == 1;
    }

    private boolean d() {
        return e();
    }

    private boolean e() {
        boolean z = true;
        try {
            if ("cn.fly.FlySDK".equals(FlySDK.class.getName())) {
                if (x.b("023bd(ckde9f<dbckYbLcjcececjBd0ehckdcdkdc,edhe9ci").equals(CSCenter.class.getName())) {
                    z = false;
                }
            }
        } catch (Throwable th) {
            a(th);
        }
        a("ck-cn: " + z, new String[0]);
        return z;
    }

    private String f() {
        try {
            return UUID.randomUUID().toString();
        } catch (Throwable unused) {
            return "00000000-0000-0000-0000-000000000000";
        }
    }

    private String g() {
        String str = "";
        try {
            final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
            DH.requester(FlySDK.getContext()).getSecurePch().request(new DH.DHResponder() { // from class: cn.fly.tools.a.f.1
                @Override // cn.fly.tools.utils.DH.DHResponder
                public void onResponse(DH.DHResponse dHResponse) throws Throwable {
                    linkedBlockingQueue.offer(dHResponse.getSecurePch());
                }
            });
            try {
                str = (String) linkedBlockingQueue.poll(1000L, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                FlyLog.getInstance().e(th);
            }
        } catch (Throwable th2) {
            FlyLog.getInstance().e(th2);
        }
        return str;
    }

    public boolean b(Context context) {
        return b.b(context);
    }

    public static synchronized f a(Context context) {
        f fVar;
        synchronized (f.class) {
            try {
                if (f1377a == null && context != null) {
                    f1377a = new f(context);
                }
                fVar = f1377a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    private static String c(Throwable th) {
        try {
            String name = th.getClass().getName();
            String d2 = d(th);
            String stackTraceElement = th.getStackTrace().length > 0 ? th.getStackTrace()[0].toString() : "";
            Throwable th2 = th;
            while (th2 != null && th2.getCause() != null) {
                th2 = th2.getCause();
            }
            if (th2 == null || th2 == th) {
                return NLog.getStackTraceString(th);
            }
            return name + ":" + d2 + "\n" + stackTraceElement + "\n......\nCaused by:\n" + NLog.getStackTraceString(th2);
        } catch (Throwable unused) {
            return NLog.getStackTraceString(th);
        }
    }

    private static String d(Throwable th) {
        String message = th.getMessage();
        if (TextUtils.isEmpty(message)) {
            return "";
        }
        if (message.length() <= 200) {
            return message;
        }
        return message.substring(0, 200) + "\n[Message over limit size:200, cut!]";
    }

    public Class b(String str) throws Throwable {
        a aVar = this.b;
        if (aVar != null) {
            return aVar.b(str);
        }
        return null;
    }

    private boolean b() {
        return ((Integer) cn.fly.commons.c.a(x.b("002+cfeh"), 0)).intValue() == 1;
    }

    private static String b(Throwable th) {
        try {
            String c2 = c(th);
            if (!TextUtils.isEmpty(c2)) {
                return c2.substring(0, Math.min(c2.length(), 512));
            }
            return "";
        } catch (Throwable th2) {
            return "lmt stack err. msg: " + th2.getMessage();
        }
    }

    public <T> T a(Class cls, Object obj, String str, Class[] clsArr, Object[] objArr, Class<?> cls2, T t) throws Throwable {
        String str2;
        if (this.b == null) {
            return t;
        }
        String f = f();
        String str3 = HiAnalyticsConstant.REPORT_VAL_SEPARATOR;
        if (cls == null) {
            str2 = HiAnalyticsConstant.REPORT_VAL_SEPARATOR;
        } else {
            try {
                str2 = HiAnalyticsConstant.REPORT_VAL_SEPARATOR + "clz:" + cls.getName();
            } catch (Throwable unused) {
            }
        }
        try {
            str3 = str2 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR;
            if (obj != null) {
                str3 = str3 + "rcv:" + obj.getClass().getName();
            }
            StringBuilder sb = new StringBuilder();
            sb.append(str3);
            sb.append("|mn:");
            try {
                sb.append(str);
                str3 = sb.toString();
            } catch (Throwable unused2) {
            }
        } catch (Throwable unused3) {
            str3 = str2;
        }
        try {
            a("start" + str3, f, x.b("0127chAd?cccjdgMe?ejecfkddcgdc"), "step");
            T t2 = (T) this.b.a(cls, obj, str, clsArr, objArr, cls2);
            a(TtmlNode.END, f, x.b("012,ch(dYcccjdgOe%ejecfkddcgdc"), "step");
            return t2;
        } finally {
        }
    }

    public <T> T a(String str, Object obj, String str2, Class[] clsArr, Object[] objArr, Class<?> cls, T t) throws Throwable {
        String str3 = HiAnalyticsConstant.REPORT_VAL_SEPARATOR;
        if (this.b == null) {
            return t;
        }
        String f = f();
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            sb.append("cn:");
            try {
                sb.append(str);
                String sb2 = sb.toString();
                try {
                    str3 = sb2 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR;
                    if (obj != null) {
                        str3 = str3 + "rcv:" + obj.getClass().getName();
                    }
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(str3);
                    sb3.append("|mn:");
                    try {
                        sb3.append(str2);
                        str3 = sb3.toString();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    str3 = sb2;
                }
            } catch (Throwable unused3) {
                a("start" + str3, f, x.b("012'ch=dNcccjdg[eQejecfkddcgdk"), "step");
                T t2 = (T) this.b.a(str, obj, str2, clsArr, objArr, cls);
                a(TtmlNode.END, f, x.b("012Lch5d,cccjdgYe;ejecfkddcgdk"), "step");
                return t2;
            }
        } catch (Throwable unused4) {
        }
        try {
            a("start" + str3, f, x.b("012'ch=dNcccjdg[eQejecfkddcgdk"), "step");
            T t22 = (T) this.b.a(str, obj, str2, clsArr, objArr, cls);
            a(TtmlNode.END, f, x.b("012Lch5d,cccjdgYe;ejecfkddcgdk"), "step");
            return t22;
        } finally {
        }
    }

    public <T> T a(String str) throws Throwable {
        if (this.b == null) {
            return null;
        }
        String f = f();
        try {
            a("start" + (HiAnalyticsConstant.REPORT_VAL_SEPARATOR + "cn:" + str), f, x.b("012de(efejddId6eh2hcdbe"), "step");
            T t = (T) this.b.a(str);
            a(TtmlNode.END, f, x.b("012deSefejdd@d5eh+hcdbe"), "step");
            return t;
        } finally {
        }
    }

    public <T> T a(String str, String str2, Object obj, Class<?> cls, T t) throws Throwable {
        String str3 = HiAnalyticsConstant.REPORT_VAL_SEPARATOR;
        if (this.b == null) {
            return t;
        }
        String f = f();
        try {
            String str4 = HiAnalyticsConstant.REPORT_VAL_SEPARATOR + "cn:" + str;
            try {
                str4 = str4 + "|fn:" + str2;
                str3 = str4 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR;
                if (obj != null) {
                    str3 = str3 + "rcv:" + obj.getClass().getName();
                }
            } catch (Throwable unused) {
                str3 = str4;
            }
        } catch (Throwable unused2) {
        }
        try {
            a("start" + str3, f, x.b("009EdiSehYejfbchIef1cb"), "step");
            T t2 = (T) this.b.a(str, str2, obj, cls);
            a(TtmlNode.END, f, x.b("009*diXehSejfbchIefOcb"), "step");
            return t2;
        } finally {
        }
    }

    public <T> T a(String str, Class[] clsArr, Object[] objArr) throws Throwable {
        if (this.b == null) {
            return null;
        }
        String f = f();
        try {
            a("start" + (HiAnalyticsConstant.REPORT_VAL_SEPARATOR + "cn:" + str), f, x.b("014de(efejddTd)eh_hcdbe!cgfk"), "step");
            T t = (T) this.b.a(str, clsArr, objArr);
            a(TtmlNode.END, f, x.b("014de?efejddMd0ehIhcdbeTcgfk"), "step");
            return t;
        } finally {
        }
    }

    public static void a(String str, String... strArr) {
        if (strArr != null) {
            HashMap hashMap = new HashMap();
            int length = strArr.length;
            if (length > 0) {
                FlyLog.getInstance().d("[HH][BT] " + strArr[1] + PPSLabelView.Code + strArr[0] + PPSLabelView.Code + str, new Object[0]);
                hashMap.put("uid", strArr[0]);
                if (length > 1) {
                    hashMap.put("method", strArr[1]);
                }
                if (length > 2) {
                    hashMap.put(strArr[2], str);
                }
                a((HashMap<String, Object>) hashMap);
                return;
            }
            FlyLog.getInstance().d("[HH] " + str, new Object[0]);
            return;
        }
        FlyLog.getInstance().d("[HH] " + str, new Object[0]);
    }

    public static void a(String str, Throwable th, String... strArr) {
        if (strArr != null) {
            HashMap hashMap = new HashMap();
            int length = strArr.length;
            if (length > 0) {
                String str2 = "";
                String b = th != null ? b(th) : "";
                NLog flyLog = FlyLog.getInstance();
                StringBuilder sb = new StringBuilder();
                sb.append("[HH][BT] ");
                sb.append(strArr[1]);
                sb.append(PPSLabelView.Code);
                sb.append(strArr[0]);
                sb.append(PPSLabelView.Code);
                sb.append(str);
                sb.append("\nexcMsg: ");
                if (th != null) {
                    str2 = th.getMessage();
                }
                sb.append(str2);
                sb.append("\nexcStk: ");
                sb.append(b);
                flyLog.d(sb.toString(), new Object[0]);
                hashMap.put("uid", strArr[0]);
                if (length > 1) {
                    hashMap.put("method", strArr[1]);
                }
                if (length > 2) {
                    hashMap.put(strArr[2], str);
                }
                if (th != null) {
                    hashMap.put("excClz", th.getClass().getName());
                    hashMap.put("excMsg", th.getMessage());
                    hashMap.put("excStk", b);
                }
                a((HashMap<String, Object>) hashMap);
                return;
            }
            FlyLog.getInstance().d("[HH] " + str, new Object[0]);
            return;
        }
        FlyLog.getInstance().d("[HH] " + str, new Object[0]);
    }

    public static void a(Throwable th) {
        FlyLog.getInstance().d(th, "[HH] ", new Object[0]);
    }

    private boolean a() {
        return ((Integer) cn.fly.commons.c.a(x.b("002+cbde"), 0)).intValue() == 1;
    }
}
