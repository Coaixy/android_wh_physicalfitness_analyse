package cn.fly.commons;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.FileLocker;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ResHelper;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
final class a {
    private static final a d = new a();

    /* renamed from: a, reason: collision with root package name */
    private boolean f1133a = false;
    private final byte[] b = new byte[0];
    private final byte[] c = new byte[0];

    private a() {
    }

    private String g() {
        return n.a("0167dgbacfbj7aRbibdbdbi,cbh>bjdgbacf");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File h() {
        return ResHelper.getDataCacheFile(FlySDK.getContext(), n.b, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean i() {
        ae b2 = ae.b();
        String str = ae.f1184a;
        long b3 = b2.b(str, -1L);
        if (b3 != -1) {
            return System.currentTimeMillis() >= b3 + (((Long) cn.fly.commons.c.a(n.a("005Tbabgch2bh"), 2592000L)).longValue() * 1000);
        }
        ae.b().a(str, System.currentTimeMillis());
        return false;
    }

    public synchronized String e() {
        String str;
        Throwable th;
        try {
            str = d();
            try {
            } catch (Throwable th2) {
                th = th2;
                FlyLog.getInstance().d(th);
                return str;
            }
        } catch (Throwable th3) {
            str = null;
            th = th3;
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.equals(com.igexin.push.core.b.m, str)) {
            return str;
        }
        C0015a a2 = new b().a();
        if (a2 != null) {
            str = a2.c();
        }
        return str;
    }

    public HashMap<String, Object> f() {
        synchronized (this.c) {
            try {
                final byte[][] bArr = new byte[1][];
                try {
                    v.a(v.a(v.c), new u() { // from class: cn.fly.commons.a.2
                        @Override // cn.fly.commons.u
                        public boolean a(FileLocker fileLocker) {
                            bArr[0] = ResHelper.readFromFileNoCompress(a.this.h());
                            return false;
                        }
                    });
                    if (bArr[0] != null) {
                        return a(DH.SyncMtd.getModelForFly(), bArr[0]);
                    }
                } catch (Throwable th) {
                    FlyLog.getInstance().d(th);
                }
                return new HashMap<>();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private static final List<String> f1139a = Arrays.asList("4c5f81a0-4728-476f-a57f-b46fa44f07d3", "f6af99e2-2b64-4eb6-aba6-4d44fb935939", "00000000-0000-0000-0000-000000000000");
        private List<String> b;

        private b() {
        }

        private void c() {
            c b = FlySDK.SDK_VERSION_CODE + 30 >= d() ? a.b() : e();
            if (b != null && b.c() != null) {
                this.b = b.c();
            }
            if (this.b == null) {
                this.b = f1139a;
            }
        }

        private int d() {
            return Integer.parseInt(new SimpleDateFormat("yyyyMMdd").format(new Date()));
        }

        private c e() {
            try {
                NetworkHelper networkHelper = new NetworkHelper();
                NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                networkTimeOut.connectionTimeout = 2000;
                networkTimeOut.readTimout = 5000;
                String httpPostNew = networkHelper.httpPostNew(j.a().a("dg") + "/getDuidBlacklist", null, null, networkTimeOut);
                HashMap fromJson = HashonHelper.fromJson(httpPostNew);
                if (fromJson != null && !fromJson.isEmpty()) {
                    if (!"200".equals(String.valueOf(fromJson.get(n.a("006%dg(gbgZbedg"))))) {
                        throw new Throwable("RS is illegal: " + httpPostNew);
                    }
                    String valueOf = String.valueOf(fromJson.get(n.a("004_baBbgb")));
                    if (!TextUtils.isEmpty(valueOf)) {
                        c a2 = c.a(Data.AES128Decode(f(), Base64.decode(valueOf, 0)));
                        a.b(a2);
                        return a2;
                    }
                }
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
            return null;
        }

        private String f() {
            String[] strArr = {"QvxJJ", "FYsAX", "cvWe", "MqlWJL"};
            return strArr[1] + strArr[3] + new String[]{"akuRE", "wbMqR", "uBs", "CDpnc"}[3];
        }

        public C0015a a() {
            c();
            return b();
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x00e9 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:3:0x0003, B:6:0x000f, B:9:0x0028, B:10:0x0084, B:12:0x008a, B:13:0x00b1, B:19:0x00e9, B:20:0x00fa, B:27:0x00df, B:28:0x0046, B:30:0x005c, B:32:0x0064, B:34:0x000b, B:15:0x00cf, B:17:0x00d5), top: B:2:0x0003, inners: #1 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public cn.fly.commons.a.C0015a b() {
            /*
                Method dump skipped, instructions count: 286
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.fly.commons.a.b.b():cn.fly.commons.a$a");
        }

        private String a(long j) {
            String uuid = UUID.randomUUID().toString();
            return TextUtils.isEmpty(uuid) ? b(j) : uuid;
        }

        private String b(long j) {
            ByteArrayOutputStream byteArrayOutputStream;
            DataOutputStream dataOutputStream;
            String str = null;
            try {
                long nextLong = new SecureRandom().nextLong();
                long currentTimeMillis = j + System.currentTimeMillis();
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                    try {
                        dataOutputStream.writeLong(nextLong);
                        dataOutputStream.writeLong(currentTimeMillis);
                        str = Data.byteToHex(byteArrayOutputStream.toByteArray());
                        C1257r.a(dataOutputStream, byteArrayOutputStream);
                    } catch (Throwable th) {
                        th = th;
                        try {
                            FlyLog.getInstance().d(th);
                            C1257r.a(dataOutputStream, byteArrayOutputStream);
                            return str;
                        } catch (Throwable th2) {
                            C1257r.a(dataOutputStream, byteArrayOutputStream);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    dataOutputStream = null;
                }
            } catch (Throwable th4) {
                th = th4;
                byteArrayOutputStream = null;
                dataOutputStream = null;
            }
            return str;
        }
    }

    public static c b() {
        return c.a(ae.b().b("key_duid_param_blacklist", (String) null));
    }

    public static C0015a c() {
        try {
            String b2 = ae.b().b("key_duid_entity", (String) null);
            if (!TextUtils.isEmpty(b2)) {
                return C0015a.a(Data.AES128Decode(DH.SyncMtd.getModelForFly(), Base64.decode(b2, 0)));
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
        return null;
    }

    public synchronized String d() {
        C0015a c2 = c();
        if (c2 == null || TextUtils.isEmpty(c2.c())) {
            return null;
        }
        return c2.c();
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        private List<String> f1141a;
        private List<String> b;

        public c(List<String> list, List<String> list2) {
            this.f1141a = list;
            this.b = list2;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0030 A[Catch: all -> 0x001e, TryCatch #0 {all -> 0x001e, blocks: (B:6:0x0007, B:8:0x0013, B:10:0x0017, B:11:0x0028, B:13:0x0030, B:15:0x0034, B:16:0x0043, B:19:0x003b, B:21:0x003f, B:23:0x0020, B:25:0x0024), top: B:5:0x0007 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static cn.fly.commons.a.c a(java.lang.String r3) {
            /*
                boolean r0 = android.text.TextUtils.isEmpty(r3)
                r1 = 0
                if (r0 != 0) goto L50
                java.util.HashMap r3 = cn.fly.tools.utils.HashonHelper.fromJson(r3)     // Catch: java.lang.Throwable -> L1e
                java.lang.String r0 = "idfas"
                java.lang.Object r0 = r3.get(r0)     // Catch: java.lang.Throwable -> L1e
                if (r0 == 0) goto L27
                boolean r2 = r0 instanceof java.lang.String     // Catch: java.lang.Throwable -> L1e
                if (r2 == 0) goto L20
                java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L1e
                java.util.List r0 = b(r0)     // Catch: java.lang.Throwable -> L1e
                goto L28
            L1e:
                r3 = move-exception
                goto L49
            L20:
                boolean r2 = r0 instanceof java.util.List     // Catch: java.lang.Throwable -> L1e
                if (r2 == 0) goto L27
                java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> L1e
                goto L28
            L27:
                r0 = r1
            L28:
                java.lang.String r2 = "oiid"
                java.lang.Object r3 = r3.get(r2)     // Catch: java.lang.Throwable -> L1e
                if (r3 == 0) goto L42
                boolean r2 = r3 instanceof java.lang.String     // Catch: java.lang.Throwable -> L1e
                if (r2 == 0) goto L3b
                java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L1e
                java.util.List r3 = b(r3)     // Catch: java.lang.Throwable -> L1e
                goto L43
            L3b:
                boolean r2 = r3 instanceof java.util.List     // Catch: java.lang.Throwable -> L1e
                if (r2 == 0) goto L42
                java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Throwable -> L1e
                goto L43
            L42:
                r3 = r1
            L43:
                cn.fly.commons.a$c r2 = new cn.fly.commons.a$c     // Catch: java.lang.Throwable -> L1e
                r2.<init>(r0, r3)     // Catch: java.lang.Throwable -> L1e
                return r2
            L49:
                cn.fly.tools.log.NLog r0 = cn.fly.tools.FlyLog.getInstance()
                r0.d(r3)
            L50:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.fly.commons.a.c.a(java.lang.String):cn.fly.commons.a$c");
        }

        public HashMap<String, Object> b() {
            HashMap<String, Object> hashMap = new HashMap<>();
            hashMap.put("idfas", this.f1141a);
            hashMap.put("oiid", this.b);
            return hashMap;
        }

        public List<String> c() {
            return this.f1141a;
        }

        public List<String> d() {
            return this.b;
        }

        private static List<String> b(String str) {
            String[] split;
            if (!TextUtils.isEmpty(str) && (split = str.split(",")) != null && split.length > 0) {
                return new ArrayList(Arrays.asList(split));
            }
            return new ArrayList();
        }

        public String a() {
            return HashonHelper.fromHashMap(b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(c cVar) {
        ae.b().a("key_duid_param_blacklist", cVar != null ? cVar.a() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(C0015a c0015a) {
        String a2;
        if (c0015a != null) {
            try {
                a2 = c0015a.a();
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
                return;
            }
        } else {
            a2 = null;
        }
        ae.b().a("key_duid_entity", Base64.encodeToString(Data.EncodeNoPadding(DH.SyncMtd.getModelForFly(), a2), 0));
    }

    public static a a() {
        return d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] b(String str, HashMap<String, Object> hashMap) {
        String fromHashMap = HashonHelper.fromHashMap(hashMap);
        try {
            return Data.AES128Encode(str, fromHashMap);
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return fromHashMap.getBytes();
        }
    }

    public void a(final FlyProduct flyProduct, final cn.fly.tools.utils.d<Void> dVar) {
        ac.f1180a.execute(new cn.fly.tools.utils.i() { // from class: cn.fly.commons.a.1
            @Override // cn.fly.tools.utils.i
            public void a() {
                if (cn.fly.commons.c.a(n.a("002?babg"))) {
                    if (!cn.fly.commons.c.e()) {
                        int i = 0;
                        while (i < 5) {
                            i++;
                            try {
                                Thread.sleep(5000L);
                                if (cn.fly.commons.c.e()) {
                                    break;
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    }
                    if (cn.fly.commons.c.e()) {
                        FlyLog.getInstance().d("di init", new Object[0]);
                        DH.RequestBuilder dm = DH.requester(FlySDK.getContext()).getAdvertisingID().getCarrierStrict(false).getMemoryInfo().getSizeInfo().cx().isRooted().getDeviceType().checkPad().getScreenSize().getDetailNetworkTypeForStatic().getODH().getOD().getAppLastUpdateTime().getMIUIVersionForFly().getInnerAppLanguage().getGrammaticalGender().getDM(false);
                        if (((Integer) cn.fly.commons.c.a("ndi", 0)).intValue() == 1) {
                            dm.getLATime(n.a("028jNbaTbgbj*dgcadg>gdYbdAjeb<dg<gPfi3fdb$ba3dNbhbj4g$cgPg")).getLATime(n.a("035j+ba*bgbjGdgcadg;gd!bdAj7de)bgafe(bgdgLg8bfdg0dggWbgOc:chdgbjcgbd<e")).getLATime(n.a("028j>baIbgbj@dgcadgKgd=bdTje*bi]a8cfdg.dggCbgYcSchdgbjbadd")).getLATime(n.a("005jVbaAbgb")).getLATime(n.a("012jYba8bgbjGdgcadg8gdXbd")).getLATime(n.a("018jHba bgbjYdgcadg2gd6bd3j*bedgXd,bhdg")).getLATime(n.a("045j1baXbgbjYdgcadg:gdUbd?j.bedg4d;bhdgCj[dfVj+dg,dgg=bg>c'chdgbfcdbgScUch$d9bh7h+bhbgQcg-bjcgbdJe"));
                        }
                        dm.request(new DH.DHResponder() { // from class: cn.fly.commons.a.1.1
                            /* JADX WARN: Removed duplicated region for block: B:13:0x009c A[Catch: all -> 0x00a5, TryCatch #1 {all -> 0x00a5, blocks: (B:6:0x000a, B:11:0x0038, B:13:0x009c, B:15:0x00a2, B:16:0x00a7, B:19:0x00b9, B:24:0x00b2), top: B:5:0x000a, outer: #0 }] */
                            @Override // cn.fly.tools.utils.DH.DHResponder
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public void onResponse(cn.fly.tools.utils.DH.DHResponse r11) {
                                /*
                                    r10 = this;
                                    r0 = 0
                                    cn.fly.commons.a$1 r1 = cn.fly.commons.a.AnonymousClass1.this     // Catch: java.lang.Throwable -> Lc4
                                    cn.fly.commons.a r1 = cn.fly.commons.a.this     // Catch: java.lang.Throwable -> Lc4
                                    byte[] r1 = cn.fly.commons.a.a(r1)     // Catch: java.lang.Throwable -> Lc4
                                    monitor-enter(r1)     // Catch: java.lang.Throwable -> Lc4
                                    cn.fly.commons.a$1 r2 = cn.fly.commons.a.AnonymousClass1.this     // Catch: java.lang.Throwable -> La5
                                    cn.fly.commons.a r2 = cn.fly.commons.a.this     // Catch: java.lang.Throwable -> La5
                                    java.lang.String r3 = cn.fly.commons.f.f1257a     // Catch: java.lang.Throwable -> La5
                                    java.lang.String r2 = cn.fly.commons.a.a(r2, r3, r11)     // Catch: java.lang.Throwable -> La5
                                    cn.fly.commons.a$1 r3 = cn.fly.commons.a.AnonymousClass1.this     // Catch: java.lang.Throwable -> La5
                                    cn.fly.commons.a r3 = cn.fly.commons.a.this     // Catch: java.lang.Throwable -> La5
                                    java.util.HashMap r3 = r3.f()     // Catch: java.lang.Throwable -> La5
                                    cn.fly.commons.a$1 r4 = cn.fly.commons.a.AnonymousClass1.this     // Catch: java.lang.Throwable -> La5
                                    cn.fly.commons.a r4 = cn.fly.commons.a.this     // Catch: java.lang.Throwable -> La5
                                    boolean r4 = cn.fly.commons.a.a(r4, r3, r11)     // Catch: java.lang.Throwable -> La5
                                    cn.fly.commons.a$1 r5 = cn.fly.commons.a.AnonymousClass1.this     // Catch: java.lang.Throwable -> La5
                                    cn.fly.commons.a r5 = cn.fly.commons.a.this     // Catch: java.lang.Throwable -> La5
                                    boolean r5 = cn.fly.commons.a.b(r5)     // Catch: java.lang.Throwable -> La5
                                    cn.fly.commons.a$1 r6 = cn.fly.commons.a.AnonymousClass1.this     // Catch: java.lang.Throwable -> La5
                                    cn.fly.commons.a r6 = cn.fly.commons.a.this     // Catch: java.lang.Throwable -> La5
                                    if (r4 != 0) goto L37
                                    if (r5 == 0) goto L35
                                    goto L37
                                L35:
                                    r7 = 0
                                    goto L38
                                L37:
                                    r7 = 1
                                L38:
                                    cn.fly.commons.a.a(r6, r7)     // Catch: java.lang.Throwable -> La5
                                    cn.fly.commons.a$1 r6 = cn.fly.commons.a.AnonymousClass1.this     // Catch: java.lang.Throwable -> La5
                                    cn.fly.commons.a r7 = cn.fly.commons.a.this     // Catch: java.lang.Throwable -> La5
                                    cn.fly.commons.FlyProduct r6 = r2     // Catch: java.lang.Throwable -> La5
                                    boolean r6 = cn.fly.commons.a.a(r7, r3, r6, r11)     // Catch: java.lang.Throwable -> La5
                                    cn.fly.tools.log.NLog r7 = cn.fly.tools.FlyLog.getInstance()     // Catch: java.lang.Throwable -> La5
                                    java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La5
                                    r8.<init>()     // Catch: java.lang.Throwable -> La5
                                    java.lang.String r9 = "map: "
                                    r8.append(r9)     // Catch: java.lang.Throwable -> La5
                                    r8.append(r3)     // Catch: java.lang.Throwable -> La5
                                    java.lang.String r9 = "\nisCh: "
                                    r8.append(r9)     // Catch: java.lang.Throwable -> La5
                                    r8.append(r4)     // Catch: java.lang.Throwable -> La5
                                    java.lang.String r9 = ", isG: "
                                    r8.append(r9)     // Catch: java.lang.Throwable -> La5
                                    r8.append(r5)     // Catch: java.lang.Throwable -> La5
                                    java.lang.String r5 = ", isReg: "
                                    r8.append(r5)     // Catch: java.lang.Throwable -> La5
                                    r8.append(r6)     // Catch: java.lang.Throwable -> La5
                                    java.lang.String r5 = r8.toString()     // Catch: java.lang.Throwable -> La5
                                    java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La5
                                    r8.<init>()     // Catch: java.lang.Throwable -> La5
                                    java.lang.String r9 = ", udif:"
                                    r8.append(r9)     // Catch: java.lang.Throwable -> La5
                                    cn.fly.commons.a$1 r9 = cn.fly.commons.a.AnonymousClass1.this     // Catch: java.lang.Throwable -> La5
                                    cn.fly.commons.a r9 = cn.fly.commons.a.this     // Catch: java.lang.Throwable -> La5
                                    boolean r9 = cn.fly.commons.a.c(r9)     // Catch: java.lang.Throwable -> La5
                                    r8.append(r9)     // Catch: java.lang.Throwable -> La5
                                    java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> La5
                                    java.lang.Object[] r8 = new java.lang.Object[]{r8}     // Catch: java.lang.Throwable -> La5
                                    r7.d(r5, r8)     // Catch: java.lang.Throwable -> La5
                                    cn.fly.commons.a$1 r5 = cn.fly.commons.a.AnonymousClass1.this     // Catch: java.lang.Throwable -> La5
                                    cn.fly.commons.a r5 = cn.fly.commons.a.this     // Catch: java.lang.Throwable -> La5
                                    boolean r5 = cn.fly.commons.a.c(r5)     // Catch: java.lang.Throwable -> La5
                                    if (r5 == 0) goto Lae
                                    boolean r5 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> La5
                                    if (r5 == 0) goto La7
                                    java.lang.String r2 = cn.fly.commons.f.f1257a     // Catch: java.lang.Throwable -> La5
                                    goto La7
                                La5:
                                    r11 = move-exception
                                    goto Lc2
                                La7:
                                    cn.fly.commons.a$1 r5 = cn.fly.commons.a.AnonymousClass1.this     // Catch: java.lang.Throwable -> La5
                                    cn.fly.commons.a r5 = cn.fly.commons.a.this     // Catch: java.lang.Throwable -> La5
                                    cn.fly.commons.a.a(r5, r3, r2, r11)     // Catch: java.lang.Throwable -> La5
                                Lae:
                                    if (r4 != 0) goto Lb2
                                    if (r6 == 0) goto Lb9
                                Lb2:
                                    cn.fly.commons.a$1 r11 = cn.fly.commons.a.AnonymousClass1.this     // Catch: java.lang.Throwable -> La5
                                    cn.fly.commons.a r11 = cn.fly.commons.a.this     // Catch: java.lang.Throwable -> La5
                                    r11.a(r3)     // Catch: java.lang.Throwable -> La5
                                Lb9:
                                    monitor-exit(r1)     // Catch: java.lang.Throwable -> La5
                                    cn.fly.commons.a$1 r11 = cn.fly.commons.a.AnonymousClass1.this
                                    cn.fly.tools.utils.d r11 = r3
                                    r11.a(r0)
                                    return
                                Lc2:
                                    monitor-exit(r1)     // Catch: java.lang.Throwable -> La5
                                    throw r11     // Catch: java.lang.Throwable -> Lc4
                                Lc4:
                                    r11 = move-exception
                                    cn.fly.commons.a$1 r1 = cn.fly.commons.a.AnonymousClass1.this
                                    cn.fly.tools.utils.d r1 = r3
                                    r1.a(r0)
                                    throw r11
                                */
                                throw new UnsupportedOperationException("Method not decompiled: cn.fly.commons.a.AnonymousClass1.C00141.onResponse(cn.fly.tools.utils.DH$DHResponse):void");
                            }
                        });
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str, DH.DHResponse dHResponse) {
        try {
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
        }
        if (!cn.fly.commons.c.d()) {
            return null;
        }
        C0015a c2 = c();
        if (c2 != null && !c2.a(ae.b().b("key_request_duid_time", 0L)) && !ab.a().d()) {
            return null;
        }
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put(n.a("004hebg"), 1);
        hashMap.put(n.a("0052bdbibaMde"), DH.SyncMtd.getModelForFly());
        hashMap.put(n.a("0075cd^bagLbibhca"), DH.SyncMtd.getManufacturerForFly());
        hashMap.put("admt", dHResponse.getAdvertisingID());
        hashMap.put("oamt", cn.fly.tools.b.c.a(FlySDK.getContext()).d().ao());
        hashMap.put("btt", Long.valueOf(SystemClock.elapsedRealtime()));
        hashMap.put(n.a("004Hbhbabgba"), ab.a().e());
        hashMap.put("v", ab.a().b());
        hashMap.put(n.a("004h[bebgba"), ab.a().f());
        hashMap.put(n.a("0059babhbdbgba"), dHResponse.getDM());
        hashMap.put(n.a("008g>bi2hLbfbabhbddg"), ab.a().i());
        if (c2 == null) {
            hashMap.put(n.a("0046babebgba"), str);
            hashMap.put("genType", "common");
        } else {
            hashMap.put(n.a("0041babebgba"), c2.c());
            hashMap.put("gt", Long.valueOf(c2.d()));
            hashMap.put("genType", c2.e());
            hashMap.put("expTime", Long.valueOf(c2.f()));
            hashMap.put(n.a("0026chIh"), c2.g());
        }
        HashMap hashMap2 = (HashMap) new NetCommunicator(1024, "ceeef5035212dfe7c6a0acdc0ef35ce5b118aab916477037d7381f85c6b6176fcf57b1d1c3296af0bb1c483fe5e1eb0ce9eb2953b44e494ca60777a1b033cc07", "191737288d17e660c4b61440d5d14228a0bf9854499f9d68d8274db55d6d954489371ecf314f26bec236e58fac7fffa9b27bcf923e1229c4080d49f7758739e5bd6014383ed2a75ce1be9b0ab22f283c5c5e11216c5658ba444212b6270d629f2d615b8dfdec8545fb7d4f935b0cc10b6948ab4fc1cb1dd496a8f94b51e888dd").requestWithoutEncode(true, null, hashMap, j.a().a("dg") + "/v4/dgen", true);
        if (hashMap2 != null) {
            ae.b().a("key_request_duid_time", System.currentTimeMillis());
            String str2 = (String) hashMap2.get(n.a("004Pbhbabgba"));
            if (!TextUtils.isEmpty(str2)) {
                ab.a().a(str2);
            }
            C0015a a2 = C0015a.a(HashonHelper.fromHashMap(hashMap2));
            if (a2 != null) {
                b(a2);
                return a2.c();
            }
        }
        return null;
    }

    /* renamed from: cn.fly.commons.a$a, reason: collision with other inner class name */
    public static class C0015a {

        /* renamed from: a, reason: collision with root package name */
        private String f1138a;
        private long b;
        private String c;
        private long d;
        private String e;

        public C0015a(String str, long j, String str2, long j2, String str3) {
            this.f1138a = str;
            this.b = j;
            this.c = str2;
            this.d = j2;
            this.e = str3;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0086 A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:6:0x0007, B:9:0x001f, B:12:0x002a, B:14:0x0038, B:17:0x0041, B:19:0x0053, B:22:0x005c, B:24:0x0066, B:26:0x006a, B:27:0x007e, B:29:0x0086, B:31:0x008a, B:33:0x009f, B:36:0x0092, B:38:0x0096, B:40:0x0071, B:42:0x0075), top: B:5:0x0007 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static cn.fly.commons.a.C0015a a(java.lang.String r12) {
            /*
                boolean r0 = android.text.TextUtils.isEmpty(r12)
                r1 = 0
                if (r0 != 0) goto Lb0
                java.util.HashMap r12 = cn.fly.tools.utils.HashonHelper.fromJson(r12)     // Catch: java.lang.Throwable -> L26
                java.lang.String r0 = "004Ubabebgba"
                java.lang.String r0 = cn.fly.commons.n.a(r0)     // Catch: java.lang.Throwable -> L26
                java.lang.Object r0 = r12.get(r0)     // Catch: java.lang.Throwable -> L26
                java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L26
                boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L26
                java.lang.String r3 = "null"
                if (r2 != 0) goto L29
                boolean r2 = android.text.TextUtils.equals(r3, r0)     // Catch: java.lang.Throwable -> L26
                if (r2 != 0) goto L29
                goto L2a
            L26:
                r12 = move-exception
                goto La9
            L29:
                r0 = r1
            L2a:
                java.lang.String r2 = "genType"
                java.lang.Object r2 = r12.get(r2)     // Catch: java.lang.Throwable -> L26
                java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L26
                boolean r4 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L26
                if (r4 != 0) goto L40
                boolean r4 = android.text.TextUtils.equals(r3, r2)     // Catch: java.lang.Throwable -> L26
                if (r4 != 0) goto L40
                r6 = r2
                goto L41
            L40:
                r6 = r1
            L41:
                java.lang.String r2 = "002>chVh"
                java.lang.String r2 = cn.fly.commons.n.a(r2)     // Catch: java.lang.Throwable -> L26
                java.lang.Object r2 = r12.get(r2)     // Catch: java.lang.Throwable -> L26
                java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L26
                boolean r4 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L26
                if (r4 != 0) goto L5b
                boolean r3 = android.text.TextUtils.equals(r3, r2)     // Catch: java.lang.Throwable -> L26
                if (r3 != 0) goto L5b
                r9 = r2
                goto L5c
            L5b:
                r9 = r1
            L5c:
                java.lang.String r2 = "gt"
                java.lang.Object r2 = r12.get(r2)     // Catch: java.lang.Throwable -> L26
                r3 = 0
                if (r2 == 0) goto L7d
                boolean r5 = r2 instanceof java.lang.Long     // Catch: java.lang.Throwable -> L26
                if (r5 == 0) goto L71
                java.lang.Long r2 = (java.lang.Long) r2     // Catch: java.lang.Throwable -> L26
                long r7 = r2.longValue()     // Catch: java.lang.Throwable -> L26
                goto L7e
            L71:
                boolean r5 = r2 instanceof java.lang.Integer     // Catch: java.lang.Throwable -> L26
                if (r5 == 0) goto L7d
                java.lang.Integer r2 = (java.lang.Integer) r2     // Catch: java.lang.Throwable -> L26
                int r2 = r2.intValue()     // Catch: java.lang.Throwable -> L26
                long r7 = (long) r2     // Catch: java.lang.Throwable -> L26
                goto L7e
            L7d:
                r7 = r3
            L7e:
                java.lang.String r2 = "expTime"
                java.lang.Object r12 = r12.get(r2)     // Catch: java.lang.Throwable -> L26
                if (r12 == 0) goto L9e
                boolean r2 = r12 instanceof java.lang.Long     // Catch: java.lang.Throwable -> L26
                if (r2 == 0) goto L92
                java.lang.Long r12 = (java.lang.Long) r12     // Catch: java.lang.Throwable -> L26
                long r2 = r12.longValue()     // Catch: java.lang.Throwable -> L26
            L90:
                r10 = r2
                goto L9f
            L92:
                boolean r2 = r12 instanceof java.lang.Integer     // Catch: java.lang.Throwable -> L26
                if (r2 == 0) goto L9e
                java.lang.Integer r12 = (java.lang.Integer) r12     // Catch: java.lang.Throwable -> L26
                int r12 = r12.intValue()     // Catch: java.lang.Throwable -> L26
                long r2 = (long) r12     // Catch: java.lang.Throwable -> L26
                goto L90
            L9e:
                r10 = r3
            L9f:
                cn.fly.commons.a$a r12 = new cn.fly.commons.a$a     // Catch: java.lang.Throwable -> L26
                r2 = r12
                r3 = r0
                r4 = r7
                r7 = r10
                r2.<init>(r3, r4, r6, r7, r9)     // Catch: java.lang.Throwable -> L26
                return r12
            La9:
                cn.fly.tools.log.NLog r0 = cn.fly.tools.FlyLog.getInstance()
                r0.d(r12)
            Lb0:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.fly.commons.a.C0015a.a(java.lang.String):cn.fly.commons.a$a");
        }

        public HashMap<String, Object> b() {
            HashMap<String, Object> hashMap = new HashMap<>();
            hashMap.put(n.a("004+babebgba"), this.f1138a);
            hashMap.put("gt", Long.valueOf(this.b));
            hashMap.put("genType", this.c);
            hashMap.put("expTime", Long.valueOf(this.d));
            hashMap.put(n.a("002GchCh"), this.e);
            return hashMap;
        }

        public String c() {
            return this.f1138a;
        }

        public long d() {
            return this.b;
        }

        public String e() {
            return this.c;
        }

        public long f() {
            return this.d;
        }

        public String g() {
            return this.e;
        }

        public String a() {
            return HashonHelper.fromHashMap(b());
        }

        public boolean a(long j) {
            long j2 = this.d;
            return j2 == 0 || j + (j2 * 1000) <= System.currentTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(HashMap<String, Object> hashMap, FlyProduct flyProduct, DH.DHResponse dHResponse) {
        if (flyProduct == null) {
            flyProduct = new FlyProduct() { // from class: cn.fly.commons.Authorizer$2
                @Override // cn.fly.commons.FlyProduct
                public String getProductTag() {
                    return n.a("006Ocbeffafaefce");
                }

                @Override // cn.fly.commons.FlyProduct
                public int getSdkver() {
                    return FlySDK.SDK_VERSION_CODE;
                }
            };
        }
        boolean z = false;
        try {
            HashMap hashMap2 = (HashMap) hashMap.get(n.a("007bhh=ccDc-cdbi"));
            if (hashMap2 == null) {
                hashMap2 = new HashMap();
                hashMap.put(n.a("007bhh1cc>cZcdbi"), hashMap2);
                z = true;
            }
            HashMap hashMap3 = (HashMap) hashMap2.get(DH.SyncMtd.getPackageName());
            String str = hashMap3 != null ? (String) hashMap3.get(flyProduct.getProductTag()) : null;
            String a2 = q.a();
            if (str == null || !str.equals(a2)) {
                if (a(flyProduct, hashMap, dHResponse)) {
                    return true;
                }
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
        return z;
    }

    private boolean a(FlyProduct flyProduct, HashMap<String, Object> hashMap, DH.DHResponse dHResponse) throws Throwable {
        if (!cn.fly.commons.c.d()) {
            return false;
        }
        HashMap<String, Object> hashMap2 = new HashMap<>();
        hashMap2.put(n.a("007hWbhbibabeLag"), flyProduct.getProductTag());
        C0015a c2 = c();
        String c3 = c2 != null ? c2.c() : null;
        String valueOf = String.valueOf(DH.SyncMtd.getPackageName());
        hashMap2.put(n.a("006bhhLcfFdVca"), q.a());
        hashMap2.put(n.a("004Rbabebgba"), c3);
        hashMap2.put(n.a("006bhhh6cfch"), valueOf);
        hashMap2.put(n.a("006bhhObbZd+bh"), String.valueOf(DH.SyncMtd.getAppVersion()));
        hashMap2.put(n.a("006CdgbacfbbDd:bh"), String.valueOf(flyProduct.getSdkver()));
        hashMap2.put(n.a("007cdgGdebibhcf"), String.valueOf(dHResponse.getDetailNetworkTypeForStatic()));
        String str = j.a().a("dg") + n.a("006j[badgbgchJc");
        HashMap<String, String> hashMap3 = new HashMap<>();
        hashMap3.put(n.a("013)cidgYd<bhficcba1dcg?bgQgLca"), ad.e());
        hashMap3.put(n.a("004Abdbibgba"), dHResponse.getODH());
        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
        networkTimeOut.readTimout = 10000;
        networkTimeOut.connectionTimeout = 10000;
        HashMap fromJson = HashonHelper.fromJson(new NetworkHelper().httpPostNew(str, hashMap2, hashMap3, networkTimeOut));
        if (n.a("004g6bhbe(d").equals(String.valueOf(fromJson.get(n.a("004(bh_dUbe!h"))))) {
            this.f1133a = true;
        }
        if (!"200".equals(String.valueOf(fromJson.get(n.a("006Xdg,gbgJbedg"))))) {
            return false;
        }
        HashMap hashMap4 = (HashMap) hashMap.get(n.a("007bhh4cc*cUcdbi"));
        HashMap hashMap5 = (HashMap) hashMap4.get(valueOf);
        if (hashMap5 == null) {
            hashMap5 = new HashMap();
        }
        hashMap5.put(flyProduct.getProductTag(), q.a());
        hashMap4.put(valueOf, hashMap5);
        hashMap.put(n.a("007bhhIccFcUcdbi"), hashMap4);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(HashMap<String, Object> hashMap, String str, DH.DHResponse dHResponse) {
        try {
            if (cn.fly.commons.c.d()) {
                HashMap hashMap2 = (HashMap) hashMap.get(n.a("010*baOdCbbbgGad4ccAcZcdbi"));
                HashMap hashMap3 = new HashMap();
                hashMap3.put(n.a("005gYbicfFdc"), af.a().b());
                for (Map.Entry entry : hashMap2.entrySet()) {
                    hashMap3.put(entry.getKey(), entry.getValue());
                }
                try {
                    hashMap3.put(n.a("007abLbhbhbg9dSbh"), Integer.valueOf(Integer.parseInt(String.valueOf(hashMap3.get(n.a("007ab9bhbhbgJdUbh"))))));
                } catch (Throwable unused) {
                }
                hashMap3.put(n.a("004<babebgba"), str);
                HashMap<String, Long> memoryInfo = dHResponse.getMemoryInfo();
                HashMap<String, HashMap<String, Long>> sizeInfo = dHResponse.getSizeInfo();
                if (memoryInfo != null) {
                    hashMap3.put(n.a("003Gbh bGbd"), memoryInfo.get(n.a("005gGbi*gbe")));
                }
                if (sizeInfo != null) {
                    HashMap<String, Long> hashMap4 = sizeInfo.get(n.a("006TdgbaAabIbhba"));
                    if (hashMap4 != null) {
                        hashMap3.put(n.a("013QdgbaSabCbhbacjWg[bibhTbAch>d"), hashMap4.get(n.a("005gXbi:gbe")));
                    }
                    HashMap<String, Long> hashMap5 = sizeInfo.get(n.a("004Jba>bgb"));
                    if (hashMap5 != null) {
                        hashMap3.put(n.a("011Aba[bgb@cjEgQbibh@b!chLd"), hashMap5.get(n.a("005gNbi_gbe")));
                    }
                }
                try {
                    String str2 = (String) hashMap3.get("fsuud");
                    if (!TextUtils.isEmpty(str2)) {
                        hashMap3.put("fsuud", HashonHelper.fromJson(str2));
                    }
                } catch (Throwable unused2) {
                }
                hashMap3.put(n.a("006Tbhbibdccbdch"), dHResponse.getMIUIVersionForFly());
                String encodeToString = Base64.encodeToString(Data.AES128Encode(g(), HashonHelper.fromHashMap(hashMap3)), 2);
                HashMap<String, Object> hashMap6 = new HashMap<>();
                hashMap6.put("m", encodeToString);
                NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                networkTimeOut.readTimout = 30000;
                networkTimeOut.connectionTimeout = 30000;
                NetworkHelper networkHelper = new NetworkHelper();
                String str3 = j.a().a("dg") + n.a("006jVbabg_cJcdbi");
                HashMap<String, String> hashMap7 = new HashMap<>();
                hashMap7.put(n.a("013Ncidg%dQbhficcbaKdcg5bg+gQca"), ad.e());
                hashMap7.put(n.a("004%bdbibgba"), cn.fly.tools.b.c.a(FlySDK.getContext()).d().ap());
                if ("200".equals(String.valueOf(HashonHelper.fromJson(networkHelper.httpPostNew(str3, hashMap6, hashMap7, networkTimeOut)).get(n.a("006Hdg'gbgFbedg"))))) {
                    ae.b().a(ae.f1184a, System.currentTimeMillis());
                }
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }

    public void a(final HashMap<String, Object> hashMap) {
        if (hashMap != null) {
            synchronized (this.c) {
                v.a(v.a(v.c), new u() { // from class: cn.fly.commons.a.3
                    @Override // cn.fly.commons.u
                    public boolean a(FileLocker fileLocker) {
                        ResHelper.writeToFileNoCompress(a.this.h(), a.b(DH.SyncMtd.getModelForFly(), hashMap));
                        return false;
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(HashMap<String, Object> hashMap, DH.DHResponse dHResponse) {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        HashMap<String, Object> a2;
        boolean z4 = true;
        if (hashMap == null) {
            hashMap = new HashMap<>();
            z = true;
        } else {
            z = false;
        }
        HashMap hashMap2 = (HashMap) hashMap.get(n.a("010UbaOd-bbbg1ad_ccPc1cdbi"));
        if (hashMap2 == null) {
            hashMap2 = new HashMap();
            hashMap.put(n.a("010KbaSdRbbbgRadZcc>c>cdbi"), hashMap2);
            z = true;
        }
        Object obj = hashMap2.get("admt");
        String advertisingID = dHResponse.getAdvertisingID();
        if (advertisingID == null || advertisingID.equals(obj)) {
            z2 = false;
        } else {
            hashMap2.put("admt", advertisingID);
            z2 = true;
        }
        Object obj2 = hashMap2.get(n.a("004$bi4b5bgba"));
        String od = dHResponse.getOD();
        if ((obj2 != null || TextUtils.isEmpty(od)) && (obj2 == null || TextUtils.isEmpty(od) || String.valueOf(obj2).equals(od))) {
            i = 0;
            z3 = z2;
        } else {
            hashMap2.put(n.a("004>bi=bSbgba"), od);
            z3 = true;
            i = 1;
        }
        Object obj3 = hashMap2.get(n.a("004'bhbabgba"));
        String c2 = ab.a().c();
        if ((obj3 == null && !TextUtils.isEmpty(c2)) || (obj3 != null && !TextUtils.isEmpty(c2) && !String.valueOf(obj3).equals(c2))) {
            hashMap2.put(n.a("0043bhbabgba"), c2);
            i |= 2;
            z3 = true;
        }
        Object obj4 = hashMap2.get(n.a("005Bbabhbdbgba"));
        String dm = dHResponse.getDM();
        if ((obj4 == null && !TextUtils.isEmpty(dm)) || (obj4 != null && !TextUtils.isEmpty(dm) && !String.valueOf(obj4).equals(dm))) {
            hashMap2.put(n.a("0054babhbdbgba"), dm);
            i |= 4;
            z3 = true;
        }
        Object obj5 = hashMap2.get(n.a("004h'bebgba"));
        String f = ab.a().f();
        if ((obj5 == null && !TextUtils.isEmpty(f)) || (obj5 != null && !TextUtils.isEmpty(f) && !String.valueOf(obj5).equals(f))) {
            hashMap2.put(n.a("004hMbebgba"), f);
            i |= 8;
            z3 = true;
        }
        Object obj6 = hashMap2.get("v");
        String b2 = ab.a().b();
        if ((obj6 == null && !TextUtils.isEmpty(b2)) || (obj6 != null && !TextUtils.isEmpty(b2) && !String.valueOf(obj6).equals(b2))) {
            hashMap2.put("v", b2);
            z3 = true;
        }
        hashMap2.put("cid_modify", Integer.valueOf(i));
        if (z3) {
            z = true;
        }
        Object obj7 = hashMap2.get(n.a("005LbdbibaWde"));
        String modelForFly = DH.SyncMtd.getModelForFly();
        if (modelForFly != null && !modelForFly.equals(obj7)) {
            hashMap2.put(n.a("005Rbdbiba-de"), modelForFly);
            z = true;
        }
        Object obj8 = hashMap2.get(n.a("0076cdGbagIbibhca"));
        String manufacturerForFly = DH.SyncMtd.getManufacturerForFly();
        if (manufacturerForFly != null && !manufacturerForFly.equals(obj8)) {
            hashMap2.put(n.a("007Acd6bagQbibhca"), manufacturerForFly);
            z = true;
        }
        Object obj9 = hashMap2.get(n.a("007abPbhbhbgUd[bh"));
        String carrierStrict = dHResponse.getCarrierStrict(new int[0]);
        if (carrierStrict != null && !carrierStrict.equals(obj9)) {
            hashMap2.put(n.a("007ab2bhbhbgWdPbh"), carrierStrict);
            z = true;
        }
        Object obj10 = hashMap2.get(n.a("006:dgcadgbbZdWbh"));
        String oSVersionNameForFly = DH.SyncMtd.getOSVersionNameForFly();
        if (oSVersionNameForFly != null && !oSVersionNameForFly.equals(obj10)) {
            hashMap2.put(n.a("006%dgcadgbb.d9bh"), oSVersionNameForFly);
            z = true;
        }
        Object obj11 = hashMap2.get(n.a("002 cg)h"));
        boolean cx = dHResponse.cx();
        if (obj11 == null || !String.valueOf(cx ? 1 : 0).equals(String.valueOf(obj11))) {
            hashMap2.put(n.a("002IcgNh"), Integer.valueOf(cx ? 1 : 0));
            z = true;
        }
        Object obj12 = hashMap2.get(n.a("007FddbhUdb4cf[d*ba"));
        boolean isRooted = dHResponse.isRooted();
        hashMap2.put(n.a("0079ddbh>db*cf5d'ba"), Boolean.valueOf(isRooted));
        if ((obj12 == null && isRooted) || (obj12 != null && !String.valueOf(obj12).equals(String.valueOf(isRooted)))) {
            z = true;
        }
        String valueOf = String.valueOf(hashMap2.get("prelangmt"));
        String valueOf2 = String.valueOf(dHResponse.getInnerAppLanguage());
        if (!TextUtils.equals(valueOf, valueOf2)) {
            hashMap2.put("prelangmt", valueOf2);
            z = true;
        }
        Object obj13 = hashMap2.get("gramgendt");
        int grammaticalGender = dHResponse.getGrammaticalGender();
        if (obj13 == null || !TextUtils.equals(String.valueOf(obj13), String.valueOf(grammaticalGender))) {
            hashMap2.put("gramgendt", Integer.valueOf(grammaticalGender));
            z = true;
        }
        if (((Integer) cn.fly.commons.c.a("ndi", 0)).intValue() == 1) {
            String str = (String) hashMap2.get("fsuud");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("fbt", Long.valueOf(dHResponse.getLATime(0)));
            linkedHashMap.put("fwt", Long.valueOf(dHResponse.getLATime(1)));
            linkedHashMap.put("fls", Long.valueOf(dHResponse.getLATime(2)));
            linkedHashMap.put("fda", Long.valueOf(dHResponse.getLATime(3)));
            linkedHashMap.put("fsm", Long.valueOf(dHResponse.getLATime(4)));
            linkedHashMap.put("fus", Long.valueOf(dHResponse.getLATime(5)));
            linkedHashMap.put("fsf", Long.valueOf(dHResponse.getLATime(6)));
            String fromHashMap = HashonHelper.fromHashMap(linkedHashMap);
            if (!TextUtils.equals(str, fromHashMap)) {
                hashMap2.put("fsuud", fromHashMap);
                hashMap2.put(n.a("004hebg"), Integer.valueOf(DH.SyncMtd.getPlatformCode()));
                hashMap2.put(n.a("0103baSdSbbbg:ad?daca@hd"), dHResponse.getDeviceType());
                hashMap2.put(n.a("003hbOba"), Integer.valueOf(dHResponse.checkPad() ? 1 : 0));
                hashMap2.put(n.a("010@dgCa)bh+ddc9dgbgeb?d"), dHResponse.getScreenSize());
                a2 = cn.fly.commons.c.d.a(FlySDK.getContext());
                if (a2 != null && a2.size() > 0) {
                    hashMap2.putAll(a2);
                }
                return z4;
            }
        }
        z4 = z;
        hashMap2.put(n.a("004hebg"), Integer.valueOf(DH.SyncMtd.getPlatformCode()));
        hashMap2.put(n.a("0103baSdSbbbg:ad?daca@hd"), dHResponse.getDeviceType());
        hashMap2.put(n.a("003hbOba"), Integer.valueOf(dHResponse.checkPad() ? 1 : 0));
        hashMap2.put(n.a("010@dgCa)bh+ddc9dgbgeb?d"), dHResponse.getScreenSize());
        a2 = cn.fly.commons.c.d.a(FlySDK.getContext());
        if (a2 != null) {
            hashMap2.putAll(a2);
        }
        return z4;
    }

    private static HashMap<String, Object> a(String str, byte[] bArr) throws Throwable {
        return HashonHelper.fromJson(Data.AES128Decode(str, bArr));
    }
}
