package com.byazt.ha;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.iv.uh;
import com.byazt.iv.ut;
import com.byazt.tmb.zw;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 736, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class k extends st {
    public k(zw zwVar, Context context, String str, com.byazt.ewo.l lVar, String str2) {
        this.st = zwVar;
        this.ix = context;
        this.l = str;
        this.k = lVar;
        this.eb = str2;
    }

    @Override // com.byazt.ha.st
    public com.byazt.vy.ix eb(final Map<String, Object> map) {
        final int k = st.k(map);
        String str = this.l;
        com.byazt.uo.l.st(str, str, uh.i(this.st), k);
        map.put("action_type_button", 2);
        zw zwVar = this.st;
        if (zwVar != null && !TextUtils.isEmpty(zwVar.yj())) {
            map.put("id", Long.valueOf(Double.valueOf(this.st.yj()).longValue()));
        }
        if (!l(k)) {
            l(map);
            return null;
        }
        com.byazt.vy.ix ixVar = new com.byazt.vy.ix() { // from class: com.byazt.ha.k.1
            @Override // com.byazt.suh.IDownloadButtonClickListener
            public void handleComplianceDialog(boolean z) {
            }

            @Override // com.byazt.suh.IDownloadButtonClickListener
            public void handleMarketFailedComplianceDialog() {
                if (map == null) {
                    return;
                }
                com.byazt.uo.l.st(0, k);
                k kVar = k.this;
                kVar.k.st(kVar.ix(k));
                map.remove("downloadButtonClickListener");
                if (k.this.st((com.byazt.tmb.k) null, (com.byazt.vy.ix) null, map)) {
                    return;
                }
                k.this.l(map);
            }
        };
        com.byazt.uo.l.st(map, ixVar);
        return ixVar;
    }

    @Override // com.byazt.ha.st
    public boolean l(int i) {
        Function<SparseArray<Object>, Object> function = this.lg;
        return function != null && com.byazt.uo.l.st(function, i) == 2;
    }

    @Override // com.byazt.ha.st
    public com.byazt.vy.eb st(Map<String, Object> map, final ut<String, Object> utVar) {
        final int k = st.k(utVar);
        return new com.byazt.vy.eb() { // from class: com.byazt.ha.k.2
            @Override // com.byazt.vy.eb
            public void onItemClick() {
                if (k.this.mi || k.this.st.sx()) {
                    com.byazt.uo.l.ix(1, k);
                    utVar.remove("itemClickListener");
                    k.this.lg.apply(com.byazt.kz.k.st().st(17).st(Void.class).st(0, utVar).ix());
                    return;
                }
                k kVar = k.this;
                zw zwVar = kVar.st;
                Context context = kVar.ix;
                String str = kVar.l;
                com.byazt.yfb.st stVar = new com.byazt.yfb.st(zwVar, context, str, uh.l(str));
                stVar.l(true);
                stVar.st((Map<String, Object>) new HashMap());
            }
        };
    }
}
