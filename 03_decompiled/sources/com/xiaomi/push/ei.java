package com.xiaomi.push;

import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ei implements eg {

    /* renamed from: a, reason: collision with root package name */
    private eg f12171a;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static ei f12172a = new ei();
    }

    private ei() {
    }

    public static ei a() {
        return a.f12172a;
    }

    @Override // com.xiaomi.push.eg
    public void a(ef efVar) {
        eg egVar = this.f12171a;
        if (egVar != null) {
            egVar.a(efVar);
        }
    }

    @Override // com.xiaomi.push.eg
    public void a(String str, Map<String, Object> map) {
        eg egVar = this.f12171a;
        if (egVar != null) {
            egVar.a(str, map);
        }
    }
}
