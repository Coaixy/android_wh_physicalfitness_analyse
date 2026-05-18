package com.byazt.bp;

import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 748, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public volatile Map<String, l> st = new HashMap();

    public l st(String str) {
        if (this.st.containsKey(str) && this.st.get(str) != null) {
            return this.st.get(str);
        }
        ix ixVar = new ix();
        this.st.put(str, ixVar);
        return ixVar;
    }

    public void st(String str, l lVar) {
        if (!this.st.containsKey(str) || this.st.get(str) == null) {
            this.st.put(str, lVar);
        }
    }
}
