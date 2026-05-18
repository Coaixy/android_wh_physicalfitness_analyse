package com.byazt.fu;

import com.tencent.smtt.sdk.TbsListener;
import java.util.Arrays;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 2349, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class ax<V, O> implements t<V, O> {
    public final List<com.byazt.zja.st<V>> st;

    public ax(List<com.byazt.zja.st<V>> list) {
        this.st = list;
    }

    @Override // com.byazt.fu.t
    public boolean ix() {
        return this.st.isEmpty() || (this.st.size() == 1 && this.st.get(0).eb());
    }

    @Override // com.byazt.fu.t
    public List<com.byazt.zja.st<V>> l() {
        return this.st;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.st.isEmpty()) {
            sb.append("values=");
            sb.append(Arrays.toString(this.st.toArray()));
        }
        return sb.toString();
    }
}
