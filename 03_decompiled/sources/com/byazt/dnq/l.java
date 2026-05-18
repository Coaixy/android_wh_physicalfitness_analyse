package com.byazt.dnq;

import android.os.Bundle;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 732, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public static l st;
    public Map<Integer, Bundle> ix = Collections.synchronizedMap(new HashMap());

    private l() {
    }

    public static synchronized l st() {
        l lVar;
        synchronized (l.class) {
            try {
                if (st == null) {
                    st = new l();
                }
                lVar = st;
            } catch (Throwable th) {
                throw th;
            }
        }
        return lVar;
    }

    public void ix(int i) {
        this.ix.remove(Integer.valueOf(i));
    }

    public void st(int i, Bundle bundle) {
        this.ix.put(Integer.valueOf(i), bundle);
    }

    public Bundle st(int i) {
        return this.ix.get(Integer.valueOf(i));
    }
}
