package com.byazt.aw;

import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 207, 107})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class f extends iy {
    public static final ThreadLocal<StringBuilder> k = new ThreadLocal<StringBuilder>() { // from class: com.byazt.aw.f.1
        @Override // java.lang.ThreadLocal
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public StringBuilder initialValue() {
            return new StringBuilder();
        }
    };

    public f() {
        super(com.byazt.pob.l.PLUS);
    }

    @Override // com.byazt.zle.st
    public Object st(Map<String, JSONObject> map) {
        Object st;
        Object st2 = this.st.st(map);
        if (st2 == null || (st = this.ix.st(map)) == null) {
            return null;
        }
        if (!(st2 instanceof String) && !(st instanceof String)) {
            return com.byazt.wz.dm.st((Number) st2, (Number) st);
        }
        StringBuilder sb = k.get();
        sb.append(st2);
        sb.append(st);
        String sb2 = sb.toString();
        sb.setLength(0);
        return sb2;
    }
}
