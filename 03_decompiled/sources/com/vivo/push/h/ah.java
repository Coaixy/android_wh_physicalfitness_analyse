package com.vivo.push.h;

import android.text.TextUtils;
import com.vivo.push.util.NotifyAdapterUtil;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class ah extends ab {
    public ah(com.vivo.push.v vVar) {
        super(vVar);
    }

    @Override // com.vivo.push.s
    public final void a(com.vivo.push.v vVar) {
        com.vivo.push.b.v vVar2 = (com.vivo.push.b.v) vVar;
        if (com.vivo.push.m.a().g() && !a(com.vivo.push.util.ah.c(this.f11701a), vVar2.f(), vVar2.k())) {
            com.vivo.push.util.t.d("OnUndoMsgTask", " vertify msg is error ");
            com.vivo.push.b.y yVar = new com.vivo.push.b.y(1021L);
            HashMap<String, String> hashMap = new HashMap<>();
            hashMap.put(com.heytap.mcssdk.constant.b.c, String.valueOf(vVar2.h()));
            String a2 = com.vivo.push.restructure.a.a().e().a();
            if (!TextUtils.isEmpty(a2)) {
                hashMap.put("remoteAppId", a2);
            }
            yVar.a(hashMap);
            com.vivo.push.m.a().a(yVar);
            return;
        }
        boolean repealNotifyById = NotifyAdapterUtil.repealNotifyById(this.f11701a, vVar2.e());
        com.vivo.push.util.t.d("OnUndoMsgTask", "undo message " + vVar2.e() + ", " + repealNotifyById);
        if (repealNotifyById) {
            com.vivo.push.util.t.b(this.f11701a, "回收client通知成功, 上报埋点 1031, messageId = " + vVar2.e());
            com.vivo.push.util.f.a(vVar2.e(), 1031L);
            return;
        }
        com.vivo.push.util.t.d("OnUndoMsgTask", "undo message fail，messageId = " + vVar2.e());
        com.vivo.push.util.t.c(this.f11701a, "回收client通知失败，messageId = " + vVar2.e());
    }
}
