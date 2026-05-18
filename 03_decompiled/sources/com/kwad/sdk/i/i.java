package com.kwad.sdk.i;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class i implements b {
    public double aJk;
    public String bhK;
    public String bhL;
    public String bhM;
    public long bhN = System.currentTimeMillis();

    public static i RP() {
        return new i();
    }

    public final i gV(String str) {
        this.bhK = str;
        return this;
    }

    public final i gW(String str) {
        this.bhL = str;
        return this;
    }

    public final i gX(String str) {
        this.bhM = str;
        return this;
    }

    public final i l(double d) {
        this.aJk = d;
        return this;
    }

    @Override // com.kwad.sdk.i.b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        c.a(jSONObject, "ratio", Double.valueOf(this.aJk));
        c.a(jSONObject, "ratio_count", Double.valueOf(j.m(this.aJk)));
        c.putValue(jSONObject, "log_build_time_ms", this.bhN);
        c.putValue(jSONObject, "log_level", this.bhK);
        c.putValue(jSONObject, "log_tag", this.bhL);
        c.putValue(jSONObject, "log_content", this.bhM);
        return jSONObject;
    }
}
