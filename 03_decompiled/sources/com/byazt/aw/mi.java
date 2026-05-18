package com.byazt.aw;

import com.igexin.push.core.b;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 207, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class mi implements com.byazt.zle.st {
    public final Object st;

    public mi(String str) {
        if (str.equalsIgnoreCase("true")) {
            this.st = Boolean.TRUE;
        } else if (str.equalsIgnoreCase("false")) {
            this.st = Boolean.FALSE;
        } else {
            if (!str.equalsIgnoreCase(b.m)) {
                throw new IllegalArgumentException();
            }
            this.st = null;
        }
    }

    @Override // com.byazt.zle.st
    public String ix() {
        Object obj = this.st;
        return obj != null ? obj.toString() : "NULL";
    }

    @Override // com.byazt.zle.st
    public Object st(Map<String, JSONObject> map) {
        return this.st;
    }

    public String toString() {
        return "KeywordNode [keywordValue=" + this.st + "]";
    }

    @Override // com.byazt.zle.st
    public com.byazt.pob.eb st() {
        return com.byazt.pob.re.CONSTANT;
    }
}
