package com.byazt.oo;

import java.util.List;

@com.byazt.od.st(st = {0, 1, 1308, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static void st(List<Integer> list) {
        if (list == null) {
            return;
        }
        while (list.contains(null)) {
            list.remove((Object) null);
        }
        if (list.size() <= 1) {
            return;
        }
        int size = list.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = list.get(i).intValue();
        }
        for (int i2 = 1; i2 < size; i2++) {
            int i3 = iArr[i2];
            int i4 = i2;
            while (i4 > 0) {
                int i5 = iArr[i4 - 1];
                if (i5 > i3) {
                    iArr[i4] = i5;
                    i4--;
                }
            }
            iArr[i4] = i3;
        }
        list.clear();
        for (int i6 = 0; i6 < size; i6++) {
            try {
                list.add(Integer.valueOf(iArr[i6]));
            } catch (RuntimeException unused) {
                return;
            }
        }
    }
}
