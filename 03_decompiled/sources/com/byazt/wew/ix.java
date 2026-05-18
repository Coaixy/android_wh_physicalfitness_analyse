package com.byazt.wew;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hv.dm;
import com.byazt.orw.eb;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1922, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class ix extends com.byazt.ls.k implements com.byazt.ag.ix, com.byazt.ag.st {
    public boolean ix = false;
    public boolean l = false;
    public com.byazt.ag.ix st;

    public ix(com.byazt.ag.ix ixVar) {
        this.st = ixVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(Context context, com.byazt.rq.ix ixVar, com.byazt.wf.ix ixVar2, Map<String, Object> map) {
        this.ix = false;
        this.l = false;
        if (dm.iy().jz()) {
            ix(context, ixVar, ixVar2, map);
            st(ixVar);
            return;
        }
        try {
            ix(context, ixVar, ixVar2, map);
            st(ixVar);
        } catch (Throwable th) {
            st(new com.byazt.rc.st(com.byazt.og.ix.st(th)));
            ax.st(th);
        }
    }

    @Override // com.byazt.ls.k
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        return null;
    }

    public abstract void ix(Context context, com.byazt.rq.ix ixVar, com.byazt.wf.ix ixVar2, Map<String, Object> map);

    public boolean ix() {
        return this.ix;
    }

    @Override // com.byazt.ag.st
    public String st(Context context, com.byazt.rq.ix ixVar, com.byazt.wf.ix ixVar2) {
        return null;
    }

    @Override // com.byazt.ag.st
    public final void st(final Context context, final com.byazt.rq.ix ixVar, final com.byazt.wf.ix ixVar2, final Map<String, Object> map) {
        if (ixVar != null && (TextUtils.equals(MediationConstant.ADN_MINTEGRAL, ixVar.t()) || TextUtils.equals("baidu", ixVar.t()) || TextUtils.equals(MediationConstant.ADN_ADMOB, ixVar.t()))) {
            eb.l(new Runnable() { // from class: com.byazt.wew.ix.1
                @Override // java.lang.Runnable
                public void run() {
                    ix.this.l(context, ixVar, ixVar2, map);
                }
            });
        } else {
            l(context, ixVar, ixVar2, map);
        }
    }

    private void st(com.byazt.rq.ix ixVar) {
        if (ixVar != null) {
            com.byazt.bsy.l.ix(ixVar.t(), ixVar.ix(), ixVar.sl());
        }
    }

    public void st(com.byazt.esl.l lVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(lVar);
        st(arrayList);
    }

    public void st(List<com.byazt.esl.l> list) {
        if (this.ix) {
            return;
        }
        this.ix = true;
        com.byazt.ag.ix ixVar = this.st;
        if (ixVar != null) {
            ixVar.st(list);
        }
    }

    @Override // com.byazt.ag.ix
    public void st(com.byazt.rc.st stVar) {
        this.l = true;
        if (this.ix) {
            return;
        }
        this.ix = true;
        com.byazt.ag.ix ixVar = this.st;
        if (ixVar != null) {
            ixVar.st(stVar);
        }
    }

    public void st(com.byazt.esl.l lVar, com.byazt.rc.st stVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(lVar);
        st(arrayList, stVar);
    }

    @Override // com.byazt.ag.ix
    public void st(List<com.byazt.esl.l> list, com.byazt.rc.st stVar) {
        com.byazt.ag.ix ixVar;
        if (this.l || (ixVar = this.st) == null) {
            return;
        }
        ixVar.st(list, stVar);
    }

    @Override // com.byazt.ag.ix
    public void st(com.byazt.esl.l lVar, String str) {
        com.byazt.ag.ix ixVar = this.st;
        if (ixVar != null) {
            ixVar.st(lVar, str);
        }
    }

    public boolean st() {
        return this.l;
    }
}
