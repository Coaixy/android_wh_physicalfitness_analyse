package com.igexin.push.core.a.c;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.igexin.push.core.b.r;
import com.igexin.push.extension.mod.BaseActionBean;
import com.igexin.push.extension.mod.PushMessageInterface;
import com.igexin.push.extension.mod.PushTaskBean;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class k implements PushMessageInterface {

    /* renamed from: a, reason: collision with root package name */
    private static final String f6088a = com.igexin.push.config.c.f6050a;

    public static void a(String str, Context context) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Intent a2 = com.igexin.push.g.d.a(str);
            a2.setPackage(context.getPackageName());
            a2.addFlags(268435456);
            context.startActivity(a2);
        } catch (Exception e) {
            com.igexin.c.a.c.a.a(e);
        }
    }

    @Override // com.igexin.push.extension.mod.PushMessageInterface
    public final boolean executeAction(PushTaskBean pushTaskBean, BaseActionBean baseActionBean) {
        String id;
        String messageId;
        String str;
        r rVar = (r) baseActionBean;
        try {
            Intent a2 = com.igexin.push.g.d.a(rVar.b);
            a2.setPackage(com.igexin.push.core.e.l.getPackageName());
            a2.addFlags(268435456);
            if (com.igexin.push.g.c.b(a2, com.igexin.push.core.e.l)) {
                com.igexin.push.core.e.l.startActivity(a2);
                com.igexin.push.core.a.b.d();
                id = pushTaskBean.getTaskId();
                messageId = pushTaskBean.getMessageId();
                str = rVar.getDoActionId();
            } else {
                String str2 = f6088a;
                com.igexin.c.a.c.a.a(str2, "execute failed, activity not exist");
                com.igexin.c.a.c.a.a(str2 + "|execute failed, activity not exist", new Object[0]);
                com.igexin.push.core.a.b.d();
                id = pushTaskBean.getId();
                messageId = pushTaskBean.getMessageId();
                str = rVar.f6111a;
            }
            com.igexin.push.core.a.b.a(id, messageId, str);
            return true;
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
            com.igexin.push.core.a.b.d();
            com.igexin.push.core.a.b.a(pushTaskBean.getId(), pushTaskBean.getMessageId(), rVar.f6111a);
            return true;
        }
    }

    @Override // com.igexin.push.extension.mod.PushMessageInterface
    public final BaseActionBean parseAction(JSONObject jSONObject) {
        try {
            if (!jSONObject.has("do") || !jSONObject.has("actionid") || !jSONObject.has("type") || !jSONObject.has(ContentProviderManager.PROVIDER_URI) || !jSONObject.has("do_failed")) {
                return null;
            }
            String optString = jSONObject.optString(ContentProviderManager.PROVIDER_URI);
            if (TextUtils.isEmpty(optString)) {
                return null;
            }
            r rVar = new r();
            rVar.setType(com.igexin.push.core.b.p);
            rVar.setActionId(jSONObject.getString("actionid"));
            rVar.setDoActionId(jSONObject.getString("do"));
            rVar.b = optString;
            rVar.f6111a = jSONObject.optString("do_failed");
            return rVar;
        } catch (Exception e) {
            com.igexin.c.a.c.a.a(e);
            return null;
        }
    }

    @Override // com.igexin.push.extension.mod.PushMessageInterface
    public final PushMessageInterface.ActionPrepareState prepareExecuteAction(PushTaskBean pushTaskBean, BaseActionBean baseActionBean) {
        r rVar = (r) baseActionBean;
        try {
            Intent a2 = com.igexin.push.g.d.a(rVar.b);
            a2.setPackage(com.igexin.push.core.e.l.getPackageName());
            a2.addFlags(268435456);
            if (com.igexin.push.g.c.b(a2, com.igexin.push.core.e.l)) {
                return PushMessageInterface.ActionPrepareState.success;
            }
            String str = f6088a;
            com.igexin.c.a.c.a.a(str, "execute failed, activity not exist");
            com.igexin.c.a.c.a.a(str + "|execute failed, activity not exist", new Object[0]);
            com.igexin.push.core.a.b.d();
            com.igexin.push.core.a.b.a(pushTaskBean.getId(), pushTaskBean.getMessageId(), rVar.f6111a);
            return PushMessageInterface.ActionPrepareState.stop;
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
            com.igexin.push.core.a.b.d();
            com.igexin.push.core.a.b.a(pushTaskBean.getId(), pushTaskBean.getMessageId(), rVar.f6111a);
            return PushMessageInterface.ActionPrepareState.stop;
        }
    }
}
