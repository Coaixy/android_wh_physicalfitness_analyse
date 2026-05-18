package com.heytap.msp.opos.sv.a;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.msp.opos.sv.interapi.bean.csc.reorder.ReorderRequest;
import com.heytap.msp.opos.sv.interapi.bean.csc.reorder.ReorderResult;
import com.heytap.msp.opos.sv.interapi.bean.csc.reorder.ResultAdEntity;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class a implements b {
    private String a(ReorderRequest reorderRequest) {
        String expItemId = reorderRequest.getExpItemId();
        if (expItemId == null || TextUtils.isEmpty(expItemId)) {
            com.opos.cmn.an.f.a.b("CSCManagerImpl", "requestReq is invalid: expItemId invalid");
            return "requestReq is invalid: expItemId invalid";
        }
        int triggerAction = reorderRequest.getTriggerAction();
        if (triggerAction != 1 && triggerAction != 2) {
            com.opos.cmn.an.f.a.b("CSCManagerImpl", "requestReq is invalid: triggerAction is illegal");
            return "trigger action illegal";
        }
        if (reorderRequest.getRecorderReqEntityList() != null && !reorderRequest.getRecorderReqEntityList().isEmpty()) {
            return "";
        }
        com.opos.cmn.an.f.a.b("CSCManagerImpl", "requestReq is invalid: reqAdEntityList is null or empty");
        return "requestReq is invalid: reqAdEntityList is null or empty";
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0105  */
    @Override // com.heytap.msp.opos.sv.a.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.heytap.msp.opos.sv.interapi.bean.csc.reorder.ReorderResult reorder(android.content.Context r8, com.heytap.msp.opos.sv.interapi.bean.csc.reorder.ReorderRequest r9) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.msp.opos.sv.a.a.reorder(android.content.Context, com.heytap.msp.opos.sv.interapi.bean.csc.reorder.ReorderRequest):com.heytap.msp.opos.sv.interapi.bean.csc.reorder.ReorderResult");
    }

    private boolean a(Context context) {
        return com.heytap.msp.opos.sv.a.b.a.a(context) >= 1000000;
    }

    private boolean a(ReorderResult reorderResult) {
        List<ResultAdEntity> reorderEntityList = reorderResult.getReorderEntityList();
        return (reorderResult.getCode() != 0 || reorderEntityList == null || reorderEntityList.isEmpty()) ? false : true;
    }
}
