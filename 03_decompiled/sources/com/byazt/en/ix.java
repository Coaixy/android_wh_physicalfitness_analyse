package com.byazt.en;

import com.byazt.mr.f;
import com.byazt.mr.sl;
import java.util.WeakHashMap;

@com.byazt.od.st(st = {0, 1, 572, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public static f st() {
        return new f() { // from class: com.byazt.en.ix.1
            public WeakHashMap<String, String> st = new WeakHashMap<>();

            @Override // com.byazt.mr.f
            public String ix(sl slVar) {
                return st(slVar.getUrl());
            }

            @Override // com.byazt.mr.f
            public String st(sl slVar) {
                return st(slVar.getUrl() + "#width=" + slVar.getWidth() + "#height=" + slVar.getHeight() + "#scaletype=" + slVar.getScaleType() + "#bitmapConfig=" + slVar.getBitmapConfig());
            }

            private String st(String str) {
                String str2 = this.st.get(str);
                if (str2 != null) {
                    return str2;
                }
                String st = com.byazt.mo.l.st(str);
                this.st.put(str, st);
                return st;
            }
        };
    }
}
