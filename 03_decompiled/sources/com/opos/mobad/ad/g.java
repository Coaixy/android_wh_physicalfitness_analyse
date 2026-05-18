package com.opos.mobad.ad;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface g {
    public static final g c = new g() { // from class: com.opos.mobad.ad.g.1
        @Override // com.opos.mobad.ad.g
        public void a() {
            com.opos.cmn.an.f.a.b("IInitListener", "init success.");
        }

        @Override // com.opos.mobad.ad.g
        public void a(String str) {
            StringBuilder sb = new StringBuilder();
            sb.append("init failed.reason=");
            if (str == null) {
                str = "";
            }
            sb.append(str);
            com.opos.cmn.an.f.a.c("IInitListener", sb.toString());
        }
    };

    void a();

    void a(String str);
}
