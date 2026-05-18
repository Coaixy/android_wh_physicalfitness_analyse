package com.byazt.zx;

import android.util.Pair;
import android.util.SparseArray;
import com.byazt.ze.iy;
import com.huawei.openalliance.ad.constant.ai;
import java.util.HashMap;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1042, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg implements iy, Function {
    public static HashMap<String, st> st = new HashMap<>();
    public iy ix = new com.byazt.ri.l();

    @com.byazt.od.st(st = {0, 1, 1042, ai.s})
    public static final class st {
        public int ix;
        public boolean k;
        public long l;
        public String st;

        private st() {
        }
    }

    private Pair<st, Boolean> st(String str) {
        st stVar = st.get(str);
        if (stVar != null) {
            return new Pair<>(stVar, Boolean.FALSE);
        }
        st stVar2 = new st();
        st.put(str, stVar2);
        return new Pair<>(stVar2, Boolean.TRUE);
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        int intValue = ((Integer) sparseArray.get(0)).intValue();
        if (intValue == 1) {
            return get((String) sparseArray.get(1));
        }
        if (intValue == 2) {
            return Integer.valueOf(getInt((String) sparseArray.get(1)));
        }
        if (intValue == 3) {
            return Long.valueOf(getLong((String) sparseArray.get(1)));
        }
        if (intValue == 4) {
            return Boolean.valueOf(getBoolean((String) sparseArray.get(1)));
        }
        if (intValue != 5) {
            return null;
        }
        set((String) sparseArray.get(1), (String) sparseArray.get(2));
        return null;
    }

    @Override // com.byazt.ze.iy
    public String get(String str) {
        Pair<st, Boolean> st2 = st(str);
        if (((Boolean) st2.second).booleanValue()) {
            ((st) st2.first).st = this.ix.get(str);
        }
        return ((st) st2.first).st;
    }

    @Override // com.byazt.ze.iy
    public boolean getBoolean(String str) {
        Pair<st, Boolean> st2 = st(str);
        if (((Boolean) st2.second).booleanValue()) {
            ((st) st2.first).k = this.ix.getBoolean(str);
        }
        return ((st) st2.first).k;
    }

    @Override // com.byazt.ze.iy
    public int getInt(String str) {
        Pair<st, Boolean> st2 = st(str);
        if (((Boolean) st2.second).booleanValue()) {
            ((st) st2.first).ix = this.ix.getInt(str);
        }
        return ((st) st2.first).ix;
    }

    @Override // com.byazt.ze.iy
    public long getLong(String str) {
        Pair<st, Boolean> st2 = st(str);
        if (((Boolean) st2.second).booleanValue()) {
            ((st) st2.first).l = this.ix.getLong(str);
        }
        return ((st) st2.first).l;
    }

    @Override // com.byazt.ze.iy
    public void set(String str, String str2) {
        this.ix.set(str, str2);
    }
}
