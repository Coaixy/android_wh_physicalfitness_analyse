package com.kwad.sdk.core.b.a;

import com.kwad.components.core.innerEc.qcpx.ReceiveQcpxBody;
import com.yfanads.ads.chanel.ks.utils.KSUtil;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class kk implements com.kwad.sdk.core.d<ReceiveQcpxBody> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(ReceiveQcpxBody receiveQcpxBody, JSONObject jSONObject) {
        a2(receiveQcpxBody, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(ReceiveQcpxBody receiveQcpxBody, JSONObject jSONObject) {
        return b2(receiveQcpxBody, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(ReceiveQcpxBody receiveQcpxBody, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        receiveQcpxBody.flowTag = jSONObject.optString("flowTag");
        if (JSONObject.NULL.toString().equals(receiveQcpxBody.flowTag)) {
            receiveQcpxBody.flowTag = "";
        }
        receiveQcpxBody.llsid = jSONObject.optLong(KSUtil.REQUEST_ID);
        receiveQcpxBody.creativeId = jSONObject.optLong("creativeId");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(ReceiveQcpxBody receiveQcpxBody, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = receiveQcpxBody.flowTag;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "flowTag", receiveQcpxBody.flowTag);
        }
        long j = receiveQcpxBody.llsid;
        if (j != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, KSUtil.REQUEST_ID, j);
        }
        long j2 = receiveQcpxBody.creativeId;
        if (j2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "creativeId", j2);
        }
        return jSONObject;
    }
}
