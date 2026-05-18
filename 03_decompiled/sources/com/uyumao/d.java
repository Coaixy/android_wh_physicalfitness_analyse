package com.uyumao;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.cdo.oaps.ad.OapsKey;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.umeng.analytics.pro.bm;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.uyumao.g;
import com.uyumao.sdk.UYMManager;
import com.yfanads.android.utils.YFAdsConst;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d implements g.a {

    /* renamed from: a, reason: collision with root package name */
    public static volatile boolean f11578a = true;
    public static volatile boolean b = true;
    public static volatile boolean c = true;
    public static volatile boolean d = true;
    public static volatile boolean e = true;
    public static volatile boolean f = true;
    public static Context g = null;
    public static JSONObject h = null;
    public static JSONObject i = null;
    public static JSONObject j = null;
    public static JSONObject k = null;
    public static volatile boolean l = false;
    public static Map<String, Integer> m;
    public static LocationListener n;

    public static class a implements LocationListener {
        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            boolean unused = d.l = true;
            try {
                double latitude = location.getLatitude();
                double longitude = location.getLongitude();
                long time = location.getTime();
                double altitude = location.hasAltitude() ? location.getAltitude() : 0.0d;
                double speed = location.hasSpeed() ? location.getSpeed() : 0.0d;
                JSONObject jSONObject = new JSONObject();
                d.j = jSONObject;
                jSONObject.put(com.umeng.analytics.pro.f.C, latitude);
                d.j.put(com.umeng.analytics.pro.f.D, longitude);
                d.j.put("alt", altitude);
                d.j.put("acc", speed);
                d.j.put("lts", time);
                g.a(d.g, 203, e.f11582a, d.k);
            } catch (Throwable unused2) {
            }
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i, Bundle bundle) {
        }
    }

    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f11579a;

        public b(d dVar, String str) {
            this.f11579a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            k.a(d.g, com.umeng.socialize.a.a.c, this.f11579a);
        }
    }

    public class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f11580a;

        public c(d dVar, String str) {
            this.f11580a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            k.a(d.g, com.umeng.socialize.a.a.c, this.f11580a);
        }
    }

    /* renamed from: com.uyumao.d$d, reason: collision with other inner class name */
    public class RunnableC1160d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f11581a;

        public RunnableC1160d(d dVar, String str) {
            this.f11581a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            k.a(d.g, com.umeng.socialize.a.a.c, this.f11581a);
        }
    }

    public static class e {

        /* renamed from: a, reason: collision with root package name */
        public static final d f11582a = new d();
    }

    static {
        HashMap hashMap = new HashMap();
        m = hashMap;
        hashMap.put(com.umeng.ccg.a.b, 101);
        m.put(com.umeng.ccg.a.c, 102);
        m.put(com.umeng.ccg.a.d, 103);
        m.put(com.umeng.ccg.a.e, 104);
        n = new a();
    }

    public static void a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null || jSONObject2 == null) {
            return;
        }
        try {
            Object optString = jSONObject2.optString(com.umeng.ccg.a.o);
            String optString2 = jSONObject2.optString("sdk");
            jSONObject.put(com.umeng.ccg.a.o, optString);
            String[] split = optString2.split(",");
            JSONArray jSONArray = new JSONArray();
            for (String str : split) {
                jSONArray.put(str);
            }
            jSONObject.put("sdk", jSONArray);
        } catch (Throwable unused) {
        }
    }

    public static JSONObject a(Context context) {
        JSONObject jSONObject = h;
        if (jSONObject != null && jSONObject.length() > 0) {
            return h;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("os", "Android");
            jSONObject2.put("dm", Build.MODEL);
            jSONObject2.put(com.alipay.sdk.sys.a.k, DeviceConfig.getAppVersionName(context));
            jSONObject2.put("umid", UMUtils.getUMId(context));
            jSONObject2.put("ov", Build.VERSION.RELEASE);
            jSONObject2.put("chn", UMUtils.getChannel(context));
            if (UMUtils.getActiveUser(context) != null && UMUtils.getActiveUser(context).length == 2) {
                jSONObject2.put(com.umeng.analytics.pro.f.N, UMUtils.getActiveUser(context)[1]);
            } else {
                jSONObject2.put(com.umeng.analytics.pro.f.N, "");
            }
            jSONObject2.put(bm.al, UMUtils.getZid(context));
            jSONObject2.put(com.alipay.sdk.sys.a.h, UYMManager.getSdkVersion());
            jSONObject2.put(SocializeProtocolConstants.PROTOCOL_KEY_AK, UMUtils.getAppkey(context));
            jSONObject2.put("idfa", DeviceConfig.getIdfa(context));
            jSONObject2.put(YFAdsConst.REPORT_DB, Build.BRAND);
            jSONObject2.put("aid", DeviceConfig.getAndroidId(context));
            jSONObject2.put(com.hihonor.adsdk.base.g.j.e.a.hnadsw, DeviceConfig.getOaid(context));
            jSONObject2.put("imei", DeviceConfig.getImeiNew(context));
            jSONObject2.put("boa", Build.BOARD);
            jSONObject2.put("mant", Build.TIME);
            String[] localeInfo = DeviceConfig.getLocaleInfo(context);
            jSONObject2.put(SocializeProtocolConstants.PROTOCOL_KEY_COMMENT_TEXT, localeInfo[0]);
            jSONObject2.put(CommonConstant.ReqAccessTokenParam.LANGUAGE_LABEL, localeInfo[1]);
            jSONObject2.put("tz", DeviceConfig.getTimeZone(context));
            jSONObject2.put("pkg", DeviceConfig.getPackageName(context));
            jSONObject2.put("disn", DeviceConfig.getAppName(context));
            String[] networkAccessMode = DeviceConfig.getNetworkAccessMode(context);
            if (!"Wi-Fi".equals(networkAccessMode[0])) {
                if ("2G/3G".equals(networkAccessMode[0])) {
                    jSONObject2.put(OapsKey.KEY_ACTIVE_CODE, "2G/3G");
                } else {
                    jSONObject2.put(OapsKey.KEY_ACTIVE_CODE, "unknown");
                }
            } else {
                jSONObject2.put(OapsKey.KEY_ACTIVE_CODE, NetworkUtil.NETWORK_TYPE_WIFI);
            }
            if (!"".equals(networkAccessMode[1])) {
                jSONObject2.put("ast", networkAccessMode[1]);
            }
            jSONObject2.put("nt", DeviceConfig.getNetworkType(context));
            String deviceToken = UMUtils.getDeviceToken(context);
            if (!TextUtils.isEmpty(deviceToken)) {
                jSONObject2.put(RemoteMessageConst.DEVICE_TOKEN, deviceToken);
            }
            h = jSONObject2;
        } catch (Throwable unused) {
        }
        return h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ad, code lost:
    
        if (r5.contains("network") != false) goto L52;
     */
    @Override // com.uyumao.g.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.lang.Object r19, int r20) {
        /*
            Method dump skipped, instructions count: 512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.uyumao.d.a(java.lang.Object, int):void");
    }
}
