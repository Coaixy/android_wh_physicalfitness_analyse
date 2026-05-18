package com.byazt.nwc;

import com.byazt.bgw.f;
import com.byazt.bgw.iy;
import com.byazt.cvx.t;
import com.byazt.cvx.v;
import com.byazt.hd.ax;
import com.byazt.juy.Downloader;
import com.byazt.yon.DownloadInfo;
import com.byazt.yyx.sl;

@com.byazt.od.st(st = {0, 1, 1670, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements f {
    public int st;

    private long ix(com.byazt.ytr.st stVar) {
        long st = stVar.st("clear_space_sleep_time", 0L);
        if (st <= 0) {
            return 0L;
        }
        if (st > 5000) {
            st = 5000;
        }
        v.ix("AppDownloadDiskSpaceHandler", "waiting for space clear, sleepTime = ".concat(String.valueOf(st)), null);
        try {
            Thread.sleep(st);
        } catch (InterruptedException e) {
            ax.st(e);
        }
        v.ix("AppDownloadDiskSpaceHandler", "waiting end!", null);
        return st;
    }

    public void st(int i) {
        this.st = i;
    }

    @Override // com.byazt.bgw.f
    public boolean st(long j, long j2, iy iyVar) {
        long j3;
        com.byazt.ytr.st st = com.byazt.ytr.st.st(this.st);
        if (!st(st)) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        k.st().l();
        long ix = t.ix(0L);
        st();
        long ix2 = t.ix(0L);
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (ix2 < j2) {
            long ix3 = ix(st);
            if (ix3 > 0) {
                ix2 = t.ix(0L);
            }
            j3 = ix3;
        } else {
            j3 = 0;
        }
        v.ix("AppDownloadDiskSpaceHandler", "cleanUpDisk, byteRequired = " + j2 + ", byteAvailableAfter = " + ix2 + ", cleaned = " + (ix2 - ix), null);
        long j4 = ix2;
        st(ix, ix2, j2, currentTimeMillis2, j3);
        if (j4 < j2) {
            return false;
        }
        if (iyVar == null) {
            return true;
        }
        iyVar.st();
        return true;
    }

    private boolean st(com.byazt.ytr.st stVar) {
        if (stVar.st("clear_space_use_disk_handler", 0) != 1) {
            return false;
        }
        return System.currentTimeMillis() - k.st().ix() >= stVar.st("clear_space_min_time_interval", 600000L);
    }

    private void st() {
        sl.e();
        l.st();
        l.ix();
    }

    private void st(long j, long j2, long j3, long j4, long j5) {
        DownloadInfo downloadInfo = Downloader.getInstance(sl.getContext()).getDownloadInfo(this.st);
        if (downloadInfo == null) {
            return;
        }
        try {
            com.byazt.mk.st.st().st(downloadInfo, j, j2, j3, j4, j5, j2 > j3);
        } catch (Exception e) {
            ax.st(e);
        }
    }
}
