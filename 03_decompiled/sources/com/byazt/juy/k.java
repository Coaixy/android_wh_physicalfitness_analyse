package com.byazt.juy;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import com.byazt.bgw.IDownloadFileUriProvider;
import com.byazt.bgw.IDownloadListener;
import com.byazt.bgw.dw;
import com.byazt.bgw.qj;
import com.byazt.bgw.wy;
import com.byazt.leu.BaseException;
import com.byazt.stf.DownloadHandleService;
import com.byazt.yon.DownloadInfo;
import com.byazt.yon.DownloadTask;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 40, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public static volatile k st;
    public volatile SparseArray<Boolean> ix = new SparseArray<>();
    public Handler l = new Handler(Looper.getMainLooper());
    public volatile List<qj> k = new ArrayList();

    public static k st() {
        if (st == null) {
            synchronized (k.class) {
                st = new k();
            }
        }
        return st;
    }

    public void ax(int i) {
        t l = l(i);
        if (l == null) {
            return;
        }
        l.m(i);
    }

    public long dm(int i) {
        t l = l(i);
        if (l == null) {
            return 0L;
        }
        return l.eb(i);
    }

    public void e(int i) {
        t st2 = com.byazt.stf.sl.st(false);
        if (st2 != null) {
            st2.v(i);
        }
        t st3 = com.byazt.stf.sl.st(true);
        if (st3 != null) {
            st3.v(i);
        }
    }

    public boolean eb(int i) {
        t l = l(i);
        if (l == null) {
            return false;
        }
        return l.ix(i);
    }

    public boolean ek(int i) {
        t l = l(i);
        if (l == null) {
            return false;
        }
        return l.sl(i);
    }

    public IDownloadFileUriProvider f(int i) {
        t l = l(i);
        if (l == null) {
            return null;
        }
        return l.q(i);
    }

    public void ix(qj qjVar) {
        if (qjVar == null) {
            return;
        }
        synchronized (this.k) {
            try {
                if (this.k.contains(qjVar)) {
                    this.k.remove(qjVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void iy(int i) {
        if (i == 0) {
            return;
        }
        ix(i, true);
        t st2 = com.byazt.stf.sl.st(true);
        if (st2 == null) {
            return;
        }
        st2.startService();
    }

    public void k(int i) {
        t l = l(i);
        if (l == null) {
            return;
        }
        l.st(i);
    }

    public t l(int i) {
        return com.byazt.stf.sl.st(st(i) == 1 && !com.byazt.eox.re.l());
    }

    public int lg(int i) {
        t l = l(i);
        if (l == null) {
            return 0;
        }
        return l.re(i);
    }

    public boolean m(int i) {
        t l = l(i);
        if (l == null) {
            return false;
        }
        return l.mi(i);
    }

    public void mi(int i) {
        t l = l(i);
        if (l == null) {
            return;
        }
        l.k(i);
    }

    public void re(int i) {
        t l = l(i);
        if (l == null) {
            return;
        }
        l.l(i);
    }

    public dw sl(int i) {
        t l = l(i);
        if (l == null) {
            return null;
        }
        return l.iy(i);
    }

    public wy t(int i) {
        t l = l(i);
        if (l == null) {
            return null;
        }
        return l.f(i);
    }

    public DownloadInfo v(int i) {
        t l = l(i);
        if (l == null) {
            return null;
        }
        return l.dm(i);
    }

    public void l(int i, boolean z) {
        if (!com.byazt.eox.re.st()) {
            t l = l(i);
            if (l != null) {
                l.st(i, z);
            }
            com.byazt.stf.sl.st(true).st(2, i);
            return;
        }
        if (com.byazt.eox.st.st(8388608)) {
            t st2 = com.byazt.stf.sl.st(true);
            if (st2 != null) {
                st2.st(i, z);
            }
            t st3 = com.byazt.stf.sl.st(false);
            if (st3 != null) {
                st3.st(i, z);
                return;
            }
            return;
        }
        t st4 = com.byazt.stf.sl.st(false);
        if (st4 != null) {
            st4.st(i, z);
        }
        t st5 = com.byazt.stf.sl.st(true);
        if (st5 != null) {
            st5.st(i, z);
        }
    }

    public List<DownloadInfo> eb(String str) {
        SparseArray<DownloadInfo> sparseArray = new SparseArray<>();
        t st2 = com.byazt.stf.sl.st(false);
        List<DownloadInfo> eb = st2 != null ? st2.eb(str) : null;
        t st3 = com.byazt.stf.sl.st(true);
        return st(eb, st3 != null ? st3.eb(str) : null, sparseArray);
    }

    public void k(int i, boolean z) {
        t l = l(i);
        if (l == null) {
            return;
        }
        l.ix(i, z);
    }

    public boolean re() {
        t st2 = com.byazt.stf.sl.st(false);
        if (st2 != null) {
            return st2.eb();
        }
        return false;
    }

    public void ix() {
        synchronized (this.k) {
            try {
                Iterator<qj> it = this.k.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean k() {
        return l.gu();
    }

    public List<DownloadInfo> k(String str) {
        SparseArray<DownloadInfo> sparseArray = new SparseArray<>();
        t st2 = com.byazt.stf.sl.st(false);
        List<DownloadInfo> k = st2 != null ? st2.k(str) : null;
        t st3 = com.byazt.stf.sl.st(true);
        return st(k, st3 != null ? st3.k(str) : null, sparseArray);
    }

    public void st(qj qjVar) {
        if (qjVar == null || com.byazt.eox.re.l()) {
            return;
        }
        com.byazt.stf.sl.st(true);
        synchronized (this.k) {
            try {
                if (!this.k.contains(qjVar)) {
                    this.k.add(qjVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public List<DownloadInfo> eb() {
        SparseArray<DownloadInfo> sparseArray = new SparseArray<>();
        t st2 = com.byazt.stf.sl.st(false);
        List<DownloadInfo> k = st2 != null ? st2.k() : null;
        t st3 = com.byazt.stf.sl.st(true);
        return st(k, st3 != null ? st3.k() : null, sparseArray);
    }

    public synchronized void ix(int i, boolean z) {
        try {
            this.ix.put(i, z ? Boolean.TRUE : Boolean.FALSE);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized int ix(int i) {
        if (this.ix.get(i) == null) {
            return -1;
        }
        return this.ix.get(i).booleanValue() ? 1 : 0;
    }

    public void st(int i, boolean z) {
        ix(i, z);
        if (l.b() && !com.byazt.eox.re.l() && com.byazt.stf.sl.st(true).mi()) {
            com.byazt.stf.sl.st(true).l(i, z);
        }
        if (l.l() || com.byazt.eox.re.l() || com.byazt.eox.re.st()) {
            return;
        }
        try {
            Intent intent = new Intent(l.zw(), (Class<?>) DownloadHandleService.class);
            intent.setAction("com.ss.android.downloader.action.PROCESS_NOTIFY");
            intent.putExtra("extra_download_id", i);
            l.zw().startService(intent);
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    private t ix(DownloadTask downloadTask) {
        DownloadInfo downloadInfo;
        List<com.byazt.yon.ix> lg;
        if (downloadTask == null || (downloadInfo = downloadTask.getDownloadInfo()) == null) {
            return null;
        }
        boolean isNeedIndependentProcess = downloadInfo.isNeedIndependentProcess();
        if (com.byazt.eox.re.l() || !com.byazt.eox.re.st()) {
            isNeedIndependentProcess = true;
        }
        int st2 = st(downloadInfo.getId());
        if (st2 >= 0 && st2 != isNeedIndependentProcess) {
            try {
                if (st2 == 1) {
                    if (com.byazt.eox.re.st()) {
                        com.byazt.stf.sl.st(true).st(downloadInfo.getId());
                        DownloadInfo dm = com.byazt.stf.sl.st(true).dm(downloadInfo.getId());
                        if (dm != null) {
                            com.byazt.stf.sl.st(false).ix(dm);
                        }
                        if (dm.getChunkCount() > 1 && (lg = com.byazt.stf.sl.st(true).lg(downloadInfo.getId())) != null) {
                            com.byazt.stf.sl.st(false).st(downloadInfo.getId(), com.byazt.eox.re.st(lg));
                        }
                    }
                } else if (com.byazt.eox.re.st()) {
                    com.byazt.stf.sl.st(false).st(downloadInfo.getId());
                    List<com.byazt.yon.ix> lg2 = com.byazt.stf.sl.st(false).lg(downloadInfo.getId());
                    if (lg2 != null) {
                        com.byazt.stf.sl.st(true).st(downloadInfo.getId(), com.byazt.eox.re.st(lg2));
                    }
                } else {
                    downloadTask.setNeedDelayForCacheSync(true);
                    com.byazt.stf.sl.st(true).st(1, downloadInfo.getId());
                }
            } catch (Throwable unused) {
            }
        }
        st(downloadInfo.getId(), isNeedIndependentProcess);
        return com.byazt.stf.sl.st(isNeedIndependentProcess);
    }

    public void l() {
        t st2 = com.byazt.stf.sl.st(false);
        if (st2 != null) {
            st2.st();
        }
        t st3 = com.byazt.stf.sl.st(true);
        if (st3 != null) {
            st3.st();
        }
    }

    public List<DownloadInfo> l(String str) {
        SparseArray<DownloadInfo> sparseArray = new SparseArray<>();
        t st2 = com.byazt.stf.sl.st(false);
        List<DownloadInfo> l = st2 != null ? st2.l(str) : null;
        t st3 = com.byazt.stf.sl.st(true);
        return st(l, st3 != null ? st3.l(str) : null, sparseArray);
    }

    public int st(int i) {
        if (!l.b()) {
            return -1;
        }
        if (!com.byazt.eox.re.l() && com.byazt.stf.sl.st(true).mi()) {
            return com.byazt.stf.sl.st(true).t(i);
        }
        return ix(i);
    }

    public int st(String str, String str2) {
        return l.st(str, str2);
    }

    public List<DownloadInfo> st(String str) {
        List<DownloadInfo> st2 = com.byazt.stf.sl.st(false).st(str);
        List<DownloadInfo> st3 = com.byazt.stf.sl.st(true).st(str);
        if (st2 == null && st3 == null) {
            return null;
        }
        if (st2 == null || st3 == null) {
            return st2 != null ? st2 : st3;
        }
        ArrayList arrayList = new ArrayList(st2);
        arrayList.addAll(st3);
        return arrayList;
    }

    public void st(int i, dw dwVar) {
        t l = l(i);
        if (l == null) {
            return;
        }
        l.st(i, dwVar);
    }

    private List<DownloadInfo> st(List<DownloadInfo> list, List<DownloadInfo> list2, SparseArray<DownloadInfo> sparseArray) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (DownloadInfo downloadInfo : list) {
                if (downloadInfo != null && sparseArray.get(downloadInfo.getId()) == null) {
                    sparseArray.put(downloadInfo.getId(), downloadInfo);
                }
            }
        }
        if (list2 != null) {
            for (DownloadInfo downloadInfo2 : list2) {
                if (downloadInfo2 != null && sparseArray.get(downloadInfo2.getId()) == null) {
                    sparseArray.put(downloadInfo2.getId(), downloadInfo2);
                }
            }
        }
        for (int i = 0; i < sparseArray.size(); i++) {
            arrayList.add(sparseArray.get(sparseArray.keyAt(i)));
        }
        return arrayList;
    }

    public DownloadInfo ix(String str, String str2) {
        int st2 = st(str, str2);
        t l = l(st2);
        if (l == null) {
            return null;
        }
        return l.dm(st2);
    }

    public List<DownloadInfo> ix(String str) {
        SparseArray<DownloadInfo> sparseArray = new SparseArray<>();
        t st2 = com.byazt.stf.sl.st(false);
        List<DownloadInfo> ix = st2 != null ? st2.ix(str) : null;
        t st3 = com.byazt.stf.sl.st(true);
        return st(ix, st3 != null ? st3.ix(str) : null, sparseArray);
    }

    public void st(List<String> list) {
        t st2 = com.byazt.stf.sl.st(false);
        if (st2 != null) {
            st2.st(list);
        }
        t st3 = com.byazt.stf.sl.st(true);
        if (st3 != null) {
            st3.st(list);
        }
    }

    public void ix(List<String> list) {
        t st2 = com.byazt.stf.sl.st(false);
        if (st2 != null) {
            st2.ix(list);
        }
        t st3 = com.byazt.stf.sl.st(true);
        if (st3 != null) {
            st3.ix(list);
        }
    }

    public void st(int i, IDownloadListener iDownloadListener, com.byazt.oqj.re reVar, boolean z) {
        t l = l(i);
        if (l == null) {
            return;
        }
        l.ix(i, iDownloadListener == null ? 0 : iDownloadListener.hashCode(), iDownloadListener, reVar, z);
    }

    public void ix(int i, IDownloadListener iDownloadListener, com.byazt.oqj.re reVar, boolean z) {
        t l = l(i);
        if (l == null) {
            return;
        }
        l.st(i, iDownloadListener.hashCode(), iDownloadListener, reVar, z);
    }

    public void st(int i, IDownloadListener iDownloadListener, com.byazt.oqj.re reVar, boolean z, boolean z2) {
        t l = l(i);
        if (l == null) {
            return;
        }
        l.st(i, iDownloadListener.hashCode(), iDownloadListener, reVar, z, z2);
    }

    public void ix(com.byazt.bgw.v vVar) {
        l.ix(vVar);
    }

    public boolean st(DownloadInfo downloadInfo) {
        t l;
        if (downloadInfo == null || (l = l(downloadInfo.getId())) == null) {
            return false;
        }
        return l.st(downloadInfo);
    }

    public void st(final DownloadTask downloadTask) {
        final t ix = ix(downloadTask);
        if (ix == null) {
            if (downloadTask != null) {
                com.byazt.eid.st.st(downloadTask.getMonitorDepend(), downloadTask.getDownloadInfo(), new BaseException(1003, "tryDownload but getDownloadHandler failed"), downloadTask.getDownloadInfo() != null ? downloadTask.getDownloadInfo().getStatus() : 0);
            }
        } else if (downloadTask.isNeedDelayForCacheSync()) {
            this.l.postDelayed(new Runnable() { // from class: com.byazt.juy.k.1
                @Override // java.lang.Runnable
                public void run() {
                    ix.st(downloadTask);
                }
            }, 500L);
        } else {
            ix.st(downloadTask);
        }
    }

    public void st(com.byazt.bgw.v vVar) {
        l.st(vVar);
    }

    public void st(int i, long j) {
        t l = l(i);
        if (l == null) {
            return;
        }
        l.st(i, j);
    }
}
