package com.byazt.stf;

import android.app.Notification;
import com.byazt.bgw.IDownloadFileUriProvider;
import com.byazt.bgw.IDownloadListener;
import com.byazt.bgw.by;
import com.byazt.bgw.dw;
import com.byazt.bgw.wy;
import com.byazt.leu.BaseException;
import com.byazt.yon.DownloadInfo;
import com.byazt.yon.DownloadTask;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 314, 106})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class e implements com.byazt.juy.t {
    public final com.byazt.juy.m ix;
    public final boolean k;
    public final com.byazt.juy.ek l;
    public final st st;

    public e() {
        this(false);
    }

    @Override // com.byazt.juy.t
    public boolean ax(int i) {
        return this.ix.eb(i);
    }

    @Override // com.byazt.juy.t
    public DownloadInfo dm(int i) {
        st stVar = this.st;
        if (stVar != null) {
            return stVar.k(i);
        }
        return null;
    }

    @Override // com.byazt.juy.t
    public boolean e(int i) {
        return this.ix.re(i);
    }

    @Override // com.byazt.juy.t
    public long eb(int i) {
        DownloadInfo ix;
        com.byazt.juy.m mVar = this.ix;
        if (mVar == null || (ix = mVar.ix(i)) == null) {
            return 0L;
        }
        int chunkCount = ix.getChunkCount();
        if (chunkCount <= 1) {
            return ix.getCurBytes();
        }
        List<com.byazt.yon.ix> l = this.ix.l(i);
        if (l == null || l.size() != chunkCount) {
            return 0L;
        }
        return com.byazt.eox.re.ix(l);
    }

    @Override // com.byazt.juy.t
    public void ek(int i) {
        this.ix.k(i);
    }

    @Override // com.byazt.juy.t
    public wy f(int i) {
        st stVar = this.st;
        wy dm = stVar != null ? stVar.dm(i) : null;
        return dm == null ? com.byazt.juy.l.j() : dm;
    }

    @Override // com.byazt.juy.t
    public boolean ix(int i) {
        st stVar = this.st;
        if (stVar != null) {
            return stVar.ax(i);
        }
        return false;
    }

    @Override // com.byazt.juy.t
    public dw iy(int i) {
        st stVar = this.st;
        if (stVar != null) {
            return stVar.lg(i);
        }
        return null;
    }

    @Override // com.byazt.juy.t
    public void k(int i) {
        st stVar = this.st;
        if (stVar != null) {
            stVar.mi(i);
        }
    }

    @Override // com.byazt.juy.t
    public void l(int i) {
        st stVar = this.st;
        if (stVar != null) {
            stVar.re(i);
        }
    }

    @Override // com.byazt.juy.t
    public List<com.byazt.yon.ix> lg(int i) {
        return this.ix.l(i);
    }

    @Override // com.byazt.juy.t
    public void m(int i) {
        st stVar = this.st;
        if (stVar != null) {
            stVar.t(i);
        }
    }

    @Override // com.byazt.juy.t
    public boolean mi(int i) {
        st stVar = this.st;
        if (stVar != null) {
            return stVar.st(i);
        }
        return false;
    }

    @Override // com.byazt.juy.t
    public IDownloadFileUriProvider q(int i) {
        st stVar = this.st;
        if (stVar != null) {
            return stVar.m(i);
        }
        return null;
    }

    @Override // com.byazt.juy.t
    public int re(int i) {
        DownloadInfo k;
        st stVar = this.st;
        if (stVar == null || (k = stVar.k(i)) == null) {
            return 0;
        }
        return k.getStatus();
    }

    @Override // com.byazt.juy.t
    public boolean sl(int i) {
        st stVar = this.st;
        if (stVar != null) {
            return stVar.v(i);
        }
        return false;
    }

    @Override // com.byazt.juy.t
    public void st(int i) {
        st stVar = this.st;
        if (stVar != null) {
            stVar.eb(i);
        }
    }

    @Override // com.byazt.juy.t
    public void startService() {
    }

    @Override // com.byazt.juy.t
    public int t(int i) {
        return com.byazt.juy.k.st().st(i);
    }

    @Override // com.byazt.juy.t
    public void v(int i) {
        com.byazt.vej.st.st(i);
    }

    public e(boolean z) {
        this.st = com.byazt.juy.l.ab();
        this.ix = com.byazt.juy.l.c();
        if (z) {
            this.l = com.byazt.juy.l.gi();
        } else {
            this.l = com.byazt.juy.l.dw();
        }
        this.k = com.byazt.ytr.st.l().ix("service_alive", false);
    }

    @Override // com.byazt.juy.t
    public List<DownloadInfo> ix(String str) {
        com.byazt.juy.m mVar = this.ix;
        if (mVar != null) {
            return mVar.ix(str);
        }
        return null;
    }

    @Override // com.byazt.juy.t
    public List<DownloadInfo> k() {
        com.byazt.juy.m mVar = this.ix;
        if (mVar != null) {
            return mVar.ix();
        }
        return null;
    }

    @Override // com.byazt.juy.t
    public List<DownloadInfo> l(String str) {
        com.byazt.juy.m mVar = this.ix;
        if (mVar != null) {
            return mVar.l(str);
        }
        return null;
    }

    @Override // com.byazt.juy.t
    public boolean mi() {
        com.byazt.juy.ek ekVar;
        return this.k && (ekVar = this.l) != null && ekVar.st();
    }

    @Override // com.byazt.juy.t
    public void st(int i, boolean z) {
        st stVar = this.st;
        if (stVar != null) {
            stVar.st(i, z);
        }
    }

    @Override // com.byazt.juy.t
    public void re() {
        this.ix.l();
    }

    @Override // com.byazt.juy.t
    public void ix(List<String> list) {
        st stVar = this.st;
        if (stVar != null) {
            stVar.ix(list);
        }
    }

    public void k(int i, boolean z) {
        st stVar = this.st;
        if (stVar != null) {
            stVar.l(i, z);
        }
    }

    @Override // com.byazt.juy.t
    public boolean l() {
        return com.byazt.juy.l.gu();
    }

    @Override // com.byazt.juy.t
    public void st() {
        st stVar = this.st;
        if (stVar != null) {
            stVar.ix();
        }
    }

    @Override // com.byazt.juy.t
    public void l(int i, boolean z) {
        com.byazt.juy.k.st().st(i, z);
    }

    @Override // com.byazt.juy.t
    public DownloadInfo ix(String str, String str2) {
        return dm(com.byazt.juy.l.st(str, str2));
    }

    @Override // com.byazt.juy.t
    public List<DownloadInfo> k(String str) {
        com.byazt.juy.m mVar = this.ix;
        if (mVar != null) {
            return mVar.k(str);
        }
        return null;
    }

    @Override // com.byazt.juy.t
    public boolean l(DownloadInfo downloadInfo) {
        return this.ix.st(downloadInfo);
    }

    @Override // com.byazt.juy.t
    public void st(List<String> list) {
        st stVar = this.st;
        if (stVar != null) {
            stVar.st(list);
        }
    }

    @Override // com.byazt.juy.t
    public List<DownloadInfo> eb(String str) {
        st stVar = this.st;
        if (stVar != null) {
            return stVar.ix(str);
        }
        return null;
    }

    @Override // com.byazt.juy.t
    public void ix(int i, boolean z) {
        st stVar = this.st;
        if (stVar != null) {
            stVar.ix(i, z);
        }
    }

    @Override // com.byazt.juy.t
    public List<DownloadInfo> st(String str) {
        st stVar = this.st;
        if (stVar != null) {
            return stVar.st(str);
        }
        return null;
    }

    @Override // com.byazt.juy.t
    public boolean eb() {
        return this.ix.k();
    }

    @Override // com.byazt.juy.t
    public void ix(int i, int i2, IDownloadListener iDownloadListener, com.byazt.oqj.re reVar, boolean z) {
        st stVar = this.st;
        if (stVar != null) {
            stVar.st(i, i2, iDownloadListener, reVar, z);
        }
    }

    @Override // com.byazt.juy.t
    public int st(String str, String str2) {
        return com.byazt.juy.l.st(str, str2);
    }

    @Override // com.byazt.juy.t
    public void st(int i, int i2, IDownloadListener iDownloadListener, com.byazt.oqj.re reVar, boolean z) {
        st stVar = this.st;
        if (stVar != null) {
            stVar.ix(i, i2, iDownloadListener, reVar, z);
        }
    }

    @Override // com.byazt.juy.t
    public boolean ix() {
        com.byazt.juy.ek ekVar = this.l;
        if (ekVar != null) {
            return ekVar.ix();
        }
        return false;
    }

    @Override // com.byazt.juy.t
    public void st(int i, int i2, IDownloadListener iDownloadListener, com.byazt.oqj.re reVar, boolean z, boolean z2) {
        st stVar = this.st;
        if (stVar != null) {
            stVar.st(i, i2, iDownloadListener, reVar, z, z2);
        }
    }

    @Override // com.byazt.juy.t
    public void ix(DownloadTask downloadTask) {
        com.byazt.juy.ek ekVar = this.l;
        if (ekVar != null) {
            ekVar.l(downloadTask);
        }
    }

    @Override // com.byazt.juy.t
    public boolean st(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return false;
        }
        boolean st = com.byazt.eox.re.st(downloadInfo.getStatus(), downloadInfo.getSavePath(), downloadInfo.getName());
        if (st) {
            if (com.byazt.eox.st.st(33554432)) {
                ix(downloadInfo.getId(), true);
            } else {
                k(downloadInfo.getId(), true);
            }
        }
        return st;
    }

    @Override // com.byazt.juy.t
    public void ix(DownloadInfo downloadInfo) {
        this.ix.ix(downloadInfo);
    }

    @Override // com.byazt.juy.t
    public void ix(int i, List<com.byazt.yon.ix> list) {
        this.ix.ix(i, list);
    }

    @Override // com.byazt.juy.t
    public void st(int i, Notification notification) {
        com.byazt.juy.ek ekVar = this.l;
        if (ekVar != null) {
            ekVar.st(i, notification);
        }
    }

    @Override // com.byazt.juy.t
    public void st(boolean z, boolean z2) {
        com.byazt.juy.ek ekVar = this.l;
        if (ekVar != null) {
            ekVar.st(z2);
        }
    }

    @Override // com.byazt.juy.t
    public void st(DownloadTask downloadTask) {
        com.byazt.juy.ek ekVar = this.l;
        if (ekVar != null) {
            ekVar.ix(downloadTask);
        } else if (downloadTask != null) {
            com.byazt.eid.st.st(downloadTask.getMonitorDepend(), downloadTask.getDownloadInfo(), new BaseException(1003, "downloadServiceHandler is null"), downloadTask.getDownloadInfo() != null ? downloadTask.getDownloadInfo().getStatus() : 0);
        }
    }

    @Override // com.byazt.juy.t
    public void st(int i, List<com.byazt.yon.ix> list) {
        this.ix.st(i, list);
    }

    @Override // com.byazt.juy.t
    public void st(com.byazt.yon.ix ixVar) {
        this.ix.st(ixVar);
    }

    @Override // com.byazt.juy.t
    public void st(int i, int i2, long j) {
        this.ix.st(i, i2, j);
    }

    @Override // com.byazt.juy.t
    public void st(int i, int i2, int i3, long j) {
        this.ix.st(i, i2, i3, j);
    }

    @Override // com.byazt.juy.t
    public void st(int i, int i2, int i3, int i4) {
        this.ix.st(i, i2, i3, i4);
    }

    @Override // com.byazt.juy.t
    public void st(by byVar) {
        com.byazt.juy.l.st(byVar);
    }

    @Override // com.byazt.juy.t
    public void st(int i, int i2) {
        if (com.byazt.juy.l.eb() != null) {
            for (by byVar : com.byazt.juy.l.eb()) {
                if (byVar != null) {
                    byVar.st(i2, i);
                }
            }
        }
    }

    @Override // com.byazt.juy.t
    public void st(int i, dw dwVar) {
        st stVar = this.st;
        if (stVar != null) {
            stVar.st(i, dwVar);
        }
    }

    @Override // com.byazt.juy.t
    public void st(int i, long j) {
        st stVar = this.st;
        if (stVar != null) {
            stVar.ix(i, j);
        }
    }
}
