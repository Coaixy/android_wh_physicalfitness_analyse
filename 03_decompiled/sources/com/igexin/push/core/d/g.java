package com.igexin.push.core.d;

import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class g {
    com.getui.gtc.dyc.b.c b = new com.getui.gtc.dyc.b.c() { // from class: com.igexin.push.core.d.g.1
        @Override // com.getui.gtc.dyc.b.c
        public final void a(Map map, Map map2) {
            g.this.a((Map<String, String>) map2);
        }

        @Override // com.getui.gtc.dyc.b.c
        public final void b(String str) {
            g.this.a(str);
        }
    };

    private com.getui.gtc.dyc.b.c a() {
        return this.b;
    }

    public abstract void a(String str);

    public abstract void a(Map<String, String> map);
}
