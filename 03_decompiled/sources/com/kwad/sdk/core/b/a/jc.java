package com.kwad.sdk.core.b.a;

import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.kwad.components.ad.nativead.monitor.NativeAdMonitor;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class jc implements com.kwad.sdk.core.d<NativeAdMonitor.NativeReportMsg> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(NativeAdMonitor.NativeReportMsg nativeReportMsg, JSONObject jSONObject) {
        a2(nativeReportMsg, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(NativeAdMonitor.NativeReportMsg nativeReportMsg, JSONObject jSONObject) {
        return b2(nativeReportMsg, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(NativeAdMonitor.NativeReportMsg nativeReportMsg, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        nativeReportMsg.state = jSONObject.optInt(CommonConstant.ReqAccessTokenParam.STATE_LABEL);
        nativeReportMsg.containerType = jSONObject.optString("container_type");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(nativeReportMsg.containerType)) {
            nativeReportMsg.containerType = "";
        }
        nativeReportMsg.containerName = jSONObject.optString("container_name");
        if (obj.toString().equals(nativeReportMsg.containerName)) {
            nativeReportMsg.containerName = "";
        }
        nativeReportMsg.height = jSONObject.optInt("height");
        nativeReportMsg.width = jSONObject.optInt("width");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(NativeAdMonitor.NativeReportMsg nativeReportMsg, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = nativeReportMsg.state;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, CommonConstant.ReqAccessTokenParam.STATE_LABEL, i);
        }
        String str = nativeReportMsg.containerType;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "container_type", nativeReportMsg.containerType);
        }
        String str2 = nativeReportMsg.containerName;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "container_name", nativeReportMsg.containerName);
        }
        int i2 = nativeReportMsg.height;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "height", i2);
        }
        int i3 = nativeReportMsg.width;
        if (i3 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "width", i3);
        }
        return jSONObject;
    }
}
