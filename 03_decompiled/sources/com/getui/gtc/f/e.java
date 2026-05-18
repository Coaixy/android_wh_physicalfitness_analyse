package com.getui.gtc.f;

import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class e {
    public com.getui.gtc.dyc.b.c c = new com.getui.gtc.dyc.b.d() { // from class: com.getui.gtc.f.e.1
        @Override // com.getui.gtc.dyc.b.d
        public final void a(Exception exc) {
            e.this.a(exc);
        }

        @Override // com.getui.gtc.dyc.b.c
        public final void b(String str) {
            e.this.a(str);
        }

        @Override // com.getui.gtc.dyc.b.c
        public final void a(Map map, Map map2) {
            e.this.a(map, map2);
        }
    };

    public void a(Exception exc) {
    }

    public abstract void a(String str);

    public abstract void a(Map<String, String> map, Map<String, String> map2);
}
