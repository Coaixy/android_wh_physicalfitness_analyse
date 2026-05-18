package com.byazt.lw;

import android.os.Handler;
import android.os.Looper;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DOWNLOAD_RETRYTIMES302_EXCEED, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class ix {
    public static volatile long ix;
    public static volatile boolean st;
    public Handler k;
    public final Queue<st> l = new LinkedList();

    @com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DOWNLOAD_RETRYTIMES302_EXCEED, 29})
    public static class st {
        public final String ix;
        public final long st;

        private st(long j, String str) {
            this.st = j;
            this.ix = str;
        }
    }

    private synchronized boolean ix(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        int ix2 = ix();
        long l = l();
        if (this.l.size() <= 0 || this.l.size() < ix2) {
            this.l.offer(new st(currentTimeMillis, str));
        } else {
            long abs = Math.abs(currentTimeMillis - this.l.peek().st);
            if (abs <= l) {
                ix(l - abs);
                return true;
            }
            this.l.poll();
            this.l.offer(new st(currentTimeMillis, str));
        }
        return false;
    }

    public synchronized String eb() {
        String str;
        try {
            HashMap hashMap = new HashMap();
            for (st stVar : this.l) {
                if (hashMap.containsKey(stVar.ix)) {
                    hashMap.put(stVar.ix, Integer.valueOf(((Integer) hashMap.get(stVar.ix)).intValue() + 1));
                } else {
                    hashMap.put(stVar.ix, 1);
                }
            }
            str = "";
            int i = Integer.MIN_VALUE;
            for (String str2 : hashMap.keySet()) {
                int intValue = ((Integer) hashMap.get(str2)).intValue();
                if (i < intValue) {
                    str = str2;
                    i = intValue;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return str;
    }

    public abstract int ix();

    public boolean k() {
        return st;
    }

    public abstract long l();

    public synchronized boolean st(String str) {
        try {
            if (ix(str)) {
                st(true);
                st(ix);
            } else {
                st(false);
            }
        } catch (Throwable th) {
            throw th;
        }
        return st;
    }

    private void st(long j) {
        if (this.k == null) {
            this.k = new Handler(Looper.getMainLooper());
        }
        this.k.postDelayed(new Runnable() { // from class: com.byazt.lw.ix.1
            @Override // java.lang.Runnable
            public void run() {
                ix.this.st(false);
            }
        }, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void st(boolean z) {
        st = z;
    }

    private synchronized void ix(long j) {
        ix = j;
    }
}
