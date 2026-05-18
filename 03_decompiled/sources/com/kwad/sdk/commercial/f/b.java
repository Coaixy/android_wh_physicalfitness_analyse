package com.kwad.sdk.commercial.f;

import com.ksad.json.annotation.KsJson;
import java.net.URL;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends com.kwad.sdk.commercial.c.a {
    public String aJn;
    public String aJu;
    public int acN;
    public int status;
    public String url;

    public static b Iq() {
        return new b();
    }

    public final b ds(int i) {
        this.status = i;
        return this;
    }

    public final b dt(int i) {
        this.acN = i;
        return this;
    }

    public final b dz(String str) {
        this.url = str;
        try {
            URL url = new URL(str);
            this.aJn = url.getHost();
            this.aJu = url.getPath();
        } catch (Throwable unused) {
        }
        return this;
    }
}
