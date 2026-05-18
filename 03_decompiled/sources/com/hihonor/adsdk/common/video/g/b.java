package com.hihonor.adsdk.common.video.g;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b {
    private static final String hnadsb = "CacheFactory";
    private e hnadsa;

    /* renamed from: com.hihonor.adsdk.common.video.g.b$b, reason: collision with other inner class name */
    public static class C0491b {
        private static final b hnadsa = new b();

        private C0491b() {
        }
    }

    public static b hnadsa() {
        return C0491b.hnadsa;
    }

    public e hnadsb() {
        if (this.hnadsa == null) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsb, "getCacheManager,initCacheManager", new Object[0]);
            hnadsc();
        }
        return this.hnadsa;
    }

    public void hnadsc() {
        int hnadsb2 = com.hihonor.adsdk.common.video.h.c.hnadsb();
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsb, "initCacheManager,playerType: " + hnadsb2, new Object[0]);
        if (hnadsb2 == 2) {
            this.hnadsa = com.hihonor.adsdk.common.video.g.h.e.c.hnadsa();
        } else if (hnadsb2 == 3) {
            this.hnadsa = com.hihonor.adsdk.common.video.g.h.d.c.hnadsa();
        } else {
            this.hnadsa = g.hnadsa();
        }
    }

    private b() {
    }
}
