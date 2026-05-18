package com.byazt.aw;

import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 207, 173})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class g implements com.byazt.zle.st {
    public final String st;

    public g(String str) {
        this.st = str;
    }

    @Override // com.byazt.zle.st
    public String ix() {
        return "'" + this.st + "'";
    }

    @Override // com.byazt.zle.st
    public Object st(Map<String, JSONObject> map) {
        return this.st;
    }

    public String toString() {
        return ix();
    }

    @Override // com.byazt.zle.st
    public com.byazt.pob.eb st() {
        return com.byazt.pob.re.STRING;
    }
}
