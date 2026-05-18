package com.byazt.de;

import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;

@com.byazt.od.st(st = {0, 1, 162, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class dm extends com.byazt.ls.k {
    public com.byazt.ek.l st;

    public dm(com.byazt.ek.l lVar) {
        this.st = lVar;
    }

    @Override // com.byazt.ls.k
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == -99999986) {
            return (T) st().sparseArray();
        }
        return null;
    }

    public PluginValueSet st() {
        com.byazt.n.st st = com.byazt.n.st.st();
        com.byazt.ek.l lVar = this.st;
        st.st(8468, lVar != null ? lVar.st() : new HashMap<>());
        com.byazt.ek.l lVar2 = this.st;
        st.st(8469, lVar2 != null ? lVar2.eb() : 0);
        com.byazt.ek.l lVar3 = this.st;
        st.st(8470, lVar3 != null ? lVar3.l() : "");
        com.byazt.ek.l lVar4 = this.st;
        st.st(8471, lVar4 != null ? lVar4.k() : "");
        com.byazt.ek.l lVar5 = this.st;
        st.st(8472, lVar5 != null ? lVar5.ix() : "");
        com.byazt.ek.l lVar6 = this.st;
        st.st(8473, lVar6 != null ? lVar6.re() : "");
        com.byazt.ek.l lVar7 = this.st;
        st.st(8474, lVar7 != null ? lVar7.mi() : "");
        return st.ix();
    }
}
