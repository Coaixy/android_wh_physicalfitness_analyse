package com.hihonor.adsdk.base.init.j;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b {
    private static volatile c hnadsa;

    public static synchronized c hnadsa() {
        synchronized (b.class) {
            if (hnadsa != null) {
                return hnadsa;
            }
            hnadsa = new a();
            return hnadsa;
        }
    }
}
