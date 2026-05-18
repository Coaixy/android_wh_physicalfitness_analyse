package com.byazt.jb;

import com.byazt.hd.ax;
import com.byazt.lx.sl;
import com.byazt.oa.re;
import com.byazt.vg.l;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, 206, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static AtomicBoolean ix = new AtomicBoolean(true);
    public static volatile st st;

    private st() {
    }

    public static st st() {
        if (st == null) {
            synchronized (st.class) {
                try {
                    if (st == null) {
                        st = new st();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public boolean ix() {
        AtomicBoolean atomicBoolean = ix;
        if (atomicBoolean == null) {
            return true;
        }
        return atomicBoolean.get();
    }

    public static sl ix(sl.st stVar) {
        return new re(stVar);
    }

    public void st(boolean z) {
        ax.st("NetClientAdapter", "set useOkHttp:".concat(String.valueOf(z)));
        ix.set(z);
    }

    public static sl st(sl.st stVar) {
        return new l(stVar);
    }
}
