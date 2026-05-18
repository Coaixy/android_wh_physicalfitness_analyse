package com.byazt.se;

import com.byazt.se.k;
import com.bytedance.component.sdk.annotation.AnyThread;
import com.bytedance.component.sdk.annotation.UiThread;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 512, TbsListener.ErrorCode.RENAME_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class iy {
    public static i st;
    public final List<ax> eb;
    public final st ix;
    public final m k;
    public final com.byazt.pn.l l;
    public volatile boolean re;

    public iy(m mVar) {
        i iVar;
        ArrayList arrayList = new ArrayList();
        this.eb = arrayList;
        this.re = false;
        this.k = mVar;
        jf st2 = (!mVar.dm || (iVar = st) == null) ? null : iVar.st(mVar.v);
        if (mVar.st != null) {
            st stVar = mVar.ix;
            if (stVar == null) {
                this.ix = new c();
            } else {
                this.ix = stVar;
            }
        } else {
            this.ix = mVar.ix;
        }
        this.ix.st(mVar.l());
        this.ix.st(mVar, st2);
        this.l = mVar.st;
        arrayList.add(mVar.m);
        lg.st(mVar.re);
        x.st(mVar.mi);
    }

    private void ix() {
        if (this.re) {
            lg.st(new IllegalStateException("JsBridge2 is already released!!!"));
        }
    }

    public static m st(com.byazt.pn.l lVar) {
        return new m(lVar);
    }

    @AnyThread
    public <T> void st(String str, T t) {
        ix();
        this.ix.st(str, (String) t);
    }

    public iy st(String str, eb<?, ?> ebVar) {
        return st(str, (String) null, ebVar);
    }

    @UiThread
    public iy st(String str, String str2, eb<?, ?> ebVar) {
        ix();
        this.ix.re.st(str, ebVar);
        return this;
    }

    public iy st(String str, k.ix ixVar) {
        return st(str, (String) null, ixVar);
    }

    @UiThread
    public iy st(String str, String str2, k.ix ixVar) {
        ix();
        this.ix.re.st(str, ixVar);
        return this;
    }

    public boolean st(String str) {
        mi miVar;
        st stVar = this.ix;
        if (stVar == null || (miVar = stVar.re) == null) {
            return false;
        }
        return miVar.st(str);
    }

    public void st() {
        if (this.re) {
            return;
        }
        this.ix.l();
        this.re = true;
        Iterator<ax> it = this.eb.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }
}
