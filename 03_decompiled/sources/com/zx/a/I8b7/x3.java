package com.zx.a.I8b7;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.analytics.pro.bm;
import com.umeng.commonsdk.framework.UMModuleRegister;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.zx.a.I8b7.c3;
import com.zx.a.I8b7.w2;
import com.zx.a.I8b7.z2;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Collections;
import java.util.HashMap;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.net.ssl.SSLSocketFactory;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class x3 {
    public static String A = null;
    public static String B = null;
    public static String C = null;
    public static String D = null;
    public static String E = null;
    public static String F = null;
    public static String G = null;

    /* renamed from: a, reason: collision with root package name */
    public static Context f12732a = null;
    public static String b = "";
    public static String c = "";
    public static String d = "";
    public static String e = null;
    public static String f = "";
    public static String g = "";
    public static String h = null;
    public static String i = null;
    public static String j = null;
    public static String k = "{}";
    public static boolean r;
    public static SecretKey x;
    public static IvParameterSpec y;
    public static String z;
    public static volatile JSONArray l = new JSONArray();
    public static String m = "{}";
    public static String n = "";
    public static String o = "";
    public static int p = 0;
    public static String q = "ANDROID-V3";
    public static HashMap<String, String> s = new HashMap<>();
    public static int t = 1;
    public static int u = 1;
    public static int v = -1;
    public static long w = 0;
    public static JSONObject H = new JSONObject();
    public static volatile boolean I = false;
    public static final Set<String> J = Collections.newSetFromMap(new ConcurrentHashMap());
    public static final Set<String> K = Collections.newSetFromMap(new ConcurrentHashMap());
    public static Bundle L = null;

    public static void a(Context context) throws Exception {
        Context applicationContext = context.getApplicationContext();
        f12732a = applicationContext;
        g = applicationContext.getPackageName();
        f2.c(f12732a);
        f = f2.a(f12732a);
        StringBuilder a2 = q3.a("initAppId: ");
        a2.append(f);
        c3.a(a2.toString());
        b(f12732a);
        if (TextUtils.isEmpty(h)) {
            b();
        } else {
            String b2 = w.b(j4.b() + Build.MODEL, "SHA256");
            String[] split = h.split("-");
            if (split.length < 2) {
                StringBuilder a3 = q3.a("ZXID 检测到老版本LID:");
                a3.append(h);
                y.a(a3.toString());
                h += "-" + b2;
                w2 w2Var = w2.a.f12724a;
                h4 h4Var = w2Var.f12723a;
                String str = h;
                h4Var.getClass();
                if (!TextUtils.equals(str, h)) {
                    h = str;
                    w2Var.f12723a.a(0, str, true);
                }
                StringBuilder a4 = q3.a("ZXID 兼容老版本LID后重新生成LID:");
                a4.append(h);
                y.a(a4.toString());
            } else if (TextUtils.equals(b2, split[1])) {
                y.a("ZXID LID校验通过!");
            } else {
                h4 h4Var2 = w2.a.f12724a.f12723a;
                if (h4Var2.b == null) {
                    h4Var2.b = h4Var2.d();
                }
                try {
                    SQLiteDatabase sQLiteDatabase = h4Var2.b;
                    StringBuilder sb = new StringBuilder();
                    sb.append("key in(");
                    sb.append("0,1,53,3,4,6,11,12,15,21,22,23,321,24,25,26,19,13,14");
                    sb.append(")");
                    sQLiteDatabase.delete("zx_table", sb.toString(), null);
                    h = "";
                    i = "";
                    k = "";
                    m = "{}";
                    p = 0;
                    q = "ANDROID-V3";
                    r = false;
                    z = "";
                    A = "";
                    B = "";
                    F = "";
                    t = 1;
                    C = "";
                    c3.a("ZXID清理数据成功");
                } catch (Exception e2) {
                    StringBuilder a5 = q3.a("清理本地数据error:");
                    a5.append(e2.getMessage());
                    c3.b(a5.toString());
                }
                b();
                y.a("ZXID LID校验不通过");
            }
        }
        z2 z2Var = p0.f12688a;
        try {
            z2.a aVar = new z2.a();
            aVar.b.add(new z0(c3.a.f12621a.f12620a, 5));
            aVar.b.add(new n0());
            SSLSocketFactory c2 = p0.c();
            if (c2 == null) {
                throw new NullPointerException("sslSocketFactory == null");
            }
            aVar.c = c2;
            p0.f12688a = new z2(aVar);
        } catch (Throwable th) {
            c3.a(th);
            th.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:189:0x03a8, code lost:
    
        if (r3 != null) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x03b3, code lost:
    
        com.zx.a.I8b7.x3.I = true;
        r14 = com.zx.a.I8b7.p1.b.f12692a;
        r14.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x03c7, code lost:
    
        if (new org.json.JSONObject(com.zx.a.I8b7.x3.m).has("zxc2") == false) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x03df, code lost:
    
        if (r14.c.getAndSet(true) == false) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x03e2, code lost:
    
        com.zx.a.I8b7.c3.a("zx rt start");
        r0 = r14.a();
        r14.g = r14.a();
        r14.a(r0);
        r14.b();
        java.util.concurrent.Executors.newScheduledThreadPool(1).scheduleAtFixedRate(new com.zx.a.I8b7.o1(r14, r0), 1200, 1000, java.util.concurrent.TimeUnit.MILLISECONDS);
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x040a, code lost:
    
        r14 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x040b, code lost:
    
        com.zx.a.I8b7.c3.a(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x03d7, code lost:
    
        if (new org.json.JSONObject(com.zx.a.I8b7.x3.m).has("zxc3") != false) goto L148;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void b(android.content.Context r14) {
        /*
            Method dump skipped, instructions count: 1086
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zx.a.I8b7.x3.b(android.content.Context):void");
    }

    public static void c() {
        try {
            if (E != null) {
                JSONObject jSONObject = new JSONObject(E);
                JSONArray optJSONArray = jSONObject.optJSONArray(UMModuleRegister.INNER);
                JSONArray optJSONArray2 = jSONObject.optJSONArray("external");
                if (optJSONArray != null) {
                    Set<String> set = J;
                    set.clear();
                    for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                        set.add(optJSONArray.getString(i2));
                    }
                }
                if (optJSONArray2 != null) {
                    Set<String> set2 = K;
                    set2.clear();
                    for (int i3 = 0; i3 < optJSONArray2.length(); i3++) {
                        set2.add(optJSONArray2.getString(i3));
                    }
                }
            }
        } catch (JSONException e2) {
            c3.a(e2);
        }
    }

    public static void a(h4 h4Var) {
        if (y == null) {
            IvParameterSpec g2 = h4Var.g();
            y = g2;
            if (g2 == null) {
                byte[] generateSeed = new SecureRandom().generateSeed(16);
                String str = new String(Base64.encode(generateSeed, 0), StandardCharsets.UTF_8);
                h4Var.a(10, str + "", false);
                c3.a("ZXID saveIvParameter ivStr:" + str);
                y = new IvParameterSpec(generateSeed);
            }
        }
        if (x == null) {
            SecretKey i2 = h4Var.i();
            x = i2;
            if (i2 == null) {
                try {
                    SecureRandom secureRandom = w.f12722a;
                    KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
                    keyGenerator.init(128);
                    SecretKey generateKey = keyGenerator.generateKey();
                    x = generateKey;
                    h4Var.a(generateKey.getEncoded());
                } catch (NoSuchAlgorithmException e2) {
                    c3.a(e2);
                    e2.printStackTrace();
                }
            }
        }
    }

    public static void b() {
        String str = UUID.randomUUID().toString().replaceAll("-", "") + "-" + w.b(j4.b() + Build.MODEL, "SHA256");
        w2 w2Var = w2.a.f12724a;
        w2Var.f12723a.getClass();
        if (!TextUtils.equals(str, h)) {
            h = str;
            w2Var.f12723a.a(0, str, true);
        }
        y.a("ZXID 生成LID:" + str);
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String[] split = str.split("-");
        return split.length == 2 ? split[0] : str;
    }

    public static String a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(bm.al, i);
            jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, k);
        } catch (JSONException e2) {
            c3.a(e2);
        }
        return jSONObject.toString();
    }
}
