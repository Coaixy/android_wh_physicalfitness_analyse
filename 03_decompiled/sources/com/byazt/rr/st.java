package com.byazt.rr;

import android.util.SparseArray;
import com.byazt.hd.ax;
import java.lang.reflect.Method;

@com.byazt.od.st(st = {0, 1, 1057, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st implements ix {
    public Object ix;
    public SparseArray<Method> st = new SparseArray<>();

    @Override // com.byazt.rr.ix
    public <T> T call(int i, Object... objArr) {
        Object obj;
        Method method = this.st.get(i);
        if (method == null || (obj = this.ix) == null) {
            ax.ix(st(), "call method " + i + " failed for null ");
            return null;
        }
        try {
            return obj instanceof Class ? (T) method.invoke(null, objArr) : (T) method.invoke(obj, objArr);
        } catch (Throwable th) {
            ax.ix(st(), "call method " + i + " failed: " + th.getMessage());
            return null;
        }
    }

    public abstract String st();

    @Override // com.byazt.rr.ix
    public void st(int i, Method method) {
        this.st.put(i, method);
    }

    @Override // com.byazt.rr.ix
    public void st(Object obj) {
        this.ix = obj;
    }
}
