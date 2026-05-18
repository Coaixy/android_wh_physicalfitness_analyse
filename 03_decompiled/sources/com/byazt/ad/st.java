package com.byazt.ad;

import android.text.TextUtils;
import com.byazt.iv.vr;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 730, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static volatile st st;
    public Map<String, ix> ix = new HashMap();

    private st() {
        st(com.byazt.xut.st.l());
        st(com.byazt.jh.st.st());
        st(com.byazt.nxv.st.l());
        st(com.byazt.by.st.st());
        st(com.byazt.zc.ix.st());
    }

    public static st st() {
        if (st == null) {
            synchronized (st.class) {
                try {
                    if (st == null) {
                        st = new st();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    private void st(ix ixVar) {
        this.ix.put(ixVar.ix(), ixVar);
    }

    public String st(String str, String str2) {
        if (this.ix.containsKey(str)) {
            String st2 = this.ix.get(str).st(str2);
            return TextUtils.isEmpty(st2) ? "-1" : st2;
        }
        return vr.st(str).get(str2, "-1");
    }

    public void st(String str, String str2, String str3) {
        if (this.ix.containsKey(str)) {
            this.ix.get(str).st(str2, str3);
        } else {
            vr.st(str).put(str2, str3);
        }
    }
}
