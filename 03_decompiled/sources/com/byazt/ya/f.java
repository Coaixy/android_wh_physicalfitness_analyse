package com.byazt.ya;

import android.util.Pair;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

@com.byazt.od.st(st = {0, 1, 50, 107})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class f {
    public boolean st = false;
    public final Set<Object> ix = new st();
    public final Map<String, com.byazt.fn.mi> l = new HashMap();
    public final Comparator<Pair<String, Float>> k = new Comparator<Pair<String, Float>>() { // from class: com.byazt.ya.f.1
        @Override // java.util.Comparator
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public int compare(Pair<String, Float> pair, Pair<String, Float> pair2) {
            float floatValue = ((Float) pair.second).floatValue();
            float floatValue2 = ((Float) pair2.second).floatValue();
            if (floatValue2 > floatValue) {
                return 1;
            }
            return floatValue > floatValue2 ? -1 : 0;
        }
    };

    public void st(boolean z) {
        this.st = z;
    }

    public void st(String str, float f) {
        if (this.st) {
            com.byazt.fn.mi miVar = this.l.get(str);
            if (miVar == null) {
                miVar = new com.byazt.fn.mi();
                this.l.put(str, miVar);
            }
            miVar.st(f);
            if (str.equals("__container")) {
                Iterator<Object> it = this.ix.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        }
    }
}
