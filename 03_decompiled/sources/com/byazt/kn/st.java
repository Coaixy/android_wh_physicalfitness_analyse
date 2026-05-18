package com.byazt.kn;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.ys.qj;

@com.byazt.od.st(st = {0, 1, 1208, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static volatile st ix;
    public long eb;
    public long k;
    public String re;
    public final String st = st.class.getSimpleName();
    public qj l = com.byazt.wp.st.eb();

    private st() {
    }

    public static st st() {
        if (ix == null) {
            synchronized (st.class) {
                try {
                    if (ix == null) {
                        ix = new st();
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    public long dm() {
        long j = this.eb - this.k;
        com.byazt.orw.ix.ix(this.st, "InitMethodDuration = ".concat(String.valueOf(j)));
        return j;
    }

    public synchronized void eb() {
        this.l.st("discard_num", 0);
    }

    public long ix() {
        try {
            long ix2 = this.l.ix("first_install_time", -1L);
            if (ix2 == -1) {
                ix2 = com.byazt.wp.st.st().ix("first_install_time", -1L);
                if (ix2 == -1) {
                    ix2 = System.currentTimeMillis();
                }
                this.l.st("first_install_time", ix2);
            }
            return ix2;
        } catch (Throwable th) {
            ax.st(th);
            return 0L;
        }
    }

    public synchronized int k() {
        return this.l.ix("discard_num", 0);
    }

    public synchronized void l() {
        this.l.st("discard_num", this.l.ix("discard_num", 0) + 1);
    }

    public long lg() {
        long currentTimeMillis = System.currentTimeMillis() - this.k;
        com.byazt.orw.ix.ix(this.st, "SplashRequestDuration = ".concat(String.valueOf(currentTimeMillis)));
        return currentTimeMillis;
    }

    public long m() {
        long currentTimeMillis = System.currentTimeMillis() - this.k;
        com.byazt.orw.ix.ix(this.st, "SplashFillDuration = ".concat(String.valueOf(currentTimeMillis)));
        return currentTimeMillis;
    }

    public void mi() {
        this.eb = System.currentTimeMillis();
    }

    public void re() {
        this.k = System.currentTimeMillis();
    }

    public boolean sl() {
        String str = this.re;
        String str2 = com.byazt.vmi.st.l;
        boolean equals = TextUtils.equals(str, str2);
        com.byazt.orw.ix.ix(this.st, "canUploadInitDuration = " + equals + " 当sessionId = " + str2 + " 存储的sessionId = " + this.re);
        return !equals;
    }

    public boolean v() {
        return TextUtils.isEmpty(this.re);
    }

    public void st(long j) {
        try {
            if (this.l.ix("first_install_time", -1L) == -1) {
                long ix2 = com.byazt.wp.st.st().ix("first_install_time", -1L);
                if (ix2 != -1) {
                    j = ix2;
                }
                this.l.st("first_install_time", j);
            }
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    public void st(String str) {
        this.re = str;
    }
}
