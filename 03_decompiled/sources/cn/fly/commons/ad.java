package cn.fly.commons;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.mob.commons.MOBLINK;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class ad {
    private static Callable<Map<String, Object>> b;
    private static int c;

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f1182a = {m.a("008Agnhmhfilikgnhnke"), m.a("006Ognjegngnhnke"), m.a("007-jeijhlhggggike"), m.a("007Sjeijhlingmgnhm"), m.a("009Bgnikgfimikilggiekn"), "FLYVERIFY", "LLUVERIFY"};
    private static AtomicBoolean d = new AtomicBoolean(false);
    private static AtomicBoolean e = new AtomicBoolean(false);
    private static final HashMap<String, FlyProduct> f = new HashMap<>();

    public static void a() {
        if (aa.b()) {
            j();
            ac.f1180a.execute(new cn.fly.tools.utils.i() { // from class: cn.fly.commons.ad.1
                @Override // cn.fly.tools.utils.i
                public void a() {
                    FlyLog.getInstance().d("init sks start", new Object[0]);
                    ad.b();
                    FlyLog.getInstance().d("init sks over", new Object[0]);
                }
            });
        }
    }

    public static ArrayList<FlyProduct> b() {
        ArrayList<FlyProduct> arrayList;
        HashMap<String, FlyProduct> hashMap = f;
        synchronized (hashMap) {
            try {
                if (aa.b() && aa.h() && d.compareAndSet(false, true)) {
                    hashMap.putAll(k());
                }
                arrayList = new ArrayList<>();
                arrayList.addAll(hashMap.values());
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public static Callable<Map<String, Object>> c() {
        return b;
    }

    public static int d() {
        return c;
    }

    public static synchronized String e() {
        String a2;
        synchronized (ad.class) {
            a2 = a(b(), 0);
        }
        return a2;
    }

    public static synchronized String f() {
        String a2;
        synchronized (ad.class) {
            a2 = a(b(), 1);
        }
        return a2;
    }

    public static synchronized String g() {
        String a2;
        synchronized (ad.class) {
            a2 = a(b(), 2);
        }
        return a2;
    }

    public static synchronized String h() {
        String a2;
        synchronized (ad.class) {
            a2 = a(b(), 3);
        }
        return a2;
    }

    public static synchronized String i() {
        String a2;
        synchronized (ad.class) {
            a2 = a(b(), 4);
        }
        return a2;
    }

    private static void j() {
        if (aa.h() && e.compareAndSet(false, true)) {
            try {
                MOBLINK moblink = new MOBLINK();
                if (moblink instanceof FlyProduct) {
                    moblink.getProductTag();
                }
            } catch (Throwable unused) {
            }
        }
    }

    private static HashMap<String, FlyProduct> k() {
        HashMap<String, FlyProduct> hashMap = new HashMap<>();
        for (Object obj : p.f1281a) {
            try {
                Class<?> cls = obj instanceof String ? Class.forName(String.valueOf(obj).trim()) : (Class) obj;
                if (!FlyProduct.class.isAssignableFrom(cls) || FlyProduct.class.equals(cls)) {
                    cls.newInstance();
                } else {
                    FlyProduct flyProduct = (FlyProduct) cls.newInstance();
                    String productTag = flyProduct.getProductTag();
                    FlyLog.getInstance().d("[INI]ini sks [" + productTag + "] s", new Object[0]);
                    String[] strArr = f1182a;
                    int length = strArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        String str = strArr[i];
                        if (str.equals(productTag)) {
                            hashMap.put(str, flyProduct);
                            break;
                        }
                        i++;
                    }
                    if (m.a("0076jeijhlingmgnhm").equals(productTag)) {
                        if (flyProduct instanceof Callable) {
                            c = 2;
                            b = (Callable) flyProduct;
                        } else {
                            c = 1;
                        }
                    }
                }
            } catch (Throwable unused) {
                FlyLog.getInstance().d("[INI]ini sks [" + obj + "] f", new Object[0]);
            }
        }
        return hashMap;
    }

    public static void a(FlyProduct flyProduct) {
        HashMap<String, FlyProduct> hashMap = f;
        synchronized (hashMap) {
            if (flyProduct != null) {
                try {
                    if (!hashMap.containsKey(flyProduct.getProductTag())) {
                        hashMap.put(flyProduct.getProductTag(), flyProduct);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static synchronized String a(final ArrayList<FlyProduct> arrayList, final int i) {
        String str;
        synchronized (ad.class) {
            try {
                final String[] strArr = {""};
                DH.RequestBuilder carrierStrict = DH.requester(FlySDK.getContext()).getMIUIVersionForFly().getDetailNetworkTypeForStatic().getCarrierStrict(false);
                if (aa.b() && i != 3 && i != 4) {
                    carrierStrict.getDeviceKey();
                } else {
                    carrierStrict.getDeviceKeyFromCache(true);
                }
                carrierStrict.request(new DH.DHResponder() { // from class: cn.fly.commons.ad.2
                    @Override // cn.fly.tools.utils.DH.DHResponder
                    public void onResponse(DH.DHResponse dHResponse) throws Throwable {
                        String str2;
                        String str3;
                        int i2;
                        String str4 = "";
                        String encode = TextUtils.isEmpty(DH.SyncMtd.getPackageName()) ? "" : URLEncoder.encode(DH.SyncMtd.getPackageName(), com.igexin.push.g.s.b);
                        String encode2 = TextUtils.isEmpty(DH.SyncMtd.getAppVersionName()) ? "" : URLEncoder.encode(DH.SyncMtd.getAppVersionName(), com.igexin.push.g.s.b);
                        String encode3 = TextUtils.isEmpty(DH.SyncMtd.getManufacturerForFly()) ? "" : URLEncoder.encode(DH.SyncMtd.getManufacturerForFly(), com.igexin.push.g.s.b);
                        String encode4 = TextUtils.isEmpty(DH.SyncMtd.getModelForFly()) ? "" : URLEncoder.encode(DH.SyncMtd.getModelForFly(), com.igexin.push.g.s.b);
                        String encode5 = TextUtils.isEmpty(dHResponse.getMIUIVersionForFly()) ? "" : URLEncoder.encode(dHResponse.getMIUIVersionForFly(), com.igexin.push.g.s.b);
                        String encode6 = TextUtils.isEmpty(DH.SyncMtd.getOSVersionNameForFly()) ? "" : URLEncoder.encode(DH.SyncMtd.getOSVersionNameForFly(), com.igexin.push.g.s.b);
                        HashMap<String, Object> b2 = o.a().b();
                        String str5 = m.a("004YhfininCn") + encode + ";" + encode2;
                        String str6 = m.a("012Jgnkngn_nVhfOgLfeflfmfkfeli") + DH.SyncMtd.getOSVersionIntForFly() + ";" + encode6;
                        int i3 = 0;
                        String str7 = m.a("004NgnhnggKn") + ((!aa.b() || (i2 = i) == 3 || i2 == 4) ? dHResponse.getDeviceKeyFromCache(new int[0]) : dHResponse.getDeviceKey());
                        String str8 = m.a("003Cieje$n") + encode3 + ";" + encode4;
                        if (!TextUtils.isEmpty(encode5)) {
                            str8 = str8 + ";" + encode5;
                        }
                        String str9 = m.a("003(giikPn") + dHResponse.getDetailNetworkTypeForStatic() + ";" + dHResponse.getCarrierStrict(new int[0]);
                        String str10 = m.a("005Ihg_fgPglTn") + Locale.getDefault().toString().replace(m.a("002_jmfl"), "-");
                        String str11 = m.a("004NgfhgimGn") + FlySDK.SDK_VERSION_CODE;
                        String a2 = m.a("004-gnhnke0n");
                        if (!arrayList.isEmpty()) {
                            int size = arrayList.size();
                            while (i3 < size) {
                                try {
                                    FlyProduct flyProduct = (FlyProduct) arrayList.get(i3);
                                    if (i3 != 0) {
                                        str3 = str4;
                                        try {
                                            a2 = a2 + ",";
                                        } catch (Throwable unused) {
                                        }
                                    } else {
                                        str3 = str4;
                                    }
                                    try {
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(a2);
                                        String str12 = a2;
                                        try {
                                            sb.append(flyProduct.getProductTag());
                                            sb.append(";");
                                            sb.append(flyProduct.getSdkver());
                                            sb.append(";");
                                            sb.append(b2.get(flyProduct.getProductTag()));
                                            a2 = sb.toString();
                                        } catch (Throwable unused2) {
                                            a2 = str12;
                                        }
                                    } catch (Throwable unused3) {
                                    }
                                } catch (Throwable unused4) {
                                    str3 = str4;
                                }
                                i3++;
                                str4 = str3;
                            }
                        }
                        String str13 = str4;
                        String str14 = "DC/" + ad.a(i);
                        String timezone = DH.SyncMtd.getTimezone();
                        if (TextUtils.isEmpty(timezone)) {
                            str2 = str13;
                        } else {
                            str2 = m.a("003^heklfj") + timezone;
                        }
                        String c2 = af.a().c();
                        String str15 = "TID/";
                        if (!TextUtils.isEmpty(c2)) {
                            str15 = "TID/" + c2;
                        }
                        int a3 = cn.fly.commons.cc.a.a();
                        String str16 = "SVM/" + a3;
                        if (cn.fly.tools.b.d.c()) {
                            if (!m.a("004%gnhnke?n").equals(a2)) {
                                a2 = a2 + ",";
                            }
                            a2 = a2 + "CS;" + a3;
                        }
                        String a4 = i == 3 ? ab.a().a(true) : ab.a().a(false);
                        String str17 = "RD/";
                        if (!TextUtils.isEmpty(a4)) {
                            str17 = "RD/" + a4;
                        }
                        strArr[0] = str5 + PPSLabelView.Code + str6 + PPSLabelView.Code + str7 + PPSLabelView.Code + str8 + PPSLabelView.Code + str9 + PPSLabelView.Code + str10 + PPSLabelView.Code + str11 + PPSLabelView.Code + a2 + PPSLabelView.Code + str14 + PPSLabelView.Code + str2 + PPSLabelView.Code + str15 + PPSLabelView.Code + str16 + PPSLabelView.Code + str17;
                    }
                });
                str = strArr[0];
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public static String a(int i) {
        String str;
        if (CSCenter.getInstance().isCusControllerNotNull()) {
            str = "13";
        } else {
            str = "11";
        }
        if (i == 1) {
            return "[DC]";
        }
        if (i == 2) {
            return "[DC2]";
        }
        return i == 4 ? "15" : str;
    }
}
