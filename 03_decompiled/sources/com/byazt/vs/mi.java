package com.byazt.vs;

import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.vs.st;
import com.byazt.ys.z;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@com.byazt.od.st(st = {0, 1, 965, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi implements st.InterfaceC0299st {
    public com.byazt.qjd.ix ix;
    public int k;
    public int l;
    public List<st> st;

    public mi(List<st> list) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.st = copyOnWriteArrayList;
        this.l = 0;
        this.k = 0;
        if (list != null) {
            copyOnWriteArrayList.addAll(list);
        }
    }

    public static /* synthetic */ int k(mi miVar) {
        int i = miVar.l;
        miVar.l = i + 1;
        return i;
    }

    public static /* synthetic */ int re(mi miVar) {
        int i = miVar.k;
        miVar.k = i + 1;
        return i;
    }

    @Override // com.byazt.vs.st.InterfaceC0299st
    public void st(com.byazt.qjd.ix ixVar) {
        if (this.ix != ixVar && ixVar != null) {
            this.ix = ixVar;
        }
        if (z.st(this.st)) {
            return;
        }
        com.byazt.orw.eb.st(new Runnable() { // from class: com.byazt.vs.mi.1
            @Override // java.lang.Runnable
            public void run() {
                if (mi.this.l == 0 && mi.this.ix != null) {
                    mi.this.ix.ix(SystemClock.elapsedRealtime());
                }
                if (mi.this.st.size() > mi.this.l) {
                    ((st) mi.this.st.get(mi.k(mi.this))).st(mi.this);
                }
            }
        });
    }

    @Override // com.byazt.vs.st.InterfaceC0299st
    public com.byazt.qjd.ix st() {
        return this.ix;
    }

    @Override // com.byazt.vs.st.InterfaceC0299st
    public void st(String str) {
        com.byazt.qjd.ix ixVar;
        if (!TextUtils.isEmpty(str) && (ixVar = this.ix) != null) {
            ixVar.ix(str);
        }
        com.byazt.orw.eb.st(new Runnable() { // from class: com.byazt.vs.mi.2
            @Override // java.lang.Runnable
            public void run() {
                if (mi.this.st.size() > mi.this.k) {
                    ((st) mi.this.st.get(mi.re(mi.this))).ix(mi.this);
                }
            }
        });
    }
}
