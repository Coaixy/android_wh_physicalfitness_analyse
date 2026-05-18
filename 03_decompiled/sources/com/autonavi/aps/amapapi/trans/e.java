package com.autonavi.aps.amapapi.trans;

import android.os.Bundle;
import android.text.TextUtils;
import com.amap.api.location.AMapLocationClientOption;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.tencent.open.SocialConstants;
import okhttp3.HttpUrl;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private StringBuilder f3488a = new StringBuilder();
    private AMapLocationClientOption b = new AMapLocationClientOption();

    private static String b(String str) {
        return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(str) ? "" : str;
    }

    public final void a(AMapLocationClientOption aMapLocationClientOption) {
        if (aMapLocationClientOption == null) {
            this.b = new AMapLocationClientOption();
        } else {
            this.b = aMapLocationClientOption;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0291 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x029d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.autonavi.aps.amapapi.model.a a(com.autonavi.aps.amapapi.model.a r21, byte[] r22, com.autonavi.aps.amapapi.a r23) {
        /*
            Method dump skipped, instructions count: 687
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autonavi.aps.amapapi.trans.e.a(com.autonavi.aps.amapapi.model.a, byte[], com.autonavi.aps.amapapi.a):com.autonavi.aps.amapapi.model.a");
    }

    private void a(com.autonavi.aps.amapapi.model.a aVar, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            sb.append(PPSLabelView.Code);
        }
        if (!TextUtils.isEmpty(str2)) {
            a(str, str2, sb);
        }
        if (!TextUtils.isEmpty(str3)) {
            sb.append(str3);
            sb.append(PPSLabelView.Code);
        }
        if (!TextUtils.isEmpty(str4)) {
            sb.append(str4);
            sb.append(PPSLabelView.Code);
        }
        if (!TextUtils.isEmpty(str5)) {
            sb.append(str5);
            sb.append(PPSLabelView.Code);
        }
        if (!TextUtils.isEmpty(str6)) {
            a(str7, str6, sb, aVar);
        }
        Bundle bundle = new Bundle();
        bundle.putString("citycode", aVar.getCityCode());
        bundle.putString(SocialConstants.PARAM_APP_DESC, sb.toString());
        bundle.putString("adcode", aVar.getAdCode());
        aVar.setExtras(bundle);
        aVar.g(sb.toString());
        String adCode = aVar.getAdCode();
        if (adCode != null && adCode.trim().length() > 0 && this.b.getGeoLanguage() != AMapLocationClientOption.GeoLanguage.EN) {
            aVar.setAddress(sb.toString().replace(PPSLabelView.Code, ""));
        } else {
            aVar.setAddress(sb.toString());
        }
    }

    private void a(String str, String str2, StringBuilder sb) {
        if (this.b.getGeoLanguage() == AMapLocationClientOption.GeoLanguage.EN) {
            if (str2.equals(str)) {
                return;
            }
            sb.append(str2);
            sb.append(PPSLabelView.Code);
            return;
        }
        if (str.contains("市") && str.equals(str2)) {
            return;
        }
        sb.append(str2);
        sb.append(PPSLabelView.Code);
    }

    private void a(String str, String str2, StringBuilder sb, com.autonavi.aps.amapapi.model.a aVar) {
        if (!TextUtils.isEmpty(str) && this.b.getGeoLanguage() != AMapLocationClientOption.GeoLanguage.EN) {
            sb.append("靠近");
            sb.append(str2);
            sb.append(PPSLabelView.Code);
            aVar.setDescription("在" + str2 + "附近");
            return;
        }
        sb.append("Near ".concat(String.valueOf(str2)));
        aVar.setDescription("Near ".concat(String.valueOf(str2)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0075, code lost:
    
        if (r3.length() <= 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0077, code lost:
    
        r10.setCity(r3);
        r4 = r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0081 A[Catch: all -> 0x0105, TryCatch #0 {all -> 0x0105, blocks: (B:3:0x0001, B:5:0x004e, B:7:0x0056, B:9:0x005e, B:12:0x0067, B:13:0x007b, B:15:0x0081, B:16:0x0085, B:19:0x00d1, B:20:0x00e3, B:22:0x00ef, B:23:0x00fe, B:29:0x0071, B:31:0x0077), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00d1 A[Catch: all -> 0x0105, TRY_ENTER, TryCatch #0 {all -> 0x0105, blocks: (B:3:0x0001, B:5:0x004e, B:7:0x0056, B:9:0x005e, B:12:0x0067, B:13:0x007b, B:15:0x0081, B:16:0x0085, B:19:0x00d1, B:20:0x00e3, B:22:0x00ef, B:23:0x00fe, B:29:0x0071, B:31:0x0077), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ef A[Catch: all -> 0x0105, TryCatch #0 {all -> 0x0105, blocks: (B:3:0x0001, B:5:0x004e, B:7:0x0056, B:9:0x005e, B:12:0x0067, B:13:0x007b, B:15:0x0081, B:16:0x0085, B:19:0x00d1, B:20:0x00e3, B:22:0x00ef, B:23:0x00fe, B:29:0x0071, B:31:0x0077), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.autonavi.aps.amapapi.model.a a(java.lang.String r14) {
        /*
            r13 = this;
            r0 = 0
            com.autonavi.aps.amapapi.model.a r10 = new com.autonavi.aps.amapapi.model.a     // Catch: java.lang.Throwable -> L105
            java.lang.String r1 = ""
            r10.<init>(r1)     // Catch: java.lang.Throwable -> L105
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L105
            r1.<init>(r14)     // Catch: java.lang.Throwable -> L105
            java.lang.String r14 = "regeocode"
            org.json.JSONObject r14 = r1.optJSONObject(r14)     // Catch: java.lang.Throwable -> L105
            java.lang.String r1 = "addressComponent"
            org.json.JSONObject r1 = r14.optJSONObject(r1)     // Catch: java.lang.Throwable -> L105
            java.lang.String r2 = "country"
            java.lang.String r2 = r1.optString(r2)     // Catch: java.lang.Throwable -> L105
            java.lang.String r2 = b(r2)     // Catch: java.lang.Throwable -> L105
            r10.setCountry(r2)     // Catch: java.lang.Throwable -> L105
            java.lang.String r2 = "province"
            java.lang.String r2 = r1.optString(r2)     // Catch: java.lang.Throwable -> L105
            java.lang.String r3 = b(r2)     // Catch: java.lang.Throwable -> L105
            r10.setProvince(r3)     // Catch: java.lang.Throwable -> L105
            java.lang.String r2 = "citycode"
            java.lang.String r2 = r1.optString(r2)     // Catch: java.lang.Throwable -> L105
            java.lang.String r2 = b(r2)     // Catch: java.lang.Throwable -> L105
            r10.setCityCode(r2)     // Catch: java.lang.Throwable -> L105
            java.lang.String r4 = "city"
            java.lang.String r4 = r1.optString(r4)     // Catch: java.lang.Throwable -> L105
            java.lang.String r5 = "010"
            boolean r5 = r2.endsWith(r5)     // Catch: java.lang.Throwable -> L105
            if (r5 != 0) goto L6f
            java.lang.String r5 = "021"
            boolean r5 = r2.endsWith(r5)     // Catch: java.lang.Throwable -> L105
            if (r5 != 0) goto L6f
            java.lang.String r5 = "022"
            boolean r5 = r2.endsWith(r5)     // Catch: java.lang.Throwable -> L105
            if (r5 != 0) goto L6f
            java.lang.String r5 = "023"
            boolean r2 = r2.endsWith(r5)     // Catch: java.lang.Throwable -> L105
            if (r2 == 0) goto L67
            goto L6f
        L67:
            java.lang.String r4 = b(r4)     // Catch: java.lang.Throwable -> L105
            r10.setCity(r4)     // Catch: java.lang.Throwable -> L105
            goto L7b
        L6f:
            if (r3 == 0) goto L7b
            int r2 = r3.length()     // Catch: java.lang.Throwable -> L105
            if (r2 <= 0) goto L7b
            r10.setCity(r3)     // Catch: java.lang.Throwable -> L105
            r4 = r3
        L7b:
            boolean r2 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L105
            if (r2 == 0) goto L85
            r10.setCity(r3)     // Catch: java.lang.Throwable -> L105
            r4 = r3
        L85:
            java.lang.String r2 = "district"
            java.lang.String r2 = r1.optString(r2)     // Catch: java.lang.Throwable -> L105
            java.lang.String r5 = b(r2)     // Catch: java.lang.Throwable -> L105
            r10.setDistrict(r5)     // Catch: java.lang.Throwable -> L105
            java.lang.String r2 = "adcode"
            java.lang.String r2 = r1.optString(r2)     // Catch: java.lang.Throwable -> L105
            java.lang.String r9 = b(r2)     // Catch: java.lang.Throwable -> L105
            r10.setAdCode(r9)     // Catch: java.lang.Throwable -> L105
            java.lang.String r2 = "streetNumber"
            org.json.JSONObject r1 = r1.optJSONObject(r2)     // Catch: java.lang.Throwable -> L105
            java.lang.String r2 = "street"
            java.lang.String r2 = r1.optString(r2)     // Catch: java.lang.Throwable -> L105
            java.lang.String r6 = b(r2)     // Catch: java.lang.Throwable -> L105
            r10.setStreet(r6)     // Catch: java.lang.Throwable -> L105
            r10.setRoad(r6)     // Catch: java.lang.Throwable -> L105
            java.lang.String r2 = "number"
            java.lang.String r1 = r1.optString(r2)     // Catch: java.lang.Throwable -> L105
            java.lang.String r7 = b(r1)     // Catch: java.lang.Throwable -> L105
            r10.setNumber(r7)     // Catch: java.lang.Throwable -> L105
            java.lang.String r1 = "pois"
            org.json.JSONArray r1 = r14.optJSONArray(r1)     // Catch: java.lang.Throwable -> L105
            int r2 = r1.length()     // Catch: java.lang.Throwable -> L105
            java.lang.String r8 = "name"
            r11 = 0
            if (r2 <= 0) goto Le2
            org.json.JSONObject r1 = r1.getJSONObject(r11)     // Catch: java.lang.Throwable -> L105
            java.lang.String r1 = r1.optString(r8)     // Catch: java.lang.Throwable -> L105
            java.lang.String r1 = b(r1)     // Catch: java.lang.Throwable -> L105
            r10.setPoiName(r1)     // Catch: java.lang.Throwable -> L105
            r12 = r1
            goto Le3
        Le2:
            r12 = r0
        Le3:
            java.lang.String r1 = "aois"
            org.json.JSONArray r14 = r14.optJSONArray(r1)     // Catch: java.lang.Throwable -> L105
            int r1 = r14.length()     // Catch: java.lang.Throwable -> L105
            if (r1 <= 0) goto Lfe
            org.json.JSONObject r14 = r14.getJSONObject(r11)     // Catch: java.lang.Throwable -> L105
            java.lang.String r14 = r14.optString(r8)     // Catch: java.lang.Throwable -> L105
            java.lang.String r14 = b(r14)     // Catch: java.lang.Throwable -> L105
            r10.setAoiName(r14)     // Catch: java.lang.Throwable -> L105
        Lfe:
            r1 = r13
            r2 = r10
            r8 = r12
            r1.a(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L105
            return r10
        L105:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autonavi.aps.amapapi.trans.e.a(java.lang.String):com.autonavi.aps.amapapi.model.a");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0095 A[Catch: all -> 0x006a, TRY_LEAVE, TryCatch #1 {all -> 0x006a, blocks: (B:11:0x0056, B:14:0x0063, B:17:0x007f, B:19:0x0095, B:26:0x006c), top: B:10:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.autonavi.aps.amapapi.model.a a(java.lang.String r10, android.content.Context r11, com.amap.api.col.p0003nsl.pb r12, com.autonavi.aps.amapapi.a r13) {
        /*
            r9 = this;
            java.lang.String r0 = "#0701"
            java.lang.String r1 = "#0702"
            java.lang.String r2 = "status"
            com.autonavi.aps.amapapi.model.a r3 = new com.autonavi.aps.amapapi.model.a
            java.lang.String r4 = ""
            r3.<init>(r4)
            r4 = 7
            r3.setErrorCode(r4)
            java.lang.StringBuffer r4 = new java.lang.StringBuffer
            r4.<init>()
            r5 = 0
            java.lang.String r6 = "#SHA1AndPackage#"
            r4.append(r6)     // Catch: java.lang.Throwable -> L56
            java.lang.String r11 = com.amap.api.col.p0003nsl.mf.e(r11)     // Catch: java.lang.Throwable -> L56
            r4.append(r11)     // Catch: java.lang.Throwable -> L56
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r11 = r12.b     // Catch: java.lang.Throwable -> L56
            java.lang.String r6 = "gsid"
            java.lang.Object r11 = r11.get(r6)     // Catch: java.lang.Throwable -> L56
            java.util.List r11 = (java.util.List) r11     // Catch: java.lang.Throwable -> L56
            java.lang.Object r11 = r11.get(r5)     // Catch: java.lang.Throwable -> L56
            java.lang.String r11 = (java.lang.String) r11     // Catch: java.lang.Throwable -> L56
            boolean r6 = android.text.TextUtils.isEmpty(r11)     // Catch: java.lang.Throwable -> L56
            if (r6 != 0) goto L41
            java.lang.String r6 = "#gsid#"
            r4.append(r6)     // Catch: java.lang.Throwable -> L56
            r4.append(r11)     // Catch: java.lang.Throwable -> L56
        L41:
            java.lang.String r11 = r12.c     // Catch: java.lang.Throwable -> L56
            boolean r6 = android.text.TextUtils.isEmpty(r11)     // Catch: java.lang.Throwable -> L56
            if (r6 != 0) goto L56
            java.lang.String r6 = "#csid#"
            java.lang.String r11 = java.lang.String.valueOf(r11)     // Catch: java.lang.Throwable -> L56
            java.lang.String r11 = r6.concat(r11)     // Catch: java.lang.Throwable -> L56
            r4.append(r11)     // Catch: java.lang.Throwable -> L56
        L56:
            org.json.JSONObject r11 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L6a
            r11.<init>(r10)     // Catch: java.lang.Throwable -> L6a
            boolean r6 = r11.has(r2)     // Catch: java.lang.Throwable -> L6a
            java.lang.String r7 = "info"
            if (r6 == 0) goto L6c
            boolean r6 = r11.has(r7)     // Catch: java.lang.Throwable -> L6a
            if (r6 != 0) goto L7f
            goto L6c
        L6a:
            r10 = move-exception
            goto Lae
        L6c:
            r13.f(r1)     // Catch: java.lang.Throwable -> L6a
            java.lang.StringBuilder r6 = r9.f3488a     // Catch: java.lang.Throwable -> L6a
            java.lang.String r8 = "json is error:"
            r6.append(r8)     // Catch: java.lang.Throwable -> L6a
            r6.append(r10)     // Catch: java.lang.Throwable -> L6a
            r6.append(r4)     // Catch: java.lang.Throwable -> L6a
            r6.append(r1)     // Catch: java.lang.Throwable -> L6a
        L7f:
            java.lang.String r10 = r11.getString(r2)     // Catch: java.lang.Throwable -> L6a
            java.lang.String r1 = r11.getString(r7)     // Catch: java.lang.Throwable -> L6a
            java.lang.String r2 = "infocode"
            java.lang.String r11 = r11.getString(r2)     // Catch: java.lang.Throwable -> L6a
            java.lang.String r2 = "0"
            boolean r10 = r2.equals(r10)     // Catch: java.lang.Throwable -> L6a
            if (r10 == 0) goto Lce
            r13.f(r0)     // Catch: java.lang.Throwable -> L6a
            java.lang.StringBuilder r10 = r9.f3488a     // Catch: java.lang.Throwable -> L6a
            java.lang.String r2 = "auth fail:"
            r10.append(r2)     // Catch: java.lang.Throwable -> L6a
            r10.append(r1)     // Catch: java.lang.Throwable -> L6a
            r10.append(r4)     // Catch: java.lang.Throwable -> L6a
            r10.append(r0)     // Catch: java.lang.Throwable -> L6a
            java.lang.String r10 = r12.d     // Catch: java.lang.Throwable -> L6a
            com.autonavi.aps.amapapi.utils.h.a(r10, r11, r1)     // Catch: java.lang.Throwable -> L6a
            goto Lce
        Lae:
            java.lang.String r11 = "#0703"
            r13.f(r11)
            java.lang.StringBuilder r12 = r9.f3488a
            java.lang.String r13 = "json exception error:"
            r12.append(r13)
            java.lang.String r13 = r10.getMessage()
            r12.append(r13)
            r12.append(r4)
            r12.append(r11)
            java.lang.String r11 = "parser"
            java.lang.String r12 = "paseAuthFailurJson"
            com.autonavi.aps.amapapi.utils.b.a(r10, r11, r12)
        Lce:
            java.lang.StringBuilder r10 = r9.f3488a
            java.lang.String r10 = r10.toString()
            r3.setLocationDetail(r10)
            java.lang.StringBuilder r10 = r9.f3488a
            int r10 = r10.length()
            if (r10 <= 0) goto Le8
            java.lang.StringBuilder r10 = r9.f3488a
            int r11 = r10.length()
            r10.delete(r5, r11)
        Le8:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autonavi.aps.amapapi.trans.e.a(java.lang.String, android.content.Context, com.amap.api.col.3nsl.pb, com.autonavi.aps.amapapi.a):com.autonavi.aps.amapapi.model.a");
    }

    private static void a(com.autonavi.aps.amapapi.model.a aVar, short s) {
        if (!"-1".equals(aVar.d())) {
            if (s == -1) {
                s = 0;
            } else if (s == 0) {
                s = -1;
            }
            aVar.setConScenario(s);
            return;
        }
        if (s == 101) {
            s = 100;
        }
        aVar.setConScenario(s);
    }
}
