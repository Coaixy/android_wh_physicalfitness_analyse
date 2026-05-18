package com.efs.sdk.base.core.e.a;

import com.efs.sdk.base.core.b.a;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.f.f;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class b extends a {
    @Override // com.efs.sdk.base.core.e.a.a
    public final void a(com.efs.sdk.base.core.d.b bVar) {
        com.efs.sdk.base.core.b.a aVar;
        com.efs.sdk.base.core.b.e a2;
        byte[] bArr;
        com.efs.sdk.base.core.f.f fVar;
        if (bVar.b.f4081a) {
            b(bVar);
            return;
        }
        aVar = a.b.f4052a;
        if ("wa".equals(bVar.f4080a.f4079a) || com.efs.sdk.base.core.b.c.a().f4054a) {
            com.efs.sdk.base.core.d.a aVar2 = bVar.f4080a;
            if ((aVar2.c == 0 && ((bArr = bVar.c) == null || bArr.length == 0)) || (a2 = aVar.c.a(aVar2.b)) == null) {
                return;
            }
            a2.a(bVar);
            return;
        }
        if (!aVar.f4051a) {
            fVar = f.a.f4091a;
            int i = com.efs.sdk.base.core.config.a.c.a().d.f4069a;
            if (fVar.b != null || ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
                fVar.b.send(fVar.a("disk_limit", i));
            }
        }
        aVar.f4051a = true;
    }
}
