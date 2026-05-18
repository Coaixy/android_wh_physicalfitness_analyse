package com.kwad.sdk.commercial.smallApp;

import com.ksad.json.annotation.KsJson;
import java.net.URL;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends com.kwad.sdk.commercial.c.a {
    public String aJS;
    public String aJT;
    public String aJU;
    public String aJn;
    public String aJu;
    public int status;
    public String url;

    private b(JumpFrom jumpFrom) {
        if (jumpFrom != null) {
            this.aJU = jumpFrom.getValue();
        }
    }

    public static b a(JumpFrom jumpFrom) {
        return new b(jumpFrom);
    }

    public final b dF(String str) {
        this.url = str;
        try {
            URL url = new URL(str);
            this.aJn = url.getHost();
            this.aJu = url.getPath();
        } catch (Throwable unused) {
        }
        return this;
    }

    public final b dG(String str) {
        this.aJS = str;
        return this;
    }

    public final b dH(String str) {
        this.aJT = str;
        return this;
    }

    public final b du(int i) {
        this.status = i;
        return this;
    }
}
