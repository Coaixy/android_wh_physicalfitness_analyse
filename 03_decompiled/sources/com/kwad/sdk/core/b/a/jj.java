package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class jj implements com.kwad.sdk.core.d<com.kwad.sdk.core.network.j> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.sdk.core.network.j jVar, JSONObject jSONObject) {
        a2(jVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.sdk.core.network.j jVar, JSONObject jSONObject) {
        return b2(jVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.sdk.core.network.j jVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        jVar.aSJ = jSONObject.optLong("request_prepare_cost");
        jVar.aSK = jSONObject.optLong("request_add_params_cost");
        jVar.aSL = jSONObject.optLong("request_create_cost");
        jVar.aSM = jSONObject.optInt("keep_alive");
        jVar.aSN = jSONObject.optLong("dns_start");
        jVar.aSO = jSONObject.optLong("dns_cost");
        jVar.aSP = jSONObject.optLong("connect_establish_start");
        jVar.aSQ = jSONObject.optLong("connect_establish_cost");
        jVar.aSR = jSONObject.optLong("request_start");
        jVar.aSS = jSONObject.optLong("request_cost");
        jVar.aST = jSONObject.optLong("request_size");
        jVar.aSU = jSONObject.optLong("response_start");
        jVar.aSV = jSONObject.optLong("response_cost");
        jVar.aSW = jSONObject.optLong("response_parse_cost");
        jVar.aSX = jSONObject.optLong("response_size");
        jVar.aSY = jSONObject.optLong("waiting_response_cost");
        jVar.aSZ = jSONObject.optLong("total_cost");
        jVar.aTa = jSONObject.optInt("proxy_used");
        jVar.aTb = jSONObject.optString("request_id");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(jVar.aTb)) {
            jVar.aTb = "";
        }
        jVar.aTc = jSONObject.optInt("has_data_v2");
        jVar.result = jSONObject.optInt("result");
        jVar.aTd = jSONObject.optLong("response_done_cost");
        jVar.aTe = jSONObject.optString("host_ip");
        if (obj.toString().equals(jVar.aTe)) {
            jVar.aTe = "";
        }
        jVar.aTf = jSONObject.optInt("ip_type");
        jVar.aTg = jSONObject.optInt("recommend_ping_time");
        jVar.aTh = jSONObject.optInt("backup_ping_time");
        jVar.aTi = jSONObject.optInt("other_ping_time");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.sdk.core.network.j jVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = jVar.aSJ;
        if (j != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "request_prepare_cost", j);
        }
        long j2 = jVar.aSK;
        if (j2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "request_add_params_cost", j2);
        }
        long j3 = jVar.aSL;
        if (j3 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "request_create_cost", j3);
        }
        int i = jVar.aSM;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "keep_alive", i);
        }
        long j4 = jVar.aSN;
        if (j4 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "dns_start", j4);
        }
        long j5 = jVar.aSO;
        if (j5 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "dns_cost", j5);
        }
        long j6 = jVar.aSP;
        if (j6 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "connect_establish_start", j6);
        }
        long j7 = jVar.aSQ;
        if (j7 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "connect_establish_cost", j7);
        }
        long j8 = jVar.aSR;
        if (j8 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "request_start", j8);
        }
        long j9 = jVar.aSS;
        if (j9 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "request_cost", j9);
        }
        long j10 = jVar.aST;
        if (j10 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "request_size", j10);
        }
        long j11 = jVar.aSU;
        if (j11 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "response_start", j11);
        }
        long j12 = jVar.aSV;
        if (j12 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "response_cost", j12);
        }
        long j13 = jVar.aSW;
        if (j13 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "response_parse_cost", j13);
        }
        long j14 = jVar.aSX;
        if (j14 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "response_size", j14);
        }
        long j15 = jVar.aSY;
        if (j15 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "waiting_response_cost", j15);
        }
        long j16 = jVar.aSZ;
        if (j16 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "total_cost", j16);
        }
        int i2 = jVar.aTa;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "proxy_used", i2);
        }
        String str = jVar.aTb;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "request_id", jVar.aTb);
        }
        int i3 = jVar.aTc;
        if (i3 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "has_data_v2", i3);
        }
        int i4 = jVar.result;
        if (i4 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "result", i4);
        }
        long j17 = jVar.aTd;
        if (j17 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "response_done_cost", j17);
        }
        String str2 = jVar.aTe;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "host_ip", jVar.aTe);
        }
        int i5 = jVar.aTf;
        if (i5 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "ip_type", i5);
        }
        int i6 = jVar.aTg;
        if (i6 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "recommend_ping_time", i6);
        }
        int i7 = jVar.aTh;
        if (i7 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "backup_ping_time", i7);
        }
        int i8 = jVar.aTi;
        if (i8 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "other_ping_time", i8);
        }
        return jSONObject;
    }
}
