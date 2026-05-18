package com.byazt.aw;

import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 207, 185})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ek implements com.byazt.zle.st {
    public Number st;

    public ek(String str) {
        if (str.indexOf(46) < 0) {
            try {
                this.st = Integer.valueOf(str);
            } catch (NumberFormatException unused) {
                this.st = Long.valueOf(str);
            }
        } else {
            Float valueOf = Float.valueOf(str);
            this.st = valueOf;
            if (Float.isInfinite(valueOf.floatValue())) {
                this.st = Double.valueOf(str);
            }
        }
    }

    @Override // com.byazt.zle.st
    public String ix() {
        return this.st.toString();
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
        return com.byazt.pob.re.NUMBER;
    }
}
