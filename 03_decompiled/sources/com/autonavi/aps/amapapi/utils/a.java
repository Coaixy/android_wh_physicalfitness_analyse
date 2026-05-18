package com.autonavi.aps.amapapi.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.amap.api.col.p0003nsl.mg;
import com.amap.api.col.p0003nsl.mr;
import com.amap.api.col.p0003nsl.ms;
import com.amap.api.col.p0003nsl.nv;
import com.amap.api.col.p0003nsl.pi;
import com.amap.api.col.p0003nsl.pk;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import com.tencent.smtt.sdk.TbsListener;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class a {
    private static volatile boolean i = false;
    private static boolean j = true;
    private static int k = 1000;
    private static int l = 200;
    private static boolean m = false;
    private static int n = 20;
    private static int o = 0;
    private static volatile int p = 0;
    private static boolean q = true;
    private static boolean r = false;
    private static int s = -1;
    private static long t;
    private static ArrayList<String> u = new ArrayList<>();
    private static ArrayList<String> v = new ArrayList<>();
    private static volatile boolean w = false;
    private static boolean x = true;
    private static long y = 300000;
    private static boolean z = false;
    private static double A = 0.618d;
    private static boolean B = true;
    private static int C = 80;
    private static int D = 5;

    /* renamed from: a, reason: collision with root package name */
    static long f3490a = 3600000;
    private static boolean E = false;
    private static boolean F = true;
    private static boolean G = false;
    public static volatile long b = 0;
    static boolean c = false;
    private static boolean H = true;
    private static long I = -1;
    private static boolean J = true;
    private static int K = 1;
    private static boolean L = false;
    private static int M = 5;
    private static boolean N = false;
    private static String O = "CMjAzLjEwNy4xLjEvMTU0MDgxL2Q";
    private static long P = 0;
    public static boolean d = false;
    public static boolean e = false;
    public static int f = CacheDataSink.DEFAULT_BUFFER_SIZE;
    public static int g = 10800000;
    public static boolean h = false;

    public static void a(final Context context) {
        if (i) {
            return;
        }
        i = true;
        mg.a(context, b.c(), b.d(), new mg.a() { // from class: com.autonavi.aps.amapapi.utils.a.1
            @Override // com.amap.api.col.3nsl.mg.a
            public final void a(mg.b bVar) {
                a.a(context, bVar);
            }
        });
    }

    public static int b() {
        return l;
    }

    public static int c() {
        if (p < 0) {
            p = 0;
        }
        return p;
    }

    public static long d() {
        return y;
    }

    public static boolean e() {
        return x;
    }

    public static boolean f() {
        return z;
    }

    public static double g() {
        return A;
    }

    public static boolean h() {
        return B;
    }

    public static int i() {
        return C;
    }

    public static int j() {
        return D;
    }

    public static boolean k() {
        return F;
    }

    public static boolean l() {
        return G;
    }

    public static boolean m() {
        return c;
    }

    public static boolean n() {
        return H;
    }

    public static long o() {
        return I;
    }

    public static boolean p() {
        return N;
    }

    public static boolean q() {
        return L;
    }

    public static String r() {
        return ms.c(O);
    }

    public static boolean s() {
        return J && K > 0;
    }

    public static int t() {
        return K;
    }

    public static long u() {
        return P;
    }

    private static void b(JSONObject jSONObject, SharedPreferences.Editor editor) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("197");
            if (jSONObject2 != null) {
                boolean a2 = mg.a(jSONObject2.optString("able"), false);
                i.a(editor, "197a", a2);
                if (a2) {
                    i.a(editor, "197dv", jSONObject2.optString(com.alipay.sdk.sys.a.h, ""));
                    i.a(editor, "197tv", jSONObject2.optString("tv", ""));
                } else {
                    i.a(editor, "197dv", "");
                    i.a(editor, "197tv", "");
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static void d(JSONObject jSONObject, SharedPreferences.Editor editor) {
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject("13J");
            if (optJSONObject != null) {
                boolean a2 = mg.a(optJSONObject.optString("able"), true);
                B = a2;
                if (a2) {
                    C = optJSONObject.optInt("c", C);
                    D = optJSONObject.optInt("t", D);
                }
                i.a(editor, "13J_able", B);
                i.a(editor, "13J_c", C);
                i.a(editor, "13J_t", D);
            }
        } catch (Throwable th) {
            b.a(th, "AuthUtil", "loadConfigDataGpsGeoAble");
        }
    }

    private static void e(JSONObject jSONObject, SharedPreferences.Editor editor) {
        if (jSONObject == null) {
            return;
        }
        try {
            boolean a2 = mg.a(jSONObject.optString("re"), false);
            c = a2;
            i.a(editor, SocializeProtocolConstants.PROTOCOL_KEY_FR, a2);
        } catch (Throwable th) {
            b.a(th, "AuthUtil", "checkReLocationAble");
        }
    }

    private static void f(JSONObject jSONObject, SharedPreferences.Editor editor) {
        JSONArray optJSONArray;
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject("15O");
            if (optJSONObject != null) {
                if (mg.a(optJSONObject.optString("able"), false) && ((optJSONArray = optJSONObject.optJSONArray("fl")) == null || optJSONArray.length() <= 0 || optJSONArray.toString().contains(Build.MANUFACTURER))) {
                    I = optJSONObject.optInt("iv", 30) * 1000;
                } else {
                    I = -1L;
                }
                i.a(editor, "awsi", I);
            }
        } catch (Throwable unused) {
        }
    }

    private static void g(JSONObject jSONObject, SharedPreferences.Editor editor) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("17Y");
            if (jSONObject2 != null) {
                boolean a2 = mg.a(jSONObject2.optString("able"), false);
                d = a2;
                i.a(editor, "17ya", a2);
                boolean a3 = mg.a(jSONObject2.optString("mup"), false);
                e = a3;
                i.a(editor, "17ym", a3);
                int optInt = jSONObject2.optInt("max", 20);
                if (optInt > 0) {
                    i.a(editor, "17yx", optInt);
                    f = optInt * 1024;
                }
                int optInt2 = jSONObject2.optInt("inv", 3);
                if (optInt2 > 0) {
                    i.a(editor, "17yi", optInt2);
                    g = optInt2 * 3600000;
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static void h(JSONObject jSONObject, SharedPreferences.Editor editor) {
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject("15U");
            if (optJSONObject != null) {
                boolean a2 = mg.a(optJSONObject.optString("able"), true);
                int optInt = optJSONObject.optInt("yn", K);
                P = optJSONObject.optLong("sysTime", P);
                i.a(editor, "15ua", a2);
                i.a(editor, "15un", optInt);
                i.a(editor, "15ust", P);
            }
        } catch (Throwable unused) {
        }
    }

    private static void i(JSONObject jSONObject, SharedPreferences.Editor editor) {
        int parseInt;
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject("17J");
            if (optJSONObject != null) {
                boolean a2 = mg.a(optJSONObject.optString("able"), false);
                L = a2;
                i.a(editor, "ok9", a2);
                if (a2) {
                    String optString = optJSONObject.optString("auth");
                    String optString2 = optJSONObject.optString("ht");
                    O = optString2;
                    i.a(editor, "ok11", optString2);
                    mg.a(optString, false);
                    N = mg.a(optJSONObject.optString("nr"), false);
                    String optString3 = optJSONObject.optString("tm");
                    if (TextUtils.isEmpty(optString3) || (parseInt = Integer.parseInt(optString3)) <= 0 || parseInt >= 20) {
                        return;
                    }
                    M = parseInt;
                    i.a(editor, "ok10", parseInt);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean a() {
        return j;
    }

    private static void c(JSONObject jSONObject, SharedPreferences.Editor editor) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("1A6");
            if (jSONObject2 != null) {
                boolean a2 = mg.a(jSONObject2.optString("ic"), false);
                i.a(editor, "1A6", a2);
                h = a2;
            }
        } catch (Throwable unused) {
        }
    }

    private static void a(mg.b bVar, SharedPreferences.Editor editor) {
        try {
            mg.b.a aVar = bVar.g;
            if (aVar != null) {
                boolean z2 = aVar.f2960a;
                j = z2;
                i.a(editor, "exception", z2);
                JSONObject jSONObject = aVar.c;
                if (jSONObject != null) {
                    k = jSONObject.optInt("fn", k);
                    int optInt = jSONObject.optInt("mpn", l);
                    l = optInt;
                    if (optInt > 500) {
                        l = 500;
                    }
                    if (l < 30) {
                        l = 30;
                    }
                    m = mg.a(jSONObject.optString("igu"), false);
                    n = jSONObject.optInt("ms", n);
                    p = jSONObject.optInt("rot", 0);
                    o = jSONObject.optInt("pms", 0);
                }
                pi.a(k, m, n, o);
                pk.a(m, o);
                i.a(editor, "fn", k);
                i.a(editor, "mpn", l);
                i.a(editor, "igu", m);
                i.a(editor, "ms", n);
                i.a(editor, "rot", p);
                i.a(editor, "pms", o);
            }
        } catch (Throwable th) {
            b.a(th, "AuthUtil", "loadConfigDataUploadException");
        }
    }

    public static void c(Context context) {
        try {
            mr c2 = b.c();
            c2.a(j);
            nv.a(context, c2);
        } catch (Throwable unused) {
        }
    }

    public static void b(Context context) {
        if (w) {
            return;
        }
        w = true;
        try {
            j = i.a(context, "pref", "exception", j);
            c(context);
        } catch (Throwable th) {
            b.a(th, "AuthUtil", "loadLastAbleState p1");
        }
        try {
            k = i.a(context, "pref", "fn", k);
            l = i.a(context, "pref", "mpn", l);
            m = i.a(context, "pref", "igu", m);
            n = i.a(context, "pref", "ms", n);
            p = i.a(context, "pref", "rot", 0);
            int a2 = i.a(context, "pref", "pms", 0);
            o = a2;
            pi.a(k, m, n, a2);
            pk.a(m, o);
        } catch (Throwable th2) {
            b.a(th2, "AuthUtil", "loadLastAbleState p2");
        }
        try {
            x = i.a(context, "pref", com.igexin.push.core.b.ab, x);
            y = i.a(context, "pref", SocializeProtocolConstants.PROTOCOL_KEY_COMMENT_TEXT, y);
            z = i.a(context, "pref", "11G_fa", z);
            double doubleValue = Double.valueOf(i.a(context, "pref", "11G_ms", String.valueOf(A))).doubleValue();
            A = doubleValue;
            A = Math.max(0.2d, doubleValue);
        } catch (Throwable th3) {
            b.a(th3, "AuthUtil", "loadLastAbleState p3");
        }
        try {
            c = i.a(context, "pref", SocializeProtocolConstants.PROTOCOL_KEY_FR, c);
        } catch (Throwable th4) {
            b.a(th4, "AuthUtil", "loadLastAbleState p4");
        }
        try {
            H = i.a(context, "pref", "asw", H);
        } catch (Throwable th5) {
            b.a(th5, "AuthUtil", "loadLastAbleState p5");
        }
        try {
            I = i.a(context, "pref", "awsi", I);
        } catch (Throwable th6) {
            b.a(th6, "AuthUtil", "loadLastAbleState p6");
        }
        try {
            J = i.a(context, "pref", "15ua", J);
            K = i.a(context, "pref", "15un", K);
            P = i.a(context, "pref", "15ust", P);
        } catch (Throwable th7) {
            b.a(th7, "AuthUtil", "loadLastAbleState p7");
        }
        try {
            L = i.a(context, "pref", "ok9", L);
            M = i.a(context, "pref", "ok10", M);
            O = i.a(context, "pref", "ok11", O);
        } catch (Throwable th8) {
            b.a(th8, "AuthUtil", "loadLastAbleState p8");
        }
        try {
            d = i.a(context, "pref", "17ya", false);
            e = i.a(context, "pref", "17ym", false);
            g = i.a(context, "pref", "17yi", 2) * 3600000;
            f = i.a(context, "pref", "17yx", 100) * 1024;
        } catch (Throwable th9) {
            b.a(th9, "AuthUtil", "loadLastAbleState p9");
        }
        try {
            b = j.b();
            f3490a = i.a(context, "pref", "13S_at", f3490a);
            F = i.a(context, "pref", "13S_nla", F);
            B = i.a(context, "pref", "13J_able", B);
            C = i.a(context, "pref", "13J_c", C);
            D = i.a(context, "pref", "13J_t", D);
        } catch (Throwable th10) {
            b.a(th10, "AuthUtil", "loadLastAbleState p10");
        }
        mg.b(context);
        try {
            String a3 = i.a(context, "pref", "13S_mlpl", (String) null);
            if (!TextUtils.isEmpty(a3)) {
                G = a(context, new JSONArray(ms.c(a3)));
            }
        } catch (Throwable th11) {
            b.a(th11, "AuthUtil", "loadLastAbleState p11");
        }
        try {
            boolean a4 = i.a(context, "pref", "197a", false);
            String a5 = i.a(context, "pref", "197dv", "");
            String a6 = i.a(context, "pref", "197tv", "");
            if (a4 && b.f3492a.equals(a5)) {
                for (String str : b.b) {
                    if (str.equals(a6)) {
                        b.f3492a = a6;
                    }
                }
            }
        } catch (Throwable th12) {
            b.a(th12, "AuthUtil", "loadLastAbleState p12");
        }
        try {
            h = i.a(context, "pref", "1A6", h);
        } catch (Throwable th13) {
            b.a(th13, "AuthUtil", "loadSdkEnableConfig p13");
        }
    }

    private static void a(JSONObject jSONObject, SharedPreferences.Editor editor) {
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject("11G");
            if (optJSONObject != null) {
                boolean a2 = mg.a(optJSONObject.optString("able"), true);
                x = a2;
                if (a2) {
                    y = optJSONObject.optInt("c", 300) * 1000;
                }
                z = mg.a(optJSONObject.optString("fa"), false);
                A = Math.min(1.0d, Math.max(0.2d, optJSONObject.optDouble("ms", 0.618d)));
                i.a(editor, com.igexin.push.core.b.ab, x);
                i.a(editor, SocializeProtocolConstants.PROTOCOL_KEY_COMMENT_TEXT, y);
                i.a(editor, "11G_fa", z);
                i.a(editor, "11G_ms", String.valueOf(A));
            }
        } catch (Throwable th) {
            b.a(th, "AuthUtil", "loadConfigDataCacheAble");
        }
    }

    public static boolean a(Context context, mg.b bVar) {
        SharedPreferences.Editor editor;
        try {
            editor = i.a(context, "pref");
        } catch (Throwable unused) {
            editor = null;
        }
        try {
            a(bVar, editor);
            c(context);
            JSONObject jSONObject = bVar.f;
            if (jSONObject == null) {
                if (editor != null) {
                    try {
                        i.a(editor);
                    } catch (Throwable unused2) {
                    }
                }
                return true;
            }
            a(context, jSONObject, editor);
            a(jSONObject, editor);
            d(jSONObject, editor);
            f(jSONObject, editor);
            h(jSONObject, editor);
            g(jSONObject, editor);
            i(jSONObject, editor);
            b(jSONObject, editor);
            c(jSONObject, editor);
            if (editor != null) {
                try {
                    i.a(editor);
                } catch (Throwable unused3) {
                }
            }
            return true;
        } catch (Throwable unused4) {
            if (editor == null) {
                return false;
            }
            try {
                i.a(editor);
                return false;
            } catch (Throwable unused5) {
                return false;
            }
        }
    }

    public static boolean a(long j2) {
        if (!x) {
            return false;
        }
        long a2 = j.a() - j2;
        long j3 = y;
        return j3 < 0 || a2 < j3;
    }

    private static void a(Context context, JSONObject jSONObject, SharedPreferences.Editor editor) {
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject("13S");
            if (optJSONObject != null) {
                try {
                    long optInt = optJSONObject.optInt("at", TbsListener.ErrorCode.DOWNLOAD_RETRYTIMES302_EXCEED) * 60000;
                    f3490a = optInt;
                    i.a(editor, "13S_at", optInt);
                } catch (Throwable th) {
                    b.a(th, "AuthUtil", "requestSdkAuthInterval");
                }
                e(optJSONObject, editor);
                try {
                    boolean a2 = mg.a(optJSONObject.optString("nla"), true);
                    F = a2;
                    i.a(editor, "13S_nla", a2);
                } catch (Throwable unused) {
                }
                try {
                    boolean a3 = mg.a(optJSONObject.optString("asw"), true);
                    H = a3;
                    i.a(editor, "asw", a3);
                } catch (Throwable unused2) {
                }
                try {
                    JSONArray optJSONArray = optJSONObject.optJSONArray("mlpl");
                    if (optJSONArray != null && optJSONArray.length() > 0 && context != null) {
                        i.a(editor, "13S_mlpl", ms.b(optJSONArray.toString()));
                        G = a(context, optJSONArray);
                    } else {
                        G = false;
                        i.a(editor, "13S_mlpl");
                    }
                } catch (Throwable unused3) {
                }
            }
        } catch (Throwable th2) {
            b.a(th2, "AuthUtil", "loadConfigAbleStatus");
        }
    }

    private static boolean a(Context context, JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0 && context != null) {
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        if (j.b(context, jSONArray.getString(i2))) {
                            return true;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }
}
