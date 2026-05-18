package com.hihonor.adsdk.common.video.g.i;

import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class h extends e {
    private final int hnadsc;

    public h(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("Max count must be positive number!");
        }
        this.hnadsc = i;
    }

    @Override // com.hihonor.adsdk.common.video.g.i.e
    public boolean hnadsa(File file, long j, int i) {
        return i <= this.hnadsc;
    }
}
