package com.byazt.j;

import defpackage.uj0;
import java.util.concurrent.atomic.AtomicReference;

@com.byazt.od.st(st = {0, 1, 172, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {
    public static final AtomicReference<Long> st = new AtomicReference<>(0L);

    public static void st(long j) {
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i >= 5) {
                return;
            }
            AtomicReference<Long> atomicReference = st;
            Long l = atomicReference.get();
            if (uj0.OooO00o(atomicReference, l, Long.valueOf(l.longValue() | j))) {
                return;
            } else {
                i = i2;
            }
        }
    }
}
