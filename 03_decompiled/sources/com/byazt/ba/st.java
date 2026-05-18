package com.byazt.ba;

import android.text.TextUtils;
import com.byazt.dn.re;
import com.byazt.hd.ax;
import com.byazt.lr.l;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 2322, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st extends com.byazt.dm.st {
    public st(l lVar, String str, re.st stVar) {
        super(lVar, str, stVar);
    }

    @Override // com.byazt.dm.st
    public void st() {
        l lVar;
        l ix;
        int i;
        Map<String, String> map = this.re;
        if (map == null || map.size() <= 0) {
            return;
        }
        String str = this.re.get("id");
        if (TextUtils.isEmpty(str) || (ix = (lVar = this.l).ix(lVar)) == null) {
            return;
        }
        l k = ix.k(str);
        if (k instanceof com.byazt.td.st) {
            com.byazt.td.st stVar = (com.byazt.td.st) k;
            int i2 = 4;
            int i3 = 3;
            try {
                i2 = Integer.parseInt(this.re.get("col"));
                i3 = Integer.parseInt(this.re.get("row"));
                i = Integer.parseInt(this.re.get("duration"));
            } catch (Exception e) {
                ax.st(e);
                i = 600;
            }
            stVar.st(i2, i3, i);
        }
    }
}
