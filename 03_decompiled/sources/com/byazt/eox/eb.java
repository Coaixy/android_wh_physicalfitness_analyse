package com.byazt.eox;

import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 295, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb {
    public st ix;
    public int k = 10;
    public int l;
    public st st;

    @com.byazt.od.st(st = {0, 1, 295, 163})
    public static class st {
        public long ix;
        public st k;
        public st l;
        public long st;

        private st() {
        }
    }

    public long ix(long j, long j2) {
        synchronized (this) {
            try {
                st stVar = this.st;
                if (stVar == null) {
                    return -1L;
                }
                st st2 = st(j);
                if (st2 == null) {
                    return -1L;
                }
                long j3 = stVar.st - st2.st;
                long j4 = j2 - st2.ix;
                if (j3 < 0 || j4 <= 0) {
                    return -1L;
                }
                return j3 / j4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean st(long j, long j2) {
        synchronized (this) {
            try {
                st stVar = this.st;
                if (stVar != null) {
                    if (j >= stVar.st && j2 >= stVar.ix) {
                        st stVar2 = stVar.l;
                        if (stVar2 != null && j2 - stVar2.ix < 1000) {
                            stVar.st = j;
                            stVar.ix = j2;
                            return true;
                        }
                    }
                    return false;
                }
                st st2 = st();
                st2.st = j;
                st2.ix = j2;
                if (stVar != null) {
                    st2.l = stVar;
                    stVar.k = st2;
                }
                this.st = st2;
                return true;
            } finally {
            }
        }
    }

    private st st() {
        st stVar;
        int i = this.l;
        if (i >= this.k && (stVar = this.ix) != null) {
            st stVar2 = stVar.k;
            stVar.k = null;
            this.ix = stVar2;
            if (stVar2 != null) {
                stVar2.l = null;
            }
            return stVar;
        }
        this.l = i + 1;
        return new st();
    }

    private st st(long j) {
        st stVar = this.st;
        st stVar2 = null;
        while (stVar != null && stVar.ix > j) {
            stVar2 = stVar;
            stVar = stVar.l;
        }
        return (stVar == null || stVar2 == null || stVar == stVar2 || j - stVar.ix >= stVar2.ix - j) ? stVar2 : stVar;
    }
}
