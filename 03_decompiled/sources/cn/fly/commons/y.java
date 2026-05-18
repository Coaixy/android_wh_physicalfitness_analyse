package cn.fly.commons;

import android.text.TextUtils;
import android.util.Base64;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.HashonHelper;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class y {

    /* renamed from: a, reason: collision with root package name */
    private ScheduledExecutorService f1298a = ac.f;

    private boolean c() {
        final boolean[] zArr = {false};
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        DH.requester(FlySDK.getContext()).debugable().checkDebbing().isRooted().request(new DH.DHResponder() { // from class: cn.fly.commons.y.1
            @Override // cn.fly.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                FlyLog.getInstance().d("[PRE] ckDb: " + dHResponse.checkDebbing() + ", db: " + dHResponse.debugable() + ", iRt: " + dHResponse.isRooted(), new Object[0]);
                if (dHResponse.checkDebbing() || dHResponse.debugable() || dHResponse.isRooted()) {
                    zArr[0] = true;
                }
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await(300L, TimeUnit.MILLISECONDS);
        } catch (Throwable unused) {
        }
        return zArr[0] || e() || d() || f();
    }

    private boolean d() {
        String manufacturer = DH.SyncMtd.getManufacturer();
        String brand = DH.SyncMtd.getBrand();
        if (TextUtils.isEmpty(manufacturer) || !manufacturer.toLowerCase().contains(x.b("006PdicjcjdiUfe"))) {
            return !TextUtils.isEmpty(brand) && brand.toLowerCase().contains(x.b("006-dicjcjdi5fe"));
        }
        return true;
    }

    private boolean e() {
        try {
            return Class.forName(FlySDK.getContext().getPackageName() + x.b("012[ckeicfch;fXcbdccj.dYdechdi")).getField(x.b("0051ekfheidjhc")).getBoolean(null);
        } catch (Throwable unused) {
            return false;
        }
    }

    private boolean f() {
        try {
            FlySDK.getContext().getClassLoader().loadClass(x.b("021fecTdg)bcdcYcidbckedPecHdgdcPcdc8cidb"));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        try {
            CountDownLatch g = aa.g();
            FlyLog.getInstance().d(DH.SyncMtd.isInMainProcess() ? "[PRE] main" : "[PRE] sub", new Object[0]);
            c.j();
            aa.a(g);
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }

    private int h() {
        int intValue = ((Integer) z.a().b("key_cdt", -1)).intValue();
        return intValue != -1 ? intValue : new SecureRandom().nextInt(30) + 270;
    }

    private long i() {
        long longValue = ((Long) z.a().b("key_nat", 0L)).longValue();
        if (longValue != 0) {
            return longValue;
        }
        long d = z.a().d();
        if (d == 0) {
            d = System.currentTimeMillis();
            z.a().a(d);
        }
        long b = d + (z.a().b(15) * 86400000);
        z.a().a("key_nat", Long.valueOf(b)).h();
        return b;
    }

    private int j() {
        try {
            int c = z.a().c(Integer.MIN_VALUE);
            if (c != Integer.MIN_VALUE) {
                return c;
            }
            return 0;
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return 0;
        }
    }

    private boolean k() {
        try {
            int b = z.a().b(Integer.MIN_VALUE);
            int j = j();
            return (b == Integer.MIN_VALUE || b >= 0) && (j == Integer.MIN_VALUE || j >= 0);
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return false;
        }
    }

    public void b() {
        try {
            if (DH.SyncMtd.isAut()) {
                if (k()) {
                    FlyLog.getInstance().d("[PRE] try", new Object[0]);
                    boolean z = z.a().e() >= j();
                    boolean z2 = System.currentTimeMillis() > i();
                    boolean g = z.a().g();
                    if (z2 && z) {
                        if (!c() && DH.SyncMtd.getOSVersionInt() >= 17) {
                            a(h());
                        }
                    } else if (g) {
                        g();
                    }
                } else {
                    FlyLog.getInstance().d("[PRE] esc", new Object[0]);
                }
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }

    public void a() {
        if (DH.SyncMtd.isAut()) {
            z.a().e(z.a().e() + 1).h();
        }
    }

    private void a(long j) {
        try {
            cn.fly.tools.utils.i iVar = new cn.fly.tools.utils.i() { // from class: cn.fly.commons.y.2
                @Override // cn.fly.tools.utils.i
                public void a() {
                    try {
                        long d = z.a().d();
                        HashMap<String, Object> hashMap = new HashMap<>();
                        hashMap.put(x.b("004ifch"), "1");
                        hashMap.put(x.b("006cii6dg8eVdb"), q.a());
                        hashMap.put(x.b("006AehdbehccVeZci"), String.valueOf(DH.SyncMtd.getOSVersionInt()));
                        hashMap.put(x.b("0070de;cbh-cjcidb"), DH.SyncMtd.getManufacturer());
                        hashMap.put(x.b("0056cecjcb@ef"), DH.SyncMtd.getModel());
                        hashMap.put(x.b("006ciii<dgdi"), DH.SyncMtd.getPackageName());
                        hashMap.put(x.b("002hDeh"), Long.valueOf(System.currentTimeMillis()));
                        hashMap.put("ait", Long.valueOf(d));
                        hashMap.put("dc", ad.a(0));
                        hashMap.put("clv", Integer.valueOf(FlySDK.SDK_VERSION_CODE));
                        long f = z.a().f();
                        if (f > 0) {
                            hashMap.put("acv", DH.SyncMtd.getAppVersionName());
                            hashMap.put("cvit", Long.valueOf(f));
                        }
                        String b = ae.b().b("key_ched_od", (String) null);
                        if (!TextUtils.isEmpty(b)) {
                            try {
                                b = Base64.encodeToString(Data.AES128Encode(Data.MD5(DH.SyncMtd.getManufacturer()), b), 2);
                                hashMap.put(x.b("004Lcecjchcb"), b);
                            } catch (Throwable th) {
                                FlyLog.getInstance().d(th);
                            }
                        }
                        String b2 = f.b();
                        if (!TextUtils.isEmpty(b2)) {
                            hashMap.put(x.b("004Lcbcfchcb"), b2);
                        }
                        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                        networkTimeOut.connectionTimeout = 5000;
                        networkTimeOut.readTimout = 3000;
                        String jsonPost = new NetworkHelper().jsonPost(j.a().a("gcfg") + x.b("007kick?di.b$de"), hashMap, null, networkTimeOut);
                        HashMap fromJson = HashonHelper.fromJson(jsonPost);
                        if (!"200".equals(String.valueOf(fromJson.get(x.b("004bNcjcb%e"))))) {
                            throw new Throwable("response is illegal: " + jsonPost);
                        }
                        HashMap hashMap2 = (HashMap) fromJson.get(x.b("004%cb'chc"));
                        if (hashMap2 == null || hashMap2.isEmpty()) {
                            throw new Throwable("data is illegal: " + hashMap2);
                        }
                        z.a().e(0);
                        Object obj = hashMap2.get("wd");
                        int intValue = obj != null ? ((Integer) obj).intValue() : 0;
                        Object obj2 = hashMap2.get("wf");
                        int intValue2 = obj2 != null ? ((Integer) obj2).intValue() : 0;
                        Object obj3 = hashMap2.get("ds");
                        boolean booleanValue = obj3 != null ? ((Boolean) obj3).booleanValue() : false;
                        Object obj4 = hashMap2.get("cdt");
                        int intValue3 = obj4 != null ? ((Integer) obj4).intValue() : new SecureRandom().nextInt(30) + 270;
                        Object obj5 = hashMap2.get("ait");
                        if (obj5 instanceof Long) {
                            long longValue = ((Long) obj5).longValue();
                            z.a().a("key_nat", Long.valueOf(d == longValue ? (intValue * 86400000) + System.currentTimeMillis() : (intValue * 86400000) + longValue)).a(longValue);
                        }
                        Object obj6 = hashMap2.get("ccd");
                        int intValue4 = obj6 instanceof Integer ? ((Integer) obj6).intValue() : 0;
                        z.a().d(intValue).a("key_wt_tms", Integer.valueOf(intValue2)).a("key_iksccd", Integer.valueOf(intValue4)).a(booleanValue).a("key_cdt", Integer.valueOf(intValue3)).h();
                        if (booleanValue) {
                            FlyLog.getInstance().d("[PRE] ds", new Object[0]);
                            y.this.g();
                        } else if (intValue4 == 1) {
                            b.a().a(b, b2);
                        }
                    } catch (Throwable th2) {
                        FlyLog.getInstance().d(th2);
                    }
                }
            };
            FlyLog.getInstance().d("[PRE] dy: " + j, new Object[0]);
            this.f1298a.schedule(iVar, j, TimeUnit.SECONDS);
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }
}
