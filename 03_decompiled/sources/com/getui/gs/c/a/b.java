package com.getui.gs.c.a;

import com.getui.gtc.dyc.b.c;
import com.getui.gtc.dyc.b.d;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class b {
    public c b = new d() { // from class: com.getui.gs.c.a.b.1
        @Override // com.getui.gtc.dyc.b.d
        public final void a(Exception exc) {
            b.this.a(exc);
        }

        @Override // com.getui.gtc.dyc.b.c
        public final void b(String str) {
        }

        @Override // com.getui.gtc.dyc.b.c
        public final void a(Map map, Map map2) {
            b.this.a((Map<String, String>) map2);
        }
    };

    public void a(Exception exc) {
    }

    public abstract void a(Map<String, String> map);
}
