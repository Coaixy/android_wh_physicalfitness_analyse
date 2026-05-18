package com.byazt.uy;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hv.dm;
import com.byazt.tmb.mi;
import java.util.Iterator;

@com.byazt.od.st(st = {0, 1, 1456, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static String st(String str) {
        if (!ax.l() || TextUtils.isEmpty(str)) {
            return str;
        }
        mi miVar = new mi(dm.iy().qj());
        StringBuilder sb = new StringBuilder(str);
        Iterator<String> it = miVar.ix().iterator();
        while (it.hasNext()) {
            if (sb.toString().contains(it.next())) {
                if (sb.toString().contains("?")) {
                    sb.append("&");
                    sb.append(miVar.st());
                } else {
                    sb.append("?");
                    sb.append(miVar.st());
                }
            }
        }
        return sb.toString();
    }
}
