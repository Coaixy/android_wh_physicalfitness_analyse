package com.byazt.juy;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.byazt.bgw.IDownloadListener;
import com.byazt.bgw.vr;
import com.byazt.bgw.x;
import com.byazt.leu.BaseException;
import com.byazt.oqj.DownloadStatus;
import com.byazt.yon.DownloadInfo;
import com.byazt.yon.DownloadTask;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicLong;

@com.byazt.od.st(st = {0, 1, 40, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {
    public static final String st = "re";
    public int ax;
    public SparseArray<IDownloadListener> dm;
    public com.byazt.bgw.ax e;
    public final Handler eb;
    public long ek;
    public final boolean ix;
    public x iy;
    public final m k;
    public DownloadInfo l;
    public SparseArray<IDownloadListener> lg;
    public SparseArray<IDownloadListener> mi;
    public DownloadTask re;
    public boolean m = false;
    public volatile long v = 0;
    public final AtomicLong sl = new AtomicLong();
    public boolean t = false;

    public re(DownloadTask downloadTask, Handler handler) {
        this.re = downloadTask;
        m();
        this.eb = handler;
        this.k = l.c();
        DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
        if (downloadInfo != null) {
            this.ix = com.byazt.ytr.st.st(downloadInfo.getId()).st("fix_start_with_file_exist_update_error");
        } else {
            this.ix = false;
        }
    }

    private void m() {
        DownloadTask downloadTask = this.re;
        if (downloadTask != null) {
            this.l = downloadTask.getDownloadInfo();
            this.mi = this.re.getDownloadListeners(com.byazt.oqj.re.MAIN);
            this.lg = this.re.getDownloadListeners(com.byazt.oqj.re.NOTIFICATION);
            this.dm = this.re.getDownloadListeners(com.byazt.oqj.re.SUB);
            this.e = this.re.getDepend();
            this.iy = this.re.getMonitorDepend();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sl() {
        try {
            com.byazt.vej.st.ix(st, "saveFileAsTargetName onSuccess");
            try {
                t();
                this.l.setFirstSuccess(false);
                this.l.setSuccessByCache(false);
                st(-3, (BaseException) null);
                this.k.l(this.l.getId(), this.l.getTotalBytes());
                this.k.k(this.l.getId());
                this.k.t(this.l.getId());
            } catch (BaseException e) {
                st(e);
            }
        } catch (Throwable th) {
            st(new BaseException(1008, com.byazt.eox.re.ix(th, "onCompleted")));
        }
    }

    private void t() throws BaseException {
        List<com.byazt.bgw.t> downloadCompleteHandlers = this.re.getDownloadCompleteHandlers();
        if (downloadCompleteHandlers.isEmpty()) {
            return;
        }
        DownloadInfo downloadInfo = this.l;
        st(11, (BaseException) null);
        this.k.st(downloadInfo);
        for (com.byazt.bgw.t tVar : downloadCompleteHandlers) {
            try {
                if (tVar.ix(downloadInfo)) {
                    tVar.st(downloadInfo);
                    this.k.st(downloadInfo);
                }
            } catch (BaseException e) {
                throw e;
            } catch (Throwable th) {
                throw new BaseException(1071, th);
            }
        }
    }

    private void v() {
        ExecutorService sl = l.sl();
        if (sl != null) {
            sl.execute(new Runnable() { // from class: com.byazt.juy.re.1
                @Override // java.lang.Runnable
                public void run() {
                    re.this.k.lg(re.this.l.getId());
                    re.this.st(1, (BaseException) null);
                }
            });
        }
    }

    public void dm() {
        this.l.setStatus(8);
        this.l.setAsyncHandleStatus(com.byazt.oqj.st.ASYNC_HANDLE_WAITING);
        com.byazt.stf.st ab = l.ab();
        if (ab != null) {
            ab.st(this.l.getId(), this.re.getHashCodeForSameTask(), 8);
        }
    }

    public void eb() {
        this.l.setStatus(-7);
        try {
            this.k.m(this.l.getId());
        } catch (SQLiteException e) {
            com.byazt.hd.ax.st(e);
        }
        st(-7, (BaseException) null);
    }

    public void k() {
        this.l.setStatus(-2);
        try {
            this.k.k(this.l.getId(), this.l.getCurBytes());
        } catch (SQLiteException e) {
            com.byazt.hd.ax.st(e);
        }
        st(-2, (BaseException) null);
    }

    public void mi() throws BaseException {
        if (!this.ix) {
            t();
            com.byazt.vej.st.ix(st, "onCompleteForFileExist");
            this.l.setSuccessByCache(true);
            st(-3, (BaseException) null);
            this.k.l(this.l.getId(), this.l.getTotalBytes());
            this.k.k(this.l.getId());
            this.k.t(this.l.getId());
            return;
        }
        t();
        com.byazt.vej.st.ix(st, "onCompleteForFileExist");
        this.l.setSuccessByCache(true);
        st(-3, (BaseException) null);
        this.k.l(this.l.getId(), this.l.getTotalBytes());
        this.k.k(this.l.getId());
        this.k.st(this.l);
        this.k.t(this.l.getId());
    }

    public void re() {
        this.l.setFirstDownload(false);
        if (!this.l.isIgnoreDataVerify() && this.l.getCurBytes() != this.l.getTotalBytes()) {
            com.byazt.vej.st.ix(st, this.l.getErrorBytesLog());
            st(new com.byazt.leu.re(1027, "current bytes is not equals to total bytes, bytes changed with process : " + this.l.getByteInvalidRetryStatus()));
            return;
        }
        if (this.l.getCurBytes() <= 0) {
            com.byazt.vej.st.ix(st, this.l.getErrorBytesLog());
            st(new com.byazt.leu.re(1026, "curBytes is 0, bytes changed with process : " + this.l.getByteInvalidRetryStatus()));
            return;
        }
        if (!this.l.isIgnoreDataVerify() && this.l.getTotalBytes() <= 0) {
            com.byazt.vej.st.ix(st, this.l.getErrorBytesLog());
            st(new com.byazt.leu.re(1044, "TotalBytes is 0, bytes changed with process : " + this.l.getByteInvalidRetryStatus()));
            return;
        }
        com.byazt.vej.st.ix(st, this.l.getName() + " onCompleted start save file as target name");
        x xVar = this.iy;
        DownloadTask downloadTask = this.re;
        if (downloadTask != null) {
            xVar = downloadTask.getMonitorDepend();
        }
        com.byazt.eox.re.st(this.l, xVar, new vr() { // from class: com.byazt.juy.re.2
            @Override // com.byazt.bgw.vr
            public void st() {
                re.this.sl();
            }

            @Override // com.byazt.bgw.vr
            public void st(BaseException baseException) {
                String str = re.st;
                StringBuilder sb = new StringBuilder("saveFileAsTargetName onFailed : ");
                sb.append(baseException != null ? baseException.getErrorMessage() : "");
                com.byazt.vej.st.ix(str, sb.toString());
                re.this.st(baseException);
            }
        });
    }

    public void ix() {
        if (this.l.canSkipStatusHandler()) {
            this.l.changeSkipStatus();
            return;
        }
        this.k.mi(this.l.getId());
        if (this.l.isFirstDownload()) {
            st(6, (BaseException) null);
        }
        st(2, (BaseException) null);
    }

    public void l() {
        st(-4, (BaseException) null);
    }

    private BaseException l(BaseException baseException) {
        Context zw;
        if (com.byazt.ytr.st.st(this.l.getId()).st("download_failed_check_net", 1) != 1 || !com.byazt.eox.re.lg(baseException) || (zw = l.zw()) == null || com.byazt.eox.re.l(zw)) {
            return baseException;
        }
        return new BaseException(this.l.isOnlyWifi() ? 1013 : 1049, baseException.getErrorMessage());
    }

    public void st() {
        if (this.l.canSkipStatusHandler()) {
            return;
        }
        this.l.setStatus(1);
        v();
    }

    public void st(long j, String str, String str2) {
        this.l.setTotalBytes(j);
        this.l.seteTag(str);
        if (!TextUtils.isEmpty(str2) && TextUtils.isEmpty(this.l.getName())) {
            this.l.setName(str2);
        }
        try {
            this.k.st(this.l.getId(), j, str, str2);
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
        st(3, (BaseException) null);
        this.ek = this.l.getMinByteIntervalForPostToMainThread(j);
        this.ax = this.l.getMinProgressTimeMsInterval();
        this.m = true;
        com.byazt.stf.f.st().eb();
    }

    private void ix(BaseException baseException) {
        Log.getStackTraceString(new Throwable());
        if (baseException != null && baseException.getCause() != null && (baseException.getCause() instanceof SQLiteFullException)) {
            try {
                this.k.re(this.l.getId());
            } catch (SQLiteException e) {
                com.byazt.hd.ax.st(e);
            }
        } else {
            try {
                try {
                    this.k.ix(this.l.getId(), this.l.getCurBytes());
                } catch (SQLiteException e2) {
                    com.byazt.hd.ax.st(e2);
                }
            } catch (SQLiteException unused) {
                this.k.re(this.l.getId());
            }
        }
        BaseException l = l(baseException);
        this.l.setFailedException(l);
        st(l instanceof com.byazt.leu.eb ? -2 : -1, l);
        if (com.byazt.ytr.st.st(this.l.getId()).st("retry_schedule", 0) > 0) {
            com.byazt.stf.f.st().st(this.l);
        }
    }

    public boolean st(long j) {
        this.sl.addAndGet(j);
        this.l.increaseCurBytes(j);
        long uptimeMillis = SystemClock.uptimeMillis();
        return st(uptimeMillis, ix(uptimeMillis));
    }

    private boolean ix(long j) {
        boolean z = true;
        if (!this.t) {
            this.t = true;
            return true;
        }
        long j2 = j - this.v;
        if (this.sl.get() < this.ek && j2 < this.ax) {
            z = false;
        }
        if (z) {
            this.v = j;
            this.sl.set(0L);
        }
        return z;
    }

    public void st(BaseException baseException, boolean z) {
        this.l.setFirstDownload(false);
        this.sl.set(0L);
        ix(baseException, z);
    }

    public void st(com.byazt.yon.ix ixVar, BaseException baseException, boolean z) {
        this.l.setFirstDownload(false);
        this.sl.set(0L);
        this.k.dm(this.l.getId());
        st(z ? 10 : 9, baseException, true);
    }

    private void ix(BaseException baseException, boolean z) {
        this.k.dm(this.l.getId());
        st(z ? 7 : 5, baseException);
    }

    public void st(BaseException baseException) {
        this.l.setFirstDownload(false);
        ix(baseException);
    }

    public void st(String str) throws BaseException {
        com.byazt.vej.st.ix(st, "onCompleteForFileExist existTargetFileName is " + str + " but curName is " + this.l.getName());
        if (this.ix) {
            com.byazt.eox.re.st(this.l, str);
            t();
            this.l.setSuccessByCache(true);
            st(-3, (BaseException) null);
            this.k.st(this.l);
            return;
        }
        this.k.st(this.l);
        com.byazt.eox.re.st(this.l, str);
        this.l.setSuccessByCache(true);
        t();
        st(-3, (BaseException) null);
    }

    private boolean st(long j, boolean z) {
        boolean z2 = false;
        if (this.l.getCurBytes() == this.l.getTotalBytes()) {
            try {
                this.k.st(this.l.getId(), this.l.getCurBytes());
            } catch (Exception e) {
                com.byazt.hd.ax.st(e);
            }
            return false;
        }
        if (this.m) {
            this.m = false;
            this.l.setStatus(4);
        }
        if (this.l.isNeedPostProgress() && z) {
            z2 = true;
        }
        st(4, (BaseException) null, z2);
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(int i, BaseException baseException) {
        st(i, baseException, true);
    }

    private void st(int i, BaseException baseException, boolean z) {
        SparseArray<IDownloadListener> sparseArray;
        SparseArray<IDownloadListener> sparseArray2;
        int status = this.l.getStatus();
        if (status == -3 && i == 4) {
            return;
        }
        m();
        if (i != 4 && DownloadStatus.isRealTimeUploadStatus(i)) {
            this.l.updateRealDownloadTime(false);
            if (DownloadStatus.isTimeUploadStatus(i)) {
                this.l.updateDownloadTime();
            }
        }
        if (!this.l.isAddListenerToSameTask()) {
            com.byazt.eid.st.st(this.re, baseException, i);
        }
        if (i == 6) {
            this.l.setStatus(2);
        } else if (i == -6) {
            this.l.setStatus(-3);
        } else {
            this.l.setStatus(i);
        }
        if (status == -3 || status == -1) {
            if (this.l.getRetryDelayStatus() == com.byazt.oqj.mi.DELAY_RETRY_DOWNLOADING) {
                this.l.setRetryDelayStatus(com.byazt.oqj.mi.DELAY_RETRY_DOWNLOADED);
            }
            if (this.l.getAsyncHandleStatus() == com.byazt.oqj.st.ASYNC_HANDLE_DOWNLOADING) {
                this.l.setAsyncHandleStatus(com.byazt.oqj.st.ASYNC_HANDLE_DOWNLOADED);
            }
            if (this.l.getByteInvalidRetryStatus() == com.byazt.oqj.ix.BYTE_INVALID_RETRY_STATUS_DOWNLOADING) {
                this.l.setByteInvalidRetryStatus(com.byazt.oqj.ix.BYTE_INVALID_RETRY_STATUS_DOWNLOADED);
            }
        }
        com.byazt.eox.l.st(i, this.dm, true, this.l, baseException);
        if (i == -4) {
            return;
        }
        if (z && this.eb != null && (((sparseArray = this.mi) != null && sparseArray.size() > 0) || ((sparseArray2 = this.lg) != null && sparseArray2.size() > 0 && (this.l.canShowNotification() || this.l.isAutoInstallWithoutNotification())))) {
            this.eb.obtainMessage(i, this.l.getId(), this.re.getHashCodeForSameTask(), baseException).sendToTarget();
            return;
        }
        com.byazt.stf.st ab = l.ab();
        if (ab != null) {
            ab.st(this.l.getId(), this.re.getHashCodeForSameTask(), i);
        }
    }
}
