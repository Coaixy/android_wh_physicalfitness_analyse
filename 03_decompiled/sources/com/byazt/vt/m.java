package com.byazt.vt;

import android.graphics.Bitmap;
import com.byazt.mr.gi;
import java.util.Collection;
import java.util.Iterator;

@com.byazt.od.st(st = {0, 1, 901, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m extends st {
    private Bitmap ix(com.byazt.gg.l lVar) {
        Collection<gi> st = lVar.sl().st();
        Bitmap bitmap = null;
        if (st == null) {
            return null;
        }
        Iterator<gi> it = st.iterator();
        while (it.hasNext() && (bitmap = it.next().st((gi) lVar.getMemoryCacheKey())) == null) {
        }
        return bitmap;
    }

    private Bitmap l(com.byazt.gg.l lVar) {
        return lVar.sl().st(lVar.t()).st((gi) lVar.getMemoryCacheKey());
    }

    @Override // com.byazt.vt.lg
    public void st(com.byazt.gg.l lVar) {
        int eb = lVar.eb();
        Bitmap ix = (eb == 2 || eb == 1) ? (lVar.ax() || lVar.t().isQueryAll()) ? ix(lVar) : l(lVar) : null;
        if (ix != null) {
            lVar.st(new t(ix, null, null, false));
        } else if (lVar.t().isRawMemoryCache()) {
            lVar.st(new sl());
        } else {
            lVar.st(new re());
        }
    }

    @Override // com.byazt.vt.lg
    public String st() {
        return "memory_cache";
    }
}
