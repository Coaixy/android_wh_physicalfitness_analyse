package com.huawei.hms.ads;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.ads.AdParam;
import com.huawei.hms.ads.RequestOptions;
import com.huawei.hms.ads.data.SearchInfo;
import com.huawei.openalliance.ad.inter.HiAd;
import com.huawei.openalliance.ad.ipc.RemoteCallResultCallback;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class ag extends ah {
    private static final int B = -111111;
    private static final String Z = "JsbBaseAdRequest";

    public ag(String str) {
        super(str);
    }

    private static void B(AdParam.Builder builder, Integer num) {
        if (num == null || -111111 == num.intValue()) {
            return;
        }
        builder.setThirdNonPersonalizedAd(num);
    }

    private void C(AdParam.Builder builder, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        builder.setContentBundle(Z(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.huawei.hms.ads.data.SearchInfo Code(org.json.JSONObject r12) {
        /*
            r11 = this;
            r0 = 0
            if (r12 == 0) goto L82
            java.lang.String r1 = "searchQry"
            java.lang.String r1 = r12.optString(r1)
            java.lang.String r2 = "searchKwsType"
            java.lang.String r2 = r12.optString(r2)
            java.lang.String r3 = "searchKwsKW"
            java.lang.String r3 = r12.optString(r3)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            boolean r5 = android.text.TextUtils.isEmpty(r3)
            if (r5 != 0) goto L65
            java.lang.String r5 = ","
            java.lang.String[] r3 = r3.split(r5)
            boolean r6 = android.text.TextUtils.isEmpty(r2)
            r7 = 0
            if (r6 != 0) goto L3a
            java.lang.String[] r5 = r2.split(r5)
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L38
            goto L3b
        L38:
            int r2 = r5.length
            goto L3c
        L3a:
            r5 = r0
        L3b:
            r2 = r7
        L3c:
            r6 = r7
        L3d:
            int r8 = r3.length
            if (r6 >= r8) goto L65
            r8 = r3[r6]
            boolean r8 = android.text.TextUtils.isEmpty(r8)
            if (r8 != 0) goto L62
            com.huawei.hms.ads.data.Keyword r8 = new com.huawei.hms.ads.data.Keyword
            int r9 = r6 + 1
            if (r2 < r9) goto L59
            r9 = r5[r6]
            int r9 = com.huawei.openalliance.ad.utils.bc.Code(r9, r7)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            goto L5a
        L59:
            r9 = r0
        L5a:
            r10 = r3[r6]
            r8.<init>(r9, r10)
            r4.add(r8)
        L62:
            int r6 = r6 + 1
            goto L3d
        L65:
            java.lang.String r2 = "searchChnl"
            java.lang.String r12 = r12.optString(r2)
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 == 0) goto L7d
            boolean r2 = r4.isEmpty()
            if (r2 == 0) goto L7d
            boolean r2 = android.text.TextUtils.isEmpty(r12)
            if (r2 != 0) goto L82
        L7d:
            com.huawei.hms.ads.data.SearchInfo r0 = new com.huawei.hms.ads.data.SearchInfo
            r0.<init>(r1, r4, r12)
        L82:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.ads.ag.Code(org.json.JSONObject):com.huawei.hms.ads.data.SearchInfo");
    }

    private Map<String, Bundle> D(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Map map = (Map) com.huawei.openalliance.ad.utils.ad.V(str, Map.class, Map.class);
        fh.Code(Z, "extras: %s", str);
        if (map == null || map.size() == 0) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (entry != null) {
                Bundle bundle = new Bundle();
                String str2 = (String) entry.getKey();
                for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                    if (entry2 != null) {
                        bundle.putString((String) entry2.getKey(), (String) entry2.getValue());
                    }
                }
                hashMap.put(str2, bundle);
            }
        }
        return hashMap;
    }

    private App V(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString("name");
        String optString2 = jSONObject.optString("version");
        String optString3 = jSONObject.optString(com.huawei.openalliance.ad.constant.ba.z);
        if (TextUtils.isEmpty(optString) && TextUtils.isEmpty(optString3) && TextUtils.isEmpty(optString2)) {
            return null;
        }
        return new App(optString3, optString, optString2);
    }

    public abstract void Code(Context context, String str, RemoteCallResultCallback<String> remoteCallResultCallback);

    public Location I(String str) {
        JSONObject optJSONObject = new JSONObject(str).optJSONObject("location");
        if (optJSONObject == null) {
            return null;
        }
        String optString = optJSONObject.optString("latitude");
        String optString2 = optJSONObject.optString("longitude");
        if (TextUtils.isEmpty(optString) || TextUtils.isEmpty(optString2) || !Pattern.matches(com.huawei.openalliance.ad.constant.x.ci, optString) || !Pattern.matches(com.huawei.openalliance.ad.constant.x.ci, optString2)) {
            return null;
        }
        Location location = new Location("");
        location.setLatitude(new BigDecimal(optString).doubleValue());
        location.setLongitude(new BigDecimal(optString2).doubleValue());
        return location;
    }

    public String Z(String str) {
        return str;
    }

    @Override // com.huawei.hms.ads.ah, com.huawei.hms.ads.ae
    public void execute(final Context context, final String str, final RemoteCallResultCallback<String> remoteCallResultCallback) {
        com.huawei.openalliance.ad.utils.i.Code(new Runnable() { // from class: com.huawei.hms.ads.ag.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ag.this.Code(context, str, remoteCallResultCallback);
                } catch (Throwable th) {
                    fh.Code(5, ag.Z, "executeInNetworkThread exception", th);
                    ah.Code(remoteCallResultCallback, ag.this.Code, -1, th.getClass().getSimpleName() + ":" + th.getMessage(), true);
                }
            }
        });
    }

    private static void B(AdParam.Builder builder, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        builder.setAppCountry(str);
    }

    private static void C(RequestOptions.Builder builder, Integer num) {
        if (num == null || -111111 == num.intValue()) {
            return;
        }
        builder.setThirdNonPersonalizedAd(num);
    }

    private static void Code(Context context, Boolean bool) {
        if (bool != null) {
            HiAd.getInstance(context).setAppAutoOpenForbidden(bool.booleanValue());
        }
    }

    private static void Z(AdParam.Builder builder, Integer num) {
        if (num == null || -111111 == num.intValue()) {
            return;
        }
        builder.setHwNonPersonalizedAd(num);
    }

    public AdParam I(Context context, String str) {
        AdParam.Builder builder = new AdParam.Builder();
        Code(context, str, (RequestOptions.Builder) null, builder);
        return builder.build();
    }

    public RequestOptions V(Context context, String str) {
        RequestOptions.Builder builder = new RequestOptions.Builder();
        Code(context, str, builder, (AdParam.Builder) null);
        return builder.build();
    }

    private static void B(RequestOptions.Builder builder, Integer num) {
        if (num == null || -111111 == num.intValue()) {
            return;
        }
        builder.setHwNonPersonalizedAd(num);
    }

    private static void Code(Context context, Integer num) {
        if (num.intValue() != 0) {
            HiAd.getInstance(context).setAppActivateStyle(num.intValue());
        }
    }

    private static void I(AdParam.Builder builder, Integer num) {
        if (num == null || -111111 == num.intValue()) {
            return;
        }
        builder.setNonPersonalizedAd(num);
    }

    private static void V(Context context, Boolean bool) {
        if (bool != null) {
            HiAd.getInstance(context).setAppInstalledNotify(bool.booleanValue());
        }
    }

    private static void Z(AdParam.Builder builder, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        builder.setAppLang(str);
    }

    private static void B(RequestOptions.Builder builder, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        builder.setAppCountry(str);
    }

    private void Code(Context context, String str, RequestOptions.Builder builder, AdParam.Builder builder2) {
        String str2;
        String str3;
        JSONObject jSONObject = new JSONObject(str);
        Integer valueOf = Integer.valueOf(jSONObject.optInt(com.huawei.openalliance.ad.constant.ba.n, -111111));
        Integer valueOf2 = Integer.valueOf(jSONObject.optInt(com.huawei.openalliance.ad.constant.ba.o, -111111));
        Integer valueOf3 = Integer.valueOf(jSONObject.optInt(com.huawei.openalliance.ad.constant.ba.j, -111111));
        Integer valueOf4 = Integer.valueOf(jSONObject.optInt(com.huawei.openalliance.ad.constant.ba.k, -111111));
        Integer valueOf5 = Integer.valueOf(jSONObject.optInt(com.huawei.openalliance.ad.constant.ba.l, -111111));
        Integer valueOf6 = Integer.valueOf(jSONObject.optInt(com.huawei.openalliance.ad.constant.ba.m, -111111));
        String optString = jSONObject.optString(com.huawei.openalliance.ad.constant.ba.p);
        Boolean valueOf7 = Boolean.valueOf(jSONObject.optBoolean(com.huawei.openalliance.ad.constant.ba.G, true));
        Boolean valueOf8 = Boolean.valueOf(jSONObject.optBoolean(com.huawei.openalliance.ad.constant.ba.H, true));
        Integer valueOf9 = Integer.valueOf(jSONObject.optInt(com.huawei.openalliance.ad.constant.ba.J, 0));
        Boolean valueOf10 = Boolean.valueOf(jSONObject.optBoolean(com.huawei.openalliance.ad.constant.ba.K, false));
        String optString2 = jSONObject.optString(com.huawei.openalliance.ad.constant.ba.P);
        String optString3 = jSONObject.optString(com.huawei.openalliance.ad.constant.ba.x);
        String optString4 = jSONObject.optString(com.huawei.openalliance.ad.constant.ba.N);
        String optString5 = jSONObject.optString(com.huawei.openalliance.ad.constant.ba.O);
        Integer valueOf11 = Integer.valueOf(jSONObject.optInt("brand", -111111));
        String optString6 = jSONObject.optString(com.huawei.openalliance.ad.constant.ba.t);
        String optString7 = jSONObject.optString(com.huawei.openalliance.ad.constant.ba.W);
        Map<String, Bundle> D = D(jSONObject.optString(com.huawei.openalliance.ad.constant.ba.M));
        App V = V(jSONObject.optJSONObject("app"));
        Location I = I(str);
        SearchInfo Code = Code(jSONObject.optJSONObject(com.huawei.openalliance.ad.constant.ba.aD));
        if (builder != null) {
            Code(builder, valueOf);
            V(builder, valueOf2);
            Code(builder, optString);
            I(builder, valueOf4);
            Z(builder, valueOf3);
            B(builder, valueOf5);
            C(builder, valueOf6);
            V(builder, optString2);
            I(builder, optString3);
            Code(builder, valueOf7);
            Code(builder, V);
            str3 = optString4;
            Z(builder, str3);
            str2 = optString5;
            B(builder, str2);
            Code(builder, D);
            Code(builder, Code);
        } else {
            str2 = optString5;
            str3 = optString4;
        }
        if (builder2 != null) {
            Code(builder2, valueOf);
            V(builder2, valueOf2);
            Code(builder2, optString);
            I(builder2, valueOf3);
            Z(builder2, valueOf5);
            B(builder2, valueOf6);
            V(builder2, optString2);
            I(builder2, optString3);
            Code(builder2, valueOf7);
            Code(builder2, V);
            Z(builder2, str3);
            B(builder2, str2);
            C(builder2, optString7);
            Code(builder2, I);
            Code(builder2, Code);
        }
        V(context, valueOf11);
        V(context, valueOf8);
        Code(context, valueOf9);
        Code(context, valueOf10);
        if (TextUtils.isEmpty(optString6)) {
            return;
        }
        HiAd.getInstance(context).setCountryCode(optString6);
    }

    private static void I(AdParam.Builder builder, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        builder.setSearchTerm(str);
    }

    private static void V(Context context, Integer num) {
        if (num == null || -111111 == num.intValue()) {
            return;
        }
        HiAd.getInstance(context).setBrand(num.intValue());
    }

    private static void Z(RequestOptions.Builder builder, Integer num) {
        if (num == null || -111111 == num.intValue()) {
            return;
        }
        builder.setNonPersonalizedAd(num);
    }

    private static void Code(AdParam.Builder builder, Location location) {
        if (location != null) {
            builder.setLocation(location);
        }
    }

    private static void I(RequestOptions.Builder builder, Integer num) {
        if (-111111 != num.intValue()) {
            builder.setIsQueryUseEnabled(num);
        }
    }

    private static void V(AdParam.Builder builder, Integer num) {
        if (num == null || -111111 == num.intValue()) {
            return;
        }
        builder.setTagForUnderAgeOfPromise(num);
    }

    private static void Z(RequestOptions.Builder builder, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        builder.setAppLang(str);
    }

    private static void Code(AdParam.Builder builder, App app) {
        if (app != null) {
            builder.setAppInfo(app);
        }
    }

    private static void I(RequestOptions.Builder builder, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        builder.setSearchTerm(str);
    }

    private static void V(AdParam.Builder builder, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        builder.setConsent(str);
    }

    private static void Code(AdParam.Builder builder, SearchInfo searchInfo) {
        if (searchInfo != null) {
            builder.setSearchInfo(searchInfo);
        }
    }

    private static void V(RequestOptions.Builder builder, Integer num) {
        if (num == null || -111111 == num.intValue()) {
            return;
        }
        builder.setTagForUnderAgeOfPromise(num);
    }

    private static void Code(AdParam.Builder builder, Boolean bool) {
        if (bool != null) {
            builder.setRequestLocation(bool.booleanValue());
        }
    }

    private static void V(RequestOptions.Builder builder, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        builder.setConsent(str);
    }

    private static void Code(AdParam.Builder builder, Integer num) {
        if (num == null || -111111 == num.intValue()) {
            return;
        }
        builder.setTagForChildProtection(num);
    }

    private static void Code(AdParam.Builder builder, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        builder.setAdContentClassification(str);
    }

    private static void Code(RequestOptions.Builder builder, App app) {
        if (app != null) {
            builder.setApp(app);
        }
    }

    private static void Code(RequestOptions.Builder builder, SearchInfo searchInfo) {
        if (searchInfo != null) {
            builder.setSearchInfo(searchInfo);
        }
    }

    private static void Code(RequestOptions.Builder builder, Boolean bool) {
        if (bool != null) {
            builder.setRequestLocation(bool);
        }
    }

    private static void Code(RequestOptions.Builder builder, Integer num) {
        if (num == null || -111111 == num.intValue()) {
            return;
        }
        builder.setTagForChildProtection(num);
    }

    private static void Code(RequestOptions.Builder builder, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        builder.setAdContentClassification(str);
    }

    private static void Code(RequestOptions.Builder builder, Map<String, Bundle> map) {
        if (map != null) {
            builder.setExtras(map);
        }
    }
}
