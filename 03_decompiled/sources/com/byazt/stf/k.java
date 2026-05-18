package com.byazt.stf;

import android.database.sqlite.SQLiteException;
import android.os.Looper;
import android.os.Message;
import android.util.SparseArray;
import com.byazt.juy.g;
import com.byazt.juy.l;
import com.byazt.leu.BaseException;
import com.byazt.yon.DownloadInfo;
import com.byazt.zrc.dm;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

@com.byazt.od.st(st = {0, 1, 314, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k implements com.byazt.juy.m {
    public g ix;
    public volatile boolean k;
    public volatile boolean l;
    public com.byazt.zrc.dm re;
    public dm.st eb = new dm.st() { // from class: com.byazt.stf.k.1
        @Override // com.byazt.zrc.dm.st
        public void st(Message message) {
            if (message.what == 1) {
                com.byazt.juy.l.sl().execute(new Runnable() { // from class: com.byazt.stf.k.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            k.this.lg();
                        } catch (Exception e) {
                            com.byazt.hd.ax.st(e);
                        }
                    }
                });
            }
        }
    };
    public final v st = new v();

    public k() {
        this.re = null;
        if (!com.byazt.ytr.st.l().st("fix_sigbus_downloader_db")) {
            this.ix = new com.byazt.gt.eb();
        } else if (com.byazt.eox.re.st() || !com.byazt.juy.l.b()) {
            this.ix = new com.byazt.gt.eb();
        } else {
            this.ix = com.byazt.juy.l.a().st(new l.st.InterfaceC0197st() { // from class: com.byazt.stf.k.2
                @Override // com.byazt.juy.l.st.InterfaceC0197st
                public void st() {
                    k.this.ix = new com.byazt.gt.eb();
                    com.byazt.hd.ax.k("DefaultDownloadCache", "rebind error,use backup sqlDownloadCache");
                }
            });
        }
        this.l = false;
        this.re = new com.byazt.zrc.dm(Looper.getMainLooper(), this.eb);
        mi();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        synchronized (this) {
            this.l = true;
            notifyAll();
        }
    }

    @Override // com.byazt.juy.m
    public List<com.byazt.kwm.lg> ax(int i) {
        List<com.byazt.kwm.lg> ax = this.st.ax(i);
        return (ax == null || ax.size() == 0) ? this.ix.ax(i) : ax;
    }

    public void dm() {
        this.re.sendMessageDelayed(this.re.obtainMessage(1), com.byazt.ytr.st.l().st("task_resume_delay") ? 4000L : 1000L);
    }

    @Override // com.byazt.juy.m
    public boolean eb() {
        if (this.l) {
            return true;
        }
        synchronized (this) {
            if (!this.l) {
                com.byazt.vej.st.k("DefaultDownloadCache", "ensureDownloadCacheSyncSuccess: waiting start!!!!");
                try {
                    wait(5000L);
                } catch (InterruptedException e) {
                    com.byazt.hd.ax.st(e);
                }
                com.byazt.vej.st.k("DefaultDownloadCache", "ensureDownloadCacheSyncSuccess: waiting end!!!!");
            }
        }
        return this.l;
    }

    @Override // com.byazt.juy.m
    public boolean k() {
        return this.l;
    }

    @Override // com.byazt.juy.m
    public List<DownloadInfo> l(String str) {
        return this.st.l(str);
    }

    public void lg() {
        List<String> list;
        ArrayList arrayList;
        DownloadInfo downloadInfo;
        DownloadInfo downloadInfo2;
        if (this.l) {
            if (this.k) {
                com.byazt.vej.st.ix("DefaultDownloadCache", "resumeUnCompleteTask: has resumed, return!!!");
                return;
            }
            this.k = true;
            if (com.byazt.eox.re.st()) {
                com.byazt.juy.sl x = com.byazt.juy.l.x();
                if (x != null) {
                    list = x.st();
                    arrayList = (list == null || list.isEmpty()) ? null : new ArrayList();
                } else {
                    list = null;
                    arrayList = null;
                }
                SparseArray sparseArray = new SparseArray();
                synchronized (this) {
                    try {
                        SparseArray<DownloadInfo> st = this.st.st();
                        for (int i = 0; i < st.size(); i++) {
                            int keyAt = st.keyAt(i);
                            if (keyAt != 0 && (downloadInfo2 = st.get(keyAt)) != null) {
                                sparseArray.put(keyAt, downloadInfo2);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (sparseArray.size() == 0) {
                    return;
                }
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    int keyAt2 = sparseArray.keyAt(i2);
                    if (keyAt2 != 0 && (downloadInfo = (DownloadInfo) sparseArray.get(keyAt2)) != null) {
                        int realStatus = downloadInfo.getRealStatus();
                        int statusAtDbInit = downloadInfo.getStatusAtDbInit();
                        if (statusAtDbInit > 0 && statusAtDbInit <= 11) {
                            com.byazt.eid.st.st(com.byazt.juy.l.mi(), downloadInfo, (BaseException) null, -5);
                        }
                        if (list != null && arrayList != null && downloadInfo.getMimeType() != null && list.contains(downloadInfo.getMimeType()) && (com.byazt.ytr.st.st(downloadInfo.getId()).ix("enable_notification_ui") >= 2 || realStatus != -2 || downloadInfo.isPauseReserveOnWifi())) {
                            downloadInfo.setDownloadFromReserveWifi(false);
                            arrayList.add(downloadInfo);
                        }
                    }
                }
                if (x == null || arrayList == null || arrayList.isEmpty()) {
                    return;
                }
                x.st(arrayList, 1);
            }
        }
    }

    @Override // com.byazt.juy.m
    public DownloadInfo mi(int i) {
        DownloadInfo mi = this.st.mi(i);
        l(mi);
        return mi;
    }

    public g re() {
        return this.ix;
    }

    @Override // com.byazt.juy.m
    public Map<Long, com.byazt.kwm.lg> sl(int i) {
        Map<Long, com.byazt.kwm.lg> sl = this.st.sl(i);
        if (sl != null && !sl.isEmpty()) {
            return sl;
        }
        Map<Long, com.byazt.kwm.lg> sl2 = this.ix.sl(i);
        this.st.st(i, sl2);
        return sl2;
    }

    @Override // com.byazt.juy.m
    public void t(int i) {
        this.st.t(i);
        this.ix.t(i);
    }

    @Override // com.byazt.juy.m
    public DownloadInfo ix(int i) {
        return this.st.ix(i);
    }

    @Override // com.byazt.juy.m
    public List<DownloadInfo> k(String str) {
        return this.st.k(str);
    }

    @Override // com.byazt.juy.m
    public List<com.byazt.yon.ix> l(int i) {
        return this.st.l(i);
    }

    @Override // com.byazt.juy.m
    public boolean re(int i) {
        if (com.byazt.eox.re.ix()) {
            com.byazt.juy.t st = sl.st(true);
            if (st != null) {
                st.e(i);
            } else {
                this.ix.re(i);
            }
        } else {
            this.ix.re(i);
        }
        return this.st.re(i);
    }

    @Override // com.byazt.juy.m
    public List<DownloadInfo> ix(String str) {
        return this.st.ix(str);
    }

    @Override // com.byazt.juy.m
    public void k(int i) {
        this.st.k(i);
        if (com.byazt.eox.re.ix()) {
            com.byazt.juy.t st = sl.st(true);
            if (st != null) {
                st.ek(i);
                return;
            } else {
                this.ix.k(i);
                return;
            }
        }
        this.ix.k(i);
    }

    @Override // com.byazt.juy.m
    public void l() {
        try {
            this.st.l();
        } catch (SQLiteException e) {
            com.byazt.hd.ax.st(e);
        }
        if (com.byazt.eox.re.ix()) {
            com.byazt.juy.t st = sl.st(true);
            if (st != null) {
                st.re();
                return;
            } else {
                this.ix.l();
                return;
            }
        }
        this.ix.l();
    }

    public void mi() {
        List<com.byazt.yon.ix> list;
        DownloadInfo downloadInfo;
        com.byazt.juy.l.st(com.byazt.oqj.k.SYNC_START);
        final SparseArray<DownloadInfo> sparseArray = new SparseArray<>();
        final SparseArray<List<com.byazt.yon.ix>> sparseArray2 = new SparseArray<>();
        synchronized (this.st) {
            try {
                SparseArray<DownloadInfo> st = this.st.st();
                for (int i = 0; i < st.size(); i++) {
                    int keyAt = st.keyAt(i);
                    if (keyAt != 0 && (downloadInfo = st.get(keyAt)) != null) {
                        sparseArray.put(keyAt, downloadInfo);
                    }
                }
                SparseArray<List<com.byazt.yon.ix>> re = this.st.re();
                for (int i2 = 0; i2 < re.size(); i2++) {
                    int keyAt2 = re.keyAt(i2);
                    if (keyAt2 != 0 && (list = re.get(keyAt2)) != null) {
                        sparseArray2.put(keyAt2, new CopyOnWriteArrayList(list));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.ix.st(sparseArray, sparseArray2, new com.byazt.gt.k() { // from class: com.byazt.stf.k.3
            @Override // com.byazt.gt.k
            public void st() {
                synchronized (k.this.st) {
                    try {
                        SparseArray<DownloadInfo> st2 = k.this.st.st();
                        if (sparseArray != null) {
                            for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                                int keyAt3 = sparseArray.keyAt(i3);
                                if (keyAt3 != 0) {
                                    st2.put(keyAt3, (DownloadInfo) sparseArray.get(keyAt3));
                                }
                            }
                        }
                        SparseArray<List<com.byazt.yon.ix>> re2 = k.this.st.re();
                        if (sparseArray2 != null) {
                            for (int i4 = 0; i4 < sparseArray2.size(); i4++) {
                                int keyAt4 = sparseArray2.keyAt(i4);
                                if (keyAt4 != 0) {
                                    re2.put(keyAt4, (List) sparseArray2.get(keyAt4));
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                k.this.m();
                k.this.dm();
                com.byazt.juy.l.st(com.byazt.oqj.k.SYNC_SUCCESS);
            }
        });
    }

    public v st() {
        return this.st;
    }

    @Override // com.byazt.juy.m
    public DownloadInfo dm(int i) {
        DownloadInfo dm = this.st.dm(i);
        l(dm);
        return dm;
    }

    @Override // com.byazt.juy.m
    public List<DownloadInfo> ix() {
        return this.st.ix();
    }

    @Override // com.byazt.juy.m
    public List<DownloadInfo> st(String str) {
        return this.st.st(str);
    }

    @Override // com.byazt.juy.m
    public void ix(com.byazt.yon.ix ixVar) {
        if (com.byazt.eox.re.ix()) {
            com.byazt.juy.t st = sl.st(true);
            if (st != null) {
                st.st(ixVar);
                return;
            } else {
                this.ix.st(ixVar);
                return;
            }
        }
        this.ix.st(ixVar);
    }

    @Override // com.byazt.juy.m
    public DownloadInfo m(int i) {
        DownloadInfo m = this.st.m(i);
        l(m);
        return m;
    }

    @Override // com.byazt.juy.m
    public void st(com.byazt.yon.ix ixVar) {
        synchronized (this.st) {
            this.st.st(ixVar);
        }
        if (com.byazt.eox.re.ix()) {
            com.byazt.juy.t st = sl.st(true);
            if (st != null) {
                st.st(ixVar);
                return;
            } else {
                this.ix.st(ixVar);
                return;
            }
        }
        this.ix.st(ixVar);
    }

    @Override // com.byazt.juy.m
    public DownloadInfo k(int i, long j) {
        DownloadInfo k = this.st.k(i, j);
        ix(i, (List<com.byazt.yon.ix>) null);
        return k;
    }

    private void l(DownloadInfo downloadInfo) {
        st(downloadInfo, true);
    }

    @Override // com.byazt.juy.m
    public DownloadInfo ix(int i, long j) {
        DownloadInfo ix = this.st.ix(i, j);
        ix(i, (List<com.byazt.yon.ix>) null);
        return ix;
    }

    @Override // com.byazt.juy.m
    public boolean eb(int i) {
        try {
            if (com.byazt.eox.re.ix()) {
                com.byazt.juy.t st = sl.st(true);
                if (st != null) {
                    st.ax(i);
                } else {
                    this.ix.eb(i);
                }
            } else {
                this.ix.eb(i);
            }
        } catch (SQLiteException e) {
            com.byazt.hd.ax.st(e);
        }
        return this.st.eb(i);
    }

    @Override // com.byazt.juy.m
    public DownloadInfo l(int i, long j) {
        DownloadInfo l = this.st.l(i, j);
        ix(i, (List<com.byazt.yon.ix>) null);
        return l;
    }

    @Override // com.byazt.juy.m
    public void ix(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return;
        }
        this.st.st(downloadInfo);
    }

    @Override // com.byazt.juy.m
    public void ix(int i, List<com.byazt.yon.ix> list) {
        try {
            st(this.st.ix(i));
            if (list == null) {
                list = this.st.l(i);
            }
            if (com.byazt.eox.re.ix()) {
                com.byazt.juy.t st = sl.st(true);
                if (st != null) {
                    st.ix(i, list);
                    return;
                } else {
                    this.ix.ix(i, list);
                    return;
                }
            }
            this.ix.ix(i, list);
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
    }

    @Override // com.byazt.juy.m
    public void st(int i, int i2, long j) {
        this.st.st(i, i2, j);
        if (com.byazt.eox.re.ix()) {
            com.byazt.juy.t st = sl.st(true);
            if (st != null) {
                st.st(i, i2, j);
                return;
            } else {
                this.ix.st(i, i2, j);
                return;
            }
        }
        this.ix.st(i, i2, j);
    }

    @Override // com.byazt.juy.m
    public void st(int i, int i2, int i3, long j) {
        if (com.byazt.eox.re.ix()) {
            com.byazt.juy.t st = sl.st(true);
            if (st != null) {
                st.st(i, i2, i3, j);
                return;
            } else {
                this.ix.st(i, i2, i3, j);
                return;
            }
        }
        this.ix.st(i, i2, i3, j);
    }

    @Override // com.byazt.juy.m
    public void st(int i, int i2, int i3, int i4) {
        if (com.byazt.eox.re.ix()) {
            com.byazt.juy.t st = sl.st(true);
            if (st != null) {
                st.st(i, i2, i3, i4);
                return;
            } else {
                this.ix.st(i, i2, i3, i4);
                return;
            }
        }
        this.ix.st(i, i2, i3, i4);
    }

    @Override // com.byazt.juy.m
    public DownloadInfo st(int i, int i2) {
        DownloadInfo st = this.st.st(i, i2);
        l(st);
        return st;
    }

    @Override // com.byazt.juy.m
    public boolean st(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return false;
        }
        boolean st = this.st.st(downloadInfo);
        l(downloadInfo);
        return st;
    }

    @Override // com.byazt.juy.m
    public DownloadInfo st(int i, long j, String str, String str2) {
        DownloadInfo st = this.st.st(i, j, str, str2);
        l(st);
        return st;
    }

    @Override // com.byazt.juy.m
    public DownloadInfo lg(int i) {
        DownloadInfo lg = this.st.lg(i);
        l(lg);
        return lg;
    }

    @Override // com.byazt.juy.m
    public DownloadInfo st(int i, long j) {
        DownloadInfo st = this.st.st(i, j);
        st(st, false);
        return st;
    }

    private void st(DownloadInfo downloadInfo, boolean z) {
        if (downloadInfo == null) {
            return;
        }
        if (!com.byazt.eox.re.ix()) {
            this.ix.st(downloadInfo);
            return;
        }
        if (z) {
            com.byazt.juy.t st = sl.st(true);
            if (st != null) {
                st.l(downloadInfo);
            } else {
                this.ix.st(downloadInfo);
            }
        }
    }

    @Override // com.byazt.juy.m
    public void st(int i, List<com.byazt.yon.ix> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        this.st.st(i, list);
        if (com.byazt.eox.re.l()) {
            this.ix.ix(i, list);
        }
    }

    @Override // com.byazt.juy.m
    public boolean st(int i, Map<Long, com.byazt.kwm.lg> map) {
        this.st.st(i, map);
        this.ix.st(i, map);
        return false;
    }
}
