package com.jd.ad.sdk.jad_fs;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_an {
    public final List<jad_dq> jad_an = new ArrayList();
    public jad_dq jad_bo;
    public jad_dq jad_cp;

    public final String jad_an(List<jad_dq> list, int i) {
        if (i < 1 || list.size() < i) {
            return "";
        }
        int floor = (int) Math.floor(list.size() / i);
        if (floor > 9) {
            floor = 9;
        }
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < floor) {
            i2++;
            arrayList.add(list.get((i * i2) - 1));
        }
        long j = ((jad_dq) arrayList.get(0)).jad_an;
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            jad_dq jad_dqVar = (jad_dq) it.next();
            sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            sb.append(jad_dqVar.jad_bo);
            sb.append(",");
            sb.append(jad_dqVar.jad_cp);
            sb.append(",");
            sb.append(jad_dqVar.jad_an - j);
            j = jad_dqVar.jad_an;
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0044, code lost:
    
        if (com.jd.ad.sdk.jad_qd.jad_an.jad_an("af", true) == false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String jad_an() {
        /*
            r5 = this;
            java.lang.String r0 = "af"
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            android.app.Application r2 = com.jd.ad.sdk.jad_fq.jad_cp.jad_an()     // Catch: org.json.JSONException -> L97
            java.lang.String r3 = "jbr"
            int r4 = com.jd.ad.sdk.jad_qd.jad_an.jad_tg()     // Catch: org.json.JSONException -> L97
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: org.json.JSONException -> L97
            r1.putOpt(r3, r4)     // Catch: org.json.JSONException -> L97
            java.lang.String r3 = "sof"
            int r4 = com.jd.ad.sdk.jad_qd.jad_an.jad_zm()     // Catch: org.json.JSONException -> L97
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: org.json.JSONException -> L97
            r1.putOpt(r3, r4)     // Catch: org.json.JSONException -> L97
            java.lang.String r3 = "sl"
            int r2 = com.jd.ad.sdk.jad_qd.jad_an.jad_cp(r2)     // Catch: org.json.JSONException -> L97
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: org.json.JSONException -> L97
            r1.putOpt(r3, r2)     // Catch: org.json.JSONException -> L97
            java.lang.String r2 = "em"
            int r3 = com.jd.ad.sdk.jad_qd.jad_an.jad_uh()     // Catch: org.json.JSONException -> L97
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: org.json.JSONException -> L97
            r1.putOpt(r2, r3)     // Catch: org.json.JSONException -> L97
            r2 = 1
            boolean r3 = com.jd.ad.sdk.jad_qd.jad_an.jad_an(r0, r2)     // Catch: java.lang.Exception -> L46
            if (r3 != 0) goto L47
        L46:
            r2 = -1
        L47:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: org.json.JSONException -> L97
            r1.putOpt(r0, r2)     // Catch: org.json.JSONException -> L97
            java.lang.String r0 = "hoo"
            java.lang.String r2 = com.jd.ad.sdk.jad_qd.jad_an.jad_vi()     // Catch: org.json.JSONException -> L97
            r1.putOpt(r0, r2)     // Catch: org.json.JSONException -> L97
            java.lang.String r0 = "open"
            java.lang.String r2 = com.jd.ad.sdk.jad_qd.jad_an.jad_wj()     // Catch: org.json.JSONException -> L97
            r1.putOpt(r0, r2)     // Catch: org.json.JSONException -> L97
            java.lang.String r0 = "dbg"
            java.lang.String r2 = com.jd.ad.sdk.jad_qd.jad_an.jad_sf()     // Catch: org.json.JSONException -> L97
            r1.putOpt(r0, r2)     // Catch: org.json.JSONException -> L97
            java.lang.String r0 = "clo"
            java.lang.String r2 = "NA"
            r1.putOpt(r0, r2)     // Catch: org.json.JSONException -> L97
            java.lang.String r0 = "pac"
            java.lang.String r2 = com.jd.ad.sdk.jad_qd.jad_an.jad_an()     // Catch: org.json.JSONException -> L97
            r1.putOpt(r0, r2)     // Catch: org.json.JSONException -> L97
            java.lang.String r0 = "soa"
            java.lang.String r2 = com.jd.ad.sdk.jad_qd.jad_an.jad_qd()     // Catch: org.json.JSONException -> L97
            r1.putOpt(r0, r2)     // Catch: org.json.JSONException -> L97
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: org.json.JSONException -> L97
            r0.<init>()     // Catch: org.json.JSONException -> L97
            java.lang.String r2 = "Cheat AC Params: "
            r0.append(r2)     // Catch: org.json.JSONException -> L97
            r0.append(r1)     // Catch: org.json.JSONException -> L97
            java.lang.String r0 = r0.toString()     // Catch: org.json.JSONException -> L97
            com.jd.ad.sdk.logger.Logger.d(r0)     // Catch: org.json.JSONException -> L97
            goto Lac
        L97:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "getCheatParams Exception: "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.jd.ad.sdk.logger.Logger.d(r0)
        Lac:
            java.lang.String r0 = r1.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jd.ad.sdk.jad_fs.jad_an.jad_an():java.lang.String");
    }
}
