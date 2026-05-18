package com.byazt.stf;

import android.database.sqlite.SQLiteException;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.bgw.IDownloadFileUriProvider;
import com.byazt.bgw.IDownloadListener;
import com.byazt.bgw.dw;
import com.byazt.bgw.wy;
import com.byazt.juy.Downloader;
import com.byazt.leu.BaseException;
import com.byazt.oqj.DownloadStatus;
import com.byazt.oqj.EnqueueType;
import com.byazt.yon.DownloadInfo;
import com.byazt.yon.DownloadTask;
import com.byazt.zrc.dm;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;

@com.byazt.od.st(st = {0, 1, 314, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st implements dm.st {
    public final SparseArray<DownloadTask> ix = new SparseArray<>();
    public final SparseArray<DownloadTask> l = new SparseArray<>();
    public final SparseArray<DownloadTask> k = new SparseArray<>();
    public final SparseArray<DownloadTask> eb = new SparseArray<>();
    public final SparseArray<DownloadTask> re = new SparseArray<>();
    public final SparseArray<SparseArray<DownloadTask>> mi = new SparseArray<>();
    public final com.byazt.eox.dm<Integer, DownloadTask> dm = new com.byazt.eox.dm<>();
    public final SparseArray<Long> lg = new SparseArray<>();
    public final LinkedBlockingDeque<DownloadTask> m = new LinkedBlockingDeque<>();
    public final com.byazt.zrc.dm st = new com.byazt.zrc.dm(Looper.getMainLooper(), this);
    public final com.byazt.juy.m v = com.byazt.juy.l.c();

    private void e(int i) {
        DownloadTask first;
        if (this.m.isEmpty()) {
            return;
        }
        DownloadTask first2 = this.m.getFirst();
        if (first2 != null && first2.getDownloadId() == i) {
            this.m.poll();
        }
        if (this.m.isEmpty() || (first = this.m.getFirst()) == null) {
            return;
        }
        st(first, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DownloadTask ek(int i) {
        DownloadTask downloadTask = this.ix.get(i);
        if (downloadTask != null) {
            return downloadTask;
        }
        DownloadTask downloadTask2 = this.k.get(i);
        if (downloadTask2 != null) {
            return downloadTask2;
        }
        DownloadTask downloadTask3 = this.l.get(i);
        if (downloadTask3 != null) {
            return downloadTask3;
        }
        DownloadTask downloadTask4 = this.eb.get(i);
        return downloadTask4 == null ? this.re.get(i) : downloadTask4;
    }

    private void l(DownloadTask downloadTask) {
        DownloadInfo downloadInfo;
        if (downloadTask == null || (downloadInfo = downloadTask.getDownloadInfo()) == null) {
            return;
        }
        try {
            if (this.m.isEmpty()) {
                st(downloadTask, true);
                this.m.put(downloadTask);
                return;
            }
            if (downloadInfo.getEnqueueType() != EnqueueType.ENQUEUE_TAIL) {
                DownloadTask first = this.m.getFirst();
                if (first.getDownloadId() == downloadTask.getDownloadId() && st(downloadTask.getDownloadId())) {
                    return;
                }
                eb(first.getDownloadId());
                st(downloadTask, true);
                if (first.getDownloadId() != downloadTask.getDownloadId()) {
                    this.m.putFirst(downloadTask);
                    return;
                }
                return;
            }
            if (this.m.getFirst().getDownloadId() == downloadTask.getDownloadId() && st(downloadTask.getDownloadId())) {
                return;
            }
            Iterator<DownloadTask> it = this.m.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                DownloadTask next = it.next();
                if (next != null && next.getDownloadId() == downloadTask.getDownloadId()) {
                    it.remove();
                    break;
                }
            }
            this.m.put(downloadTask);
            new com.byazt.juy.re(downloadTask, this.st).st();
        } catch (InterruptedException unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0011, code lost:
    
        if (r1.k.get(r2) != null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean ax(int r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            if (r2 == 0) goto L1b
            android.util.SparseArray<com.byazt.yon.DownloadTask> r0 = r1.ix     // Catch: java.lang.Throwable -> L14
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> L14
            if (r0 != 0) goto L16
            android.util.SparseArray<com.byazt.yon.DownloadTask> r0 = r1.k     // Catch: java.lang.Throwable -> L14
            java.lang.Object r2 = r0.get(r2)     // Catch: java.lang.Throwable -> L14
            if (r2 == 0) goto L1b
            goto L16
        L14:
            r2 = move-exception
            goto L19
        L16:
            monitor-exit(r1)
            r2 = 1
            return r2
        L19:
            monitor-exit(r1)
            throw r2
        L1b:
            monitor-exit(r1)
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.stf.st.ax(int):boolean");
    }

    public synchronized wy dm(int i) {
        DownloadTask downloadTask = this.ix.get(i);
        if (downloadTask != null) {
            return downloadTask.getNotificationClickCallback();
        }
        DownloadTask downloadTask2 = this.l.get(i);
        if (downloadTask2 != null) {
            return downloadTask2.getNotificationClickCallback();
        }
        DownloadTask downloadTask3 = this.k.get(i);
        if (downloadTask3 != null) {
            return downloadTask3.getNotificationClickCallback();
        }
        DownloadTask downloadTask4 = this.eb.get(i);
        if (downloadTask4 != null) {
            return downloadTask4.getNotificationClickCallback();
        }
        DownloadTask downloadTask5 = this.re.get(i);
        if (downloadTask5 == null) {
            return null;
        }
        return downloadTask5.getNotificationClickCallback();
    }

    public synchronized boolean eb(int i) {
        com.byazt.vej.st.ix("AbsDownloadEngine", "pause id=".concat(String.valueOf(i)));
        DownloadInfo ix = this.v.ix(i);
        if (ix != null && ix.getStatus() == 11) {
            return false;
        }
        synchronized (this.ix) {
            ix(i);
        }
        if (ix == null) {
            DownloadTask downloadTask = this.ix.get(i);
            if (downloadTask != null) {
                new com.byazt.juy.re(downloadTask, this.st).k();
                return true;
            }
        } else {
            st(ix);
            if (ix.getStatus() == 1) {
                DownloadTask downloadTask2 = this.ix.get(i);
                if (downloadTask2 != null) {
                    new com.byazt.juy.re(downloadTask2, this.st).k();
                    return true;
                }
            } else if (DownloadStatus.isDownloading(ix.getStatus())) {
                ix.setStatus(-2);
                return true;
            }
        }
        return false;
    }

    public abstract void ix(int i);

    public synchronized DownloadInfo k(int i) {
        DownloadInfo ix;
        DownloadTask downloadTask;
        ix = this.v.ix(i);
        if (ix == null && (downloadTask = this.ix.get(i)) != null) {
            ix = downloadTask.getDownloadInfo();
        }
        return ix;
    }

    public abstract com.byazt.zrc.l l(int i);

    public synchronized dw lg(int i) {
        DownloadTask downloadTask = this.ix.get(i);
        if (downloadTask != null) {
            return downloadTask.getNotificationEventListener();
        }
        DownloadTask downloadTask2 = this.l.get(i);
        if (downloadTask2 != null) {
            return downloadTask2.getNotificationEventListener();
        }
        DownloadTask downloadTask3 = this.k.get(i);
        if (downloadTask3 != null) {
            return downloadTask3.getNotificationEventListener();
        }
        DownloadTask downloadTask4 = this.eb.get(i);
        if (downloadTask4 != null) {
            return downloadTask4.getNotificationEventListener();
        }
        DownloadTask downloadTask5 = this.re.get(i);
        if (downloadTask5 == null) {
            return null;
        }
        return downloadTask5.getNotificationEventListener();
    }

    public synchronized IDownloadFileUriProvider m(int i) {
        DownloadTask downloadTask = this.ix.get(i);
        if (downloadTask != null) {
            return downloadTask.getFileUriProvider();
        }
        DownloadTask downloadTask2 = this.l.get(i);
        if (downloadTask2 != null) {
            return downloadTask2.getFileUriProvider();
        }
        DownloadTask downloadTask3 = this.k.get(i);
        if (downloadTask3 != null) {
            return downloadTask3.getFileUriProvider();
        }
        DownloadTask downloadTask4 = this.eb.get(i);
        if (downloadTask4 != null) {
            return downloadTask4.getFileUriProvider();
        }
        DownloadTask downloadTask5 = this.re.get(i);
        if (downloadTask5 == null) {
            return null;
        }
        return downloadTask5.getFileUriProvider();
    }

    public synchronized boolean mi(int i) {
        try {
            DownloadTask downloadTask = this.k.get(i);
            if (downloadTask == null) {
                downloadTask = this.eb.get(i);
            }
            if (downloadTask == null) {
                return false;
            }
            DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
            if (downloadInfo != null) {
                downloadInfo.setDownloadFromReserveWifi(false);
            }
            st(downloadTask);
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean re(int i) {
        try {
            DownloadTask downloadTask = this.ix.get(i);
            if (downloadTask != null) {
                DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
                if (downloadInfo != null) {
                    downloadInfo.setDownloadFromReserveWifi(false);
                }
                st(downloadTask);
            } else {
                mi(i);
            }
        } catch (Throwable th) {
            throw th;
        }
        return true;
    }

    public synchronized boolean sl(int i) {
        DownloadInfo downloadInfo;
        DownloadTask downloadTask = this.re.get(i);
        if (downloadTask == null || (downloadInfo = downloadTask.getDownloadInfo()) == null) {
            return false;
        }
        if (downloadInfo.canReStartAsyncTask()) {
            st(downloadTask);
        }
        return true;
    }

    public abstract List<Integer> st();

    public abstract void st(int i, long j);

    public abstract void st(int i, DownloadTask downloadTask);

    public abstract void st(com.byazt.zrc.l lVar);

    public abstract boolean st(int i);

    public synchronized void t(int i) {
        DownloadInfo downloadInfo;
        DownloadTask downloadTask = this.ix.get(i);
        if (downloadTask != null && (downloadInfo = downloadTask.getDownloadInfo()) != null) {
            downloadInfo.setForceIgnoreRecommendSize(true);
            st(downloadTask);
        }
    }

    public synchronized boolean v(int i) {
        DownloadInfo downloadInfo;
        DownloadTask downloadTask = this.eb.get(i);
        if (downloadTask != null && (downloadInfo = downloadTask.getDownloadInfo()) != null) {
            if (downloadInfo.canStartRetryDelayTask()) {
                st(downloadTask, false);
            }
            return true;
        }
        DownloadInfo ix = this.v.ix(i);
        if (ix != null && ix.canStartRetryDelayTask()) {
            st(new DownloadTask(ix), false);
        }
        return false;
    }

    private void ix(DownloadTask downloadTask) {
        int hashCodeForSameTask = downloadTask.getHashCodeForSameTask();
        if (hashCodeForSameTask == 0 && downloadTask.isAutoSetHashCodeForSameTask()) {
            hashCodeForSameTask = downloadTask.autoCalAndGetHashCodeForSameTask();
        }
        if (hashCodeForSameTask == 0) {
            return;
        }
        SparseArray<DownloadTask> sparseArray = this.mi.get(downloadTask.getDownloadId());
        if (sparseArray == null) {
            sparseArray = new SparseArray<>();
            this.mi.put(downloadTask.getDownloadId(), sparseArray);
        }
        com.byazt.vej.st.ix("AbsDownloadEngine", "tryCacheSameTaskWithListenerHashCode id:" + downloadTask.getDownloadId() + " listener hasCode:" + hashCodeForSameTask);
        sparseArray.put(hashCodeForSameTask, downloadTask);
    }

    private void st(DownloadTask downloadTask, boolean z) {
        DownloadInfo downloadInfo;
        int i;
        DownloadInfo downloadInfo2;
        DownloadTask remove;
        if (downloadTask == null || (downloadInfo = downloadTask.getDownloadInfo()) == null) {
            return;
        }
        if (downloadInfo.isEntityInvalid()) {
            com.byazt.eid.st.st(downloadTask.getMonitorDepend(), downloadInfo, new BaseException(1003, "downloadInfo is Invalid, url is " + downloadInfo.getUrl() + " name is " + downloadInfo.getName() + " savePath is " + downloadInfo.getSavePath()), downloadInfo.getStatus());
            return;
        }
        boolean z2 = false;
        if (com.byazt.ytr.st.st(downloadInfo.getId()).st("no_net_opt", 0) == 1 && !com.byazt.eox.re.l(com.byazt.juy.l.zw()) && !downloadInfo.isFirstDownload()) {
            new com.byazt.juy.re(downloadTask, this.st).st(new BaseException(1049, "network_not_available"));
            return;
        }
        int id = downloadInfo.getId();
        if (z) {
            st(downloadInfo);
        }
        if (this.k.get(id) != null) {
            this.k.remove(id);
        }
        if (this.l.get(id) != null) {
            this.l.remove(id);
        }
        if (this.eb.get(id) != null) {
            this.eb.remove(id);
        }
        if (this.re.get(id) != null) {
            this.re.remove(id);
        }
        if (st(id) && !downloadInfo.canReStartAsyncTask()) {
            com.byazt.vej.st.ix("AbsDownloadEngine", "another task with same id is downloading when tryDownload");
            downloadTask.addListenerToDownloadingSameTask();
            com.byazt.eid.st.st(downloadTask.getMonitorDepend(), downloadInfo, new BaseException(1003, "downloadInfo is isDownloading and addListenerToSameTask is false"), downloadInfo.getStatus());
            return;
        }
        com.byazt.vej.st.ix("AbsDownloadEngine", "no downloading task :".concat(String.valueOf(id)));
        if (downloadInfo.canReStartAsyncTask()) {
            downloadInfo.setAsyncHandleStatus(com.byazt.oqj.st.ASYNC_HANDLE_RESTART);
        }
        if (com.byazt.eox.st.st(32768) && (remove = this.dm.remove(Integer.valueOf(id))) != null) {
            downloadTask.copyListenerFromPendingTask(remove);
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        DownloadTask downloadTask2 = this.ix.get(id);
        if (downloadTask2 == null || (downloadInfo2 = downloadTask2.getDownloadInfo()) == null) {
            i = 0;
        } else {
            i = downloadInfo2.getStatus();
            if (DownloadStatus.isDownloading(i)) {
                z2 = true;
            }
        }
        com.byazt.vej.st.ix("AbsDownloadEngine", "can add listener " + z2 + " , oldTaskStatus is :" + i);
        if (z2) {
            downloadTask.addListenerToDownloadingSameTask();
            return;
        }
        ix(downloadTask);
        this.ix.put(id, downloadTask);
        this.lg.put(id, Long.valueOf(uptimeMillis));
        st(id, downloadTask);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void k(int i, boolean z) {
        com.byazt.vej.st.ix("AbsDownloadEngine", "clearDownloadDataInSubThread::id=" + i + " deleteTargetFile=" + z);
        try {
            DownloadInfo ix = this.v.ix(i);
            if (ix != null) {
                if (z) {
                    com.byazt.eox.re.st(ix);
                } else {
                    com.byazt.eox.re.l(ix.getTempPath(), ix.getTempName());
                }
                ix.erase();
            }
            try {
                this.v.re(i);
            } catch (SQLiteException e) {
                com.byazt.hd.ax.st(e);
            }
            st(i, 0, -4);
            if (this.k.get(i) != null) {
                this.k.remove(i);
            }
            if (this.l.get(i) != null) {
                this.l.remove(i);
            }
            this.dm.remove(Integer.valueOf(i));
            com.byazt.ytr.st.ix(i);
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    public synchronized void ix(List<String> list) {
        DownloadInfo downloadInfo;
        try {
            if (com.byazt.eox.re.ix(com.byazt.juy.l.zw())) {
                for (int i = 0; i < this.ix.size(); i++) {
                    DownloadTask downloadTask = this.ix.get(this.ix.keyAt(i));
                    if (downloadTask != null && (downloadInfo = downloadTask.getDownloadInfo()) != null && downloadInfo.getMimeType() != null && list.contains(downloadInfo.getMimeType()) && ix(downloadInfo)) {
                        downloadInfo.setAutoResumed(true);
                        downloadInfo.setShowNotificationForNetworkResumed(true);
                        st(downloadTask);
                        downloadInfo.setDownloadFromReserveWifi(true);
                        com.byazt.juy.f reserveWifiStatusListener = Downloader.getInstance(com.byazt.juy.l.zw()).getReserveWifiStatusListener();
                        if (reserveWifiStatusListener != null) {
                            reserveWifiStatusListener.st(downloadInfo, 5, 2);
                        }
                    }
                }
            }
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
    }

    public void l(final int i, final boolean z) {
        DownloadInfo ix = this.v.ix(i);
        if (ix != null) {
            st(ix);
        }
        this.st.post(new Runnable() { // from class: com.byazt.stf.st.4
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.nmb.ix.st().re(i);
            }
        });
        com.byazt.juy.l.st(new Runnable() { // from class: com.byazt.stf.st.5
            @Override // java.lang.Runnable
            public void run() {
                st.this.l(i);
                st.this.eb(i, z);
            }
        }, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eb(int i, boolean z) {
        try {
            DownloadInfo ix = this.v.ix(i);
            if (ix != null) {
                com.byazt.eox.re.st(ix, z);
                ix.erase();
            }
            try {
                this.v.k(i);
                this.v.st(ix);
            } catch (SQLiteException e) {
                com.byazt.hd.ax.st(e);
            }
            if (this.k.get(i) != null) {
                this.k.remove(i);
            }
            if (this.l.get(i) != null) {
                this.l.remove(i);
            }
            this.dm.remove(Integer.valueOf(i));
            com.byazt.ytr.st.ix(i);
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    private boolean ix(DownloadInfo downloadInfo) {
        if (downloadInfo != null && downloadInfo.statusInPause()) {
            return downloadInfo.isPauseReserveOnWifi();
        }
        return false;
    }

    public void ix() {
        List<Integer> st = st();
        if (st == null) {
            return;
        }
        Iterator<Integer> it = st.iterator();
        while (it.hasNext()) {
            eb(it.next().intValue());
        }
    }

    public void ix(final int i, final boolean z) {
        DownloadInfo ix = this.v.ix(i);
        if (ix != null) {
            st(ix);
        }
        this.st.post(new Runnable() { // from class: com.byazt.stf.st.2
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.nmb.ix.st().re(i);
            }
        });
        com.byazt.juy.l.st(new Runnable() { // from class: com.byazt.stf.st.3
            @Override // java.lang.Runnable
            public void run() {
                DownloadTask ek;
                if (st.this.l(i) == null && (ek = st.this.ek(i)) != null) {
                    DownloadInfo downloadInfo = ek.getDownloadInfo();
                    SparseArray<IDownloadListener> downloadListeners = ek.getDownloadListeners(com.byazt.oqj.re.SUB);
                    if (downloadListeners != null) {
                        synchronized (downloadListeners) {
                            for (int i2 = 0; i2 < downloadListeners.size(); i2++) {
                                try {
                                    IDownloadListener iDownloadListener = downloadListeners.get(downloadListeners.keyAt(i2));
                                    if (iDownloadListener != null) {
                                        iDownloadListener.onCanceled(downloadInfo);
                                    }
                                } finally {
                                }
                            }
                        }
                    }
                }
                st.this.k(i, z);
            }
        }, false);
    }

    public synchronized void ix(int i, int i2, IDownloadListener iDownloadListener, com.byazt.oqj.re reVar, boolean z) {
        st(i, i2, iDownloadListener, reVar, z, true);
    }

    public List<DownloadInfo> ix(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Iterator<Integer> it = st().iterator();
        ArrayList arrayList = new ArrayList();
        while (it.hasNext()) {
            DownloadInfo k = k(it.next().intValue());
            if (k != null && str.equals(k.getMimeType())) {
                arrayList.add(k);
            }
        }
        return arrayList;
    }

    public synchronized void st(DownloadTask downloadTask) {
        if (downloadTask == null) {
            return;
        }
        DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
        if (downloadInfo == null) {
            return;
        }
        downloadInfo.setDownloadFromReserveWifi(false);
        if (downloadInfo.getEnqueueType() != EnqueueType.ENQUEUE_NONE) {
            l(downloadTask);
        } else {
            st(downloadTask, true);
        }
    }

    public void ix(int i, long j) {
        DownloadInfo ix = this.v.ix(i);
        if (ix != null) {
            ix.setThrottleNetSpeed(j);
        }
        st(i, j);
    }

    public synchronized List<DownloadInfo> st(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        List<DownloadInfo> st = this.v.st(str);
        if (st != null && !st.isEmpty()) {
            return st;
        }
        ArrayList arrayList = new ArrayList();
        int size = this.ix.size();
        for (int i = 0; i < size; i++) {
            DownloadTask valueAt = this.ix.valueAt(i);
            if (valueAt != null && valueAt.getDownloadInfo() != null && str.equals(valueAt.getDownloadInfo().getUrl())) {
                arrayList.add(valueAt.getDownloadInfo());
            }
        }
        return arrayList;
    }

    public synchronized boolean st(int i, boolean z) {
        try {
            DownloadTask downloadTask = this.ix.get(i);
            if (downloadTask == null && com.byazt.eox.st.st(65536)) {
                downloadTask = ek(i);
            }
            if (downloadTask != null) {
                if (!com.byazt.ytr.st.st(i).ix("fix_on_cancel_call_twice", true)) {
                    new com.byazt.juy.re(downloadTask, this.st).l();
                }
                final DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
                final SparseArray<IDownloadListener> downloadListeners = downloadTask.getDownloadListeners(com.byazt.oqj.re.MAIN);
                final SparseArray<IDownloadListener> downloadListeners2 = downloadTask.getDownloadListeners(com.byazt.oqj.re.NOTIFICATION);
                this.st.post(new Runnable() { // from class: com.byazt.stf.st.1
                    @Override // java.lang.Runnable
                    public void run() {
                        SparseArray sparseArray;
                        SparseArray sparseArray2 = downloadListeners;
                        if (sparseArray2 != null) {
                            synchronized (sparseArray2) {
                                for (int i2 = 0; i2 < downloadListeners.size(); i2++) {
                                    try {
                                        IDownloadListener iDownloadListener = (IDownloadListener) downloadListeners.get(downloadListeners.keyAt(i2));
                                        if (iDownloadListener != null) {
                                            iDownloadListener.onCanceled(downloadInfo);
                                        }
                                    } finally {
                                    }
                                }
                            }
                        }
                        DownloadInfo downloadInfo2 = downloadInfo;
                        if (downloadInfo2 == null || !downloadInfo2.canShowNotification() || (sparseArray = downloadListeners2) == null) {
                            return;
                        }
                        synchronized (sparseArray) {
                            for (int i3 = 0; i3 < downloadListeners2.size(); i3++) {
                                try {
                                    IDownloadListener iDownloadListener2 = (IDownloadListener) downloadListeners2.get(downloadListeners2.keyAt(i3));
                                    if (iDownloadListener2 != null) {
                                        iDownloadListener2.onCanceled(downloadInfo);
                                    }
                                } finally {
                                }
                            }
                        }
                    }
                });
            }
            DownloadInfo ix = this.v.ix(i);
            if (com.byazt.eox.st.st(65536)) {
                if (ix != null) {
                    ix.setStatus(-4);
                }
            } else if (ix != null && DownloadStatus.isDownloading(ix.getStatus())) {
                ix.setStatus(-4);
            }
            ix(i, z);
        } catch (Throwable th) {
            throw th;
        }
        return true;
    }

    private void st(DownloadInfo downloadInfo) {
        if (downloadInfo != null) {
            try {
                if (downloadInfo.getStatus() != 7 && downloadInfo.getRetryDelayStatus() == com.byazt.oqj.mi.DELAY_RETRY_NONE) {
                    return;
                }
                downloadInfo.setStatus(5);
                downloadInfo.setRetryDelayStatus(com.byazt.oqj.mi.DELAY_RETRY_NONE);
                com.byazt.vej.st.ix("AbsDownloadEngine", "cancelAlarm");
            } catch (Throwable th) {
                com.byazt.hd.ax.st(th);
            }
        }
    }

    public synchronized void st(int i, dw dwVar) {
        DownloadTask downloadTask = this.ix.get(i);
        if (downloadTask != null) {
            downloadTask.setNotificationEventListener(dwVar);
        }
    }

    public synchronized void st(List<String> list) {
        DownloadInfo downloadInfo;
        try {
            try {
                boolean ix = com.byazt.eox.st.st(1048576) ? com.byazt.eox.re.ix(com.byazt.juy.l.zw()) : true;
                for (int i = 0; i < this.k.size(); i++) {
                    DownloadTask downloadTask = this.k.get(this.k.keyAt(i));
                    if (downloadTask != null && (downloadInfo = downloadTask.getDownloadInfo()) != null && downloadInfo.getMimeType() != null && list.contains(downloadInfo.getMimeType()) && (!downloadInfo.isOnlyWifi() || ix)) {
                        downloadInfo.setAutoResumed(true);
                        downloadInfo.setShowNotificationForNetworkResumed(true);
                        st(downloadTask);
                    }
                }
            } catch (Exception e) {
                com.byazt.hd.ax.st(e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void st(int i, int i2, IDownloadListener iDownloadListener, com.byazt.oqj.re reVar, boolean z) {
        try {
            DownloadTask ek = ek(i);
            if (ek == null) {
                ek = this.dm.get(Integer.valueOf(i));
            }
            if (ek != null) {
                ek.removeDownloadListener(i2, iDownloadListener, reVar, z);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void st(int i, int i2, final IDownloadListener iDownloadListener, com.byazt.oqj.re reVar, boolean z, boolean z2) {
        DownloadInfo ix;
        try {
            DownloadTask ek = ek(i);
            if (ek != null) {
                ek.addDownloadListener(i2, iDownloadListener, reVar, z);
                final DownloadInfo downloadInfo = ek.getDownloadInfo();
                if (z2) {
                    if (downloadInfo != null) {
                        if (!st(i)) {
                            if (reVar != com.byazt.oqj.re.MAIN) {
                                if (reVar == com.byazt.oqj.re.NOTIFICATION) {
                                }
                            }
                            if (reVar != com.byazt.oqj.re.NOTIFICATION || downloadInfo.canShowNotification()) {
                                this.st.post(new Runnable() { // from class: com.byazt.stf.st.6
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        if (iDownloadListener != null) {
                                            if (downloadInfo.getStatus() == -3) {
                                                iDownloadListener.onSuccessed(downloadInfo);
                                            } else if (downloadInfo.getStatus() == -1) {
                                                iDownloadListener.onFailed(downloadInfo, new BaseException(1000, "try add listener for failed task"));
                                            }
                                        }
                                    }
                                });
                            }
                        }
                    }
                }
                return;
            }
            if (com.byazt.eox.st.st(32768) && (ix = this.v.ix(i)) != null && ix.getStatus() != -3) {
                DownloadTask downloadTask = this.dm.get(Integer.valueOf(i));
                if (downloadTask == null) {
                    downloadTask = new DownloadTask(ix);
                    this.dm.put(Integer.valueOf(i), downloadTask);
                }
                downloadTask.addDownloadListener(i2, iDownloadListener, reVar, z);
            }
        } finally {
        }
    }

    private void st(int i, BaseException baseException, DownloadTask downloadTask) {
        if (downloadTask != null) {
            DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
            SparseArray<IDownloadListener> downloadListeners = downloadTask.getDownloadListeners(com.byazt.oqj.re.MAIN);
            SparseArray<IDownloadListener> downloadListeners2 = downloadTask.getDownloadListeners(com.byazt.oqj.re.NOTIFICATION);
            boolean z = downloadTask.canShowNotification() || downloadInfo.isAutoInstallWithoutNotification();
            com.byazt.eox.l.st(i, downloadListeners, true, downloadInfo, baseException);
            com.byazt.eox.l.st(i, downloadListeners2, z, downloadInfo, baseException);
        }
    }

    private void st(int i, int i2) {
        com.byazt.vej.st.ix("AbsDownloadEngine", "removeTask id: " + i + " listener hasCode: " + i2);
        if (i2 == 0) {
            this.ix.remove(i);
            this.mi.remove(i);
            return;
        }
        SparseArray<DownloadTask> sparseArray = this.mi.get(i);
        if (sparseArray != null) {
            sparseArray.remove(i2);
            com.byazt.vej.st.ix("AbsDownloadEngine", "after downloadTaskWithListenerMap removeTask taskArray.size: " + sparseArray.size());
            if (sparseArray.size() == 0) {
                this.ix.remove(i);
                this.mi.remove(i);
                return;
            }
            return;
        }
        this.ix.remove(i);
    }

    public synchronized void st(int i, int i2, int i3) {
        try {
            if (i3 != -7) {
                if (i3 != -6) {
                    if (i3 == -4) {
                        st(i, i2);
                    } else if (i3 == -3) {
                        this.l.put(i, this.ix.get(i));
                        st(i, i2);
                    } else if (i3 != -1) {
                        if (i3 != 7) {
                            if (i3 == 8) {
                                DownloadTask downloadTask = this.ix.get(i);
                                if (downloadTask != null && this.re.get(i) == null) {
                                    this.re.put(i, downloadTask);
                                }
                            }
                            return;
                        }
                        DownloadTask downloadTask2 = this.ix.get(i);
                        if (downloadTask2 != null) {
                            if (this.eb.get(i) == null) {
                                this.eb.put(i, downloadTask2);
                            }
                            st(i, i2);
                        }
                        e(i);
                        return;
                    }
                    e(i);
                    return;
                }
                this.l.put(i, this.ix.get(i));
                st(i, i2);
                return;
            }
            DownloadTask downloadTask3 = this.ix.get(i);
            if (downloadTask3 != null) {
                if (this.k.get(i) == null) {
                    this.k.put(i, downloadTask3);
                }
                st(i, i2);
            }
            e(i);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.byazt.zrc.dm.st
    public void st(Message message) {
        int i = message.arg1;
        int i2 = message.arg2;
        com.byazt.vej.st.ix("AbsDownloadEngine", "handleMsg id: " + i + " listener hasCode: " + i2);
        Object obj = message.obj;
        DownloadTask downloadTask = null;
        BaseException baseException = obj instanceof Exception ? (BaseException) obj : null;
        synchronized (this) {
            try {
                if (i2 == 0) {
                    downloadTask = this.ix.get(i);
                } else {
                    SparseArray<DownloadTask> sparseArray = this.mi.get(i);
                    if (sparseArray != null) {
                        downloadTask = sparseArray.get(i2);
                    }
                }
                if (downloadTask == null) {
                    return;
                }
                st(message.what, baseException, downloadTask);
                st(i, i2, message.what);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
