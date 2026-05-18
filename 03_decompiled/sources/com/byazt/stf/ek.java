package com.byazt.stf;

import android.app.Notification;
import android.os.IBinder;
import android.os.RemoteException;
import com.byazt.bgw.IDownloadFileUriProvider;
import com.byazt.bgw.IDownloadListener;
import com.byazt.bgw.by;
import com.byazt.bgw.dw;
import com.byazt.bgw.wy;
import com.byazt.juy.CSJIndependentProcessDownloadService;
import com.byazt.juy.Downloader;
import com.byazt.juy.lg;
import com.byazt.yon.DownloadInfo;
import com.byazt.yon.DownloadTask;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 314, 185})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ek implements com.byazt.juy.ax, com.byazt.juy.t {
    public static final String st = "ek";
    public volatile com.byazt.juy.lg ix;
    public com.byazt.juy.t k = new e();
    public com.byazt.juy.ek<CSJIndependentProcessDownloadService> l;

    public ek() {
        com.byazt.juy.ek<CSJIndependentProcessDownloadService> gi = com.byazt.juy.l.gi();
        this.l = gi;
        gi.st(this);
    }

    @Override // com.byazt.juy.t
    public boolean ax(int i) {
        if (this.ix == null) {
            return this.k.ax(i);
        }
        try {
            return this.ix.ax(i);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
            return false;
        }
    }

    @Override // com.byazt.juy.t
    public DownloadInfo dm(int i) {
        if (this.ix == null) {
            return this.k.dm(i);
        }
        try {
            return this.ix.dm(i);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
            return null;
        }
    }

    @Override // com.byazt.juy.t
    public boolean e(int i) {
        if (this.ix == null) {
            return this.k.e(i);
        }
        try {
            return this.ix.e(i);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
            return false;
        }
    }

    @Override // com.byazt.juy.t
    public long eb(int i) {
        if (this.ix == null) {
            return 0L;
        }
        try {
            return this.ix.eb(i);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
            return 0L;
        }
    }

    @Override // com.byazt.juy.t
    public void ek(int i) {
        if (this.ix == null) {
            this.k.ek(i);
            return;
        }
        try {
            this.ix.ek(i);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    @Override // com.byazt.juy.t
    public wy f(int i) {
        if (this.ix == null) {
            return null;
        }
        try {
            return com.byazt.eox.mi.st(this.ix.f(i));
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
            return null;
        }
    }

    @Override // com.byazt.juy.t
    public void ix(DownloadInfo downloadInfo) {
    }

    @Override // com.byazt.juy.t
    public dw iy(int i) {
        if (this.ix == null) {
            return null;
        }
        try {
            return com.byazt.eox.mi.st(this.ix.iy(i));
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
            return null;
        }
    }

    @Override // com.byazt.juy.t
    public void k(int i) {
        if (this.ix == null) {
            return;
        }
        try {
            this.ix.k(i);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    @Override // com.byazt.juy.t
    public void l(int i) {
        if (this.ix == null) {
            return;
        }
        try {
            this.ix.l(i);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    @Override // com.byazt.juy.t
    public List<com.byazt.yon.ix> lg(int i) {
        if (this.ix == null) {
            return this.k.lg(i);
        }
        try {
            return this.ix.lg(i);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
            return null;
        }
    }

    @Override // com.byazt.juy.t
    public void m(int i) {
        if (this.ix == null) {
            this.k.m(i);
            return;
        }
        try {
            this.ix.m(i);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    @Override // com.byazt.juy.t
    public boolean mi(int i) {
        if (this.ix == null) {
            return false;
        }
        try {
            return this.ix.mi(i);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
            return false;
        }
    }

    @Override // com.byazt.juy.t
    public IDownloadFileUriProvider q(int i) {
        if (this.ix == null) {
            return null;
        }
        try {
            return com.byazt.eox.mi.st(this.ix.q(i));
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
            return null;
        }
    }

    @Override // com.byazt.juy.t
    public int re(int i) {
        if (this.ix == null) {
            return 0;
        }
        try {
            return this.ix.re(i);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
            return 0;
        }
    }

    @Override // com.byazt.juy.t
    public boolean sl(int i) {
        if (this.ix == null) {
            return false;
        }
        try {
            return this.ix.v(i);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
            return false;
        }
    }

    @Override // com.byazt.juy.t
    public void st(int i) {
        if (this.ix == null) {
            return;
        }
        try {
            this.ix.st(i);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    @Override // com.byazt.juy.t
    public void startService() {
        com.byazt.juy.ek<CSJIndependentProcessDownloadService> ekVar = this.l;
        if (ekVar != null) {
            ekVar.startService();
        }
    }

    @Override // com.byazt.juy.t
    public int t(int i) {
        if (this.ix == null) {
            return com.byazt.juy.k.st().ix(i);
        }
        try {
            return this.ix.t(i);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
            return -1;
        }
    }

    @Override // com.byazt.juy.t
    public void v(int i) {
        com.byazt.juy.ek<CSJIndependentProcessDownloadService> ekVar = this.l;
        if (ekVar != null) {
            ekVar.st(i);
        }
    }

    @Override // com.byazt.juy.t
    public boolean ix(int i) {
        if (this.ix == null) {
            return false;
        }
        try {
            return this.ix.ix(i);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
            return false;
        }
    }

    @Override // com.byazt.juy.t
    public List<DownloadInfo> eb(String str) {
        if (this.ix == null) {
            return null;
        }
        try {
            return this.ix.k(str);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
            return null;
        }
    }

    @Override // com.byazt.juy.t
    public List<DownloadInfo> k() {
        if (this.ix == null) {
            return this.k.k();
        }
        try {
            return this.ix.ix();
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
            return null;
        }
    }

    @Override // com.byazt.juy.t
    public List<DownloadInfo> l(String str) {
        if (this.ix == null) {
            return this.k.l(str);
        }
        try {
            return this.ix.l(str);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
            return null;
        }
    }

    @Override // com.byazt.juy.t
    public boolean mi() {
        return this.ix != null;
    }

    @Override // com.byazt.juy.t
    public void re() {
        if (this.ix == null) {
            this.k.re();
            return;
        }
        try {
            this.ix.eb();
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    @Override // com.byazt.juy.t
    public void st(int i, boolean z) {
        if (this.ix == null) {
            return;
        }
        try {
            this.ix.st(i, z);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    @Override // com.byazt.juy.ax
    public void dm() {
        this.ix = null;
    }

    @Override // com.byazt.juy.t
    public DownloadInfo ix(String str, String str2) {
        return dm(st(str, str2));
    }

    @Override // com.byazt.juy.t
    public boolean eb() {
        if (this.ix == null) {
            return this.k.eb();
        }
        try {
            return this.ix.k();
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
            return false;
        }
    }

    @Override // com.byazt.juy.t
    public List<DownloadInfo> ix(String str) {
        if (this.ix == null) {
            return this.k.ix(str);
        }
        try {
            return this.ix.ix(str);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
            return null;
        }
    }

    @Override // com.byazt.juy.t
    public void st() {
        if (this.ix == null) {
            return;
        }
        try {
            this.ix.st();
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    @Override // com.byazt.juy.t
    public List<DownloadInfo> k(String str) {
        if (this.ix == null) {
            return this.k.k(str);
        }
        try {
            return this.ix.eb(str);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
            return null;
        }
    }

    @Override // com.byazt.juy.t
    public boolean l() {
        return com.byazt.juy.l.gu();
    }

    @Override // com.byazt.juy.t
    public void l(int i, boolean z) {
        if (this.ix == null) {
            return;
        }
        try {
            this.ix.k(i, z);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    @Override // com.byazt.juy.t
    public List<DownloadInfo> st(String str) {
        if (this.ix == null) {
            return this.k.st(str);
        }
        try {
            return this.ix.st(str);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
            return null;
        }
    }

    @Override // com.byazt.juy.t
    public void ix(List<String> list) {
        if (this.ix == null) {
            this.k.ix(list);
            return;
        }
        try {
            this.ix.ix(list);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    @Override // com.byazt.juy.t
    public boolean l(DownloadInfo downloadInfo) {
        if (this.ix == null) {
            return this.k.l(downloadInfo);
        }
        try {
            return this.ix.ix(downloadInfo);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
            return false;
        }
    }

    @Override // com.byazt.juy.t
    public int st(String str, String str2) {
        return com.byazt.juy.l.st(str, str2);
    }

    @Override // com.byazt.juy.t
    public void ix(int i, boolean z) {
        if (this.ix == null) {
            this.k.ix(i, z);
            return;
        }
        try {
            this.ix.ix(i, z);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    @Override // com.byazt.juy.t
    public void st(List<String> list) {
        if (this.ix == null) {
            this.k.st(list);
            return;
        }
        try {
            this.ix.st(list);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    @Override // com.byazt.juy.t
    public void ix(int i, int i2, IDownloadListener iDownloadListener, com.byazt.oqj.re reVar, boolean z) {
        if (this.ix == null) {
            return;
        }
        try {
            this.ix.st(i, i2, com.byazt.eox.mi.st(iDownloadListener, reVar != com.byazt.oqj.re.SUB), reVar.ordinal(), z);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    @Override // com.byazt.juy.t
    public void st(int i, int i2, IDownloadListener iDownloadListener, com.byazt.oqj.re reVar, boolean z) {
        if (this.ix == null) {
            return;
        }
        try {
            this.ix.ix(i, i2, com.byazt.eox.mi.st(iDownloadListener, reVar != com.byazt.oqj.re.SUB), reVar.ordinal(), z);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    @Override // com.byazt.juy.t
    public boolean ix() {
        if (this.ix == null) {
            com.byazt.vej.st.k(st, "isServiceForeground, aidlService is null");
            return false;
        }
        com.byazt.vej.st.l(st, "aidlService.isServiceForeground");
        try {
            return this.ix.re();
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
            return false;
        }
    }

    @Override // com.byazt.juy.t
    public void st(int i, int i2, IDownloadListener iDownloadListener, com.byazt.oqj.re reVar, boolean z, boolean z2) {
        if (this.ix == null) {
            return;
        }
        try {
            this.ix.st(i, i2, com.byazt.eox.mi.st(iDownloadListener, reVar != com.byazt.oqj.re.SUB), reVar.ordinal(), z, z2);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    @Override // com.byazt.juy.t
    public boolean st(DownloadInfo downloadInfo) {
        if (this.ix == null) {
            return this.k.st(downloadInfo);
        }
        try {
            this.ix.st(downloadInfo);
            return false;
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
            return false;
        }
    }

    @Override // com.byazt.juy.t
    public void ix(DownloadTask downloadTask) {
        com.byazt.juy.ek<CSJIndependentProcessDownloadService> ekVar;
        if (downloadTask == null || (ekVar = this.l) == null) {
            return;
        }
        ekVar.l(downloadTask);
    }

    @Override // com.byazt.juy.t
    public void ix(int i, List<com.byazt.yon.ix> list) {
        if (this.ix == null) {
            this.k.ix(i, list);
            return;
        }
        try {
            this.ix.st(i, list);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    @Override // com.byazt.juy.t
    public void st(int i, Notification notification) {
        if (this.ix == null) {
            com.byazt.vej.st.k(st, "startForeground, aidlService is null");
            return;
        }
        com.byazt.vej.st.l(st, "aidlService.startForeground, id = ".concat(String.valueOf(i)));
        try {
            this.ix.st(i, notification);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    @Override // com.byazt.juy.t
    public void st(boolean z, boolean z2) {
        if (this.ix == null) {
            com.byazt.vej.st.k(st, "stopForeground, aidlService is null");
            return;
        }
        com.byazt.vej.st.l(st, "aidlService.stopForeground");
        try {
            this.ix.st(z2);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    @Override // com.byazt.juy.t
    public void st(DownloadTask downloadTask) {
        com.byazt.juy.ek<CSJIndependentProcessDownloadService> ekVar;
        if (downloadTask == null || (ekVar = this.l) == null) {
            return;
        }
        ekVar.ix(downloadTask);
    }

    @Override // com.byazt.juy.t
    public void st(int i, List<com.byazt.yon.ix> list) {
        if (this.ix == null) {
            return;
        }
        try {
            this.ix.ix(i, list);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    @Override // com.byazt.juy.t
    public void st(com.byazt.yon.ix ixVar) {
        if (this.ix == null) {
            this.k.st(ixVar);
            return;
        }
        try {
            this.ix.st(ixVar);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    @Override // com.byazt.juy.t
    public void st(int i, int i2, long j) {
        if (this.ix == null) {
            this.k.st(i, i2, j);
            return;
        }
        try {
            this.ix.st(i, i2, j);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    @Override // com.byazt.juy.t
    public void st(int i, int i2, int i3, long j) {
        if (this.ix == null) {
            this.k.st(i, i2, i3, j);
            return;
        }
        try {
            this.ix.st(i, i2, i3, j);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    @Override // com.byazt.juy.t
    public void st(int i, int i2, int i3, int i4) {
        if (this.ix == null) {
            this.k.st(i, i2, i3, i4);
            return;
        }
        try {
            this.ix.st(i, i2, i3, i4);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    @Override // com.byazt.juy.t
    public void st(by byVar) {
        if (this.ix != null) {
            try {
                this.ix.st(com.byazt.eox.mi.st(byVar));
            } catch (RemoteException e) {
                com.byazt.hd.ax.st(e);
            }
        }
    }

    @Override // com.byazt.juy.t
    public void st(int i, int i2) {
        if (this.ix != null) {
            try {
                this.ix.st(i, i2);
            } catch (RemoteException e) {
                com.byazt.hd.ax.st(e);
            }
        }
    }

    @Override // com.byazt.juy.t
    public void st(int i, dw dwVar) {
        if (this.ix != null) {
            try {
                this.ix.st(i, com.byazt.eox.mi.st(dwVar));
            } catch (RemoteException e) {
                com.byazt.hd.ax.st(e);
            }
        }
    }

    @Override // com.byazt.juy.ax
    public void st(IBinder iBinder) {
        this.ix = lg.st.st(iBinder);
        if (com.byazt.eox.re.st()) {
            st(new by() { // from class: com.byazt.stf.ek.1
                @Override // com.byazt.bgw.by
                public void st(int i, int i2) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            Downloader.getInstance(com.byazt.juy.l.zw()).cancel(i);
                        }
                    } else {
                        Downloader.getInstance(com.byazt.juy.l.zw()).pause(i);
                        List<com.byazt.yon.ix> lg = sl.st(false).lg(i);
                        if (lg != null) {
                            sl.st(true).st(i, com.byazt.eox.re.st(lg));
                        }
                    }
                }
            });
        }
    }

    @Override // com.byazt.juy.t
    public void st(int i, long j) {
        if (this.ix == null) {
            return;
        }
        try {
            this.ix.st(i, j);
        } catch (RemoteException e) {
            com.byazt.hd.ax.st(e);
        }
    }
}
