package com.byazt.nmb;

import android.app.Notification;
import com.byazt.leu.BaseException;
import com.byazt.yon.DownloadInfo;

@com.byazt.od.st(st = {0, 1, 390, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st {
    public int dm;
    public String eb;
    public int ix;
    public long k;
    public long l;
    public boolean lg;
    public long mi;
    public int re = 0;
    public Notification st;

    public st(int i, String str) {
        this.ix = i;
        this.eb = str;
    }

    public boolean dm() {
        return this.lg;
    }

    public int eb() {
        return this.re;
    }

    public long ix() {
        return this.l;
    }

    public String k() {
        return this.eb;
    }

    public long l() {
        return this.k;
    }

    public synchronized void mi() {
        this.dm++;
    }

    public long re() {
        if (this.mi == 0) {
            this.mi = System.currentTimeMillis();
        }
        return this.mi;
    }

    public abstract void st(BaseException baseException, boolean z);

    public void st(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return;
        }
        this.ix = downloadInfo.getId();
        this.eb = downloadInfo.getTitle();
    }

    public void ix(long j) {
        this.k = j;
    }

    public int st() {
        return this.ix;
    }

    public void st(long j) {
        this.l = j;
    }

    public void st(int i, BaseException baseException, boolean z) {
        st(i, baseException, z, false);
    }

    public void st(int i, BaseException baseException, boolean z, boolean z2) {
        if (z2 || this.re != i) {
            this.re = i;
            st(baseException, z);
        }
    }

    public void st(long j, long j2) {
        this.l = j;
        this.k = j2;
        this.re = 4;
        st((BaseException) null, false);
    }

    public void st(Notification notification) {
        if (this.ix == 0 || notification == null) {
            return;
        }
        ix.st().st(this.ix, this.re, notification);
    }
}
