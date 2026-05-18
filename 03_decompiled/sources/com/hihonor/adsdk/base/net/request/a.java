package com.hihonor.adsdk.base.net.request;

import android.content.Context;
import android.location.Address;
import android.text.TextUtils;
import com.hihonor.adsdk.base.AdSlot;
import com.hihonor.adsdk.base.HnAds;
import com.hihonor.adsdk.base.e.b;
import com.hihonor.adsdk.base.e.c;
import com.hihonor.adsdk.base.f.l.d;
import com.hihonor.adsdk.base.init.b;
import com.hihonor.adsdk.base.j.e;
import com.hihonor.adsdk.base.j.j;
import com.hihonor.adsdk.base.j.n.g;
import com.hihonor.adsdk.base.net.e;
import com.hihonor.adsdk.base.net.request.DeviceData;
import com.hihonor.adsdk.common.f.q;
import com.obs.services.internal.Constants;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Iterator;
import java.util.UUID;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a {
    private static final String hnadsa = "BodyProvider";
    private static final MediaType hnadsb = MediaType.parse("application/json; charset=utf-8");
    private static final String hnadsc = "honorMarketInstalled";
    private static final String hnadsd = "hasInstallerSdk";
    private static final String hnadse = "com.hihonor.appmarket";
    private static final String hnadsf = "1";

    public static BaseRequest hnadsa(AdSlot adSlot, int i) {
        BaseRequest baseRequest = new BaseRequest();
        AdUnit adUnit = new AdUnit();
        adUnit.setAdUnitId(adSlot.getSlotId());
        adUnit.setAdType(i);
        adUnit.setRenderMode(adSlot.getRenderType());
        adUnit.setIndustryIds(adSlot.getIndustryIds());
        baseRequest.setAdUnit(adUnit);
        String hnadsa2 = hnadsa(adSlot);
        if (!TextUtils.isEmpty(hnadsa2)) {
            baseRequest.setAdContext(hnadsa2);
        }
        return baseRequest;
    }

    public static RequestBody hnadsa(Context context, BaseRequest baseRequest) {
        hnadsa(baseRequest, context, HnAds.get().getCfg().getAppId());
        return RequestBody.create(hnadsb, baseRequest.getJsonCache());
    }

    public static RequestBody hnadsa(String str) {
        return RequestBody.create(hnadsb, str);
    }

    private static void hnadsa(BaseRequest baseRequest, Context context, String str) {
        DeviceData.a hnadsl = new DeviceData.a().hnadsc(e.hnadsb().hnadsg()).hnadsa(e.hnadsb().hnadsc()).hnadsb(e.hnadsb().hnadsd()).hnadsa(e.hnadsb().hnadse()).hnadsd("CN").hnadsi(j.hnadsd(context)).hnadsk(j.hnadsh()).hnadsm(j.hnadsd()).hnadse(com.hihonor.adsdk.common.f.j.hnadsd(context)).hnadsn("android").hnadso(j.hnadsa()).hnadsf(com.hihonor.adsdk.common.f.j.hnadsa(context)).hnadsh(e.hnadsb().hnadsi()).hnadsg(e.hnadsb().hnadsh()).hnadsq("1.0.24.300").hnadsj(j.hnadsf()).hnadsa(System.currentTimeMillis()).hnadsr(e.hnadsb().hnadsj()).hnadsb(e.hnadsb().hnadsf()).hnadsp(j.hnadsi()).hnadsl(c.hnadsa().hnadsc());
        hnadsa(hnadsl);
        Address hnadsb2 = g.hnadsa().hnadsb();
        if (hnadsb2 != null) {
            com.hihonor.adsdk.base.bean.Address address = new com.hihonor.adsdk.base.bean.Address();
            address.setCountryName(hnadsb2.getCountryName());
            address.setProvinceName(hnadsb2.getAdminArea());
            address.setCityName(hnadsb2.getLocality());
            hnadsl.hnadsa(address);
        }
        MediaData mediaData = new MediaData();
        mediaData.setMediaId(str);
        mediaData.setSdkVersion("1.0.24.300");
        mediaData.setAppVersion(e.hnadsb().hnadsc());
        mediaData.setMediaPackage(context.getPackageName());
        mediaData.setAllianceChannelInfo(b.hnadse().hnadsf());
        mediaData.setWechatVersion(d.hnadsl());
        mediaData.setWechatOpenSdkVersion(d.hnadsk());
        baseRequest.setDeviceData(hnadsl.hnadsa());
        baseRequest.setMediaData(mediaData);
    }

    private static void hnadsa(DeviceData.a aVar) {
        b.C0466b hnadsf2 = com.hihonor.adsdk.base.init.b.hnadsc().hnadsf();
        if (hnadsf2 != null) {
            aVar.hnadsg(hnadsf2.hnadsa());
            aVar.hnadsh(com.hihonor.adsdk.base.j.b.hnadsc(hnadsf2.hnadsa().getBytes(StandardCharsets.UTF_8)));
            aVar.hnadsd(hnadsf2.hnadsb() ? 1 : 0);
        }
    }

    public static com.hihonor.adsdk.base.net.e hnadsa(Context context, String str, String str2) {
        return hnadsa(context, str, str2, null);
    }

    public static com.hihonor.adsdk.base.net.e hnadsa(Context context, String str, String str2, String str3) {
        long hnadsa2 = hnadsa(new Date());
        String appId = HnAds.get().getCfg().getAppId();
        String appKey = HnAds.get().getCfg().getAppKey();
        if (TextUtils.isEmpty(str3)) {
            str3 = UUID.randomUUID().toString();
        }
        e.a hnadsb2 = new e.a().hnadsf(str3).hnadsi(Constants.HMAC_SHA256_ALGORITHM).hnadsh(str3).hnadsa(hnadsa2).hnadsj(appId).hnadsd(com.hihonor.adsdk.base.j.e.hnadsb().hnadsc()).hnadse(context.getPackageName()).hnadsb("1");
        b.C0466b hnadsf2 = com.hihonor.adsdk.base.init.b.hnadsc().hnadsf();
        if (hnadsf2 != null) {
            hnadsb2.hnadsc(hnadsf2.hnadsa());
        }
        hnadsb2.hnadsk(com.hihonor.adsdk.base.j.b.hnadsa(context, str + hnadsb2.hnadsb() + str2, appKey));
        return hnadsb2.hnadsa();
    }

    private static int hnadsa(Date date) {
        String valueOf;
        int length;
        if (date != null && (length = (valueOf = String.valueOf(date.getTime())).length()) > 3) {
            return q.hnadsa(valueOf.substring(0, length - 3), 0);
        }
        return 0;
    }

    private static String hnadsa(AdSlot adSlot) {
        com.hihonor.adsdk.common.b.b.hnadsa(hnadsa, (Object) "getAdContext");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(hnadsc, com.hihonor.adsdk.base.j.b.hnadsa(HnAds.get().getContext(), hnadse) ? 1 : 2);
            jSONObject.put(hnadsd, 1);
        } catch (Exception e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "getAdContext errorMsg = " + e.getMessage(), new Object[0]);
        }
        hnadsa(jSONObject, adSlot);
        int length = jSONObject.length();
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsa, "getAdContext jsonObjectLength = %d", Integer.valueOf(length));
        if (length > 0) {
            return jSONObject.toString();
        }
        return null;
    }

    private static void hnadsa(JSONObject jSONObject, AdSlot adSlot) {
        com.hihonor.adsdk.common.b.b.hnadsa(hnadsa, (Object) "handleMediaAdContext");
        if (TextUtils.isEmpty(adSlot.getAdContext())) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsa, "handleMediaAdContext adContext is empty", new Object[0]);
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(adSlot.getAdContext());
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (!hnadsc.equals(next) && !hnadsd.equals(next)) {
                    jSONObject.put(next, jSONObject2.get(next));
                }
            }
        } catch (Exception e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "handleMediaAdContext errorMsg = " + e.getMessage(), new Object[0]);
        }
    }
}
