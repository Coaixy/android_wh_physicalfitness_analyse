package com.byazt.ga;

import com.byazt.hv.i;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1041, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public final List<String> ix = new ArrayList();
    public final String st;

    public st(String str) {
        this.st = str;
    }

    public static void st(String str, String str2) {
        st stVar = (st) i.st(str, st.class);
        if (stVar != null) {
            stVar.st(str2);
            return;
        }
        st stVar2 = new st(str);
        stVar2.st(str2);
        i.st(str, stVar2, st.class);
    }

    public void st(String str) {
        this.ix.add(str);
    }
}
