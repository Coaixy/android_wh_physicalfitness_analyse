package com.byazt.bw;

import com.byazt.ul.eb;
import com.byazt.ul.k;
import java.util.concurrent.atomic.AtomicLong;

@com.byazt.od.st(st = {0, 1, 1227, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public static void st(AtomicLong atomicLong, int i, eb ebVar) {
        k k = ebVar.k();
        if (k == null || !k.l() || atomicLong == null) {
            return;
        }
        atomicLong.getAndAdd(i);
    }
}
