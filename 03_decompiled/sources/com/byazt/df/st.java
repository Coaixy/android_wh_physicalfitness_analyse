package com.byazt.df;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.byazt.ul.eb;

@com.byazt.od.st(st = {0, 1, 1357, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static volatile st k = null;
    public static int l = 3000;
    public Looper eb;
    public volatile Handler ix = null;
    public volatile HandlerThread st;

    private st(eb ebVar) {
        this.st = null;
        this.eb = null;
        if (ebVar != null && ebVar.k() != null && ebVar.k().ek() != null) {
            this.eb = ebVar.k().ek();
        } else {
            this.st = new HandlerThread("csj_ad_log", 10);
            this.st.start();
        }
    }

    public static st st(eb ebVar) {
        if (k == null) {
            synchronized (st.class) {
                try {
                    if (k == null) {
                        k = new st(ebVar);
                    }
                } finally {
                }
            }
        }
        return k;
    }

    public int ix() {
        if (l <= 0) {
            l = 3000;
        }
        return l;
    }

    public Handler st() {
        if (this.eb != null) {
            if (this.ix == null) {
                synchronized (st.class) {
                    try {
                        if (this.ix == null) {
                            this.ix = new Handler(this.eb);
                        }
                    } finally {
                    }
                }
            }
        } else if (this.st != null && this.st.isAlive()) {
            if (this.ix == null) {
                synchronized (st.class) {
                    try {
                        if (this.ix == null) {
                            this.ix = new Handler(this.st.getLooper());
                        }
                    } finally {
                    }
                }
            }
        } else {
            synchronized (st.class) {
                try {
                    if (this.st != null) {
                        if (!this.st.isAlive()) {
                        }
                    }
                    this.st = new HandlerThread("csj_init_handle", -1);
                    this.st.start();
                    this.ix = new Handler(this.st.getLooper());
                } finally {
                }
            }
        }
        return this.ix;
    }
}
