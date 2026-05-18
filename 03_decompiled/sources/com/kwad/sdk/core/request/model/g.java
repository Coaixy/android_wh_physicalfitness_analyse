package com.kwad.sdk.core.request.model;

import com.ksad.json.annotation.KsJson;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class g extends com.kwad.sdk.core.response.a.a {
    public String aWK;
    public String aWL;
    public String aWM;
    public String aWN;
    public String serviceToken;
    public int thirdAge;
    public int thirdGender;
    public String thirdInterest;

    public static g Np() {
        return new g();
    }

    public final g fg(String str) {
        this.aWK = str;
        return this;
    }

    public final g fh(String str) {
        this.aWM = str;
        return this;
    }

    public final g fi(String str) {
        this.serviceToken = str;
        return this;
    }

    public final void fj(String str) {
        this.aWN = str;
    }
}
