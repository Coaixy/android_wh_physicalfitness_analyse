package com.kwad.sdk.commercial.b;

import com.ksad.json.annotation.KsJson;
import java.net.URL;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends com.kwad.sdk.commercial.c.a {
    public String aJn;
    public String aJu;
    public String aJv;
    public int aJw;
    public int aJx;
    public int status;
    public String url;

    public static b Il() {
        return new b();
    }

    public final b dn(int i) {
        this.status = i;
        return this;
    }

    /* renamed from: do, reason: not valid java name */
    public final b m101do(int i) {
        this.aJw = i;
        return this;
    }

    public final b dp(String str) {
        this.url = str;
        try {
            URL url = new URL(str);
            this.aJn = url.getHost();
            this.aJu = url.getPath();
        } catch (Throwable unused) {
        }
        return this;
    }

    public final b dq(String str) {
        this.aJv = str;
        return this;
    }

    public final b dp(int i) {
        this.aJx = i;
        return this;
    }
}
