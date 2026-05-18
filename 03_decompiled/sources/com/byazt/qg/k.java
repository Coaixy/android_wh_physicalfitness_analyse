package com.byazt.qg;

import java.io.File;

@com.byazt.od.st(st = {0, 1, 1591, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k implements Runnable {
    public final l ix;
    public volatile boolean l = false;
    public Runnable k = new Runnable() { // from class: com.byazt.qg.k.1
        @Override // java.lang.Runnable
        public void run() {
            k.this.l = false;
        }
    };
    public long st = st();

    public k(l lVar) {
        this.ix = lVar;
        com.byazt.j.re.st(2L);
        com.byazt.j.eb.st().st(4500L, this.k);
        com.byazt.j.eb.st().st(5000L, this, 40, 5000L);
    }

    private boolean ix() {
        File file = new File("/data/anr/traces.txt");
        return file.exists() && file.canRead();
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        int i;
        if (this.l) {
            return;
        }
        if (ix()) {
            i = 200;
            str = "/data/anr/traces.txt";
        } else {
            str = null;
            i = 100;
        }
        if (this.ix.st(i, str, 25)) {
            this.l = true;
        }
    }

    private long st() {
        File file = new File("/data/anr/traces.txt");
        if (file.exists()) {
            return file.lastModified();
        }
        return 0L;
    }
}
