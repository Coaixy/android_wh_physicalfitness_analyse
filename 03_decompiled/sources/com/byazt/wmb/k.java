package com.byazt.wmb;

import com.byazt.ww.eb;
import java.lang.ref.WeakReference;

@com.byazt.od.st(st = {0, 1, 695, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends com.byazt.sp.k {
    public final WeakReference<eb> st;

    public k(eb ebVar) {
        this.st = new WeakReference<>(ebVar);
    }

    @Override // com.byazt.kg.st
    public void st() {
        if (this.st.get() != null) {
            this.st.get().st(0);
        }
    }

    @Override // com.byazt.kg.st
    public void st(int i, String str) {
        WeakReference<eb> weakReference = this.st;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.st.get();
    }
}
