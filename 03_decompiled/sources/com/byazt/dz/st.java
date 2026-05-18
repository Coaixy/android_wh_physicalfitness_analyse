package com.byazt.dz;

import com.byazt.hd.ax;
import com.byazt.ul.ix;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

@com.byazt.od.st(st = {0, 1, 1059, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class st<T extends com.byazt.ul.ix> extends com.byazt.vv.st {
    public Queue<String> eb;
    public String ix;
    public Queue<T> k = new ConcurrentLinkedQueue();
    public com.byazt.ul.eb l;
    public int re;
    public com.byazt.cu.st st;

    public st(com.byazt.cu.st stVar, Queue<String> queue, String str, com.byazt.ul.eb ebVar) {
        this.re = -1;
        this.st = stVar;
        this.eb = queue;
        this.l = ebVar;
        this.ix = str;
        if (ebVar != null) {
            this.re = ebVar.sl();
        }
    }

    public void ix(T t) {
        if (this.k == null || t == null || !st(t)) {
            return;
        }
        if (this.re > 0 && this.k.size() > this.re) {
            this.k.poll();
        }
        this.k.offer(t);
    }

    public com.byazt.vv.ix st(int i, List<T> list, int i2) {
        com.byazt.vv.ix ixVar = new com.byazt.vv.ix();
        if (list == null || list.size() == 0 || list.get(0) == null || !st(list.get(0))) {
            ixVar.st(false);
            return ixVar;
        }
        ix(i, list, i2);
        ixVar.st(true);
        return ixVar;
    }

    @Override // com.byazt.vv.st
    public List<com.byazt.ul.ix> ix(int i, com.byazt.ul.ix ixVar, boolean z, List<String> list, String str) {
        ArrayList arrayList = new ArrayList();
        this.k.size();
        do {
            T poll = this.k.poll();
            if (poll == null) {
                break;
            }
            arrayList.add(poll);
        } while (arrayList.size() != this.st.ix());
        return arrayList;
    }

    @Override // com.byazt.vv.st
    public boolean st(String str) {
        return this.k.size() > 0;
    }

    public int st() {
        return this.k.size();
    }

    private void ix(int i, List<T> list, int i2) {
        com.byazt.ul.ix ixVar;
        int size = this.k.size();
        if ((i == -1 || i == 200 || i == 509 || i == -3) && list != null && list.size() != 0 && size != 0) {
            HashMap hashMap = new HashMap();
            for (T t : this.k) {
                if (t != null) {
                    hashMap.put(t.l(), t);
                }
            }
            for (T t2 : list) {
                if (t2 != null && (ixVar = (com.byazt.ul.ix) hashMap.get(t2.l())) != null) {
                    try {
                        this.k.remove(ixVar);
                    } catch (Throwable th) {
                        ax.st(th);
                    }
                }
            }
        }
        this.k.size();
    }

    @Override // com.byazt.vv.st
    public boolean ix(int i, String str, com.byazt.ul.ix ixVar) {
        int size = this.k.size();
        int st = this.st.st();
        com.byazt.bw.st.ix(i);
        return size >= st;
    }
}
