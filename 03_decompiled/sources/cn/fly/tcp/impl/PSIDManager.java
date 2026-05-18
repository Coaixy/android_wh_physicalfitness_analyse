package cn.fly.tcp.impl;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.ac;
import cn.fly.commons.ad;
import cn.fly.commons.ae;
import cn.fly.commons.j;
import cn.fly.commons.q;
import cn.fly.commons.x;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.i;
import com.yfanads.android.utils.YFAdsConst;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class PSIDManager {

    /* renamed from: a, reason: collision with root package name */
    private static PSIDManager f1316a;
    private byte[] d = new byte[0];
    private AtomicBoolean e = new AtomicBoolean(false);
    private AtomicBoolean f = new AtomicBoolean(false);
    private int g = 1;
    private String c = ae.b().t();
    private String b = cn.fly.tcp.b.a().f();

    public static class NoPsrdException extends Exception {
        public NoPsrdException() {
            super("No PSRD got from Pu5h");
        }
    }

    private PSIDManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        try {
            String b = b();
            cn.fly.tcp.a.c.a().b("chk migrt, nrd: " + b + ", ord: " + this.c + ", done: " + this.f);
            if (b.equals(this.c) || !this.f.compareAndSet(false, true)) {
                return;
            }
            if (TextUtils.isEmpty(this.c)) {
                a(b);
            } else {
                a(this.c, b);
            }
            ae.b().g(b);
            this.c = b;
        } catch (Throwable unused) {
            cn.fly.tcp.a.c.a().b("migr: f");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (cn.fly.tcp.b.a().d() && this.e.compareAndSet(false, true)) {
            b(cn.fly.tcp.b.a().c(), cn.fly.tcp.b.a().e());
        }
    }

    public String c() {
        return this.b + DH.SyncMtd.getPackageName();
    }

    public String d() throws NoPsrdException {
        String b = b();
        return !TextUtils.isEmpty(b) ? b : c();
    }

    public boolean e() throws NoPsrdException {
        String b = b();
        boolean z = (b == null || b.equals(this.c)) ? false : true;
        cn.fly.tcp.a.c.a().b("isRsrdChg: " + z);
        return z;
    }

    public void f() {
        ac.f1180a.execute(new i() { // from class: cn.fly.tcp.impl.PSIDManager.1
            @Override // cn.fly.tools.utils.i
            public void a() throws Throwable {
                try {
                    int d = ad.d();
                    cn.fly.tcp.a.c.a().b("chk migrt, pu5h sta: " + d);
                    if (d == 1) {
                        PSIDManager.this.h();
                    } else if (d == 2) {
                        PSIDManager.this.g();
                    }
                } catch (Throwable unused) {
                    cn.fly.tcp.a.c.a().b("migr: f");
                }
            }
        });
    }

    public static PSIDManager a() {
        if (f1316a == null) {
            synchronized (PSIDManager.class) {
                try {
                    if (f1316a == null) {
                        f1316a = new PSIDManager();
                    }
                } finally {
                }
            }
        }
        return f1316a;
    }

    public String b() throws NoPsrdException {
        String str;
        synchronized (this.d) {
            try {
                Callable<Map<String, Object>> c = ad.c();
                str = null;
                if (c != null) {
                    cn.fly.tcp.a.c.a().b("getPsrd: Nw PU5H");
                    Map<String, Object> call = c.call();
                    if (call != null && call.containsKey("psid")) {
                        str = (String) call.get("psid");
                    }
                    cn.fly.tcp.a.c.a().b("getPsrd: " + str);
                    if (TextUtils.isEmpty(str)) {
                        cn.fly.tcp.a.c.a().b("getPsrd: No val frm PU5H");
                        throw new NoPsrdException();
                    }
                } else {
                    cn.fly.tcp.a.c.a().b("getPsrd: No/Od PU5H");
                }
            } finally {
            }
        }
        return str;
    }

    private void a(String str, String str2) throws Throwable {
        cn.fly.tcp.a.c.a().b("=> rid chg migrt");
        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
        networkTimeOut.readTimout = 10000;
        networkTimeOut.connectionTimeout = 5000;
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put(x.b("006cii(dgRe>db"), FlySDK.getAppkey());
        hashMap.put(x.b("003i;dgdi"), DH.SyncMtd.getPackageName());
        hashMap.put("ridOld", str);
        hashMap.put("ridNew", str2);
        hashMap.put(x.b("004ifch"), Integer.valueOf(DH.SyncMtd.getPlatformCode()));
        hashMap.put(YFAdsConst.REPORT_APP_VER, String.valueOf(DH.SyncMtd.getAppVersion()));
        String str3 = j.a().a("tcig") + "/tcp/push/pbsr";
        cn.fly.tcp.a.c.a().b("url : " + str3 + " -> bd : " + hashMap);
        String httpPostNew = new NetworkHelper().httpPostNew(str3, hashMap, null, networkTimeOut);
        cn.fly.tcp.a.c.a().b("url : " + str3 + " -> rp : " + httpPostNew);
        HashonHelper.fromJson(httpPostNew);
        cn.fly.tcp.a.c.a().b("<= rid chg migrt");
    }

    private void b(String str, String str2) {
        try {
            cn.fly.tcp.a.c.a().b("=> did chg migrt");
            NetworkHelper networkHelper = new NetworkHelper();
            NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
            networkTimeOut.connectionTimeout = 2000;
            networkTimeOut.readTimout = 5000;
            HashMap<String, Object> hashMap = new HashMap<>();
            hashMap.put(x.b("006ciiYdg:e+db"), q.a());
            hashMap.put(x.b("003iAdgdi"), DH.SyncMtd.getPackageName());
            hashMap.put("duidOld", str2);
            hashMap.put("duidNew", str);
            hashMap.put(YFAdsConst.REPORT_APP_VER, DH.SyncMtd.getAppVersionName());
            hashMap.put(x.b("004ifch"), Integer.valueOf(DH.SyncMtd.getPlatformCode()));
            String str3 = j.a().a("tcig") + "/tcp/push/pbsd";
            cn.fly.tcp.a.c.a().b("[Request]TP url = " + str3 + "\nheaders = " + ((Object) null) + "\nvalues = " + hashMap);
            String httpPostNew = networkHelper.httpPostNew(str3, hashMap, null, networkTimeOut);
            cn.fly.tcp.a.c.a().b("[Response]TP url = " + str3 + "\nresp = " + httpPostNew);
            HashMap fromJson = HashonHelper.fromJson(httpPostNew);
            if (fromJson != null && !fromJson.isEmpty() && !"200".equals(String.valueOf(fromJson.get(x.b("004bMcjcbZe"))))) {
                throw new Throwable("Req failed: " + httpPostNew);
            }
            cn.fly.tcp.a.c.a().b("<= did chg migrt");
            this.g = 1;
        } catch (Throwable th) {
            cn.fly.tcp.a.c.a().a(th);
            if (this.g < 3) {
                try {
                    Thread.sleep(r2 * 1000);
                } catch (InterruptedException unused) {
                    cn.fly.tcp.a.c.a().a(th);
                }
                this.g++;
                b(str, str2);
                return;
            }
            this.g = 1;
        }
    }

    private void a(String str) throws Throwable {
        cn.fly.tcp.a.c.a().b("=> d2r migrt");
        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
        networkTimeOut.readTimout = 10000;
        networkTimeOut.connectionTimeout = 5000;
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put(x.b("006ciiMdg$eZdb"), FlySDK.getAppkey());
        hashMap.put(x.b("003iEdgdi"), DH.SyncMtd.getPackageName());
        hashMap.put("duidOld", this.b);
        hashMap.put("ridNew", str);
        hashMap.put(x.b("004ifch"), Integer.valueOf(DH.SyncMtd.getPlatformCode()));
        hashMap.put(YFAdsConst.REPORT_APP_VER, String.valueOf(DH.SyncMtd.getAppVersion()));
        String str2 = j.a().a("tcig") + "/tcp/push/pdctr";
        cn.fly.tcp.a.c.a().b("url : " + str2 + " -> bd : " + hashMap);
        String httpPostNew = new NetworkHelper().httpPostNew(str2, hashMap, null, networkTimeOut);
        cn.fly.tcp.a.c.a().b("url : " + str2 + " -> rp : " + httpPostNew);
        HashonHelper.fromJson(httpPostNew);
        cn.fly.tcp.a.c.a().b("<= d2r migrt");
    }
}
