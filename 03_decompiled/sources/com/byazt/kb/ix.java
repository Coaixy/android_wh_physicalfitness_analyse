package com.byazt.kb;

import com.byazt.hd.ax;
import com.byazt.hd.lg;
import com.byazt.hv.dm;
import com.byazt.ze.ek;

@com.byazt.od.st(st = {0, 1, 267, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public int ix;
    public Runnable k;
    public long l;
    public int st = 10000;

    public ix(int i) {
        this.ix = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(Runnable runnable) {
        ek ekVar = (ek) com.byazt.zx.l.st("m_s");
        if (ekVar != null && ekVar.assertAndSetState(0, this.ix, true)) {
            ix(3);
            st();
        } else if (runnable != null) {
            ix(1);
            runnable.run();
        }
    }

    public ix st(int i) {
        this.st = i <= 0 ? 10000 : i * 1000;
        return this;
    }

    public void st(final Runnable runnable) {
        this.l = System.currentTimeMillis();
        if (!st.eb()) {
            ix(runnable);
            return;
        }
        if (dm.iy().wy()) {
            ix(2);
            st();
        } else if (!st.st()) {
            ix(runnable);
        } else {
            lg.st().postDelayed(new Runnable() { // from class: com.byazt.kb.ix.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!dm.iy().wy()) {
                        ix.this.ix(runnable);
                    } else {
                        ix.this.ix(2);
                        ix.this.st();
                    }
                }
            }, this.st);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(">> tk: ");
        sb.append(this.ix);
        sb.append(i == 1 ? " run" : i == 2 ? " cancel" : " runed");
        sb.append(", isBst: true, tmgap: ");
        sb.append((System.currentTimeMillis() - this.l) / 1000);
        if (i == 1) {
            ax.st("bstsdk", sb.toString());
        } else {
            ax.ix("bstsdk", sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st() {
        Runnable runnable = this.k;
        if (runnable != null) {
            runnable.run();
        }
    }
}
