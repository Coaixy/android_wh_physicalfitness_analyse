package com.byazt.t;

import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

@com.byazt.od.st(st = {0, 1, 71, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm {
    public int eb = -1;
    public final int k;
    public final ArrayList<st> l;
    public final int mi;
    public int re;
    public static final Set<String> st = new HashSet();
    public static final Set<String> ix = new HashSet();

    @com.byazt.od.st(st = {0, 1, 71, 109})
    public class st {
        public int ix;
        public final String st;

        public st(String str) {
            this.st = str;
        }

        public void ix() {
            dm.ix.add(this.st);
        }

        public void st() {
            dm.st.add(this.st);
        }

        public String toString() {
            return this.st;
        }
    }

    public dm(List<String> list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("urls can't be empty");
        }
        int size = list.size();
        this.k = size;
        this.l = new ArrayList<>(size);
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        for (String str : list) {
            st stVar = new st(str);
            if (st.contains(str)) {
                arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                arrayList2.add(stVar);
            } else if (ix.contains(str)) {
                arrayList = arrayList == null ? new ArrayList() : arrayList;
                arrayList.add(stVar);
            } else {
                this.l.add(stVar);
            }
        }
        if (arrayList != null) {
            this.l.addAll(arrayList);
        }
        if (arrayList2 != null) {
            this.l.addAll(arrayList2);
        }
        Integer num = k.k;
        this.mi = (num == null || num.intValue() <= 0) ? this.k >= 2 ? 1 : 2 : num.intValue();
    }

    public st ix() {
        if (!st()) {
            throw new NoSuchElementException();
        }
        int i = this.eb + 1;
        if (i >= this.k - 1) {
            this.eb = -1;
            this.re++;
        } else {
            this.eb = i;
        }
        st stVar = this.l.get(i);
        stVar.ix = (this.re * this.k) + this.eb;
        return stVar;
    }

    public boolean st() {
        return this.re < this.mi;
    }
}
