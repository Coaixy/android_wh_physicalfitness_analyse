package com.byazt.pl;

import com.byazt.pl.ix;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 265, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m {
    public static float st(float f) {
        return (float) Math.ceil((f * 16.0f) / 16.0f);
    }

    public static List<ix.st> st(float f, List<ix.st> list) {
        ArrayList<ix.st> arrayList = new ArrayList();
        Iterator<ix.st> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((ix.st) it.next().clone());
        }
        boolean z = true;
        int i = 0;
        int i2 = 0;
        for (ix.st stVar : arrayList) {
            if (stVar.ix) {
                i = (int) (i + stVar.st);
            } else {
                i2 = (int) (i2 + stVar.st);
                z = false;
            }
        }
        if (z && f > i) {
            return arrayList;
        }
        float f2 = i;
        float f3 = f < f2 ? f / f2 : 1.0f;
        float f4 = f > f2 ? (f - f2) / i2 : 0.0f;
        if (f4 > 1.0f) {
            ArrayList arrayList2 = new ArrayList();
            boolean z2 = false;
            for (ix.st stVar2 : arrayList) {
                if (!stVar2.ix) {
                    float f5 = stVar2.l;
                    if (f5 != 0.0f && stVar2.st * f4 > f5) {
                        stVar2.st = f5;
                        stVar2.ix = true;
                        z2 = true;
                    }
                }
                arrayList2.add(stVar2);
            }
            if (z2) {
                return st(f, arrayList2);
            }
        }
        int i3 = 0;
        for (ix.st stVar3 : arrayList) {
            if (stVar3.ix) {
                stVar3.st = st(stVar3.st * f3);
            } else {
                stVar3.st = st(stVar3.st * f4);
            }
            i3 = (int) (i3 + stVar3.st);
        }
        float f6 = i3;
        if (f6 < f) {
            float f7 = f - f6;
            for (int i4 = 0; i4 < arrayList.size() && f7 > 0.0f; i4 = (i4 + 1) % arrayList.size()) {
                ix.st stVar4 = (ix.st) arrayList.get(i4);
                if ((f < f2 && stVar4.ix) || (f > f2 && !stVar4.ix)) {
                    stVar4.st += 0.0625f;
                    f7 -= 0.0625f;
                }
            }
        }
        return arrayList;
    }
}
