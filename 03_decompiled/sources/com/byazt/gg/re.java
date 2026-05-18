package com.byazt.gg;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.byazt.mr.dw;
import com.byazt.mr.f;
import com.byazt.mr.gi;
import com.byazt.mr.q;
import com.byazt.mr.qj;
import com.byazt.mr.wy;
import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

@com.byazt.od.st(st = {0, 1, 1014, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re {
    public ExecutorService dm;
    public final q ix;
    public dw lg;
    public f mi;
    public com.byazt.mr.eb re;
    public Map<String, List<l>> st = new ConcurrentHashMap();
    public Map<String, gi> l = new HashMap();
    public Map<String, qj> k = new HashMap();
    public Map<String, com.byazt.mr.k> eb = new HashMap();

    public re(Context context, q qVar) {
        this.ix = (q) dm.st(qVar);
        com.byazt.ki.st.st(context, qVar.lg());
    }

    private qj eb(com.byazt.mr.ix ixVar) {
        qj re = this.ix.re();
        return re != null ? re : com.byazt.bh.eb.st(ixVar.getRawMemoryCacheSize());
    }

    private gi k(com.byazt.mr.ix ixVar) {
        gi eb = this.ix.eb();
        return eb != null ? com.byazt.bh.st.st(eb) : com.byazt.bh.st.st(ixVar.getMemoryCacheSize());
    }

    private com.byazt.mr.eb lg() {
        com.byazt.mr.eb k = this.ix.k();
        return k == null ? com.byazt.um.ix.st() : k;
    }

    private f m() {
        f st = this.ix.st();
        return st != null ? st : com.byazt.en.ix.st();
    }

    private com.byazt.mr.k re(com.byazt.mr.ix ixVar) {
        com.byazt.mr.k mi = this.ix.mi();
        return mi != null ? mi : new com.byazt.sb.ix(ixVar.getCacheDir(), ixVar.getFileCacheSize(), re());
    }

    private dw sl() {
        dw dm = this.ix.dm();
        return dm == null ? new mi() : dm;
    }

    private ExecutorService v() {
        ExecutorService ix = this.ix.ix();
        return ix != null ? ix : com.byazt.en.l.st();
    }

    public dw dm() {
        if (this.lg == null) {
            this.lg = sl();
        }
        return this.lg;
    }

    public Collection<qj> ix() {
        return this.k.values();
    }

    public Collection<com.byazt.mr.k> l() {
        return this.eb.values();
    }

    public Map<String, List<l>> mi() {
        return this.st;
    }

    public Collection<gi> st() {
        return this.l.values();
    }

    public qj ix(com.byazt.mr.ix ixVar) {
        if (ixVar == null) {
            ixVar = com.byazt.ki.st.st();
        }
        String file = ixVar.getCacheDir().toString();
        qj qjVar = this.k.get(file);
        if (qjVar != null) {
            return qjVar;
        }
        qj eb = eb(ixVar);
        this.k.put(file, eb);
        return eb;
    }

    public com.byazt.mr.k l(com.byazt.mr.ix ixVar) {
        if (ixVar == null) {
            ixVar = com.byazt.ki.st.st();
        }
        String file = ixVar.getCacheDir().toString();
        com.byazt.mr.k kVar = this.eb.get(file);
        if (kVar != null) {
            return kVar;
        }
        com.byazt.mr.k re = re(ixVar);
        this.eb.put(file, re);
        return re;
    }

    public gi st(com.byazt.mr.ix ixVar) {
        if (ixVar == null) {
            ixVar = com.byazt.ki.st.st();
        }
        String file = ixVar.getCacheDir().toString();
        gi giVar = this.l.get(file);
        if (giVar != null) {
            return giVar;
        }
        gi k = k(ixVar);
        this.l.put(file, k);
        return k;
    }

    public f eb() {
        if (this.mi == null) {
            this.mi = m();
        }
        return this.mi;
    }

    public ExecutorService re() {
        ExecutorService st;
        wy l = this.ix.l();
        if (l != null && (st = l.st()) != null) {
            return st;
        }
        if (this.dm == null) {
            this.dm = v();
        }
        return this.dm;
    }

    public com.byazt.mr.eb k() {
        if (this.re == null) {
            this.re = lg();
        }
        return this.re;
    }

    public com.byazt.mr.k st(String str) {
        return l(com.byazt.ki.st.st(new File(str)));
    }

    public com.byazt.cq.st st(l lVar) {
        ImageView.ScaleType scaleType = lVar.getScaleType();
        if (scaleType == null) {
            scaleType = com.byazt.cq.st.st;
        }
        ImageView.ScaleType scaleType2 = scaleType;
        Bitmap.Config k = lVar.k();
        if (k == null) {
            k = com.byazt.cq.st.ix;
        }
        return new com.byazt.cq.st(lVar.getWidth(), lVar.getHeight(), scaleType2, k, lVar.st(), lVar.ix());
    }
}
