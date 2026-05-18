package com.kwad.sdk.core.b.a;

import com.kwad.components.core.pfmonitor.model.DiskReportInfo;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class dx implements com.kwad.sdk.core.d<DiskReportInfo> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(DiskReportInfo diskReportInfo, JSONObject jSONObject) {
        a2(diskReportInfo, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(DiskReportInfo diskReportInfo, JSONObject jSONObject) {
        return b2(diskReportInfo, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(DiskReportInfo diskReportInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        diskReportInfo.status = jSONObject.optInt("status");
        diskReportInfo.pathList = jSONObject.optString("path_list");
        if (JSONObject.NULL.toString().equals(diskReportInfo.pathList)) {
            diskReportInfo.pathList = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(DiskReportInfo diskReportInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = diskReportInfo.status;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "status", i);
        }
        String str = diskReportInfo.pathList;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "path_list", diskReportInfo.pathList);
        }
        return jSONObject;
    }
}
