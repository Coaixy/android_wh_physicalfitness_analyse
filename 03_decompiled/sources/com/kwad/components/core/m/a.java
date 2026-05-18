package com.kwad.components.core.m;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.d.c;
import java.text.SimpleDateFormat;
import java.util.Date;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a extends com.kwad.sdk.core.response.a.a implements com.kwad.sdk.core.b {
    private static SimpleDateFormat aaI = new SimpleDateFormat("yyyy-MM-dd");
    public int aaJ;
    public long aaK;

    public final boolean l(int i, int i2) {
        c.d("AdForceActiveInfo", "checkAndAddCount forceActiveIntervalHour: " + i + ", forceActiveThreshold: " + i2);
        if (this.aaK <= 0) {
            tn();
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        String format = aaI.format(new Date(this.aaK));
        String format2 = aaI.format(new Date(currentTimeMillis));
        c.d("AdForceActiveInfo", "checkAndAddCount lastDate: " + format + ", currentDate: " + format2);
        if (!format.equals(format2)) {
            this.aaJ = 0;
            tn();
            return true;
        }
        long j = this.aaK + (i * 3600000);
        c.d("AdForceActiveInfo", "checkAndAddCount minTimestamp: " + j + ", currentActiveCount: " + this.aaJ);
        if (j >= currentTimeMillis || this.aaJ > i2) {
            return false;
        }
        tn();
        return true;
    }

    public final void tn() {
        this.aaK = System.currentTimeMillis();
        this.aaJ++;
        c.d("AdForceActiveInfo", "doAddCount, lastForceActiveTimestamp: " + this.aaK + ", currentActiveCount " + this.aaJ);
    }
}
