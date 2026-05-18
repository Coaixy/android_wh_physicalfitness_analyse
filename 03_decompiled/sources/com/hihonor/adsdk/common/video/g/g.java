package com.hihonor.adsdk.common.video.g;

import android.content.Context;
import com.hihonor.adsdk.common.video.g.j.e;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class g implements e {
    private static final String hnadsb = "ProxyVideoCacheManager";
    private com.hihonor.adsdk.common.video.g.j.e hnadsa;

    public static class b {
        private static final g hnadsa = new g();

        private b() {
        }
    }

    public static g hnadsa() {
        return b.hnadsa;
    }

    private com.hihonor.adsdk.common.video.g.j.e hnadsb(Context context) {
        if (this.hnadsa == null) {
            this.hnadsa = hnadsc(context);
        }
        return this.hnadsa;
    }

    private com.hihonor.adsdk.common.video.g.j.e hnadsc(Context context) {
        return new e.b(context).hnadsa(10, com.hihonor.adsdk.common.video.g.a.hnadsb).hnadsa();
    }

    private g() {
    }

    @Override // com.hihonor.adsdk.common.video.g.e
    public boolean hnadsa(Context context) {
        return hnadsb(context) != null;
    }

    @Override // com.hihonor.adsdk.common.video.g.e
    public boolean hnadsa(Context context, String str) {
        com.hihonor.adsdk.common.video.g.j.e hnadsb2 = hnadsb(context);
        if (hnadsb2 != null) {
            return hnadsb2.hnadse(str);
        }
        com.hihonor.adsdk.common.b.b.hnadse(hnadsb, "isPreCached,proxy is null,return", new Object[0]);
        return false;
    }

    @Override // com.hihonor.adsdk.common.video.g.e
    public void hnadsb(Context context, String str) {
        com.hihonor.adsdk.common.video.g.j.e hnadsb2 = hnadsb(context);
        if (hnadsb2 != null) {
            hnadsb2.hnadsg(str);
        } else {
            com.hihonor.adsdk.common.b.b.hnadse(hnadsb, "preCache,proxy is null,return", new Object[0]);
        }
    }

    @Override // com.hihonor.adsdk.common.video.g.e
    public String hnadsc(Context context, String str) {
        com.hihonor.adsdk.common.video.g.j.e hnadsb2 = hnadsb(context);
        if (hnadsb2 != null) {
            return hnadsb2.hnadsd(str);
        }
        com.hihonor.adsdk.common.b.b.hnadse(hnadsb, "getProxyUrl,proxy is null,return param url", new Object[0]);
        return str;
    }

    @Override // com.hihonor.adsdk.common.video.g.e
    public boolean hnadsa(Context context, String str, String str2) {
        boolean equals = str.equals(str2);
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsb, "isNeedPlayOnline: " + equals, new Object[0]);
        return equals;
    }
}
