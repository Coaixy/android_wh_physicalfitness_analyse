package com.efs.sdk.base.core.e.a;

import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.processor.action.ILogEncryptAction;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class d extends a {
    private ILogEncryptAction b;

    public d() {
        if (ControllerCenter.getGlobalEnvStruct().getLogEncryptAction() == null) {
            this.b = new com.efs.sdk.base.core.e.b();
        } else {
            this.b = ControllerCenter.getGlobalEnvStruct().getLogEncryptAction();
        }
    }

    @Override // com.efs.sdk.base.core.e.a.a
    public final void a(com.efs.sdk.base.core.d.b bVar) {
        com.efs.sdk.base.core.d.a aVar = bVar.f4080a;
        if (1 == aVar.e && !"wa".equals(aVar.f4079a) && !Constants.LOG_TYPE_STARTPERF.equals(bVar.f4080a.f4079a)) {
            com.efs.sdk.base.core.d.a aVar2 = bVar.f4080a;
            if ((1 != aVar2.b || bVar.b.f4081a) && 1 != aVar2.c) {
                byte[] encrypt = this.b.encrypt(ControllerCenter.getGlobalEnvStruct().getSecret(), bVar.c);
                if (encrypt != null) {
                    bVar.a(encrypt);
                    bVar.a(this.b.getDeVal());
                }
                b(bVar);
                return;
            }
        }
        b(bVar);
    }
}
