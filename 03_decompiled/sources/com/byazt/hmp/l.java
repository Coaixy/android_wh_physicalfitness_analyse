package com.byazt.hmp;

import android.view.View;
import com.byazt.tmb.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 157, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public volatile int eb;
    public View k;
    public m l;
    public final com.byazt.rv.k mi;
    public List<st> st = new ArrayList();
    public Map<String, Object> ix = new HashMap();
    public volatile int re = 0;

    public l(com.byazt.rv.k kVar) {
        this.mi = kVar;
    }

    private void ix() {
        this.eb = 0;
        this.re = 0;
    }

    public void st(View view) {
        this.k = view;
    }

    public void st(st stVar) {
        this.st.add(stVar);
    }

    public void st(m mVar) {
        this.l = mVar;
        Iterator<st> it = this.st.iterator();
        while (it.hasNext()) {
            it.next().st(this.l);
        }
    }

    public void st() {
        ((com.byazt.cbt.st) this.mi.st(com.byazt.cbt.st.class)).st(false);
        ix();
        st(0);
    }

    private void st(int i) {
        int size = this.st.size();
        while (i < size) {
            int i2 = i + 1;
            this.eb = i2;
            st stVar = this.st.get(i);
            stVar.st(this.k);
            this.re = stVar.st(this.ix, this);
            if (this.re != 0) {
                if (this.re == 2) {
                    ((com.byazt.cbt.st) this.mi.st(com.byazt.cbt.st.class)).st(this.ix, this);
                    return;
                }
                return;
            }
            i = i2;
        }
    }

    public <T extends st> T st(Class<T> cls) {
        return (T) this.mi.st(cls);
    }
}
