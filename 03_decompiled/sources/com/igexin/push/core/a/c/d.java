package com.igexin.push.core.a.c;

import com.igexin.push.core.e.f.AnonymousClass11;
import com.igexin.push.extension.mod.BaseActionBean;
import com.igexin.push.extension.mod.PushMessageInterface;
import com.igexin.push.extension.mod.PushTaskBean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class d implements PushMessageInterface {

    /* renamed from: a, reason: collision with root package name */
    public static final String f6080a = "BasicAction";

    @Override // com.igexin.push.extension.mod.PushMessageInterface
    public final boolean executeAction(PushTaskBean pushTaskBean, BaseActionBean baseActionBean) {
        long currentTimeMillis = System.currentTimeMillis() + (((com.igexin.push.core.b.h) baseActionBean).f6099a * 1000);
        com.igexin.push.core.e.f.a().a(true);
        com.igexin.push.core.e.f a2 = com.igexin.push.core.e.f.a();
        if (com.igexin.push.core.e.X != currentTimeMillis) {
            com.igexin.push.core.e.X = currentTimeMillis;
            com.igexin.c.a.b.e.a().a((com.igexin.c.a.d.f) a2.new AnonymousClass11(), false, true);
        }
        if (!baseActionBean.getDoActionId().equals("")) {
            com.igexin.push.core.a.b.d();
            com.igexin.push.core.a.b.a(pushTaskBean.getTaskId(), pushTaskBean.getMessageId(), baseActionBean.getDoActionId());
        }
        return true;
    }

    @Override // com.igexin.push.extension.mod.PushMessageInterface
    public final BaseActionBean parseAction(JSONObject jSONObject) {
        try {
            if (!jSONObject.has("do") || !jSONObject.has("actionid") || !jSONObject.has("duration")) {
                return null;
            }
            com.igexin.push.core.b.h hVar = new com.igexin.push.core.b.h();
            hVar.setType(jSONObject.getString("type"));
            hVar.setActionId(jSONObject.getString("actionid"));
            hVar.setDoActionId(jSONObject.getString("do"));
            if (jSONObject.has("duration")) {
                hVar.f6099a = Long.valueOf(jSONObject.getString("duration")).longValue();
            }
            return hVar;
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
