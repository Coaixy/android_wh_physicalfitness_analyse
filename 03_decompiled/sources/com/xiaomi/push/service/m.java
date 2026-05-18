package com.xiaomi.push.service;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.umeng.analytics.pro.bm;
import com.xiaomi.push.fh;
import com.xiaomi.push.gl;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static volatile m f12393a;

    /* renamed from: a, reason: collision with other field name */
    private long f1017a;

    /* renamed from: a, reason: collision with other field name */
    private final Context f1018a;

    /* renamed from: a, reason: collision with other field name */
    private final SharedPreferences f1019a;

    /* renamed from: b, reason: collision with other field name */
    private final boolean f1025b;

    /* renamed from: c, reason: collision with other field name */
    private final boolean f1026c;

    /* renamed from: a, reason: collision with other field name */
    private final AtomicInteger f1021a = new AtomicInteger(0);

    /* renamed from: a, reason: collision with other field name */
    private String f1020a = null;

    /* renamed from: a, reason: collision with other field name */
    private volatile boolean f1022a = false;

    /* renamed from: b, reason: collision with other field name */
    private String f1023b = null;

    /* renamed from: b, reason: collision with other field name */
    private final AtomicInteger f1024b = new AtomicInteger(0);
    private final AtomicInteger c = new AtomicInteger(0);

    /* renamed from: a, reason: collision with other field name */
    private int f1016a = -1;
    private long b = -1;
    private final boolean d = m806g();

    public static class a {
        public static String a() {
            return "support_wifi_digest";
        }

        public static String b() {
            return "record_support_wifi_digest_reported_time";
        }

        public static String c() {
            return "record_hb_count_start";
        }

        public static String d() {
            return "record_short_hb_count";
        }

        public static String e() {
            return "record_long_hb_count";
        }

        public static String f() {
            return "record_hb_change";
        }

        public static String g() {
            return "record_mobile_ptc";
        }

        public static String h() {
            return "record_wifi_ptc";
        }

        public static String i() {
            return "record_ptc_start";
        }

        public static String j() {
            return "keep_short_hb_effective_time";
        }

        public static String a(String str) {
            return String.format("HB_%s", str);
        }

        public static String b(String str) {
            return String.format("HB_dead_time_%s", str);
        }
    }

    private m(Context context) {
        this.f1018a = context;
        this.f1026c = com.xiaomi.push.j.m708a(context);
        this.f1025b = ah.a(context).a(gl.IntelligentHeartbeatSwitchBoolean.a(), true);
        SharedPreferences sharedPreferences = context.getSharedPreferences("hb_record", 0);
        this.f1019a = sharedPreferences;
        long currentTimeMillis = System.currentTimeMillis();
        if (sharedPreferences.getLong(a.c(), -1L) == -1) {
            sharedPreferences.edit().putLong(a.c(), currentTimeMillis).apply();
        }
        long j = sharedPreferences.getLong(a.i(), -1L);
        this.f1017a = j;
        if (j == -1) {
            this.f1017a = currentTimeMillis;
            sharedPreferences.edit().putLong(a.i(), currentTimeMillis).apply();
        }
    }

    private int a() {
        if (TextUtils.isEmpty(this.f1020a)) {
            return -1;
        }
        try {
            return this.f1019a.getInt(a.a(this.f1020a), -1);
        } catch (Throwable unused) {
            return -1;
        }
    }

    private long c() {
        return this.f1019a.getLong(a.j(), -1L);
    }

    private long d() {
        return ah.a(this.f1018a).a(gl.ShortHeartbeatEffectivePeriodMsLong.a(), 7776000000L);
    }

    private void e() {
        if (this.f1019a.getBoolean(a.a(), false)) {
            return;
        }
        this.f1019a.edit().putBoolean(a.a(), true).apply();
    }

    private void f() {
        int i = this.f1016a;
        String h = i != 0 ? i != 1 ? null : a.h() : a.g();
        if (TextUtils.isEmpty(h)) {
            return;
        }
        if (this.f1019a.getLong(a.i(), -1L) == -1) {
            this.f1017a = System.currentTimeMillis();
            this.f1019a.edit().putLong(a.i(), this.f1017a).apply();
        }
        this.f1019a.edit().putInt(h, this.f1019a.getInt(h, 0) + 1).apply();
    }

    private void g() {
        int i;
        String[] split;
        String[] split2;
        if (m802c()) {
            String string = this.f1019a.getString(a.f(), null);
            char c = 0;
            if (!TextUtils.isEmpty(string) && (split = string.split("###")) != null) {
                int i2 = 0;
                while (i2 < split.length) {
                    if (!TextUtils.isEmpty(split[i2]) && (split2 = split[i2].split(":::")) != null && split2.length >= 4) {
                        String str = split2[c];
                        String str2 = split2[1];
                        String str3 = split2[2];
                        String str4 = split2[3];
                        HashMap hashMap = new HashMap();
                        hashMap.put("event", "change");
                        hashMap.put("model", com.xiaomi.push.k.a());
                        hashMap.put(HiAnalyticsConstant.BI_KEY_NET_TYPE, str2);
                        hashMap.put("net_name", str);
                        hashMap.put(bm.aY, str3);
                        hashMap.put("timestamp", str4);
                        a("category_hb_change", null, hashMap);
                        com.xiaomi.channel.commonutils.logger.b.m131a("[HB] report hb changed events.");
                    }
                    i2++;
                    c = 0;
                }
                this.f1019a.edit().remove(a.f()).apply();
            }
            if (this.f1019a.getBoolean(a.a(), false)) {
                long j = this.f1019a.getLong(a.b(), 0L);
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - j > 1296000000) {
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put("event", "support");
                    hashMap2.put("model", com.xiaomi.push.k.a());
                    hashMap2.put("timestamp", String.valueOf(System.currentTimeMillis() / 1000));
                    a("category_hb_change", null, hashMap2);
                    com.xiaomi.channel.commonutils.logger.b.m131a("[HB] report support wifi digest events.");
                    this.f1019a.edit().putLong(a.b(), currentTimeMillis).apply();
                }
            }
            if (m804e()) {
                int i3 = this.f1019a.getInt(a.d(), 0);
                int i4 = this.f1019a.getInt(a.e(), 0);
                if (i3 > 0 || i4 > 0) {
                    String valueOf = String.valueOf(this.f1019a.getLong(a.c(), -1L));
                    String valueOf2 = String.valueOf(System.currentTimeMillis());
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(bm.aY, "235000");
                        jSONObject.put("c_short", String.valueOf(i3));
                        jSONObject.put("c_long", String.valueOf(i4));
                        jSONObject.put(com.hihonor.adsdk.base.g.j.e.a.Q0, String.valueOf(i3 + i4));
                        jSONObject.put(com.umeng.analytics.pro.f.p, valueOf);
                        jSONObject.put(com.umeng.analytics.pro.f.q, valueOf2);
                        String jSONObject2 = jSONObject.toString();
                        HashMap hashMap3 = new HashMap();
                        hashMap3.put("event", "long_and_short_hb_count");
                        a("category_hb_count", jSONObject2, hashMap3);
                        com.xiaomi.channel.commonutils.logger.b.m131a("[HB] report short/long hb count events.");
                    } catch (Throwable unused) {
                    }
                }
                this.f1019a.edit().putInt(a.d(), 0).putInt(a.e(), 0).putLong(a.c(), System.currentTimeMillis()).apply();
            }
            if (m805f()) {
                String valueOf3 = String.valueOf(this.f1017a);
                String valueOf4 = String.valueOf(System.currentTimeMillis());
                int i5 = this.f1019a.getInt(a.g(), 0);
                if (i5 > 0) {
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put(HiAnalyticsConstant.BI_KEY_NET_TYPE, "M");
                        jSONObject3.put("ptc", i5);
                        jSONObject3.put(com.umeng.analytics.pro.f.p, valueOf3);
                        jSONObject3.put(com.umeng.analytics.pro.f.q, valueOf4);
                        String jSONObject4 = jSONObject3.toString();
                        HashMap hashMap4 = new HashMap();
                        hashMap4.put("event", "ptc_event");
                        a("category_lc_ptc", jSONObject4, hashMap4);
                        com.xiaomi.channel.commonutils.logger.b.m131a("[HB] report ping timeout count events of mobile network.");
                        this.f1019a.edit().putInt(a.g(), 0).apply();
                    } catch (Throwable unused2) {
                        i = 0;
                        this.f1019a.edit().putInt(a.g(), 0).apply();
                    }
                }
                i = 0;
                int i6 = this.f1019a.getInt(a.h(), i);
                if (i6 > 0) {
                    try {
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put(HiAnalyticsConstant.BI_KEY_NET_TYPE, "W");
                        jSONObject5.put("ptc", i6);
                        jSONObject5.put(com.umeng.analytics.pro.f.p, valueOf3);
                        jSONObject5.put(com.umeng.analytics.pro.f.q, valueOf4);
                        String jSONObject6 = jSONObject5.toString();
                        HashMap hashMap5 = new HashMap();
                        hashMap5.put("event", "ptc_event");
                        a("category_lc_ptc", jSONObject6, hashMap5);
                        com.xiaomi.channel.commonutils.logger.b.m131a("[HB] report ping timeout count events of wifi network.");
                    } catch (Throwable unused3) {
                    }
                    this.f1019a.edit().putInt(a.h(), 0).apply();
                }
                this.f1017a = System.currentTimeMillis();
                this.f1019a.edit().putLong(a.i(), this.f1017a).apply();
            }
        }
    }

    /* renamed from: b, reason: collision with other method in class */
    public long m810b() {
        return this.b;
    }

    /* renamed from: e, reason: collision with other method in class */
    private boolean m804e() {
        long j = this.f1019a.getLong(a.c(), -1L);
        if (j == -1) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        return j > currentTimeMillis || currentTimeMillis - j >= 259200000;
    }

    /* renamed from: f, reason: collision with other method in class */
    private boolean m805f() {
        if (this.f1017a == -1) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.f1017a;
        return j > currentTimeMillis || currentTimeMillis - j >= 259200000;
    }

    /* renamed from: g, reason: collision with other method in class */
    private boolean m806g() {
        return ah.a(this.f1018a).a(gl.IntelligentHeartbeatForUnsupportWifiDigestBoolean.a(), true);
    }

    /* renamed from: a, reason: collision with other method in class */
    public long m807a() {
        int a2;
        long b = fh.b();
        if (this.f1026c && !b() && ((ah.a(this.f1018a).a(gl.IntelligentHeartbeatSwitchBoolean.a(), true) || c() >= System.currentTimeMillis()) && (a2 = a()) != -1)) {
            b = a2;
        }
        if (!TextUtils.isEmpty(this.f1020a) && !"WIFI-ID-UNKNOWN".equals(this.f1020a) && this.f1016a == 1) {
            a(b < 300000);
        }
        this.b = b;
        com.xiaomi.channel.commonutils.logger.b.m131a("[HB] ping interval:".concat(String.valueOf(b)));
        return b;
    }

    /* renamed from: b, reason: collision with other method in class */
    public void m811b() {
        if (m803d()) {
            f();
            if (this.f1022a && !TextUtils.isEmpty(this.f1020a) && this.f1020a.equals(this.f1023b)) {
                this.f1021a.getAndIncrement();
                com.xiaomi.channel.commonutils.logger.b.m131a("[HB] ping timeout count:" + this.f1021a);
                if (m801a()) {
                    com.xiaomi.channel.commonutils.logger.b.m131a("[HB] change hb interval for net:" + this.f1020a);
                    c(this.f1020a);
                    this.f1022a = false;
                    this.f1021a.getAndSet(0);
                    d(this.f1020a);
                }
            }
        }
    }

    /* renamed from: c, reason: collision with other method in class */
    public void m812c() {
        if (m803d()) {
            this.f1023b = this.f1020a;
        }
    }

    /* renamed from: d, reason: collision with other method in class */
    public void m813d() {
        if (m803d()) {
            g();
            if (this.f1022a) {
                this.f1021a.getAndSet(0);
            }
        }
    }

    public static m a(Context context) {
        if (f12393a == null) {
            synchronized (m.class) {
                try {
                    if (f12393a == null) {
                        f12393a = new m(context);
                    }
                } finally {
                }
            }
        }
        return f12393a;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void b(java.lang.String r10) {
        /*
            r9 = this;
            java.lang.String r0 = "WIFI-ID-UNKNOWN"
            boolean r0 = r0.equals(r10)
            if (r0 == 0) goto L1a
            java.lang.String r10 = r9.f1020a
            if (r10 == 0) goto L14
            java.lang.String r0 = "W-"
            boolean r10 = r10.startsWith(r0)
            if (r10 != 0) goto L1f
        L14:
            boolean r10 = r9.d
            if (r10 == 0) goto L1d
            java.lang.String r10 = "W-NETWORK_ID_WIFI_DEFAULT"
        L1a:
            r9.f1020a = r10
            goto L1f
        L1d:
            r10 = 0
            goto L1a
        L1f:
            android.content.SharedPreferences r10 = r9.f1019a
            java.lang.String r0 = r9.f1020a
            java.lang.String r0 = com.xiaomi.push.service.m.a.a(r0)
            r1 = -1
            int r10 = r10.getInt(r0, r1)
            android.content.SharedPreferences r0 = r9.f1019a
            java.lang.String r2 = r9.f1020a
            java.lang.String r2 = com.xiaomi.push.service.m.a.b(r2)
            r3 = -1
            long r5 = r0.getLong(r2, r3)
            long r7 = java.lang.System.currentTimeMillis()
            if (r10 == r1) goto L7c
            int r10 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r10 != 0) goto L5d
            android.content.SharedPreferences r10 = r9.f1019a
            android.content.SharedPreferences$Editor r10 = r10.edit()
            java.lang.String r0 = r9.f1020a
            java.lang.String r0 = com.xiaomi.push.service.m.a.b(r0)
            long r2 = r9.d()
            long r7 = r7 + r2
            android.content.SharedPreferences$Editor r10 = r10.putLong(r0, r7)
        L59:
            r10.apply()
            goto L7c
        L5d:
            int r10 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r10 <= 0) goto L7c
            android.content.SharedPreferences r10 = r9.f1019a
            android.content.SharedPreferences$Editor r10 = r10.edit()
            java.lang.String r0 = r9.f1020a
            java.lang.String r0 = com.xiaomi.push.service.m.a.a(r0)
            android.content.SharedPreferences$Editor r10 = r10.remove(r0)
            java.lang.String r0 = r9.f1020a
            java.lang.String r0 = com.xiaomi.push.service.m.a.b(r0)
            android.content.SharedPreferences$Editor r10 = r10.remove(r0)
            goto L59
        L7c:
            java.util.concurrent.atomic.AtomicInteger r10 = r9.f1021a
            r0 = 0
            r10.getAndSet(r0)
            java.lang.String r10 = r9.f1020a
            boolean r10 = android.text.TextUtils.isEmpty(r10)
            if (r10 != 0) goto L95
            int r10 = r9.a()
            if (r10 == r1) goto L91
            goto L95
        L91:
            r10 = 1
            r9.f1022a = r10
            goto L97
        L95:
            r9.f1022a = r0
        L97:
            java.lang.String r10 = r9.f1020a
            boolean r0 = r9.f1022a
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.Object[] r10 = new java.lang.Object[]{r10, r0}
            java.lang.String r0 = "[HB] network changed, netid:%s, %s"
            java.lang.String r10 = java.lang.String.format(r0, r10)
            com.xiaomi.channel.commonutils.logger.b.m131a(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.m.b(java.lang.String):void");
    }

    private void c(String str) {
        if (a(str)) {
            this.f1019a.edit().putInt(a.a(str), 235000).apply();
            this.f1019a.edit().putLong(a.b(this.f1020a), System.currentTimeMillis() + d()).apply();
        }
    }

    private void d(String str) {
        String str2;
        String str3;
        if (m802c() && !TextUtils.isEmpty(str)) {
            if (str.startsWith("W-")) {
                str2 = "W";
            } else if (!str.startsWith("M-")) {
                return;
            } else {
                str2 = "M";
            }
            String valueOf = String.valueOf(System.currentTimeMillis() / 1000);
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(":::");
            sb.append(str2);
            sb.append(":::");
            sb.append("235000");
            sb.append(":::");
            sb.append(valueOf);
            String string = this.f1019a.getString(a.f(), null);
            if (TextUtils.isEmpty(string)) {
                str3 = sb.toString();
            } else {
                str3 = string + "###" + sb.toString();
            }
            this.f1019a.edit().putString(a.f(), str3).apply();
        }
    }

    private boolean b() {
        if (!TextUtils.isEmpty(this.f1020a)) {
            if (this.f1020a.startsWith("M-")) {
                if (!ah.a(this.f1018a).a(gl.IntelligentHeartbeatUseInMobileNetworkBoolean.a(), false)) {
                    return true;
                }
            } else if (this.f1020a.equals("W-NETWORK_ID_WIFI_DEFAULT") && !m806g()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c, reason: collision with other method in class */
    private boolean m802c() {
        return m803d() && ah.a(this.f1018a).a(gl.IntelligentHeartbeatDataCollectSwitchBoolean.a(), true) && com.xiaomi.push.n.China.name().equals(b.a(this.f1018a).a());
    }

    /* renamed from: d, reason: collision with other method in class */
    private boolean m803d() {
        return this.f1026c && (this.f1025b || this.d || ((c() > System.currentTimeMillis() ? 1 : (c() == System.currentTimeMillis() ? 0 : -1)) >= 0));
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m808a() {
    }

    public void a(int i) {
        this.f1019a.edit().putLong(a.j(), System.currentTimeMillis() + (i * 1000)).apply();
    }

    public synchronized void a(com.xiaomi.push.aw awVar) {
        try {
            if (m803d()) {
                String str = null;
                if (awVar != null) {
                    if (awVar.a() == 0) {
                        String m239b = awVar.m239b();
                        if (!TextUtils.isEmpty(m239b) && !"UNKNOWN".equalsIgnoreCase(m239b)) {
                            str = "M-".concat(String.valueOf(m239b));
                        }
                        b(str);
                        this.f1016a = 0;
                        return;
                    }
                    if (awVar.a() != 1 && awVar.a() != 6) {
                        b(null);
                        this.f1016a = -1;
                        return;
                    }
                    b("WIFI-ID-UNKNOWN");
                    this.f1016a = 1;
                    return;
                }
                b(null);
                this.f1016a = -1;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized void m809a(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                e();
            }
            if (m803d() && !TextUtils.isEmpty(str)) {
                b("W-".concat(String.valueOf(str)));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(java.lang.String r4, java.lang.String r5, java.util.Map<java.lang.String, java.lang.String> r6) {
        /*
            r3 = this;
            com.xiaomi.push.gk r0 = new com.xiaomi.push.gk
            r0.<init>()
            r0.d(r4)
            java.lang.String r4 = "hb_name"
            r0.c(r4)
            java.lang.String r4 = "hb_channel"
            r0.a(r4)
            r1 = 1
            r0.a(r1)
            r0.b(r5)
            r4 = 0
            r0.a(r4)
            long r1 = java.lang.System.currentTimeMillis()
            r0.b(r1)
            android.content.Context r5 = r3.f1018a
            java.lang.String r5 = r5.getPackageName()
            r0.g(r5)
            java.lang.String r5 = "com.xiaomi.xmsf"
            r0.e(r5)
            if (r6 != 0) goto L3a
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
        L3a:
            android.content.Context r5 = r3.f1018a
            com.xiaomi.push.service.p r5 = com.xiaomi.push.service.q.m825a(r5)
            if (r5 == 0) goto L58
            java.lang.String r1 = r5.f1039a
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L58
            java.lang.String r5 = r5.f1039a
            java.lang.String r1 = "@"
            java.lang.String[] r5 = r5.split(r1)
            int r1 = r5.length
            if (r1 <= 0) goto L58
            r4 = r5[r4]
            goto L59
        L58:
            r4 = 0
        L59:
            java.lang.String r5 = "uuid"
            r6.put(r5, r4)
            java.lang.String r4 = "model"
            java.lang.String r5 = com.xiaomi.push.k.a()
            r6.put(r4, r5)
            android.content.Context r4 = r3.f1018a
            java.lang.String r5 = r4.getPackageName()
            int r4 = com.xiaomi.push.g.a(r4, r5)
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r5 = "avc"
            r6.put(r5, r4)
            java.lang.String r4 = "pvc"
            java.lang.String r5 = "60001"
            r6.put(r4, r5)
            java.lang.String r4 = "cvc"
            java.lang.String r5 = "48"
            r6.put(r4, r5)
            r0.a(r6)
            android.content.Context r4 = r3.f1018a
            com.xiaomi.push.ge r4 = com.xiaomi.push.ge.a(r4)
            if (r4 == 0) goto L9d
            android.content.Context r5 = r3.f1018a
            java.lang.String r5 = r5.getPackageName()
            r4.a(r0, r5)
        L9d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.m.a(java.lang.String, java.lang.String, java.util.Map):void");
    }

    private void a(boolean z) {
        if (m802c()) {
            int incrementAndGet = (z ? this.f1024b : this.c).incrementAndGet();
            com.xiaomi.channel.commonutils.logger.b.b(String.format("[HB] %s ping interval count: %s", z ? "short" : "long", Integer.valueOf(incrementAndGet)));
            if (incrementAndGet >= 5) {
                String d = z ? a.d() : a.e();
                int i = this.f1019a.getInt(d, 0) + incrementAndGet;
                this.f1019a.edit().putInt(d, i).apply();
                com.xiaomi.channel.commonutils.logger.b.m131a(String.format("[HB] accumulate %s hb count(%s) and write to file. ", z ? "short" : "long", Integer.valueOf(i)));
                if (z) {
                    this.f1024b.set(0);
                } else {
                    this.c.set(0);
                }
            }
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    private boolean m801a() {
        return this.f1021a.get() >= Math.max(ah.a(this.f1018a).a(gl.IntelligentHeartbeatNATCountInt.a(), 3), 3);
    }

    private boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("W-") || str.startsWith("M-");
    }
}
