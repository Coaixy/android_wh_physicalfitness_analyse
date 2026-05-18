package cn.fly.commons;

import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import androidx.exifinterface.media.ExifInterface;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.FileLocker;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ResHelper;
import cn.fly.tools.xcrash.ICrashCallback;
import cn.fly.tools.xcrash.XCrash;
import com.google.android.exoplayer2.ExoPlayer;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class c {
    public static long c;
    private static AtomicBoolean e = new AtomicBoolean(false);
    private static AtomicBoolean f = new AtomicBoolean(false);
    private static AtomicBoolean g = new AtomicBoolean(false);
    private static volatile HashMap<String, Object> h = null;
    private static ConcurrentHashMap<String, Object> i = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, Object> j = new ConcurrentHashMap<>();
    private static CountDownLatch k = new CountDownLatch(1);
    private static CountDownLatch l = new CountDownLatch(1);

    /* renamed from: a, reason: collision with root package name */
    public static volatile boolean f1192a = false;
    private static volatile boolean m = false;
    private static final AtomicBoolean n = new AtomicBoolean(false);
    private static volatile boolean o = false;
    private static AtomicInteger p = new AtomicInteger(2);
    private static volatile int q = -1;
    private static AtomicBoolean r = new AtomicBoolean(false);
    public static long b = 0;
    public static AtomicBoolean d = new AtomicBoolean(false);
    private static ConcurrentHashMap<b, Boolean> s = new ConcurrentHashMap<>();
    private static volatile boolean t = false;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static volatile AtomicBoolean f1205a = new AtomicBoolean(false);

        private a() {
        }

        private static void c() {
            new cn.fly.tools.utils.j("PY-CB") { // from class: cn.fly.commons.c.a.1
                @Override // cn.fly.tools.utils.j
                public void a() throws Throwable {
                    FlyLog.getInstance().d("b enter:" + Process.myPid() + ", lbms: " + c.m, new Object[0]);
                    if (!c.m) {
                        FlyLog.getInstance().d("b lk st: " + Process.myPid(), new Object[0]);
                        v.a(v.a(v.f), new u() { // from class: cn.fly.commons.c.a.1.1
                            @Override // cn.fly.commons.u
                            public boolean a(FileLocker fileLocker) {
                                boolean unused = c.m = true;
                                FlyLog.getInstance().d("b lk: " + Process.myPid() + ", proc st", new Object[0]);
                                a.d();
                                c.t();
                                FlyLog.getInstance().d("b lk: " + Process.myPid() + ", proc ed", new Object[0]);
                                return true;
                            }
                        });
                        return;
                    }
                    FlyLog.getInstance().d("b lked already: " + Process.myPid(), new Object[0]);
                    a.d();
                    c.t();
                }
            }.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void d() {
            w.a().b();
            if (c.c()) {
                FlyLog.getInstance().d("b db st", new Object[0]);
                f.a((FlyProduct) null);
                cn.fly.commons.a.d.a().b();
                new cn.fly.commons.b.a(FlySDK.getContext()).a();
            }
        }

        public void a() {
            if (((Integer) c.a("dm", 1)).intValue() != 1) {
                j.a().b();
            } else if (f1205a.compareAndSet(false, true)) {
                j.a().c();
            }
            if (!c.o) {
                c.A();
            }
            CountDownLatch d = cn.fly.tools.b.d.a(FlySDK.getContext()).d();
            if (d == null) {
                d = cn.fly.tools.b.d.a(FlySDK.getContext()).a();
            }
            try {
                long currentTimeMillis = System.currentTimeMillis();
                FlyLog.getInstance().d("ge dhs_w cdl: " + d, new Object[0]);
                d.await(3500L, TimeUnit.MILLISECONDS);
                FlyLog.getInstance().d("ge dhs_w end, dur: " + (System.currentTimeMillis() - currentTimeMillis), new Object[0]);
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
            c();
        }
    }

    public static abstract class b {
        public void a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void A() {
        if (aa.h() && n.compareAndSet(false, true)) {
            try {
                cn.fly.mgs.impl.b.a();
            } catch (Throwable unused) {
            }
            try {
                cn.fly.tcp.d.a();
            } catch (Throwable unused2) {
            }
        }
    }

    private static void B() {
        if (r.compareAndSet(false, true)) {
            try {
                int intValue = ((Integer) a("xerr", 1)).intValue();
                FlyLog.getInstance().d("[NCRASH] meta " + x.k + " nsw " + intValue, new Object[0]);
                if (x.k && intValue == 1) {
                    String str = FlySDK.getContext().getFilesDir() + o.a("001l") + "fvv/fly_tombstones";
                    ResHelper.checkAndCreateDir(str);
                    String D = cn.fly.tools.b.c.a(FlySDK.getContext()).d().D();
                    if (TextUtils.isEmpty(D) || !D.contains("arm64-v8a")) {
                        return;
                    }
                    int init = XCrash.init(FlySDK.getContext(), new XCrash.a().a(FlySDK.SDK_VERSION_NAME).a(true).d(10).h(4).b(true).i(1).a(new ICrashCallback() { // from class: cn.fly.commons.c.10
                        @Override // cn.fly.tools.xcrash.ICrashCallback
                        public void onCrash(String str2, String str3) throws Exception {
                            FlyLog.getInstance().d("[ncrash] onCra " + str2 + " emergency " + str3, new Object[0]);
                            String fromHashMap = HashonHelper.fromHashMap(new HashMap(cn.fly.tools.xcrash.d.a(str2, str3)));
                            cn.fly.tools.utils.h.a(FlySDK.getContext()).a("ncat", System.currentTimeMillis());
                            cn.fly.tools.utils.h.a(FlySDK.getContext()).a();
                            FlyLog.getInstance().crash(4, fromHashMap);
                            cn.fly.tools.xcrash.c.a(str2);
                        }
                    }).f(1).e(1).g(5).b(str).b(1).c(128).a(1000));
                    FlyLog.getInstance().d("[ncrash] init " + init, new Object[0]);
                }
            } catch (Throwable th) {
                FlyLog.getInstance().d("[NCRASH] init error " + th, new Object[0]);
            }
        }
    }

    public static boolean e() {
        return d();
    }

    public static ConcurrentHashMap<String, Object> f() {
        return i;
    }

    public static ConcurrentHashMap<String, Object> g() {
        return j;
    }

    public static ArrayList<String> h() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(o.a("004Eeleleefl"));
        arrayList.add(o.a("005Afjeleleefl"));
        arrayList.add(o.a("005gf[dd*fg"));
        arrayList.add(o.a("009(efdj!fNdedgRfecGec"));
        arrayList.add(o.a("0105dhdhdhLcCdgdjeddkLee"));
        return (ArrayList) a(o.a("0045fgdifi c"), arrayList);
    }

    public static void i() {
        if (b()) {
            t = true;
            b(false);
        }
    }

    public static void j() {
        o = true;
    }

    private static void s() {
        if (q == -1) {
            HashMap fromJson = HashonHelper.fromJson(ae.b().d());
            if (d((HashMap<String, Object>) fromJson)) {
                ae.b().f();
                fromJson = null;
            }
            if (fromJson == null || fromJson.isEmpty()) {
                q = 1;
                return;
            }
            q = 0;
            if (b((HashMap<String, Object>) fromJson)) {
                a((HashMap<String, Object>) fromJson, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void t() {
        FlyLog.getInstance().d("b ob st", new Object[0]);
        if (!b() || !c()) {
            if (t || aa.b()) {
                x();
            }
            w();
            return;
        }
        final String str = (String) a(o.a("003Jef0ec"), (Object) null);
        if (TextUtils.isEmpty(str)) {
            if (t || aa.b()) {
                x();
            }
            w();
        } else if (t || e.compareAndSet(false, true)) {
            new cn.fly.tools.utils.j("DY") { // from class: cn.fly.commons.c.4
                @Override // cn.fly.tools.utils.j
                public void a() {
                    v.a(v.a(v.d), false, new u() { // from class: cn.fly.commons.c.4.1
                        @Override // cn.fly.commons.u
                        public boolean a(FileLocker fileLocker) {
                            synchronized (c.i) {
                                c.g(str);
                            }
                            return false;
                        }
                    });
                }
            }.start();
        }
        if (!b() || !c()) {
            y();
            u();
            return;
        }
        final String str2 = (String) a("sbr", (Object) null);
        if (TextUtils.isEmpty(str2)) {
            u();
            y();
        } else if (t || f.compareAndSet(false, true)) {
            new cn.fly.tools.utils.j("DS") { // from class: cn.fly.commons.c.5
                @Override // cn.fly.tools.utils.j
                public void a() {
                    v.a(v.a(v.e), false, new u() { // from class: cn.fly.commons.c.5.1
                        @Override // cn.fly.commons.u
                        public boolean a(FileLocker fileLocker) {
                            synchronized (c.j) {
                                c.h(str2);
                            }
                            return false;
                        }
                    });
                }
            }.start();
        }
    }

    private static void u() {
        a(o.a("003:fiff?g"), o.a("007Ndldjfi<g+ffdj_c"));
    }

    private static void v() {
        new cn.fly.tools.utils.j("PY-NBNG") { // from class: cn.fly.commons.c.6
            @Override // cn.fly.tools.utils.j
            public void a() throws Throwable {
                FlyLog.getInstance().d("b enter:" + Process.myPid() + ", lbms: " + c.m, new Object[0]);
                if (c.m) {
                    FlyLog.getInstance().d("b lked already: " + Process.myPid(), new Object[0]);
                    c.t();
                    return;
                }
                FlyLog.getInstance().d("b lk st: " + Process.myPid(), new Object[0]);
                v.a(v.a(v.f), new u() { // from class: cn.fly.commons.c.6.1
                    @Override // cn.fly.commons.u
                    public boolean a(FileLocker fileLocker) {
                        boolean unused = c.m = true;
                        FlyLog.getInstance().d("b lk: " + Process.myPid() + ", proc st", new Object[0]);
                        c.t();
                        FlyLog.getInstance().d("b lk: " + Process.myPid() + ", proc ed", new Object[0]);
                        return true;
                    }
                });
            }
        }.start();
    }

    private static void w() {
        a(o.a("003Qfi.cc"), o.a("009)hcdkff9lOdldfdf_cc"), o.a("016'hcdkff_lc]dkdfdf$lOdcfffi0l<dfdc+c"), o.a("005!hcdgflSg@dd"), o.a("012Idleh=iPhfhhhdikhehiikfhhd"));
    }

    private static void x() {
        Object obj = v.j;
        synchronized (obj) {
            i.a().a(10);
            obj.notifyAll();
        }
    }

    private static void y() {
        Object obj = v.k;
        synchronized (obj) {
            obj.notifyAll();
        }
    }

    private static void z() {
        cn.fly.tools.utils.g.a().a(o.a("004CdkOdWdidc"), (Integer) 1);
        cn.fly.tools.utils.g.a().a(o.a("003dgg"), (Integer) 1);
        cn.fly.tools.utils.g.a().a(o.a("003g]dkSc"), (Integer) 1);
        cn.fly.tools.utils.g.a().a(o.a("0022fgdi"), (Integer) 1);
        cn.fly.tools.utils.g.a().a(o.a("0020fffi"), (Integer) 1);
    }

    public static <T> T c(String str, T t2) {
        return (T) a(h, str, t2);
    }

    public static <T> T d(String str, T t2) {
        return (T) a((HashMap<String, Object>) HashonHelper.fromJson(ae.b().d()), str, t2);
    }

    private static boolean e(String str) {
        List list = (List) a(o.a("002cg"), (Object) null);
        return (list == null || list.size() == 0 || !list.contains(str)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static cn.fly.tools.utils.i f(final String str) {
        return new cn.fly.tools.utils.i() { // from class: cn.fly.commons.c.7
            @Override // cn.fly.tools.utils.i
            public void a() {
                cn.fly.tools.c.a.b.set(Boolean.TRUE);
                if (!TextUtils.isEmpty("M-")) {
                    Thread.currentThread().setName("M-" + str);
                }
                c.b(new cn.fly.tools.utils.d<HashMap<String, Object>>() { // from class: cn.fly.commons.c.7.1
                    @Override // cn.fly.tools.utils.d
                    public void a(HashMap<String, Object> hashMap) {
                        try {
                            c.c(hashMap);
                            if (hashMap == null) {
                                cn.fly.commons.a.l.a().c(300000L, c.f(str));
                            }
                        } finally {
                            c.g.set(false);
                        }
                    }
                });
                cn.fly.tools.c.a.b.set(Boolean.FALSE);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r13v17, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r13v24, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r5v17, types: [cn.fly.tools.network.NetworkHelper] */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v7, types: [cn.fly.commons.c$9, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v7, types: [cn.fly.tools.network.NetworkHelper] */
    public static void g(String str) {
        String b2;
        File file;
        File file2 = null;
        try {
            i.a().a(0);
            b2 = C1257r.b(str);
            file = new File(FlySDK.getContext().getFilesDir(), o.a("003:fi=cc"));
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (!k.a().b()) {
                i.a().a(18);
                w();
                return;
            }
            if (TextUtils.isEmpty(b2)) {
                i.a().a(1);
                return;
            }
            try {
                if (!d()) {
                    x();
                    return;
                }
                i.a().a(2);
                HashMap hashMap = (HashMap) new NetCommunicator(1024, "9e87e8d4b8f52f2916d0fb4342aa6b54a81a05666d0bdb23cc5ebf3a07440bc3976adff1ce11c64ddcdbfc017920648217196d51e3165e780e58b5460c525ee9", "13bda4b87eb42ab9e64e6b4f3d17cf8005a4ae94af37bc9fd76ebd91a828f017c81bd63cbe2924e361e20003b9e5f47cdac1f5fba5fca05730a32c5c65869590287207e79a604a2aac429e55f0d35c211367bd226dd5e57df7810f036071854aa1061a0f34b418b9178895a531107c652a428cfa6ecfa65333580ae7e0edf0e1").requestSynchronized(q.e(), b2, false);
                i.a().a(3);
                String str2 = (String) hashMap.get(o.a("002,efIg"));
                String str3 = (String) hashMap.get("m");
                Boolean bool = (Boolean) hashMap.get(o.a("002d_fi"));
                boolean booleanValue = bool != null ? bool.booleanValue() : false;
                String str4 = (String) hashMap.get(o.a("002dNeh"));
                String str5 = (String) hashMap.get("cn");
                String str6 = (String) hashMap.get("fn");
                if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str4)) {
                    synchronized (v.j) {
                        try {
                            i.clear();
                            i.put("h", str3);
                            i.put("k", str4);
                            i.put("cn", str5);
                            i.put("fn", str6);
                            String checkHttpRequestUrl = NetCommunicator.checkHttpRequestUrl(str2);
                            if (booleanValue) {
                                i.a().a(5);
                                File file3 = new File(file, o.a("008c!dkMeIefdlfiXcc"));
                                if (file3.exists()) {
                                    if (!str3.equals(Data.MD5(file3))) {
                                    }
                                }
                                i.a().a(6);
                                ResHelper.deleteFileAndFolder(file);
                                file.mkdirs();
                                try {
                                    ?? fileOutputStream = new FileOutputStream(file3);
                                    try {
                                        new NetworkHelper().download(checkHttpRequestUrl, fileOutputStream, null);
                                        i.a().a(7);
                                        C1257r.a((Closeable[]) new Closeable[]{fileOutputStream});
                                    } catch (Throwable th2) {
                                        th = th2;
                                        file2 = fileOutputStream;
                                        C1257r.a((Closeable[]) new Closeable[]{file2});
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            } else {
                                i.a().a(8);
                                ResHelper.deleteFileAndFolder(file);
                                final byte[][] bArr = new byte[1][];
                                final int[] iArr = new int[1];
                                try {
                                    ?? r7 = new ByteArrayOutputStream() { // from class: cn.fly.commons.c.9
                                        @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                                        public void close() throws IOException {
                                            super.close();
                                            bArr[0] = ((ByteArrayOutputStream) this).buf;
                                            iArr[0] = ((ByteArrayOutputStream) this).count;
                                        }
                                    };
                                    try {
                                        new NetworkHelper().download(checkHttpRequestUrl, r7, null);
                                        i.a().a(9);
                                        C1257r.a((Closeable[]) new Closeable[]{r7});
                                        i.put("b", bArr[0]);
                                        i.put("s", Integer.valueOf(iArr[0]));
                                    } catch (Throwable th4) {
                                        th = th4;
                                        file2 = r7;
                                        C1257r.a((Closeable[]) new Closeable[]{file2});
                                        throw th;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            }
                        } finally {
                        }
                    }
                    x();
                }
                i.a().a(4);
                ResHelper.deleteFileAndFolder(file);
                x();
            } catch (Throwable th6) {
                x();
                throw th6;
            }
        } catch (Throwable th7) {
            th = th7;
            file2 = file;
            ResHelper.deleteFileAndFolder(file2);
            i.a().a(2, th);
        }
    }

    public static <T> T b(String str, T t2) {
        if (TextUtils.isEmpty(str)) {
            return t2;
        }
        if (h != null) {
            return (T) c(str, t2);
        }
        return (T) d(str, t2);
    }

    public static boolean c() {
        return ((Integer) a(o.a("004cYdk=ee"), 0)).intValue() == 1;
    }

    public static boolean d() {
        return ((Integer) a(o.a("002e-dj"), 0)).intValue() == 1 || aa.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0087, code lost:
    
        if (r5.size() > 0) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.util.concurrent.CountDownLatch e(java.util.HashMap<java.lang.String, java.lang.Object> r9) {
        /*
            java.lang.String r0 = "0026fifi"
            java.lang.String r0 = cn.fly.commons.o.a(r0)
            java.lang.Object r0 = r9.get(r0)
            r1 = 0
            java.lang.Object r0 = cn.fly.tools.utils.ResHelper.forceCast(r0, r1)
            java.lang.String r0 = (java.lang.String) r0
            android.content.Context r1 = cn.fly.FlySDK.getContext()
            cn.fly.tools.b.d r1 = cn.fly.tools.b.d.a(r1)
            java.util.concurrent.CountDownLatch r0 = r1.a(r0)
            java.lang.String r1 = "002fNdf"
            java.lang.String r1 = cn.fly.commons.o.a(r1)     // Catch: java.lang.Throwable -> L77
            java.lang.Object r1 = r9.get(r1)     // Catch: java.lang.Throwable -> L77
            java.util.HashMap r1 = (java.util.HashMap) r1     // Catch: java.lang.Throwable -> L77
            java.lang.String r2 = "002cUdc"
            java.lang.String r2 = cn.fly.commons.o.a(r2)     // Catch: java.lang.Throwable -> L77
            java.lang.Object r2 = r9.get(r2)     // Catch: java.lang.Throwable -> L77
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L77
            java.lang.String r3 = "006Ihehehfhfhfhf"
            java.lang.String r3 = cn.fly.commons.o.a(r3)     // Catch: java.lang.Throwable -> L77
            java.lang.Object r2 = cn.fly.tools.utils.ResHelper.forceCast(r2, r3)     // Catch: java.lang.Throwable -> L77
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L77
            java.lang.String r3 = "002MejGj"
            java.lang.String r3 = cn.fly.commons.o.a(r3)     // Catch: java.lang.Throwable -> L77
            java.lang.Object r3 = r9.get(r3)     // Catch: java.lang.Throwable -> L77
            r8 = r3
            java.util.HashMap r8 = (java.util.HashMap) r8     // Catch: java.lang.Throwable -> L77
            java.lang.String r3 = "004FejLjcZdc"
            java.lang.String r3 = cn.fly.commons.o.a(r3)     // Catch: java.lang.Throwable -> L77
            java.lang.Object r3 = r9.get(r3)     // Catch: java.lang.Throwable -> L77
            r5 = r3
            java.util.HashMap r5 = (java.util.HashMap) r5     // Catch: java.lang.Throwable -> L77
            java.lang.String r3 = "004;ej]fCdk5i"
            java.lang.String r3 = cn.fly.commons.o.a(r3)     // Catch: java.lang.Throwable -> L77
            java.lang.Object r3 = r9.get(r3)     // Catch: java.lang.Throwable -> L77
            r6 = r3
            java.lang.Integer r6 = (java.lang.Integer) r6     // Catch: java.lang.Throwable -> L77
            if (r1 == 0) goto L79
            int r3 = r1.size()     // Catch: java.lang.Throwable -> L77
            if (r3 <= 0) goto L79
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L77
            if (r2 == 0) goto L89
            goto L79
        L77:
            r9 = move-exception
            goto Lc9
        L79:
            if (r8 == 0) goto L97
            int r2 = r8.size()     // Catch: java.lang.Throwable -> L77
            if (r2 <= 0) goto L97
            if (r5 == 0) goto L97
            int r2 = r5.size()     // Catch: java.lang.Throwable -> L77
            if (r2 <= 0) goto L97
        L89:
            r2 = r9
            r3 = r1
            r4 = r8
            r7 = r0
            a(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L77
            cn.fly.commons.k r2 = cn.fly.commons.k.a()     // Catch: java.lang.Throwable -> L77
            r2.a(r9, r1, r8)     // Catch: java.lang.Throwable -> L77
        L97:
            java.lang.String r1 = "002>ejPj"
            java.lang.String r1 = cn.fly.commons.o.a(r1)     // Catch: java.lang.Throwable -> L77
            r9.remove(r1)     // Catch: java.lang.Throwable -> L77
            java.lang.String r1 = "002f,df"
            java.lang.String r1 = cn.fly.commons.o.a(r1)     // Catch: java.lang.Throwable -> L77
            r9.remove(r1)     // Catch: java.lang.Throwable -> L77
            java.lang.String r1 = "010;dcMf+dddi>cfRfcdidf^f"
            java.lang.String r1 = cn.fly.commons.o.a(r1)     // Catch: java.lang.Throwable -> L77
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L77
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L77
            r9.put(r1, r2)     // Catch: java.lang.Throwable -> L77
            cn.fly.commons.ae r1 = cn.fly.commons.ae.b()     // Catch: java.lang.Throwable -> L77
            java.lang.String r9 = cn.fly.tools.utils.HashonHelper.fromHashMap(r9)     // Catch: java.lang.Throwable -> L77
            r1.c(r9)     // Catch: java.lang.Throwable -> L77
            z()     // Catch: java.lang.Throwable -> L77
            goto Ld0
        Lc9:
            cn.fly.tools.log.NLog r1 = cn.fly.tools.FlyLog.getInstance()
            r1.d(r9)
        Ld0:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.commons.c.e(java.util.HashMap):java.util.concurrent.CountDownLatch");
    }

    public static void a(final CountDownLatch countDownLatch) {
        s();
        B();
        new cn.fly.tools.utils.j("PY-C") { // from class: cn.fly.commons.c.1
            @Override // cn.fly.tools.utils.j
            public void a() {
                cn.fly.tools.c.a.b.set(Boolean.TRUE);
                FlyLog.getInstance().d("g lk st: " + Process.myPid(), new Object[0]);
                boolean a2 = v.a(v.a(v.g), new u() { // from class: cn.fly.commons.c.1.1
                    @Override // cn.fly.commons.u
                    public boolean a(FileLocker fileLocker) {
                        FlyLog.getInstance().d("g lk pd: " + Process.myPid() + ", proc st", new Object[0]);
                        long currentTimeMillis = System.currentTimeMillis();
                        ae.u();
                        c.c(countDownLatch);
                        FlyLog.getInstance().d("g lk pd: " + Process.myPid() + ", proc ed, dur: " + (System.currentTimeMillis() - currentTimeMillis) + ", release: y", new Object[0]);
                        return false;
                    }
                });
                FlyLog.getInstance().d("g lk res: " + a2 + Process.myPid(), new Object[0]);
                cn.fly.tools.c.a.b.set(Boolean.FALSE);
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(CountDownLatch countDownLatch) {
        if (b()) {
            a(new b() { // from class: cn.fly.commons.c.3
                @Override // cn.fly.commons.c.b
                public void a() {
                    new a().a();
                }
            }, true);
            if (q == 1) {
                FlyLog.getInstance().d("g ch: n", new Object[0]);
                b(false);
                return;
            }
            FlyLog.getInstance().d("g ch: y", new Object[0]);
            boolean z = System.currentTimeMillis() - ae.b().b(ae.m, 0L) < ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
            FlyLog.getInstance().d("g ch fre: " + z, new Object[0]);
            if (z) {
                if (countDownLatch != null) {
                    try {
                        long currentTimeMillis = System.currentTimeMillis();
                        FlyLog.getInstance().d("g dhs_w cdl: " + countDownLatch, new Object[0]);
                        countDownLatch.await(3500L, TimeUnit.MILLISECONDS);
                        FlyLog.getInstance().d("g dhs_w end, dur: " + (System.currentTimeMillis() - currentTimeMillis), new Object[0]);
                    } catch (Throwable th) {
                        FlyLog.getInstance().d(th);
                    }
                }
                v();
                return;
            }
            b(true);
        }
    }

    private static boolean d(HashMap<String, Object> hashMap) {
        if (hashMap != null) {
            long longValue = ((Long) ResHelper.forceCast(hashMap.get(o.a("010Fdc.f+dddi^cf'fcdidf,f")), 0L)).longValue();
            long intValue = ((Integer) ResHelper.forceCast(hashMap.get(o.a("0042djej'c;ef")), 86400)).intValue() * 1000;
            if (longValue != 0) {
                if (intValue > 0) {
                    return System.currentTimeMillis() - longValue >= intValue;
                }
                if (intValue == 0) {
                    return System.currentTimeMillis() - longValue >= 86400000;
                }
                return !C1257r.a(System.currentTimeMillis(), longValue);
            }
        }
        return false;
    }

    private static boolean b(HashMap<String, Object> hashMap) {
        return hashMap == null || ((Integer) ResHelper.forceCast(hashMap.get(o.a("002iDdk")), 0)).intValue() == 0;
    }

    public static boolean b() {
        return ((Integer) a(o.a("002iKdk"), 0)).intValue() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void h(String str) {
        Throwable th;
        File file;
        String b2;
        try {
            b2 = C1257r.b(str);
            file = new File(FlySDK.getContext().getFilesDir(), o.a("003Bfiff$g"));
        } catch (Throwable th2) {
            th = th2;
            file = null;
        }
        try {
            File file2 = new File(FlySDK.getContext().getFilesDir(), o.a("007Jdldjfi7gIffdjBc"));
            if (!k.a().b()) {
                ResHelper.deleteFileAndFolder(file);
                ResHelper.deleteFileAndFolder(file2);
            } else if (TextUtils.isEmpty(b2)) {
                ResHelper.deleteFileAndFolder(file);
            } else if (d()) {
                HashMap<String, Object> e2 = q.e();
                e2.put(o.a("0074dd'f^djfididkJe"), String.valueOf(cn.fly.commons.cc.a.a()));
                ArrayList arrayList = (ArrayList) ((HashMap) new NetCommunicator(1024, "9e87e8d4b8f52f2916d0fb4342aa6b54a81a05666d0bdb23cc5ebf3a07440bc3976adff1ce11c64ddcdbfc017920648217196d51e3165e780e58b5460c525ee9", "13bda4b87eb42ab9e64e6b4f3d17cf8005a4ae94af37bc9fd76ebd91a828f017c81bd63cbe2924e361e20003b9e5f47cdac1f5fba5fca05730a32c5c65869590287207e79a604a2aac429e55f0d35c211367bd226dd5e57df7810f036071854aa1061a0f34b418b9178895a531107c652a428cfa6ecfa65333580ae7e0edf0e1").requestWithoutEncode(false, NetCommunicator.getCommonDefaultHeaders(), e2, b2, true)).get(o.a("004g.difiEi"));
                if (arrayList != null && !arrayList.isEmpty()) {
                    synchronized (v.k) {
                        j.clear();
                        j.put(o.a("002gi"), arrayList);
                    }
                }
                ResHelper.deleteFileAndFolder(file);
                ResHelper.deleteFileAndFolder(file2);
            }
        } catch (Throwable th3) {
            th = th3;
            try {
                h.a().a(9, -1, th, "-1");
                ResHelper.deleteFileAndFolder(file);
            } finally {
                y();
            }
        }
    }

    public static boolean a() {
        return d.get();
    }

    public static <T> T a(String str, T t2) {
        if (TextUtils.isEmpty(str) || h == null || !CSCenter.getInstance().isConfigEnable()) {
            return t2;
        }
        if (d(h)) {
            h.clear();
            h = new HashMap<>();
            b(true);
        }
        return (T) ResHelper.forceCast(h.get(str), t2);
    }

    private static void b(boolean z) {
        if (g.compareAndSet(false, true)) {
            String format = String.format(o.a("005?edgchkjkfi"), z ? "A" : ExifInterface.LATITUDE_SOUTH);
            if (z) {
                ac.f1180a.execute(f(format));
            } else {
                f(format).run();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(final cn.fly.tools.utils.d<HashMap<String, Object>> dVar) {
        cn.fly.tools.c.a.b.set(Boolean.TRUE);
        DH.requester(FlySDK.getContext()).getDetailNetworkTypeForStatic().getODH().request(new DH.DHResponder() { // from class: cn.fly.commons.c.8
            @Override // cn.fly.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                cn.fly.tools.c.a.b.set(Boolean.TRUE);
                try {
                    HashMap b2 = c.b(dHResponse);
                    while (c.p.get() > 0 && (b2 == null || b2.isEmpty())) {
                        try {
                            Thread.sleep(30000L);
                        } catch (Throwable th) {
                            FlyLog.getInstance().d(th);
                        }
                        b2 = c.b(dHResponse);
                        if (b2 == null || b2.isEmpty()) {
                            c.p.getAndDecrement();
                        }
                    }
                    cn.fly.tools.utils.d.this.a(b2);
                } catch (Throwable th2) {
                    FlyLog.getInstance().d(th2);
                    cn.fly.tools.utils.d.this.a(null);
                }
            }
        });
    }

    private static <T> T a(HashMap<String, Object> hashMap, String str, T t2) {
        return (hashMap == null || TextUtils.isEmpty(str) || d(hashMap) || !b(hashMap)) ? t2 : (T) ResHelper.forceCast(hashMap.get(str), t2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static HashMap<String, Object> b(DH.DHResponse dHResponse) {
        try {
            String packageName = DH.SyncMtd.getPackageName();
            String a2 = q.a();
            HashMap<String, String> hashMap = new HashMap<>();
            hashMap.put(o.a("003*eh@fMec"), a2);
            hashMap.put(o.a("013%ekfiOf-djhkeedc<feiAdi+iHec"), ad.h());
            hashMap.put(o.a("004Fdfdkdidc"), dHResponse.getODH());
            HashMap<String, Object> a3 = q.a(dHResponse.getDetailNetworkTypeForStatic());
            a3.put(o.a("002i'fi"), String.valueOf(System.currentTimeMillis()));
            int i2 = 1;
            a3.put("nbs", 1);
            int privacyGrantedStatus = FlySDK.getPrivacyGrantedStatus();
            if (privacyGrantedStatus != -1) {
                a3.put(o.a("009Bdififdejdj'ffAglHj"), String.valueOf(privacyGrantedStatus == 1));
            }
            String a4 = o.a("002Jddhh");
            if (!FlySDK.checkV6()) {
                i2 = -1;
            }
            a3.put(a4, String.valueOf(i2));
            a3.put("ait", Long.valueOf(z.a().d()));
            if (ad.d() == 2) {
                FlyLog.getInstance().d("g*f chk PU5H: Nw, psrd", new Object[0]);
                String t2 = ae.b().t();
                if (!TextUtils.isEmpty(t2)) {
                    a3.put("psid", t2);
                }
            } else {
                FlyLog.getInstance().d("g*f chk PU5H: No/Od, psid", new Object[0]);
                String b2 = f.b();
                if (!TextUtils.isEmpty(b2)) {
                    a3.put("psid", b2 + packageName);
                }
            }
            String httpGet = new NetworkHelper().httpGet(j.a().a("gcfg") + "/v6/gcf", a3, hashMap);
            HashMap fromJson = HashonHelper.fromJson(httpGet);
            if (fromJson.isEmpty()) {
                return null;
            }
            if ("200".equals(String.valueOf(fromJson.get(o.a("006 fiDidi]dgfi"))))) {
                b = ((Long) fromJson.get(o.a("009iGdidf(f_fi[idGdfPj"))).longValue();
                c = SystemClock.elapsedRealtime();
                byte[] rawMD5 = Data.rawMD5((a2 + ":" + packageName + ":" + b).getBytes(com.igexin.push.g.s.b));
                String str = (String) ResHelper.forceCast(fromJson.get(o.a("002?fiRc")));
                if (str != null) {
                    String str2 = new String(Data.AES128Decode(rawMD5, Base64.decode(str, 2)), com.igexin.push.g.s.b);
                    FlyLog.getInstance().d("sw: " + str2, new Object[0]);
                    HashMap<String, Object> fromJson2 = HashonHelper.fromJson(str2);
                    if (!fromJson2.isEmpty()) {
                        fromJson2.put(o.a("010DdcWf1dddiIcfHfcdidfYf"), Long.valueOf(System.currentTimeMillis()));
                        ae.b().d(HashonHelper.fromHashMap(fromJson2));
                        return fromJson2;
                    }
                    throw new Throwable("RS is illegal: " + httpGet);
                }
                throw new Throwable("RS is illegal: " + httpGet);
            }
            throw new Throwable("RS is illegal: " + httpGet);
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040 A[Catch: all -> 0x000f, TryCatch #0 {all -> 0x000f, blocks: (B:2:0x0000, B:4:0x0006, B:7:0x002c, B:9:0x0032, B:13:0x0040, B:14:0x0048, B:18:0x0011, B:22:0x001f, B:23:0x0027), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0048 A[Catch: all -> 0x000f, TRY_LEAVE, TryCatch #0 {all -> 0x000f, blocks: (B:2:0x0000, B:4:0x0006, B:7:0x002c, B:9:0x0032, B:13:0x0040, B:14:0x0048, B:18:0x0011, B:22:0x001f, B:23:0x0027), top: B:1:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T> T a(java.lang.String r5, T r6, long r7) {
        /*
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = cn.fly.commons.c.h     // Catch: java.lang.Throwable -> Lf
            r1 = 0
            if (r0 == 0) goto L11
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = cn.fly.commons.c.h     // Catch: java.lang.Throwable -> Lf
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> Lf
            if (r0 == 0) goto L2c
            goto L11
        Lf:
            r7 = move-exception
            goto L4e
        L11:
            java.util.concurrent.CountDownLatch r0 = cn.fly.commons.c.k     // Catch: java.lang.Throwable -> Lf
            long r3 = r0.getCount()     // Catch: java.lang.Throwable -> Lf
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L2c
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 <= 0) goto L27
            java.util.concurrent.CountDownLatch r0 = cn.fly.commons.c.k     // Catch: java.lang.Throwable -> Lf
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> Lf
            r0.await(r7, r3)     // Catch: java.lang.Throwable -> Lf
            goto L2c
        L27:
            java.util.concurrent.CountDownLatch r0 = cn.fly.commons.c.k     // Catch: java.lang.Throwable -> Lf
            r0.await()     // Catch: java.lang.Throwable -> Lf
        L2c:
            boolean r0 = e(r5)     // Catch: java.lang.Throwable -> Lf
            if (r0 != 0) goto L55
            java.util.concurrent.CountDownLatch r0 = cn.fly.commons.c.l     // Catch: java.lang.Throwable -> Lf
            long r3 = r0.getCount()     // Catch: java.lang.Throwable -> Lf
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L55
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 <= 0) goto L48
            java.util.concurrent.CountDownLatch r0 = cn.fly.commons.c.l     // Catch: java.lang.Throwable -> Lf
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> Lf
            r0.await(r7, r1)     // Catch: java.lang.Throwable -> Lf
            goto L55
        L48:
            java.util.concurrent.CountDownLatch r7 = cn.fly.commons.c.l     // Catch: java.lang.Throwable -> Lf
            r7.await()     // Catch: java.lang.Throwable -> Lf
            goto L55
        L4e:
            cn.fly.tools.log.NLog r8 = cn.fly.tools.FlyLog.getInstance()
            r8.d(r7)
        L55:
            java.lang.Object r5 = a(r5, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.commons.c.a(java.lang.String, java.lang.Object, long):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(HashMap<String, Object> hashMap) {
        if (hashMap == null) {
            HashMap<String, Object> fromJson = HashonHelper.fromJson(ae.b().e());
            if (!d(fromJson)) {
                hashMap = fromJson;
            }
            ae.b().f();
        }
        if (hashMap != null && !hashMap.isEmpty()) {
            e(hashMap);
            FlyLog.getInstance().d("sw fin: " + HashonHelper.fromHashMap(hashMap), new Object[0]);
        }
        a(hashMap, true);
        cn.fly.tools.c.a.b.set(Boolean.FALSE);
    }

    public static boolean a(String str) {
        return !TextUtils.isEmpty(str) && b() && c() && ((Integer) a(str, 0)).intValue() != 0;
    }

    private static void a(HashMap<String, Object> hashMap, boolean z) {
        h = new HashMap<>();
        if (hashMap != null) {
            h.putAll(hashMap);
            cn.fly.tools.b.a();
            if (z) {
                d.set(true);
                ConcurrentHashMap<b, Boolean> concurrentHashMap = s;
                if (concurrentHashMap != null && !concurrentHashMap.isEmpty()) {
                    for (Map.Entry<b, Boolean> entry : s.entrySet()) {
                        a(entry.getKey(), entry.getValue().booleanValue());
                    }
                }
                FlyLog.getInstance().d("olCfLd done", new Object[0]);
            }
        }
        try {
            if (z) {
                k.countDown();
                l.countDown();
            } else {
                k.countDown();
            }
        } catch (Throwable unused) {
        }
    }

    private static void a(HashMap<String, Object> hashMap, HashMap<String, Object> hashMap2, HashMap<String, Object> hashMap3, HashMap<String, Object> hashMap4, Integer num, CountDownLatch countDownLatch) {
        if (num != null && num.intValue() == 2) {
            cn.fly.tools.c.a.b.set(Boolean.FALSE);
            try {
                countDownLatch.await(3500L, TimeUnit.MILLISECONDS);
                FlyLog.getInstance().d("dhs wt geot.2 ovr", new Object[0]);
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
        boolean a2 = k.a().a(true);
        k.a().c().put(o.a("006fZdfdhdjRfDfi"), Boolean.valueOf(a2));
        if (hashMap2 != null && hashMap2.size() > 0 && !a2) {
            FlyLog.getInstance().d("dhs em dg", new Object[0]);
            hashMap.putAll(hashMap2);
        } else {
            if (hashMap3 == null || hashMap3.size() <= 0 || k.a().a(hashMap4)) {
                return;
            }
            FlyLog.getInstance().d("dhs gpe dg", new Object[0]);
            hashMap.putAll(hashMap3);
        }
    }

    private static void a(String... strArr) {
        File filesDir = FlySDK.getContext().getFilesDir();
        for (String str : strArr) {
            try {
                C1257r.a(new File(filesDir, str));
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
    }

    public static void a(b bVar, boolean... zArr) {
        if (bVar != null) {
            synchronized (s) {
                boolean z = false;
                if (zArr != null) {
                    try {
                        if (zArr.length > 0 && zArr[0]) {
                            z = true;
                        }
                    } finally {
                    }
                }
                if (a()) {
                    a(bVar, z);
                } else {
                    s.put(bVar, Boolean.valueOf(z));
                }
            }
        }
    }

    private static void a(final b bVar, boolean z) {
        if (z) {
            try {
                bVar.a();
                return;
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
                return;
            }
        }
        ac.f1180a.execute(new cn.fly.tools.utils.i() { // from class: cn.fly.commons.c.2
            @Override // cn.fly.tools.utils.i
            public void a() throws Throwable {
                b.this.a();
            }
        });
    }

    public static void a(b bVar) {
        if (bVar != null) {
            synchronized (s) {
                s.remove(bVar);
            }
        }
    }
}
