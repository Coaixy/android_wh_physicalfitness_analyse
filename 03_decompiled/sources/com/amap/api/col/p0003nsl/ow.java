package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.pangle.provider.ContentProviderManager;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ow {

    /* renamed from: a, reason: collision with root package name */
    public static volatile ConcurrentHashMap<String, c> f3065a = new ConcurrentHashMap<>(8);
    public static volatile List<String> b = Collections.synchronizedList(new ArrayList(8));
    private static volatile ConcurrentHashMap<String, b> c = new ConcurrentHashMap<>(8);
    private static Random d = new Random();
    private static ConcurrentHashMap<String, String> e = new ConcurrentHashMap<>(8);
    private static List<pj> f = Collections.synchronizedList(new ArrayList(16));

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        String f3066a;
        int b;
        double c;

        private a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        pb f3067a;
        long b;

        private b() {
        }

        public /* synthetic */ b(byte b) {
            this();
        }
    }

    public static synchronized void a(mr mrVar, JSONObject jSONObject) {
        synchronized (ow.class) {
            if (mrVar == null) {
                return;
            }
            try {
                String a2 = mrVar.a();
                if (TextUtils.isEmpty(a2)) {
                    return;
                }
                if (jSONObject == null) {
                    a(a2);
                }
                if (!mg.a(jSONObject.optString("able", null), false)) {
                    a(a2);
                } else {
                    oi.a(mg.c, "Yb3Blbl9odHRwX2NvbnRyb2w", a2, jSONObject.toString());
                    a(a2, jSONObject);
                }
            } catch (Throwable th) {
                ns.a(th, "hlUtil", "par");
            }
        }
    }

    public static pb b(String str, String str2) {
        Uri parse;
        if (c == null) {
            return null;
        }
        if (c.containsKey("app")) {
            b bVar = c.get("app");
            if (SystemClock.elapsedRealtime() <= bVar.b) {
                pb pbVar = bVar.f3067a;
                if (pbVar != null) {
                    pbVar.e = false;
                }
                a(true, str2, str, 1);
                return pbVar;
            }
            c.remove("app");
        } else if (!TextUtils.isEmpty(str) && (parse = Uri.parse(str)) != null) {
            String path = parse.getPath();
            if (c.containsKey(path)) {
                b bVar2 = c.get(path);
                if (SystemClock.elapsedRealtime() <= bVar2.b) {
                    pb pbVar2 = bVar2.f3067a;
                    if (pbVar2 != null) {
                        pbVar2.e = false;
                    }
                    a(true, str2, str, 2);
                    return pbVar2;
                }
                c.remove(path);
            }
        }
        return null;
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        Map<String, List<a>> f3068a;
        Map<String, String> b;

        private c() {
            this.f3068a = new HashMap(8);
            this.b = new HashMap(8);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && c.class == obj.getClass()) {
                c cVar = (c) obj;
                if (this.f3068a.equals(cVar.f3068a) && this.b.equals(cVar.b)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            Map<String, List<a>> map = this.f3068a;
            int hashCode = map != null ? map.hashCode() : 0;
            Map<String, String> map2 = this.b;
            return hashCode + (map2 != null ? map2.hashCode() : 0);
        }

        public /* synthetic */ c(byte b) {
            this();
        }
    }

    private static void a(String str, JSONObject jSONObject) {
        try {
            c cVar = new c((byte) 0);
            a(cVar, jSONObject);
            b(cVar, jSONObject);
            if (cVar.b == null && cVar.f3068a == null) {
                a(str);
            } else {
                a(str, cVar);
            }
        } catch (Throwable unused) {
        }
    }

    private static void b(c cVar, JSONObject jSONObject) {
        JSONArray names;
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject("domainMap");
            if (optJSONObject == null || (names = optJSONObject.names()) == null) {
                return;
            }
            HashMap hashMap = new HashMap(8);
            int length = names.length();
            for (int i = 0; i < length; i++) {
                String optString = names.optString(i);
                hashMap.put(optString, optJSONObject.optString(optString));
            }
            cVar.b = hashMap;
        } catch (Throwable th) {
            ns.a(th, "hlUtil", "pdr");
        }
    }

    public static synchronized String a(String str, String str2) throws me {
        synchronized (ow.class) {
            try {
                try {
                    try {
                        System.currentTimeMillis();
                        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                            Context context = mg.c;
                            try {
                                if (b == null) {
                                    b = Collections.synchronizedList(new ArrayList(8));
                                }
                                if (context != null && !b.contains(str2)) {
                                    b.add(str2);
                                    String a2 = oi.a(context, "Yb3Blbl9odHRwX2NvbnRyb2w", str2);
                                    if (!TextUtils.isEmpty(a2)) {
                                        a(str2, new JSONObject(a2));
                                    }
                                }
                            } catch (Throwable th) {
                                ns.a(th, "hlUtil", "llhl");
                            }
                            if (f3065a != null && f3065a.size() > 0) {
                                if (!f3065a.containsKey(str2)) {
                                    return str;
                                }
                                c cVar = f3065a.get(str2);
                                if (cVar == null) {
                                    return str;
                                }
                                if (!a(str, cVar, str2)) {
                                    return b(str, cVar, str2);
                                }
                                throw new me("服务QPS超限");
                            }
                            return str;
                        }
                        return str;
                    } catch (Throwable th2) {
                        ns.a(th2, "hlUtil", "pcr");
                        return str;
                    }
                } catch (me e2) {
                    throw e2;
                }
            } finally {
            }
        }
    }

    private static String b(String str, c cVar, String str2) {
        try {
            Map<String, String> map = cVar.b;
            if (map != null && map.size() > 0) {
                Uri parse = Uri.parse(str);
                String authority = parse.getAuthority();
                if (!map.containsKey(authority)) {
                    return str;
                }
                String str3 = map.get(authority);
                str = parse.buildUpon().authority(str3).toString();
                a(str2, authority, str3);
                return str;
            }
            return str;
        } catch (Throwable th) {
            ns.a(th, "hlUtil", "pdr");
            return str;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:24:0x001f
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1179)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public static java.util.List<com.amap.api.col.p0003nsl.pj> b() {
        /*
            r0 = 0
            java.util.List<com.amap.api.col.3nsl.pj> r1 = com.amap.api.col.p0003nsl.ow.f     // Catch: java.lang.Throwable -> L2b
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L2b
            java.util.List<com.amap.api.col.3nsl.pj> r2 = com.amap.api.col.p0003nsl.ow.f     // Catch: java.lang.Throwable -> L21
            if (r2 == 0) goto L26
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L21
            if (r2 <= 0) goto L26
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L21
            r2.<init>()     // Catch: java.lang.Throwable -> L21
            java.util.List<com.amap.api.col.3nsl.pj> r0 = com.amap.api.col.p0003nsl.ow.f     // Catch: java.lang.Throwable -> L1f
            r2.addAll(r0)     // Catch: java.lang.Throwable -> L1f
            java.util.List<com.amap.api.col.3nsl.pj> r0 = com.amap.api.col.p0003nsl.ow.f     // Catch: java.lang.Throwable -> L1f
            r0.clear()     // Catch: java.lang.Throwable -> L1f
            r0 = r2
            goto L26
        L1f:
            r0 = move-exception
            goto L28
        L21:
            r2 = move-exception
            r3 = r2
            r2 = r0
            r0 = r3
            goto L28
        L26:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L21
            goto L2b
        L28:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1f
            throw r0     // Catch: java.lang.Throwable -> L2a
        L2a:
            r0 = r2
        L2b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.ow.b():java.util.List");
    }

    public static void a(URL url, pb pbVar) {
        List<String> list;
        try {
            if (c == null) {
                c = new ConcurrentHashMap<>(8);
            }
            Map<String, List<String>> map = pbVar.b;
            if (map != null && map.containsKey("nb") && (list = pbVar.b.get("nb")) != null && list.size() > 0) {
                byte b2 = 0;
                String[] split = list.get(0).split("#");
                if (split.length < 2) {
                    return;
                }
                int parseInt = Integer.parseInt(split[0]);
                long parseInt2 = Integer.parseInt(split[1]);
                b bVar = new b(b2);
                bVar.f3067a = pbVar;
                if (parseInt2 <= 0) {
                    parseInt2 = 30;
                }
                bVar.b = SystemClock.elapsedRealtime() + (parseInt2 * 1000);
                if (parseInt == 1) {
                    c.put("app", bVar);
                } else {
                    if (parseInt != 2 || url == null) {
                        return;
                    }
                    c.put(url.getPath(), bVar);
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static void a(String str, c cVar) {
        try {
            if (f3065a == null) {
                f3065a = new ConcurrentHashMap<>(8);
            }
            f3065a.put(str, cVar);
        } catch (Throwable th) {
            ns.a(th, "hlUtil", "ucr");
        }
    }

    private static void a(c cVar, JSONObject jSONObject) {
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray("block");
            if (optJSONArray == null) {
                return;
            }
            HashMap hashMap = new HashMap(8);
            byte b2 = 0;
            for (int i = 0; i < optJSONArray.length(); i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    String optString = optJSONObject.optString("api");
                    if (!TextUtils.isEmpty(optString)) {
                        if (!optString.startsWith("/")) {
                            optString = "/".concat(optString);
                        }
                        if (optString.endsWith("/")) {
                            optString = optString.substring(0, optString.length() - 1);
                        }
                        JSONArray optJSONArray2 = optJSONObject.optJSONArray("periods");
                        ArrayList arrayList = new ArrayList();
                        for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                            JSONObject optJSONObject2 = optJSONArray2.optJSONObject(i2);
                            if (optJSONObject2 != null) {
                                a aVar = new a(b2);
                                aVar.f3066a = optJSONObject2.optString("begin");
                                aVar.b = optJSONObject2.optInt("duration");
                                aVar.c = optJSONObject2.optDouble("percent");
                                arrayList.add(aVar);
                            }
                        }
                        hashMap.put(optString, arrayList);
                    }
                }
            }
            cVar.f3068a = hashMap;
        } catch (Throwable th) {
            ns.a(th, "hlUtil", "pbr");
        }
    }

    private static synchronized void a(String str) {
        synchronized (ow.class) {
            try {
                if (f3065a.containsKey(str)) {
                    f3065a.remove(str);
                }
                SharedPreferences.Editor a2 = oi.a(mg.c, "Yb3Blbl9odHRwX2NvbnRyb2w");
                oi.a(a2, str);
                oi.a(a2);
            } catch (Throwable th) {
                ns.a(th, "hlUtil", "rc");
            }
        }
    }

    private static boolean a(String str, c cVar, String str2) {
        Map<String, List<a>> map;
        try {
            map = cVar.f3068a;
        } catch (Throwable th) {
            ns.a(th, "hlUtil", "inb");
        }
        if (map != null && map.size() > 0) {
            if (map.containsKey("*")) {
                Iterator<Map.Entry<String, List<a>>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    if (a(it.next().getValue())) {
                        a(false, str2, str, 1);
                        return true;
                    }
                }
            } else {
                String path = Uri.parse(str).getPath();
                if (map.containsKey(path) && a(map.get(path))) {
                    a(false, str2, str, 2);
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    private static boolean a(List<a> list) {
        if (list != null && list.size() > 0) {
            Iterator<a> it = list.iterator();
            while (it.hasNext()) {
                if (a(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean a(a aVar) {
        if (aVar == null || aVar.c == 1.0d) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (!TextUtils.isEmpty(aVar.f3066a) && aVar.b > 0) {
            long timeInMillis = currentTimeMillis - ms.a(aVar.f3066a, "HH:mm:ss").getTimeInMillis();
            if (timeInMillis > 0 && timeInMillis < aVar.b * 1000) {
                if (aVar.c == 0.0d) {
                    return true;
                }
                if (d == null) {
                    d = new Random();
                }
                d.setSeed(UUID.randomUUID().hashCode() + currentTimeMillis);
                if (d.nextDouble() > aVar.c) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void a(boolean z, String str) {
        try {
            Context context = mg.c;
            if (context != null && !TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("timestamp", Long.valueOf(System.currentTimeMillis()));
                if (z) {
                    jSONObject.put("type", ng.g);
                } else {
                    jSONObject.put("type", ng.f);
                }
                jSONObject.put("name", str);
                jSONObject.put("version", ng.a(str));
                String jSONObject2 = jSONObject.toString();
                pj pjVar = new pj(context, "core", "2.0", "O005");
                pjVar.a(jSONObject2);
                pk.a(pjVar, context);
            }
        } catch (Throwable unused) {
        }
    }

    private static void a(String str, String str2, String str3) {
        try {
            Context context = mg.c;
            if (context != null && !TextUtils.isEmpty(str)) {
                if (e == null) {
                    e = new ConcurrentHashMap<>(8);
                }
                synchronized (e) {
                    try {
                        if (e.containsKey(str2)) {
                            return;
                        }
                        e.put(str2, str3);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("timestamp", System.currentTimeMillis());
                        jSONObject.put("type", ng.j);
                        jSONObject.put("name", str);
                        jSONObject.put("version", ng.a(str));
                        jSONObject.put("hostname", str2 + "#" + str3);
                        String jSONObject2 = jSONObject.toString();
                        if (TextUtils.isEmpty(jSONObject2)) {
                            return;
                        }
                        pj pjVar = new pj(context, "core", "2.0", "O005");
                        pjVar.a(jSONObject2);
                        pk.a(pjVar, context);
                    } finally {
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static void a(boolean z, String str, String str2, int i) {
        try {
            Context context = mg.c;
            if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("timestamp", System.currentTimeMillis());
                String a2 = ng.a(str);
                if (z) {
                    jSONObject.put("type", ng.i);
                } else {
                    jSONObject.put("type", ng.h);
                }
                jSONObject.put("name", str);
                jSONObject.put("version", a2);
                jSONObject.put(ContentProviderManager.PROVIDER_URI, Uri.parse(str2).getPath());
                jSONObject.put("blockLevel", i);
                String jSONObject2 = jSONObject.toString();
                if (TextUtils.isEmpty(jSONObject2)) {
                    return;
                }
                pj pjVar = new pj(context, "core", "2.0", "O005");
                pjVar.a(jSONObject2);
                if (f == null) {
                    f = Collections.synchronizedList(new ArrayList(16));
                }
                synchronized (f) {
                    try {
                        f.add(pjVar);
                        if (f.size() >= 15) {
                            a();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void a() {
        try {
            Context context = mg.c;
            if (context == null) {
                return;
            }
            pk.a(b(), context);
        } catch (Throwable unused) {
        }
    }
}
