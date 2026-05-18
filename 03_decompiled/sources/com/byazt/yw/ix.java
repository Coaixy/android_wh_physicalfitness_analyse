package com.byazt.yw;

import com.byazt.oeb.m;
import org.json.JSONException;

@com.byazt.od.st(st = {0, 1, 1598, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class ix {
    public int ix = 0;
    public volatile boolean k;
    public boolean l;
    public final k st;

    public ix(k kVar) {
        this.st = kVar;
    }

    public void dm() {
        m.st("setImmediately, " + k());
        this.k = true;
    }

    public void eb() {
        this.l = true;
    }

    public abstract long[] ix();

    public abstract String k();

    public abstract boolean l() throws JSONException;

    public final long mi() {
        boolean z;
        long st = st();
        long currentTimeMillis = System.currentTimeMillis();
        if (this.k) {
            this.k = false;
            st = 0;
        }
        if (st <= 1000 + currentTimeMillis) {
            try {
                z = l();
            } catch (Exception e) {
                m.ix(e);
                z = false;
            }
            if (!z) {
                long[] ix = ix();
                int i = this.ix;
                this.ix = i + 1;
                return ix[i % ix.length];
            }
            this.ix = 0;
            st = st();
            currentTimeMillis = System.currentTimeMillis();
        }
        return st - currentTimeMillis;
    }

    public boolean re() {
        return this.l;
    }

    public abstract long st();
}
