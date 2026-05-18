package com.kwad.components.ad.fullscreen.b;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.d.c;
import java.text.SimpleDateFormat;
import java.util.Date;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends com.kwad.sdk.core.response.a.a {
    private static SimpleDateFormat jI = new SimpleDateFormat("yyyy-MM-dd");
    public long jJ;
    public int jK;

    public b() {
        this.jJ = -1L;
        this.jK = -1;
    }

    public final boolean F(int i) {
        int i2 = this.jK;
        return i2 > 0 && i2 >= i;
    }

    public final boolean j(long j) {
        if (this.jJ > 0 && j > 0) {
            try {
                return jI.format(new Date(this.jJ)).equals(jI.format(new Date(j)));
            } catch (Exception e) {
                c.printStackTraceOnly(e);
            }
        }
        return false;
    }

    public b(long j, int i) {
        this.jJ = j;
        this.jK = 1;
    }
}
