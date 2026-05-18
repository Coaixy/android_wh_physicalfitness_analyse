package com.byazt.jt;

import android.content.Context;
import java.util.HashMap;

@com.byazt.od.st(st = {0, 1, 664, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi {
    public static HashMap<Integer, eb> ix;
    public static HashMap<Integer, st> l;
    public static volatile mi st;

    private mi() {
        ix = new HashMap<>();
        l = new HashMap<>();
    }

    public static synchronized mi st() {
        mi miVar;
        synchronized (mi.class) {
            try {
                if (st == null) {
                    synchronized (mi.class) {
                        try {
                            if (st == null) {
                                st = new mi();
                            }
                        } finally {
                        }
                    }
                }
                miVar = st;
            } catch (Throwable th) {
                throw th;
            }
        }
        return miVar;
    }

    public eb st(int i) {
        eb ebVar = ix.get(Integer.valueOf(i));
        if (ebVar != null) {
            return ebVar;
        }
        eb ebVar2 = new eb(i);
        ix.put(Integer.valueOf(i), ebVar2);
        return ebVar2;
    }

    public st st(int i, Context context) {
        st stVar = l.get(Integer.valueOf(i));
        if (stVar != null) {
            return stVar;
        }
        st stVar2 = new st(context, i);
        l.put(Integer.valueOf(i), stVar2);
        return stVar2;
    }
}
