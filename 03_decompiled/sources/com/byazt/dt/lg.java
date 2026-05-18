package com.byazt.dt;

import com.byazt.gq.dw;
import com.byazt.gq.q;
import java.net.Proxy;

@com.byazt.od.st(st = {0, 1, 1320, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class lg {
    private static boolean ix(dw dwVar, Proxy.Type type) {
        return !dwVar.dm() && type == Proxy.Type.HTTP;
    }

    public static String st(dw dwVar, Proxy.Type type) {
        StringBuilder sb = new StringBuilder();
        sb.append(dwVar.ix());
        sb.append(' ');
        if (ix(dwVar, type)) {
            sb.append(dwVar.st());
        } else {
            sb.append(st(dwVar.st()));
        }
        sb.append(" HTTP/1.1");
        return sb.toString();
    }

    public static String st(q qVar) {
        String lg = qVar.lg();
        try {
            String v = qVar.v();
            if (v != null) {
                return lg + '?' + v;
            }
        } catch (OutOfMemoryError unused) {
        }
        return lg;
    }
}
