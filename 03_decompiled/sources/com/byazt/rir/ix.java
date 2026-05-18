package com.byazt.rir;

@com.byazt.od.st(st = {0, 1, 1331, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements Runnable {
    public Runnable ix;
    public boolean l = false;
    public com.byazt.np.ix st;

    public ix(com.byazt.np.ix ixVar, Runnable runnable) {
        this.st = ixVar;
        this.ix = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.byazt.np.ix ixVar = this.st;
        if (ixVar != null && ixVar.dm() == 4) {
            this.st.mi().put("serverBidding_timeout", Boolean.TRUE);
        }
        this.l = true;
        Runnable runnable = this.ix;
        if (runnable != null) {
            runnable.run();
        }
    }

    public boolean st() {
        return this.l;
    }
}
