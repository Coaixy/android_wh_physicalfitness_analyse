package com.hihonor.adsdk.common.video.g;

import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class c {
    public final File hnadsa;
    public final com.hihonor.adsdk.common.video.g.i.c hnadsb;
    public final com.hihonor.adsdk.common.video.g.i.a hnadsc;
    public final String hnadsd;

    public c(File file, com.hihonor.adsdk.common.video.g.i.c cVar, com.hihonor.adsdk.common.video.g.i.a aVar, String str) {
        this.hnadsa = file;
        this.hnadsb = cVar;
        this.hnadsc = aVar;
        this.hnadsd = str;
    }

    public File hnadsa(String str) {
        return new File(this.hnadsa, this.hnadsb.hnadsa(str));
    }
}
