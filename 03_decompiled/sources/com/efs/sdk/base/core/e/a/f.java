package com.efs.sdk.base.core.e.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class f extends a {
    @Override // com.efs.sdk.base.core.e.a.a
    public final void a(com.efs.sdk.base.core.d.b bVar) {
        Double d;
        com.efs.sdk.base.core.config.a.c a2 = com.efs.sdk.base.core.config.a.c.a();
        String str = bVar.f4080a.f4079a;
        com.efs.sdk.base.core.config.a.b bVar2 = a2.d;
        if (com.efs.sdk.base.core.config.a.c.f4070a.nextDouble() * 100.0d <= ((!bVar2.e.containsKey(str) || (d = bVar2.e.get(str)) == null) ? 100.0d : d.doubleValue())) {
            b(bVar);
        }
    }
}
