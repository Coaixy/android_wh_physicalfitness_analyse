package cn.fly.commons;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class q {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f1282a = false;

    public static void a(boolean z) {
        try {
            aa.a(z);
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
        }
    }

    public static int b() {
        int d = aa.d();
        if (d == 1) {
            return 1;
        }
        return d == 0 ? -1 : 0;
    }

    public static boolean c() {
        int b = b();
        if (b == 2 || b == 1) {
            return c.c();
        }
        return false;
    }

    public static boolean d() {
        int b = b();
        if (b != 2 && b != 1) {
            return true;
        }
        aa.g();
        return true ^ c.b();
    }

    public static HashMap<String, Object> e() {
        final HashMap<String, Object>[] hashMapArr = {new HashMap()};
        DH.requester(FlySDK.getContext()).getCarrierStrict(false).getDetailNetworkTypeForStatic().getMIUIVersionForFly().getSignMD5().getODH().request(new DH.DHResponder() { // from class: cn.fly.commons.q.1
            @Override // cn.fly.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                hashMapArr[0] = q.a(dHResponse.getDetailNetworkTypeForStatic());
                hashMapArr[0].put(n.a("006'dgbacfbb=dBbh"), Integer.valueOf(FlySDK.SDK_VERSION_CODE));
                hashMapArr[0].put(n.a("004;babebgba"), f.a((FlyProduct) null));
                hashMapArr[0].put(n.a("006bhhCbbKd7bh"), Integer.valueOf(DH.SyncMtd.getAppVersion()));
                hashMapArr[0].put(n.a("007abTbhbhbgWdObh"), dHResponse.getCarrierStrict(new int[0]));
                hashMapArr[0].put(n.a("005;bdbiba,de"), DH.SyncMtd.getModelForFly());
                hashMapArr[0].put(n.a("007)cd%bag_bibhca"), DH.SyncMtd.getManufacturerForFly());
                hashMapArr[0].put(n.a("0068dgcadgbb3d5bh"), DH.SyncMtd.getOSVersionNameForFly());
                hashMapArr[0].put(n.a("005Dbebgbb+d8bh"), dHResponse.getMIUIVersionForFly());
                hashMapArr[0].put(n.a("009HdgcadgbbWd'bhbg_cg"), Integer.valueOf(DH.SyncMtd.getOSVersionIntForFly()));
                hashMapArr[0].put(n.a("010aeQbg5dcgBdabgbd'd"), Long.valueOf(System.currentTimeMillis()));
                hashMapArr[0].put(n.a("006bhhDbdbafg"), dHResponse.getSignMD5());
                hashMapArr[0].put(n.a("0051ddbh7bc6ba"), DH.SyncMtd.getBrandForFly());
                hashMapArr[0].put("usridt", ad.e());
                hashMapArr[0].put(n.a("004.bdbibgba"), dHResponse.getODH());
            }
        });
        return hashMapArr[0];
    }

    public static String a() {
        if (TextUtils.isEmpty(x.f1297a) && FlySDK.getContext() != null) {
            x.a(FlySDK.getContext());
        }
        if (TextUtils.isEmpty(x.f1297a)) {
            return x.c;
        }
        return x.f1297a;
    }

    public static HashMap<String, Object> a(String str) {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put(n.a("006bhhTcf>d9ca"), a());
        hashMap.put(n.a("006bhhh=cfch"), DH.SyncMtd.getPackageName());
        hashMap.put(n.a("006bhhKbb_d1bh"), DH.SyncMtd.getAppVersionName());
        hashMap.put(n.a("004hebg"), String.valueOf(DH.SyncMtd.getPlatformCode()));
        hashMap.put(n.a("011cdg;debibhcf'g?ca4hd"), str);
        String b = f.b();
        if (!TextUtils.isEmpty(b)) {
            hashMap.put(n.a("004)babebgba"), b);
        }
        return hashMap;
    }

    public static String a(String str, String str2, String str3, boolean z) {
        if (d()) {
            FlyLog.getInstance().d("isForb: true", new Object[0]);
            return null;
        }
        return j.a().a(str, str2, str3, z);
    }
}
