package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.amap.api.col.p0003nsl.ox;
import com.amap.api.col.p0003nsl.pa;
import com.amap.apis.utils.core.api.AMapUtilCoreApi;
import com.huawei.hms.framework.common.BundleUtil;
import com.umeng.socialize.common.SocializeConstants;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class mg {
    private static volatile boolean D = false;

    /* renamed from: a, reason: collision with root package name */
    public static int f2957a = -1;
    public static String b = "";
    public static Context c = null;
    private static String k = "6";
    private static String l = "4";
    private static String m = "9";
    private static String n = "8";
    private static volatile boolean o = true;
    private static Vector<e> p = new Vector<>();
    private static Map<String, Integer> q = new HashMap();
    private static String r = null;
    private static long s = 0;
    public static volatile boolean d = false;
    private static volatile ConcurrentHashMap<String, g> t = new ConcurrentHashMap<>(8);
    private static volatile ConcurrentHashMap<String, Long> u = new ConcurrentHashMap<>(8);
    private static volatile ConcurrentHashMap<String, d> v = new ConcurrentHashMap<>(8);
    private static boolean w = false;
    private static boolean x = false;
    public static int e = 5000;
    public static boolean f = true;
    public static boolean g = false;
    private static int y = 3;
    public static boolean h = true;
    public static boolean i = false;
    private static int z = 3;
    public static boolean j = false;
    private static ConcurrentHashMap<String, Boolean> A = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, Boolean> B = new ConcurrentHashMap<>();
    private static ArrayList<ox.a> C = new ArrayList<>();
    private static Queue<ox.c> E = new LinkedList();

    public interface a {
        void a(b bVar);
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        @Deprecated
        public JSONObject f2959a;

        @Deprecated
        public JSONObject b;
        public String c;
        public int d = -1;
        public long e = 0;
        public JSONObject f;
        public a g;
        public C0086b h;
        private boolean i;

        public static class a {

            /* renamed from: a, reason: collision with root package name */
            public boolean f2960a;
            public boolean b;
            public JSONObject c;
        }

        /* renamed from: com.amap.api.col.3nsl.mg$b$b, reason: collision with other inner class name */
        public static class C0086b {

            /* renamed from: a, reason: collision with root package name */
            public boolean f2961a;
        }
    }

    public static class c extends ou {
        private String d;
        private Map<String, String> e;
        private String f;
        private String g;
        private String h;

        public c(Context context, mr mrVar, String str, Map<String, String> map, String str2, String str3, String str4) {
            super(context, mrVar);
            this.d = str;
            this.e = map;
            this.f = str2;
            this.g = str3;
            this.h = str4;
            setHttpProtocol(pa.c.HTTPS);
            setDegradeAbility(pa.a.FIX);
        }

        private static String a(String str, String str2) {
            try {
                return !TextUtils.isEmpty(str2) ? Uri.parse(str).buildUpon().encodedAuthority(str2).build().toString() : str;
            } catch (Throwable unused) {
                return str;
            }
        }

        @Override // com.amap.api.col.p0003nsl.ou
        public final byte[] c() {
            String p = mj.p(((ou) this).f3063a);
            if (!TextUtils.isEmpty(p)) {
                p = mn.b(new StringBuilder(p).reverse().toString());
            }
            HashMap hashMap = new HashMap();
            hashMap.put("authkey", TextUtils.isEmpty(this.d) ? "" : this.d);
            hashMap.put("plattype", "android");
            hashMap.put("ccver", "1");
            hashMap.put("product", ((ou) this).b.a());
            hashMap.put("version", ((ou) this).b.b());
            hashMap.put("output", "json");
            StringBuilder sb = new StringBuilder();
            sb.append(Build.VERSION.SDK_INT);
            hashMap.put("androidversion", sb.toString());
            hashMap.put("deviceId", p);
            hashMap.put("manufacture", Build.MANUFACTURER);
            Map<String, String> map = this.e;
            if (map != null && !map.isEmpty()) {
                hashMap.putAll(this.e);
            }
            hashMap.put("abitype", ms.a(((ou) this).f3063a));
            hashMap.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, ((ou) this).b.d());
            return ms.a(ms.a(hashMap));
        }

        @Override // com.amap.api.col.p0003nsl.ou
        public final byte[] d() {
            return null;
        }

        @Override // com.amap.api.col.p0003nsl.ou
        public final String e() {
            return SocializeConstants.PROTOCOL_VERSON;
        }

        @Override // com.amap.api.col.p0003nsl.pa
        public final String getIPDNSName() {
            return !TextUtils.isEmpty(this.h) ? this.h : super.getIPDNSName();
        }

        @Override // com.amap.api.col.p0003nsl.mm, com.amap.api.col.p0003nsl.pa
        public final String getIPV6URL() {
            return a("https://dualstack-arestapi.amap.com/v3/iasdkauth", this.g);
        }

        @Override // com.amap.api.col.p0003nsl.pa
        public final Map<String, String> getRequestHead() {
            if (TextUtils.isEmpty(this.h)) {
                return null;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("host", this.h);
            return hashMap;
        }

        @Override // com.amap.api.col.p0003nsl.pa
        public final String getURL() {
            return a("https://restsdk.amap.com/v3/iasdkauth", this.f);
        }
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        mr f2962a;
        String b;
        a c;

        private d() {
        }

        public /* synthetic */ d(byte b) {
            this();
        }
    }

    public static class e {

        /* renamed from: a, reason: collision with root package name */
        private String f2963a;
        private String b;
        private AtomicInteger c;

        public e(String str, String str2, int i) {
            this.f2963a = str;
            this.b = str2;
            this.c = new AtomicInteger(i);
        }

        public final void a(String str) {
            this.b = str;
        }

        public final String b() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("a", this.f2963a);
                jSONObject.put(nt.i, this.b);
                jSONObject.put("h", this.c.get());
                return jSONObject.toString();
            } catch (Throwable unused) {
                return "";
            }
        }

        public final int a() {
            AtomicInteger atomicInteger = this.c;
            if (atomicInteger == null) {
                return 0;
            }
            return atomicInteger.get();
        }

        public static e b(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new e(jSONObject.optString("a"), jSONObject.optString(nt.i), jSONObject.optInt("h"));
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    public static class f {

        /* renamed from: a, reason: collision with root package name */
        public static boolean f2964a = true;
        public static boolean b = false;
        public static boolean c = true;
        public static int d = 0;
        public static boolean e = false;
        public static int f;
    }

    public static class g {

        /* renamed from: a, reason: collision with root package name */
        public long f2965a;
        public String b;

        public g(Long l, String str) {
            this.f2965a = 0L;
            this.b = "";
            this.f2965a = l.longValue();
            this.b = str;
        }
    }

    public static void a(Context context, String str) {
        mf.a(context, str);
    }

    private static b b(Context context, mr mrVar, String str, Map<String, String> map) {
        return a(context, mrVar, str, map, null, null, null);
    }

    public static boolean c() {
        Integer num;
        Context context = c;
        if (context == null) {
            return false;
        }
        String o2 = mj.o(context);
        return (TextUtils.isEmpty(o2) || (num = q.get(o2.toUpperCase())) == null || num.intValue() < 2) ? false : true;
    }

    public static void d() {
        try {
            e a2 = a(c, "IPV6_CONFIG_NAME", "open_common");
            String a3 = ms.a(System.currentTimeMillis(), "yyyyMMdd");
            if (!a3.equals(a2.b)) {
                a2.a(a3);
                a2.c.set(0);
            }
            a2.c.incrementAndGet();
            a(c, "IPV6_CONFIG_NAME", "open_common", a2);
        } catch (Throwable unused) {
        }
    }

    public static void e() {
        if (d) {
            return;
        }
        try {
            Context context = c;
            if (context == null) {
                return;
            }
            d = true;
            ml.a().a(context);
            b(context);
            c(context);
            f.f2964a = oi.a(context, "open_common", "ucf", f.f2964a);
            f.b = oi.a(context, "open_common", "fsv2", f.b);
            f.c = oi.a(context, "open_common", "usc", f.c);
            f.d = oi.a(context, "open_common", "umv", f.d);
            f.e = oi.a(context, "open_common", "ust", f.e);
            f.f = oi.a(context, "open_common", "ustv", f.f);
        } catch (Throwable unused) {
        }
    }

    public static synchronized g f(String str) {
        synchronized (mg.class) {
            try {
                if (t == null) {
                    t = new ConcurrentHashMap<>(8);
                }
                if (t.containsKey(str)) {
                    return t.get(str);
                }
            } catch (Throwable th) {
                ns.a(th, "at", "glcut");
            }
            return new g(0L, "");
        }
    }

    public static boolean g(String str) {
        e a2;
        try {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            if (f && A.get(str) == null) {
                Context context = c;
                if (context == null || (a2 = a(context, b(str, "a14"), "open_common")) == null) {
                    return true;
                }
                if (a2.a() < y) {
                    return true;
                }
            }
            return false;
        } catch (Throwable unused) {
            return true;
        }
    }

    private static void i() {
        try {
            Context context = c;
            if (context != null) {
                String o2 = mj.o(context);
                if (!TextUtils.isEmpty(r) && !TextUtils.isEmpty(o2) && r.equals(o2) && System.currentTimeMillis() - s < 60000) {
                    return;
                }
                if (!TextUtils.isEmpty(o2)) {
                    r = o2;
                }
            } else if (System.currentTimeMillis() - s < 10000) {
                return;
            }
            s = System.currentTimeMillis();
            q.clear();
            if (!AMapUtilCoreApi.getCollectIPEnable()) {
                q.put("WIFI", 3);
                q.put("MOBILE", 3);
                return;
            }
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it.hasNext()) {
                NetworkInterface networkInterface = (NetworkInterface) it.next();
                if (!networkInterface.getInterfaceAddresses().isEmpty()) {
                    String displayName = networkInterface.getDisplayName();
                    Iterator<InterfaceAddress> it2 = networkInterface.getInterfaceAddresses().iterator();
                    int i2 = 0;
                    while (it2.hasNext()) {
                        InetAddress address = it2.next().getAddress();
                        if (address instanceof Inet6Address) {
                            if (!a((Inet6Address) address)) {
                                i2 |= 2;
                            }
                        } else if (address instanceof Inet4Address) {
                            Inet4Address inet4Address = (Inet4Address) address;
                            if (!a(inet4Address) && !inet4Address.getHostAddress().startsWith(ms.c("FMTkyLjE2OC40My4"))) {
                                i2 |= 1;
                            }
                        }
                    }
                    if (i2 != 0) {
                        if (displayName != null && displayName.startsWith("wlan")) {
                            q.put("WIFI", Integer.valueOf(i2));
                        } else if (displayName != null && displayName.startsWith("rmnet")) {
                            q.put("MOBILE", Integer.valueOf(i2));
                        }
                    }
                }
            }
        } catch (Throwable th) {
            ns.a(th, "at", "ipstack");
        }
    }

    public static boolean a(String str, boolean z2) {
        try {
            if (TextUtils.isEmpty(str)) {
                return z2;
            }
            String[] split = URLDecoder.decode(str).split("/");
            return split[split.length - 1].charAt(4) % 2 == 1;
        } catch (Throwable unused) {
            return z2;
        }
    }

    private static String b(List<String> list) {
        if (list == null) {
            return "";
        }
        try {
            if (list.size() <= 0) {
                return "";
            }
            String str = list.get(0);
            return !TextUtils.isEmpty(str) ? str : "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static boolean h(String str) {
        e a2;
        try {
            if (!TextUtils.isEmpty(str) && i && B.get(str) == null) {
                Context context = c;
                if (context == null || (a2 = a(context, b(str, "a15"), "open_common")) == null) {
                    return true;
                }
                if (a2.a() < z) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static boolean b() {
        Integer num;
        Context context = c;
        if (context == null) {
            return false;
        }
        String o2 = mj.o(context);
        return (TextUtils.isEmpty(o2) || (num = q.get(o2.toUpperCase())) == null || num.intValue() != 2) ? false : true;
    }

    private static void c(Context context) {
        if (context == null) {
            return;
        }
        f = oi.a(context, "open_common", "a13", true);
        h = oi.a(context, "open_common", "a6", true);
        g = oi.a(context, "open_common", "a7", false);
        e = oi.a(context, "open_common", "a8", 5000);
        y = oi.a(context, "open_common", "a9", 3);
        i = oi.a(context, "open_common", "a10", false);
        z = oi.a(context, "open_common", "a11", 3);
        j = oi.a(context, "open_common", "a12", false);
    }

    public static ox.a f() {
        if (D) {
            return null;
        }
        synchronized (C) {
            try {
                if (D) {
                    return null;
                }
                Collections.sort(C);
                if (C.size() <= 0) {
                    return null;
                }
                ox.a clone = C.get(0).clone();
                D = true;
                return clone;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static ox.c g() {
        synchronized (E) {
            try {
                ox.c poll = E.poll();
                if (poll != null) {
                    return poll;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static b a(Context context, mr mrVar, String str, Map<String, String> map) {
        return b(context, mrVar, str, map);
    }

    public static synchronized boolean d(String str) {
        synchronized (mg.class) {
            try {
            } catch (Throwable th) {
                ns.a(th, "at", "cslct");
            }
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            if (v == null) {
                return false;
            }
            if (u == null) {
                u = new ConcurrentHashMap<>(8);
            }
            if (v.containsKey(str) && !u.containsKey(str)) {
                u.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
                return true;
            }
            return false;
        }
    }

    public static b a(Context context, mr mrVar, String str, String str2, String str3, String str4) {
        return a(context, mrVar, str, null, str2, str3, str4);
    }

    public static void a(Context context) {
        if (context != null) {
            c = context.getApplicationContext();
        }
    }

    public static void b(Context context) {
        if (context == null) {
            return;
        }
        o = oi.a(context, "open_common", "a2", true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x019e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.amap.api.col.3nsl.mg.b a(android.content.Context r23, com.amap.api.col.p0003nsl.mr r24, java.lang.String r25, java.util.Map<java.lang.String, java.lang.String> r26, java.lang.String r27, java.lang.String r28, java.lang.String r29) {
        /*
            Method dump skipped, instructions count: 617
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.mg.a(android.content.Context, com.amap.api.col.3nsl.mr, java.lang.String, java.util.Map, java.lang.String, java.lang.String, java.lang.String):com.amap.api.col.3nsl.mg$b");
    }

    public static mr b(String str) {
        d dVar = v.get(str);
        if (dVar != null) {
            return dVar.f2962a;
        }
        return null;
    }

    public static synchronized void e(String str) {
        synchronized (mg.class) {
            if (u == null) {
                return;
            }
            if (u.containsKey(str)) {
                u.remove(str);
            }
        }
    }

    public static synchronized void b(String str, boolean z2) {
        synchronized (mg.class) {
            a(str, z2, (String) null, (String) null, (String) null);
        }
    }

    public static String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        return str + ";15K;16H;17I;1A4;17S;183";
    }

    private static String b(String str, String str2) {
        return str2 + BundleUtil.UNDERLINE_TAG + mn.a(str.getBytes());
    }

    public static void c(ox.c cVar) {
        if (cVar != null && j) {
            synchronized (E) {
                E.offer(cVar);
                ox.b();
            }
        }
    }

    public static void b(ox.c cVar) {
        synchronized (C) {
            boolean z2 = false;
            for (int i2 = 0; i2 < C.size(); i2++) {
                try {
                    ox.a aVar = C.get(i2);
                    if (cVar.c.equals(aVar.b) && cVar.d.equals(aVar.e)) {
                        int i3 = cVar.m;
                        int i4 = aVar.f;
                        if (i3 == i4) {
                            z2 = true;
                            if (i4 == 1) {
                                aVar.i = ((aVar.j.get() * aVar.i) + cVar.f) / (aVar.j.get() + 1);
                            }
                            aVar.j.getAndIncrement();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z2) {
                C.add(new ox.a(cVar));
            }
            ox.b();
        }
    }

    private static void e(Context context) {
        try {
            if (x) {
                return;
            }
            mu.d = a(oi.b(context, "open_common", "a16", ""), true);
            mu.b = oi.a(context, "open_common", "a17", mu.f2991a);
            x = true;
        } catch (Throwable unused) {
        }
    }

    private static void d(Context context) {
        try {
            if (w) {
                return;
            }
            ng.d = oi.a(context, "open_common", "a4", true);
            ng.e = oi.a(context, "open_common", "a5", true);
            w = true;
        } catch (Throwable unused) {
        }
    }

    public static long a(List<String> list) {
        if (list == null) {
            return 0L;
        }
        try {
            if (list.size() <= 0) {
                return 0L;
            }
            String str = list.get(0);
            if (TextUtils.isEmpty(str)) {
                return 0L;
            }
            return Long.valueOf(str).longValue();
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0307 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x02ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0211 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void a(android.content.Context r20, com.amap.api.col.p0003nsl.mr r21, java.lang.String r22, com.amap.api.col.3nsl.mg.b r23, org.json.JSONObject r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 830
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.mg.a(android.content.Context, com.amap.api.col.3nsl.mr, java.lang.String, com.amap.api.col.3nsl.mg$b, org.json.JSONObject):void");
    }

    private static void a(Context context, mr mrVar, Throwable th) {
        a(context, mrVar, th.getMessage());
    }

    public static void a(String str, boolean z2, boolean z3, boolean z4) {
        if (TextUtils.isEmpty(str) || c == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("url", str);
        hashMap.put("downLevel", String.valueOf(z2));
        hashMap.put("ant", mj.j(c) == 0 ? "0" : "1");
        if (z4) {
            hashMap.put("type", z2 ? m : n);
        } else {
            hashMap.put("type", z2 ? k : l);
        }
        hashMap.put("status", z3 ? "0" : "1");
        String jSONObject = new JSONObject(hashMap).toString();
        if (TextUtils.isEmpty(jSONObject)) {
            return;
        }
        try {
            pj pjVar = new pj(c, "core", "2.0", "O002");
            pjVar.a(jSONObject);
            pk.a(pjVar, c);
        } catch (me unused) {
        }
    }

    public static void a(ox.c cVar) {
        if (cVar == null || c == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("serverip", cVar.c);
        hashMap.put("hostname", cVar.e);
        hashMap.put("path", cVar.d);
        hashMap.put("csid", cVar.f3072a);
        hashMap.put("degrade", String.valueOf(cVar.b.a()));
        hashMap.put("errorcode", String.valueOf(cVar.m));
        hashMap.put("errorsubcode", String.valueOf(cVar.n));
        hashMap.put("connecttime", String.valueOf(cVar.h));
        hashMap.put("writetime", String.valueOf(cVar.i));
        hashMap.put("readtime", String.valueOf(cVar.j));
        hashMap.put("datasize", String.valueOf(cVar.l));
        hashMap.put("totaltime", String.valueOf(cVar.f));
        String jSONObject = new JSONObject(hashMap).toString();
        "--埋点--".concat(String.valueOf(jSONObject));
        ox.b();
        if (TextUtils.isEmpty(jSONObject)) {
            return;
        }
        try {
            pj pjVar = new pj(c, "core", "2.0", "O008");
            pjVar.a(jSONObject);
            pk.a(pjVar, c);
        } catch (me unused) {
        }
    }

    private static void a(Context context, mr mrVar, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("amap_sdk_auth_fail", "1");
        hashMap.put("amap_sdk_auth_fail_type", str);
        hashMap.put("amap_sdk_name", mrVar.a());
        hashMap.put("amap_sdk_version", mrVar.c());
        String jSONObject = new JSONObject(hashMap).toString();
        if (TextUtils.isEmpty(jSONObject)) {
            return;
        }
        try {
            pj pjVar = new pj(context, "core", "2.0", "O001");
            pjVar.a(jSONObject);
            pk.a(pjVar, context);
        } catch (me unused) {
        }
    }

    public static boolean a() {
        e a2;
        if (c != null) {
            i();
            if (!c()) {
                return false;
            }
            if (b()) {
                return true;
            }
        }
        return o && (a2 = a(c, "IPV6_CONFIG_NAME", "open_common")) != null && a2.a() < 5;
    }

    private static boolean a(InetAddress inetAddress) {
        return inetAddress.isLoopbackAddress() || inetAddress.isLinkLocalAddress() || inetAddress.isAnyLocalAddress();
    }

    private static void a(Context context, String str, String str2, e eVar) {
        if (eVar == null || TextUtils.isEmpty(eVar.f2963a)) {
            return;
        }
        String b2 = eVar.b();
        if (TextUtils.isEmpty(b2) || context == null) {
            return;
        }
        SharedPreferences.Editor a2 = oi.a(context, str2);
        a2.putString(str, b2);
        oi.a(a2);
    }

    public static String a(String str) {
        d dVar;
        if (!v.containsKey(str) || (dVar = v.get(str)) == null) {
            return null;
        }
        return dVar.b;
    }

    public static synchronized void a(Context context, mr mrVar, String str, a aVar) {
        synchronized (mg.class) {
            if (context == null || mrVar == null) {
                return;
            }
            try {
                if (c == null) {
                    c = context.getApplicationContext();
                }
                String a2 = mrVar.a();
                if (TextUtils.isEmpty(a2)) {
                    return;
                }
                a(mrVar);
                if (v == null) {
                    v = new ConcurrentHashMap<>(8);
                }
                if (u == null) {
                    u = new ConcurrentHashMap<>(8);
                }
                if (t == null) {
                    t = new ConcurrentHashMap<>(8);
                }
                if (!v.containsKey(a2)) {
                    d dVar = new d((byte) 0);
                    dVar.f2962a = mrVar;
                    dVar.b = str;
                    dVar.c = aVar;
                    v.put(a2, dVar);
                    t.put(a2, new g(Long.valueOf(oi.a(c, "open_common", a2, 0L)), oi.b(c, "open_common", a2 + "lct-info", "")));
                    d(c);
                    e(c);
                }
            } catch (Throwable th) {
                ns.a(th, "at", "rglc");
            }
        }
    }

    public static synchronized boolean a(String str, long j2) {
        synchronized (mg.class) {
            boolean z2 = false;
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            g f2 = f(str);
            long j3 = 0;
            if (j2 != (f2 != null ? f2.f2965a : 0L)) {
                if (u != null && u.containsKey(str)) {
                    j3 = u.get(str).longValue();
                }
                if (SystemClock.elapsedRealtime() - j3 > 30000) {
                    z2 = true;
                }
            }
            return z2;
        }
    }

    public static synchronized void a(final String str, boolean z2, final String str2, final String str3, final String str4) {
        synchronized (mg.class) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (u == null) {
                    u = new ConcurrentHashMap<>(8);
                }
                u.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
                if (v == null) {
                    return;
                }
                if (v.containsKey(str)) {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    if (z2) {
                        ow.a(true, str);
                    }
                    qc.a().b(new qd() { // from class: com.amap.api.col.3nsl.mg.1
                        @Override // com.amap.api.col.p0003nsl.qd
                        public final void runTask() {
                            d dVar = (d) mg.v.get(str);
                            if (dVar == null) {
                                return;
                            }
                            a aVar = dVar.c;
                            b a2 = mg.a(mg.c, dVar.f2962a, dVar.b, str2, str3, str4);
                            if (a2 == null || aVar == null) {
                                return;
                            }
                            aVar.a(a2);
                        }
                    });
                }
            } catch (Throwable th) {
                ns.a(th, "at", "lca");
            }
        }
    }

    private static synchronized void a(String str, long j2, String str2) {
        synchronized (mg.class) {
            try {
                if (v != null && v.containsKey(str)) {
                    if (t == null) {
                        t = new ConcurrentHashMap<>(8);
                    }
                    t.put(str, new g(Long.valueOf(j2), str2));
                    Context context = c;
                    if (context != null) {
                        SharedPreferences.Editor a2 = oi.a(context, "open_common");
                        oi.a(a2, str, j2);
                        oi.a(a2, str + "lct-info", str2);
                        oi.a(a2);
                    }
                }
            } catch (Throwable th) {
                ns.a(th, "at", "ucut");
            }
        }
    }

    private static void a(mr mrVar) {
        if (mrVar != null) {
            try {
                if (TextUtils.isEmpty(mrVar.a())) {
                    return;
                }
                String c2 = mrVar.c();
                if (TextUtils.isEmpty(c2)) {
                    c2 = mrVar.b();
                }
                if (TextUtils.isEmpty(c2)) {
                    return;
                }
                ng.a(mrVar.a(), c2);
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(boolean z2, String str) {
        try {
            "--markHostNameFailed---hostname=".concat(String.valueOf(str));
            ox.b();
            if (f || z2) {
                if ((i || !z2) && !TextUtils.isEmpty(str)) {
                    if (!z2) {
                        if (A.get(str) != null) {
                            return;
                        }
                        A.put(str, Boolean.TRUE);
                        a(b(str, "a14"), "open_common");
                        return;
                    }
                    if (B.get(str) != null) {
                        return;
                    }
                    B.put(str, Boolean.TRUE);
                    a(b(str, "a15"), "open_common");
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static void a(String str, String str2) {
        e a2 = a(c, str, str2);
        String a3 = ms.a(System.currentTimeMillis(), "yyyyMMdd");
        if (!a3.equals(a2.b)) {
            a2.a(a3);
            a2.c.set(0);
        }
        a2.c.incrementAndGet();
        a(c, str, str2, a2);
    }

    public static void a(boolean z2, ox.a aVar) {
        if (!D || aVar == null) {
            return;
        }
        synchronized (C) {
            if (z2) {
                try {
                    Iterator<ox.a> it = C.iterator();
                    while (it.hasNext()) {
                        ox.a next = it.next();
                        if (next.b.equals(aVar.b) && next.e.equals(aVar.e) && next.f == aVar.f) {
                            if (next.j == aVar.j) {
                                it.remove();
                                ox.b();
                            } else {
                                next.j.set(next.j.get() - aVar.j.get());
                                ox.b();
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            D = false;
            Iterator<ox.a> it2 = C.iterator();
            ox.b();
            while (it2.hasNext()) {
                ox.a next2 = it2.next();
                String str = next2.e;
                Objects.toString(next2.j);
                ox.b();
            }
            ox.b();
        }
    }

    private static synchronized e a(Context context, String str, String str2) {
        e eVar;
        synchronized (mg.class) {
            if (!TextUtils.isEmpty(str)) {
                for (int i2 = 0; i2 < p.size(); i2++) {
                    eVar = p.get(i2);
                    if (eVar != null && str.equals(eVar.f2963a)) {
                        break;
                    }
                }
            }
            eVar = null;
            if (eVar != null) {
                return eVar;
            }
            if (context == null) {
                return null;
            }
            e b2 = e.b(oi.b(context, str2, str, ""));
            String a2 = ms.a(System.currentTimeMillis(), "yyyyMMdd");
            if (b2 == null) {
                b2 = new e(str, a2, 0);
            }
            if (!a2.equals(b2.b)) {
                b2.a(a2);
                b2.c.set(0);
            }
            p.add(b2);
            return b2;
        }
    }
}
