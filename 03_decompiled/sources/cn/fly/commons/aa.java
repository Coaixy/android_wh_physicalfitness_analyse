package cn.fly.commons;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.log.NLog;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.HashonHelper;
import java.net.InetSocketAddress;
import java.nio.channels.ServerSocketChannel;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class aa {

    /* renamed from: a, reason: collision with root package name */
    private static volatile boolean f1167a = true;
    private static AtomicInteger b = new AtomicInteger(-1);
    private static AtomicBoolean c = new AtomicBoolean(false);
    private static AtomicBoolean d = new AtomicBoolean(false);
    private static y e = new y();
    private static volatile String f;

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(boolean z, boolean z2) {
        if (!z2) {
            e.a();
        }
        if (!z) {
            if (z2) {
                return;
            }
            e.b();
            return;
        }
        if (TextUtils.isEmpty(x.f1297a)) {
            String l = ae.b().l();
            if (TextUtils.isEmpty(l)) {
                l = i();
            }
            if (!TextUtils.isEmpty(l)) {
                x.c = l;
                ae.b().e(l);
            }
        } else {
            x.c = x.f1297a;
            ae.b().e(x.f1297a);
        }
        if (TextUtils.isEmpty(x.b)) {
            String m = ae.b().m();
            if (!TextUtils.isEmpty(m)) {
                x.d = m;
            }
        } else {
            x.d = x.b;
            ae.b().f(x.b);
        }
        CountDownLatch g = g();
        FlyLog.getInstance().d(DH.SyncMtd.isInMainProcess() ? "main" : "sub", new Object[0]);
        if (!z2) {
            a(g);
        } else {
            ad.a();
            c.i();
        }
    }

    public static int d() {
        int c2 = c();
        return c2 != -1 ? c2 : e();
    }

    public static int e() {
        int b2 = ae.c() ? z.a().b() : -1;
        FlyLog.getInstance().d("get py grtd status cac: " + b2, new Object[0]);
        return b2;
    }

    public static String f() {
        return "ecpgnjvr<1fxsowaktq0{EKhPmziWUVCNdy2uDJFH|LYZQGTXRO:43l87;/6MI>\"@A?\\9[)_]5=.(S'~盺朼-";
    }

    public static CountDownLatch g() {
        return !d.getAndSet(true) ? cn.fly.tools.b.c.a(FlySDK.getContext()).a() : new CountDownLatch(0);
    }

    public static boolean h() {
        String a2 = q.a();
        return (TextUtils.isEmpty(a2) || TextUtils.isEmpty(a2.trim()) || TextUtils.equals(a2, i())) ? false : true;
    }

    public static String i() {
        if (f == null) {
            try {
                String packageName = DH.SyncMtd.getPackageName();
                if (!TextUtils.isEmpty(packageName)) {
                    String CRC32 = Data.CRC32(packageName.getBytes(com.igexin.push.g.s.b));
                    if (!TextUtils.isEmpty(CRC32)) {
                        String byteToHex = Data.byteToHex(CRC32.getBytes());
                        if (!TextUtils.isEmpty(byteToHex)) {
                            f = "s" + byteToHex;
                        }
                    }
                }
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
        return f;
    }

    private static void k() {
        try {
            ServerSocketChannel open = ServerSocketChannel.open();
            open.configureBlocking(false);
            try {
                open.socket().bind(new InetSocketAddress(37926));
                w.f1290a = false;
                open.close();
            } catch (Throwable unused) {
                w.f1290a = true;
            }
        } catch (Throwable unused2) {
        }
    }

    private static void l() {
        m.a().a(new l() { // from class: cn.fly.commons.aa.2
            @Override // cn.fly.commons.l
            public void a(boolean z, boolean z2, long j) {
                if (z) {
                    FlyLog.getInstance().d("fg.", new Object[0]);
                    boolean unused = aa.f1167a = true;
                } else {
                    FlyLog.getInstance().d("bg.", new Object[0]);
                    boolean unused2 = aa.f1167a = false;
                }
            }
        });
    }

    public static int c() {
        FlyLog.getInstance().d("get py grtd status mem: " + b.get(), new Object[0]);
        return b.get();
    }

    public static void a(final boolean z) {
        ac.f1180a.execute(new cn.fly.tools.utils.i() { // from class: cn.fly.commons.aa.1
            @Override // cn.fly.tools.utils.i
            public void a() {
                cn.fly.tools.c.a.b.set(Boolean.TRUE);
                if (!TextUtils.isEmpty("M-")) {
                    Thread.currentThread().setName("M-" + n.a("0042ejgjfifd"));
                }
                int b2 = ae.c() ? z.a().b() : -1;
                if (aa.b.get() == -1) {
                    aa.b.set(b2);
                }
                if (aa.b.get() == 1) {
                    aa.b(true, z);
                } else {
                    aa.b(false, z);
                }
                NLog flyLog = FlyLog.getInstance();
                StringBuilder sb = new StringBuilder();
                sb.append(z ? n.a("0027bh*d") : "");
                sb.append("init cfg over. py ");
                sb.append(aa.b.get());
                flyLog.d(sb.toString(), new Object[0]);
                cn.fly.tools.c.a.b.set(Boolean.FALSE);
            }
        });
    }

    public static void a(CountDownLatch countDownLatch) {
        if (c.compareAndSet(false, true)) {
            if (z.a().d() == 0) {
                z.a().a(System.currentTimeMillis()).h();
            }
            z.a().c();
            x.a(FlySDK.getContext());
            k();
            l();
            ad.a();
            c.a(countDownLatch);
        }
    }

    public static boolean a() {
        return f1167a;
    }

    public static boolean b() {
        return b.get() == 1;
    }

    public static void b(final boolean z) {
        b.set(z ? 1 : 0);
        FlyLog.getInstance().d("submit py: " + z, new Object[0]);
        new cn.fly.tools.utils.j(n.a("0049ejgjfifc")) { // from class: cn.fly.commons.aa.3
            @Override // cn.fly.tools.utils.j
            public void a() {
                int e2 = aa.e();
                z.a().a(z ? 1 : 0);
                if (!z || e2 == 1) {
                    return;
                }
                CountDownLatch g = aa.g();
                FlyLog.getInstance().d(DH.SyncMtd.isInMainProcess() ? "main" : "sub", new Object[0]);
                aa.a(g);
                DH.requester(FlySDK.getContext()).getDetailNetworkTypeForStatic().request(new DH.DHResponder() { // from class: cn.fly.commons.aa.3.1
                    @Override // cn.fly.tools.utils.DH.DHResponder
                    public void onResponse(DH.DHResponse dHResponse) {
                        try {
                            aa.b(z, dHResponse.getDetailNetworkTypeForStatic());
                        } catch (Throwable th) {
                            FlyLog.getInstance().d(th);
                            try {
                                aa.b(z, dHResponse.getDetailNetworkTypeForStatic());
                            } catch (Throwable th2) {
                                FlyLog.getInstance().d(th2);
                            }
                        }
                    }
                });
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(boolean z, String str) throws Throwable {
        HashMap<String, Object> a2 = q.a(str);
        a2.put(n.a("009TbgdgdbchbhOdd]ejWh"), String.valueOf(z));
        String str2 = j.a().a("gclg") + n.a("036jh!bhbgbbZbaQca^jh5bi,e3bg:aIcaWjbTbeKgf<bibhbgeb.bg'bgbiMcj,dgXgbg?bedg");
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put(n.a("003 cfRdUca"), q.a());
        hashMap.put(n.a("013 cidgKd,bhficcbaTdcgRbgQg9ca"), ad.h());
        String httpGet = new NetworkHelper().httpGet(str2, a2, hashMap);
        FlyLog.getInstance().d("RS sp: " + httpGet, new Object[0]);
        HashMap fromJson = HashonHelper.fromJson(httpGet);
        if (fromJson != null) {
            if ("200".equals(String.valueOf(fromJson.get(n.a("004aQbiba<d"))))) {
                return;
            }
            throw new Throwable("RS code is not 200: " + httpGet);
        }
        throw new Throwable("RS is illegal: " + httpGet);
    }
}
