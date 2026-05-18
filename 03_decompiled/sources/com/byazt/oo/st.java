package com.byazt.oo;

import java.util.LinkedList;
import java.util.Queue;

@com.byazt.od.st(st = {0, 1, 1308, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static volatile st st;
    public long ix;
    public final Queue<Long> k = new LinkedList();
    public long l;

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
        synchronized (st.class) {
            try {
                if (this.ix > 0 && this.l > 0) {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (this.k.size() >= this.ix) {
                        while (this.k.size() > this.ix) {
                            this.k.poll();
                        }
                        if (Math.abs(currentTimeMillis - this.k.peek().longValue()) <= this.l) {
                            return true;
                        }
                        this.k.poll();
                        this.k.offer(Long.valueOf(currentTimeMillis));
                    } else {
                        this.k.offer(Long.valueOf(currentTimeMillis));
                    }
                    return false;
                }
                return false;
            } finally {
            }
        }
    }

    public void st(long j, long j2) {
        synchronized (st.class) {
            try {
                if (this.ix == j) {
                    if (this.l != j2) {
                    }
                }
                this.ix = j;
                this.l = j2;
                this.k.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
