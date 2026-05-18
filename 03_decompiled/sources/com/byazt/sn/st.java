package com.byazt.sn;

import android.content.Context;
import android.view.View;
import com.byazt.iv.uh;
import com.byazt.tmb.zw;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 660, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends com.byazt.hmp.st {
    public ix eb = new ix();

    /* renamed from: com.byazt.sn.st$st, reason: collision with other inner class name */
    public interface InterfaceC0272st {
        void st(View view, int i);
    }

    public void ix(boolean z) {
        this.eb.k(z);
    }

    public void k(boolean z) {
        this.eb.ix(z);
    }

    public void l(boolean z) {
        this.eb.l(z);
    }

    @Override // com.byazt.hmp.st
    public int st(Map<String, Object> map, com.byazt.hmp.l lVar) {
        return 0;
    }

    public void ix(int i) {
        if (this.eb.k()) {
            this.eb.st(i);
        }
    }

    public void k() {
        if (this.eb.k()) {
            com.byazt.ai.st eb = this.eb.eb();
            if (!uh.l(this.st) || eb == null) {
                return;
            }
            eb.ix();
        }
    }

    public void l() {
        if (this.eb.ix() && this.eb.k()) {
            com.byazt.sv.l re = this.eb.re();
            if (re instanceof com.byazt.pq.st) {
                ((com.byazt.pq.st) re).re(true);
            }
        }
    }

    public void st(int i) {
        this.eb.ix(i);
    }

    public void st(Map<String, Object> map) {
        this.eb.st(map);
    }

    public ix ix() {
        return this.eb;
    }

    public void st(String str) {
        this.eb.st(str);
    }

    public void st(boolean z) {
        this.eb.st(z);
    }

    public void st(zw zwVar) {
        this.st = zwVar;
        this.eb.st(zwVar);
    }

    public void st(Context context) {
        this.ix = context;
        this.eb.st(context);
    }

    public void st(com.byazt.sv.l lVar) {
        this.eb.st(lVar);
    }

    public com.byazt.sv.l st() {
        return this.eb.re();
    }

    public void st(Object obj) {
        this.eb.st(obj);
    }

    public void st(com.byazt.ai.st stVar) {
        this.eb.st(stVar);
    }

    public void st(InterfaceC0272st interfaceC0272st) {
        this.eb.st(interfaceC0272st);
    }

    public void st(long j) {
        this.eb.st(j);
    }

    public void st(com.byazt.jx.ix ixVar) {
        this.eb.st(ixVar);
    }
}
