package com.byazt.hv;

import android.util.SparseArray;
import com.byazt.iv.st;
import com.tencent.smtt.sdk.TbsListener;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 26, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb implements st.ix {
    public final Map<Integer, WeakReference<st.ix>> st = new HashMap();

    @Override // com.byazt.iv.st.ix
    public void ix() {
        Iterator<Map.Entry<Integer, WeakReference<st.ix>>> it = this.st.entrySet().iterator();
        while (it.hasNext()) {
            WeakReference<st.ix> value = it.next().getValue();
            if (value != null) {
                st.ix ixVar = value.get();
                if (ixVar != null) {
                    ixVar.ix();
                } else {
                    it.remove();
                }
            } else {
                it.remove();
            }
        }
    }

    public void st(Function<SparseArray<Object>, Object> function) {
        if (function == null) {
            return;
        }
        function.apply(com.byazt.kz.k.st().st(9).st(Boolean.class).st(0, new com.byazt.ls.st() { // from class: com.byazt.hv.eb.1
            @Override // com.byazt.ls.st
            public void ix() {
                eb.this.st();
            }

            @Override // com.byazt.ls.st
            public void st() {
                eb.this.ix();
            }
        }).ix());
    }

    public void st(st.ix ixVar) {
        if (ixVar == null) {
            return;
        }
        this.st.put(Integer.valueOf(ixVar.hashCode()), new WeakReference<>(ixVar));
    }

    @Override // com.byazt.iv.st.ix
    public void st() {
        Iterator<Map.Entry<Integer, WeakReference<st.ix>>> it = this.st.entrySet().iterator();
        while (it.hasNext()) {
            WeakReference<st.ix> value = it.next().getValue();
            if (value != null) {
                st.ix ixVar = value.get();
                if (ixVar != null) {
                    ixVar.st();
                } else {
                    it.remove();
                }
            } else {
                it.remove();
            }
        }
    }
}
