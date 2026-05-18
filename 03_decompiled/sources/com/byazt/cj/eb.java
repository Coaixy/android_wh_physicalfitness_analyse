package com.byazt.cj;

import com.byazt.cj.st;
import com.byazt.ys.z;
import com.tencent.smtt.sdk.TbsListener;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@com.byazt.od.st(st = {0, 1, 884, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb implements st.InterfaceC0136st {
    public com.byazt.rq.ix ix;
    public com.byazt.qjd.ix l;
    public List<st> st = new CopyOnWriteArrayList();

    public eb(List<st> list) {
        if (z.st(list)) {
            return;
        }
        this.st.addAll(list);
    }

    @Override // com.byazt.cj.st.InterfaceC0136st
    public com.byazt.qjd.ix ix() {
        return this.l;
    }

    public void st(com.byazt.qjd.ix ixVar, com.byazt.rq.ix ixVar2) {
        this.l = ixVar;
        this.ix = ixVar2;
        if (z.st(this.st)) {
            return;
        }
        com.byazt.orw.eb.st(new Runnable() { // from class: com.byazt.cj.eb.1
            @Override // java.lang.Runnable
            public void run() {
                ((st) eb.this.st.get(0)).st(eb.this);
            }
        });
    }

    @Override // com.byazt.cj.st.InterfaceC0136st
    public com.byazt.rq.ix st() {
        return this.ix;
    }

    @Override // com.byazt.cj.st.InterfaceC0136st
    public void st(st stVar) {
        int indexOf;
        if (z.st(this.st) || stVar == null || (indexOf = this.st.indexOf(stVar)) == -1 || indexOf >= this.st.size() - 1) {
            return;
        }
        this.st.get(indexOf + 1).st(this);
    }
}
