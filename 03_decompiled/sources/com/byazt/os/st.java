package com.byazt.os;

import android.content.Context;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1229, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st {
    public JSONObject k;
    public Context st;
    public String l = "";
    public final com.byazt.av.st ix = new com.byazt.av.st();

    public st(Context context, JSONObject jSONObject) {
        this.st = context;
        this.k = jSONObject;
    }

    private String k() {
        return this.l;
    }

    public abstract String ix();

    public abstract String l();

    public com.byazt.av.st st() {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            String ix = ix();
            long currentTimeMillis2 = System.currentTimeMillis();
            this.ix.ix(ix);
            this.ix.st(l());
            this.ix.st(currentTimeMillis2 - currentTimeMillis);
            this.ix.l(k());
            this.ix.l();
            if (this.k.has("index")) {
                this.ix.st(this.k.optInt("index"));
            }
            return this.ix;
        } catch (Exception e) {
            com.byazt.ae.st.ix("__kite" + l() + " doLoad# error " + e.getMessage());
            return this.ix;
        }
    }
}
