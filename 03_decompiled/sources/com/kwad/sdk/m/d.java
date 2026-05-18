package com.kwad.sdk.m;

import com.ksad.json.annotation.KsJson;
import java.util.List;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class d extends com.kwad.sdk.core.response.a.a {
    public List<com.kwad.sdk.m.a.a> blK;
    public List<String> blS;
    public List<a> blT;
    public List<com.kwad.sdk.m.a.b> blU;
    public long funcSwitch;
    public long byteCount = 1000;
    public double sampleRate = 1.0d;

    @KsJson
    public static class a extends com.kwad.sdk.core.response.a.a {
        public String blV;
        public String blW;
    }

    private boolean fC(int i) {
        return (TB() || (this.funcSwitch & ((long) i)) == 0) ? false : true;
    }

    public final boolean TB() {
        return (this.funcSwitch & 1) == 0;
    }

    public final boolean TC() {
        return fC(4);
    }

    public final boolean TD() {
        return fC(16);
    }

    public final boolean TE() {
        return fC(32);
    }
}
