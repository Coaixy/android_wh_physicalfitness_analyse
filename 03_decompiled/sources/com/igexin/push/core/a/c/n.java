package com.igexin.push.core.a.c;

import android.content.Intent;
import android.text.TextUtils;
import com.igexin.push.core.b.u;
import com.igexin.push.extension.mod.BaseActionBean;
import com.igexin.push.extension.mod.PushMessageInterface;
import com.igexin.push.extension.mod.PushTaskBean;
import com.umeng.analytics.pro.bm;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class n implements PushMessageInterface {
    @Override // com.igexin.push.extension.mod.PushMessageInterface
    public final boolean executeAction(PushTaskBean pushTaskBean, BaseActionBean baseActionBean) {
        String str = ((u) baseActionBean).f6114a;
        if (!TextUtils.isEmpty(str)) {
            String[] split = str.split("\\|");
            Intent intent = new Intent();
            intent.setPackage(com.igexin.push.core.e.g);
            for (String str2 : split) {
                if (com.igexin.push.core.b.j.equals(str2)) {
                    com.igexin.push.core.d.b.d().b();
                } else {
                    intent.setAction("com.igexin.sdk.action.updatedconfig." + str2);
                    com.igexin.push.core.e.l.sendBroadcast(intent, com.igexin.push.core.e.ac);
                }
            }
        }
        if (baseActionBean.getDoActionId().equals("")) {
            return true;
        }
        com.igexin.push.core.a.b.d();
        com.igexin.push.core.a.b.a(pushTaskBean.getTaskId(), pushTaskBean.getMessageId(), baseActionBean.getDoActionId());
        return true;
    }

    @Override // com.igexin.push.extension.mod.PushMessageInterface
    public final BaseActionBean parseAction(JSONObject jSONObject) {
        try {
            u uVar = new u();
            uVar.setType(com.igexin.push.core.b.t);
            uVar.setActionId(jSONObject.getString("actionid"));
            uVar.setDoActionId(jSONObject.getString("do"));
            uVar.f6114a = jSONObject.getString(bm.e);
            return uVar;
        } catch (JSONException e) {
            com.igexin.c.a.c.a.a(e);
            return null;
        }
    }

    @Override // com.igexin.push.extension.mod.PushMessageInterface
    public final PushMessageInterface.ActionPrepareState prepareExecuteAction(PushTaskBean pushTaskBean, BaseActionBean baseActionBean) {
        return PushMessageInterface.ActionPrepareState.success;
    }
}
