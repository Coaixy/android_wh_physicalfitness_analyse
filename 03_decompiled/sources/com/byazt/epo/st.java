package com.byazt.epo;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.widget.d;
import com.byazt.orw.l;
import com.byazt.sa.k;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, 2107, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public final Map<String, com.byazt.bx.st> st = new ConcurrentHashMap();

    public Map<String, Object> ix(Context context, Map<String, Object> map, String str) {
        l.st(context);
        com.byazt.bx.st st = st(str);
        if (st != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("buyerId", st.st(context, map));
            hashMap.put(d.u, st.ix(context, map));
            return hashMap;
        }
        k ix = ix(str);
        if (ix == null) {
            return null;
        }
        return ix.ix(context, map);
    }

    public Map<String, com.byazt.bx.st> st() {
        return this.st;
    }

    public void st(String str, com.byazt.bx.st stVar) {
        this.st.put(str, stVar);
    }

    public com.byazt.bx.st st(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.st.get(str);
    }

    public String st(Context context, Map<String, Object> map, String str) {
        l.st(context);
        com.byazt.bx.st st = st(str);
        if (st != null) {
            return st.st(null, null);
        }
        k ix = ix(str);
        if (ix == null) {
            return null;
        }
        return ix.st(context, map);
    }

    public k ix(String str) {
        return com.byazt.de.ix.st().st(str);
    }
}
