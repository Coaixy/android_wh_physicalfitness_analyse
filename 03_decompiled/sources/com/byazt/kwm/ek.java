package com.byazt.kwm;

import androidx.annotation.NonNull;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1858, 185})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ek {
    public static long ix(@NonNull List<lg> list) {
        long j;
        long j2;
        long j3 = 0;
        loop0: while (true) {
            j = -1;
            j2 = -1;
            for (lg lgVar : list) {
                if (j == -1) {
                    if (lgVar.st() > 0) {
                        j = lgVar.l();
                        j2 = lgVar.k();
                    }
                } else if (lgVar.l() > j2) {
                    j3 += j2 - j;
                    if (lgVar.st() > 0) {
                        j = lgVar.l();
                        j2 = lgVar.k();
                    }
                } else if (lgVar.k() > j2) {
                    j2 = lgVar.k();
                }
            }
        }
        return (j < 0 || j2 <= j) ? j3 : j3 + (j2 - j);
    }

    public static long st(@NonNull List<lg> list) {
        int size = list.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            lg lgVar = list.get(i);
            if (lgVar.l() > j) {
                break;
            }
            if (lgVar.eb() > j) {
                j = lgVar.eb();
            }
        }
        return j;
    }
}
