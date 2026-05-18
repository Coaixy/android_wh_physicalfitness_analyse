package com.byazt.ox;

import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 768, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public static int eb = 3;
    public static int ix = 0;
    public static int k = 2;
    public static int l = 1;
    public static int st = -1;
    public int re = st;
    public long mi = 0;
    public long dm = 0;
    public long lg = 0;
    public final List<re> m = new ArrayList();

    public void ix(long j) {
        int i;
        int i2 = this.re;
        if (i2 == st || i2 == (i = eb)) {
            return;
        }
        this.re = i;
        this.lg = j;
    }

    public void k(long j) {
        int i = this.re;
        if (i == st || i != k) {
            return;
        }
        this.re = l;
        this.m.add(new re(this.dm, j));
        this.dm = 0L;
    }

    public void l(long j) {
        int i;
        int i2 = this.re;
        if (i2 == st || i2 == (i = k) || i2 == eb) {
            return;
        }
        this.re = i;
        this.dm = j;
    }

    public void st(long j) {
        this.re = ix;
        this.mi = j;
    }

    public long st(long j, long j2) {
        long j3;
        long j4;
        long ix2;
        long j5 = this.lg;
        if (j5 != 0 && j > j5) {
            return 0L;
        }
        int i = 0;
        for (re reVar : this.m) {
            if (reVar.ix() > j) {
                if (j < reVar.st()) {
                    j4 = i;
                    ix2 = reVar.ix() - reVar.st();
                } else {
                    j4 = i;
                    ix2 = reVar.ix() - j;
                }
                i = (int) (j4 + ix2);
            }
        }
        long j6 = this.mi;
        if (j6 < j) {
            long j7 = this.dm;
            if (j7 == 0) {
                j7 = this.lg;
                if (j7 == 0) {
                    j3 = j2 - j;
                }
            } else if (j7 <= j) {
                return 0L;
            }
            return (j7 - j) - i;
        }
        long j8 = this.dm;
        if (j8 == 0) {
            j8 = this.lg;
            if (j8 == 0) {
                j3 = j2 - j6;
            }
        } else if (j8 <= j6) {
            return 0L;
        }
        return (j8 - j6) - i;
        return j3 - i;
    }

    public int st() {
        return this.re;
    }
}
