package com.byazt.nn;

@com.byazt.od.st(st = {0, 1, 1550, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static volatile ix st;

    public static ix st(com.byazt.ul.eb ebVar) {
        if (st == null) {
            synchronized (ix.class) {
                try {
                    if (st == null) {
                        st = new l(new re(ebVar), ebVar);
                    }
                } finally {
                }
            }
        }
        return st;
    }
}
