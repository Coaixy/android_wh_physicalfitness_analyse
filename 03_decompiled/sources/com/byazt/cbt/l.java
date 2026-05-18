package com.byazt.cbt;

import android.content.Context;
import com.byazt.hv.EmptyView;
import com.byazt.hv.jf;
import com.byazt.tmb.zw;
import com.byazt.zc.k;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1170, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l extends ix {
    public Double dm;
    public st eb;
    public EmptyView lg;
    public Map<String, Object> mi;
    public String re;

    public interface st {
        boolean st();
    }

    public l() {
    }

    public void st(st stVar) {
        this.eb = stVar;
    }

    public l(zw zwVar, Context context) {
        this.st = zwVar;
        this.ix = context;
        this.mi = new HashMap();
    }

    public void st(String str) {
        this.re = str;
    }

    public void st(EmptyView emptyView) {
        this.lg = emptyView;
    }

    public void st(Map<String, Object> map) {
        Map<String, Object> map2 = this.mi;
        if (map2 == null) {
            this.mi = map;
        } else {
            map2.putAll(map);
        }
    }

    public void st(Double d) {
        this.dm = d;
    }

    @Override // com.byazt.cbt.ix, com.byazt.hmp.st
    public int st(Map<String, Object> map, com.byazt.hmp.l lVar) {
        st stVar;
        if (!jf.ix().td() || (stVar = this.eb) == null || stVar.st()) {
            return 0;
        }
        EmptyView emptyView = this.lg;
        if (emptyView == null) {
            this.mi.put("show_send_type", 1);
            k.st(this.st, this.re, this.mi, this.dm);
        } else {
            emptyView.st("checkWhenClicked");
        }
        return 0;
    }
}
