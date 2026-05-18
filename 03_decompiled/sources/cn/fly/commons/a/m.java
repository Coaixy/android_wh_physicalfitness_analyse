package cn.fly.commons.a;

import android.content.pm.ApplicationInfo;
import android.util.Base64;
import cn.fly.FlySDK;
import cn.fly.commons.CSCenter;
import cn.fly.commons.FlyProduct;
import cn.fly.commons.ae;
import cn.fly.commons.q;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.utils.DH;
import com.igexin.push.g.s;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class m extends c {
    private static final String b = cn.fly.commons.o.a("0164fefdelfcdhekglfeghfdfldhfceehcgi");
    private static final String c = cn.fly.commons.o.a("016[fefdelfcdhgcfdeefegifldhflfdfcfd");

    public m() {
        super(cn.fly.commons.o.a("002jg"), 0L, cn.fly.commons.o.a("005jgSej dj"), 86400L, c.a(cn.fly.commons.o.a("002jg"), (Long) 0L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object b(HashMap<String, Object> hashMap) {
        try {
            hashMap.put(cn.fly.commons.o.a("005cjgRfdKi"), Long.valueOf(System.currentTimeMillis()));
            return b(hashMap, cn.fly.commons.j.a().a("gclg") + cn.fly.commons.o.a("004lcjg"));
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
            return null;
        }
    }

    private void n() {
        DH.requester(FlySDK.getContext()).getDetailNetworkTypeForStatic().request(new DH.DHResponder() { // from class: cn.fly.commons.a.m.1
            @Override // cn.fly.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) throws Throwable {
                final List list;
                HashMap<String, Object> hashMap = new HashMap<>();
                String a2 = q.a();
                String a3 = cn.fly.commons.f.a((FlyProduct) null);
                hashMap.put(cn.fly.commons.o.a("006djj)ehQfIec"), a2);
                hashMap.put(cn.fly.commons.o.a("006djjjLehej"), DH.SyncMtd.getPackageName());
                hashMap.put(cn.fly.commons.o.a("006djj*ddHfXdj"), Integer.valueOf(DH.SyncMtd.getAppVersion()));
                hashMap.put(cn.fly.commons.o.a("004Edcdgdidc"), a3);
                hashMap.put(cn.fly.commons.o.a("004jgdi"), Integer.valueOf(DH.SyncMtd.getPlatformCode()));
                hashMap.put(cn.fly.commons.o.a("011efiMfgdkdjeh(iOec)jf"), dHResponse.getDetailNetworkTypeForStatic());
                hashMap.put(cn.fly.commons.o.a("009gdRfi<iKgkTjg%fdTi"), Long.valueOf(ae.b().b(m.b, 0L)));
                String encodeToString = Base64.encodeToString((a2 + ":" + a3).getBytes(s.b), 2);
                hashMap.put(cn.fly.commons.o.a("009gd!fi9i^gk-jgCeedc"), encodeToString);
                HashMap hashMap2 = (HashMap) m.b(hashMap, cn.fly.commons.j.a().a("gclg") + cn.fly.commons.o.a("004l1ddOjg"));
                if (hashMap2 == null || hashMap2.size() == 0 || (list = (List) hashMap2.get(cn.fly.commons.o.a("004jKehejfi"))) == null || list.size() <= 0) {
                    return;
                }
                ae.b().a(m.b, System.currentTimeMillis());
                final ArrayList arrayList = new ArrayList();
                FlyLog.getInstance().d("[dhss] vpl", new Object[0]);
                DH.RequestBuilder requester = DH.requester(FlySDK.getContext());
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    requester.getMpfos(DH.GPI_STRATEGY_VALIDITY_3_MINUTE, (String) it.next(), 0);
                }
                requester.request(new DH.DHResponder() { // from class: cn.fly.commons.a.m.1.1
                    @Override // cn.fly.tools.utils.DH.DHResponder
                    public void onResponse(DH.DHResponse dHResponse2) {
                        int size = list.size();
                        for (int i = 0; i < size; i++) {
                            try {
                                Object mpfos = dHResponse2.getMpfos(i);
                                if (mpfos != null) {
                                    String str = (String) list.get(i);
                                    ApplicationInfo a4 = cn.fly.tools.c.a(mpfos, str);
                                    HashMap hashMap3 = new HashMap();
                                    hashMap3.put(cn.fly.commons.o.a("006djjj5ehej"), str);
                                    hashMap3.put(cn.fly.commons.o.a("006djjBdd*fHdj"), cn.fly.tools.c.c(mpfos, str));
                                    if (a4 != null) {
                                        int i2 = a4.flags;
                                        boolean z = true;
                                        boolean z2 = (i2 & 1) == 1;
                                        boolean z3 = (i2 & 128) != 0;
                                        String a5 = cn.fly.commons.o.a("0053dififiecfi");
                                        if (!z2 && !z3) {
                                            z = false;
                                        }
                                        hashMap3.put(a5, Boolean.valueOf(z));
                                    }
                                    arrayList.add(hashMap3);
                                }
                            } catch (Throwable th) {
                                FlyLog.getInstance().d(th);
                            }
                        }
                    }
                });
                hashMap.remove(cn.fly.commons.o.a("011efiTfgdkdjehHi6ecUjf"));
                hashMap.remove(cn.fly.commons.o.a("009gd^fiTi^gk5jg<fd,i"));
                hashMap.remove(cn.fly.commons.o.a("009gd8fiQi,gkTjg<eedc"));
                hashMap.put(cn.fly.commons.o.a("005 dfdkdcDfg"), DH.SyncMtd.getModelForFly());
                hashMap.put(cn.fly.commons.o.a("0080dc4difi$didf2f"), Long.valueOf(System.currentTimeMillis()));
                hashMap.put(cn.fly.commons.o.a("002Ydidc"), encodeToString);
                hashMap.put(cn.fly.commons.o.a("004j_ehejfi"), arrayList);
                Object b2 = m.this.b(hashMap);
                if (b2 == null) {
                    b2 = m.this.b(hashMap);
                }
                if (b2 == null) {
                    m.this.a(hashMap);
                }
            }
        });
    }

    @Override // cn.fly.commons.a.c
    public void a() {
        if (CSCenter.getInstance().isAppListDataEnable()) {
            try {
                Thread.sleep(((Long) a(e(), (String) 0L)).longValue() * 1000);
                HashMap<String, Object> hashMap = (HashMap) ae.b().c(c, null);
                if (hashMap != null && !hashMap.isEmpty() && b(hashMap) != null) {
                    a((HashMap<String, Object>) null);
                }
            } catch (Throwable unused) {
            }
            n();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object b(HashMap<String, Object> hashMap, String str) throws Throwable {
        if (!cn.fly.commons.c.d()) {
            return null;
        }
        return new NetCommunicator(1024, "009cbd92ccef123be840deec0c6ed0547194c1e471d11b6f375e56038458fb18833e5bab2e1206b261495d7e2d1d9e5aa859e6d4b67" + cn.fly.commons.o.a("023_hfPdIhd-cd1hidcikhdLf;efTfQdcKf%hlhdLfFhehjhf$d7jfef"), "1dfd1d615cb891ce9a76f42d036af7fce5f8b8efaa11b2f42590ecc4ea4cff28f5f6b0726aeb76254ab5b02a58c1d5b486c39d9da1a58fa6ba2f22196493b3a4cbc283dcf749bf63679ee24d185de70c8dfe05605886c9b53e9f569082eabdf98c4fb0dcf07eb9bb3e647903489ff0b5d933bd004af5be4a1022fdda41f347f1").requestSynchronized(hashMap, str, false);
    }

    public synchronized void a(HashMap<String, Object> hashMap) {
        try {
            if (hashMap == null) {
                ae.b().b(c);
            } else {
                ae.b().b(c, hashMap);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
