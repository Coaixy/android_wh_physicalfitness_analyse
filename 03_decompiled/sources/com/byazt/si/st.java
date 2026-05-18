package com.byazt.si;

import com.byazt.eox.re;
import com.byazt.hd.ax;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 468, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public final Map<String, l> ix;
    public final Map<String, k> l;
    public int st;

    @com.byazt.od.st(st = {0, 1, 468, 230})
    /* renamed from: com.byazt.si.st$st, reason: collision with other inner class name */
    public static final class C0270st {
        public static final st st = new st();
    }

    public k ix(String str, List<com.byazt.yon.l> list) {
        k remove;
        synchronized (this.l) {
            remove = this.l.remove(str);
        }
        if (remove == null) {
            return null;
        }
        if (re.st(remove.re(), list)) {
            try {
                remove.eb();
            } catch (InterruptedException e) {
                ax.st(e);
            }
            if (remove.dm() && remove.mi()) {
                return remove;
            }
        }
        try {
            remove.k();
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public void st(String str, l lVar) {
        synchronized (this.ix) {
            this.ix.put(str, lVar);
        }
    }

    private st() {
        this.ix = new HashMap();
        this.l = new LinkedHashMap(3);
        this.st = 3;
    }

    public void st(int i) {
        this.st = i;
    }

    public l st(String str, List<com.byazt.yon.l> list) {
        l remove;
        synchronized (this.ix) {
            remove = this.ix.remove(str);
        }
        if (remove == null) {
            return null;
        }
        if (re.st(remove.dm(), list)) {
            try {
                remove.k();
            } catch (InterruptedException e) {
                ax.st(e);
            }
            if (remove.re() && remove.eb()) {
                return remove;
            }
        }
        try {
            remove.l();
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public boolean st(String str) {
        l lVar = this.ix.get(str);
        if (lVar != null) {
            if (lVar.mi()) {
                return true;
            }
            if (lVar.re() && lVar.eb()) {
                return true;
            }
        }
        return false;
    }

    public static st st() {
        return C0270st.st;
    }
}
