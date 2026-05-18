package com.byazt.zrc;

import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.byazt.bgw.IDownloadInterceptor;
import com.byazt.bgw.f;
import com.byazt.bgw.p;
import com.byazt.bgw.x;
import com.byazt.bk.lg;
import com.byazt.juy.m;
import com.byazt.juy.q;
import com.byazt.kwm.ax;
import com.byazt.kwm.v;
import com.byazt.leu.BaseException;
import com.byazt.stf.iy;
import com.byazt.yon.DownloadInfo;
import com.byazt.yon.DownloadTask;
import com.byazt.yon.ix;
import com.google.common.net.HttpHeaders;
import com.kuaishou.weapon.p0.g;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.SSLHandshakeException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 52, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements re, Runnable {
    public static final String st = "l";
    public com.byazt.bk.mi c;
    public boolean dm;
    public p dw;
    public DownloadInfo e;
    public AtomicInteger eb;
    public final m ek;
    public final com.byazt.juy.dm f;
    public final com.byazt.juy.mi g;
    public f gi;
    public final com.byazt.juy.re i;
    public Future ix;
    public com.byazt.juy.dm iy;
    public q jf;
    public final DownloadTask l;
    public boolean lg;
    public boolean m;
    public volatile com.byazt.juy.eb mi;
    public volatile BaseException p;
    public com.byazt.juy.mi q;
    public boolean sl;
    public final AtomicBoolean t;
    public final com.byazt.ytr.st ut;
    public boolean v;
    public long vr;
    public String wy;
    public lg x;
    public long y;
    public volatile boolean k = false;
    public final ArrayList<ix> re = new ArrayList<>();
    public volatile com.byazt.oqj.dm ax = com.byazt.oqj.dm.RUN_STATUS_NONE;
    public volatile int qj = 5;
    public boolean z = false;
    public boolean ab = false;
    public boolean mp = false;
    public int by = 0;
    public volatile v j = null;

    public l(DownloadTask downloadTask, Handler handler) {
        this.l = downloadTask;
        if (downloadTask != null) {
            this.e = downloadTask.getDownloadInfo();
            this.iy = downloadTask.getChunkStrategy();
            this.q = downloadTask.getChunkAdjustCalculator();
            this.dw = downloadTask.getForbiddenHandler();
            this.gi = downloadTask.getDiskSpaceHandler();
            this.jf = st(downloadTask);
            this.ut = com.byazt.ytr.st.st(this.e.getId());
        } else {
            this.ut = com.byazt.ytr.st.l();
        }
        dm();
        this.ek = com.byazt.juy.l.c();
        this.f = com.byazt.juy.l.by();
        this.g = com.byazt.juy.l.yq();
        this.i = new com.byazt.juy.re(downloadTask, handler);
        this.t = new AtomicBoolean(true);
    }

    private void ab() throws BaseException {
        long j;
        int st2;
        try {
            j = com.byazt.eox.re.k(this.e.getTempPath());
        } catch (BaseException unused) {
            j = 0;
        }
        String str = st;
        com.byazt.vej.st.l(str, "checkSpaceOverflowInProgress: available = " + com.byazt.eox.re.st(j) + "MB");
        if (j > 0) {
            long totalBytes = this.e.getTotalBytes() - this.e.getCurBytes();
            if (j < totalBytes && (st2 = com.byazt.ytr.st.st(this.e.getId()).st("space_fill_min_keep_mb", 100)) > 0) {
                long j2 = j - (st2 * 1048576);
                com.byazt.vej.st.l(str, "checkSpaceOverflowInProgress: minKeep  = " + st2 + "MB, canDownload = " + com.byazt.eox.re.st(j2) + "MB");
                if (j2 > 0) {
                    this.y = this.e.getCurBytes() + j2 + 1048576;
                    return;
                } else {
                    this.y = 0L;
                    throw new com.byazt.leu.k(j, totalBytes);
                }
            }
        }
        this.y = 0L;
    }

    private boolean ax() throws BaseException, InterruptedException {
        if (this.e.isExpiredRedownload() || this.e.getChunkCount() != 1 || this.e.getThrottleNetSpeed() > 0) {
            return false;
        }
        JSONObject k = com.byazt.ytr.st.st(this.e.getId()).k("segment_config");
        List<com.byazt.kwm.lg> ax = this.ek.ax(this.e.getId());
        if (this.e.getCurBytes() > 0) {
            if (ax == null || ax.isEmpty()) {
                return false;
            }
            if (k == null) {
                k = new JSONObject();
            }
        }
        if (k == null) {
            return false;
        }
        this.j = new v(this.e, ax.st(k), this);
        if (!i()) {
            return this.j.st(ax);
        }
        com.byazt.vej.st.l(st, "downloadSegments: is stopped by user");
        if (this.ax == com.byazt.oqj.dm.RUN_STATUS_CANCELED) {
            this.j.st();
        } else {
            this.j.ix();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void by() {
        com.byazt.stf.st ab;
        if (i() || (ab = com.byazt.juy.l.ab()) == null) {
            return;
        }
        ab.sl(this.e.getId());
    }

    private boolean c() {
        if (this.e.isChunked()) {
            DownloadInfo downloadInfo = this.e;
            downloadInfo.setTotalBytes(downloadInfo.getCurBytes());
        }
        com.byazt.vej.st.l(st, "checkCompletedByteValid: downloadInfo.getCurBytes() = " + this.e.getCurBytes() + ",  downloadInfo.getTotalBytes() = " + this.e.getTotalBytes());
        if (this.e.getCurBytes() > 0) {
            if (this.e.isIgnoreDataVerify()) {
                return true;
            }
            if (this.e.getTotalBytes() > 0 && this.e.getCurBytes() == this.e.getTotalBytes()) {
                return true;
            }
        }
        this.e.setByteInvalidRetryStatus(com.byazt.oqj.ix.BYTE_INVALID_RETRY_STATUS_RESTART);
        this.e.reset();
        this.ek.st(this.e);
        this.ek.k(this.e.getId());
        this.ek.t(this.e.getId());
        com.byazt.eox.re.st(this.e);
        return false;
    }

    private void dm() {
        DownloadInfo downloadInfo = this.e;
        if (downloadInfo == null) {
            return;
        }
        int retryCount = downloadInfo.getRetryCount() - this.e.getCurRetryTime();
        if (retryCount < 0) {
            retryCount = 0;
        }
        AtomicInteger atomicInteger = this.eb;
        if (atomicInteger == null) {
            this.eb = new AtomicInteger(retryCount);
        } else {
            atomicInteger.set(retryCount);
        }
    }

    private void dw() {
        this.ax = com.byazt.oqj.dm.RUN_STATUS_NONE;
    }

    private void e() {
        boolean z;
        boolean z2;
        com.byazt.vej.st.ix(st, "endDownloadRunnable::runStatus=" + this.ax);
        boolean z3 = (this.ax == com.byazt.oqj.dm.RUN_STATUS_PAUSE || this.ax == com.byazt.oqj.dm.RUN_STATUS_CANCELED) ? false : true;
        try {
            z = p();
            z2 = false;
        } catch (Exception e) {
            if (e instanceof BaseException) {
                this.i.st((BaseException) e);
            } else {
                this.i.st(new BaseException(1046, e));
            }
            z = true;
            z2 = true;
        }
        if (!z && !z2) {
            this.z = true;
            com.byazt.vej.st.ix(st, "jump to restart");
            return;
        }
        this.t.set(false);
        if (z3) {
            try {
                com.byazt.stf.st ab = com.byazt.juy.l.ab();
                if (ab != null) {
                    ab.st(this);
                }
            } catch (Throwable th) {
                com.byazt.hd.ax.st(th);
                x monitorDepend = this.l.getMonitorDepend();
                DownloadInfo downloadInfo = this.e;
                BaseException baseException = new BaseException(1014, com.byazt.eox.re.ix(th, "removeDownloadRunnable"));
                DownloadInfo downloadInfo2 = this.e;
                com.byazt.eid.st.st(monitorDepend, downloadInfo, baseException, downloadInfo2 != null ? downloadInfo2.getStatus() : 0);
            }
        }
    }

    private void ek() {
        if (com.byazt.ytr.st.st(this.e.getId()).st("reset_retain_retry_times", 0) != 1 || this.by >= 3) {
            return;
        }
        this.eb.set(this.e.isBackUpUrlUsed() ? this.e.getBackUpUrlRetryCount() : this.e.getRetryCount());
        this.by++;
    }

    private void f() {
        lg lgVar = this.x;
        if (lgVar != null) {
            lgVar.k();
            this.x = null;
        }
    }

    private void g() throws BaseException {
        if (this.mi != null) {
            if (this.ax == com.byazt.oqj.dm.RUN_STATUS_CANCELED) {
                this.e.setStatus(-4);
                this.mi.l();
            } else if (this.ax != com.byazt.oqj.dm.RUN_STATUS_PAUSE) {
                this.mi.k();
            } else {
                this.e.setStatus(-2);
                this.mi.ix();
            }
        }
    }

    private long gi() {
        return this.jf.st(this.e.getCurRetryTimeInTotal(), this.e.getTotalRetryCount());
    }

    private boolean i() {
        if (!jf() && this.e.getStatus() != -2) {
            return false;
        }
        if (jf()) {
            return true;
        }
        if (this.e.getStatus() == -2) {
            this.ax = com.byazt.oqj.dm.RUN_STATUS_PAUSE;
            return true;
        }
        if (this.e.getStatus() != -4) {
            return true;
        }
        this.ax = com.byazt.oqj.dm.RUN_STATUS_CANCELED;
        return true;
    }

    private void iy() {
        com.byazt.bk.mi miVar = this.c;
        if (miVar != null) {
            miVar.l();
            this.c = null;
        }
    }

    private boolean j() {
        return false;
    }

    private boolean jf() {
        return this.ax == com.byazt.oqj.dm.RUN_STATUS_CANCELED || this.ax == com.byazt.oqj.dm.RUN_STATUS_PAUSE;
    }

    private boolean lg() {
        int status = this.e.getStatus();
        if (status == 1 || this.e.canSkipStatusHandler()) {
            return true;
        }
        if (status == -2 || status == -4) {
            return false;
        }
        ix(new BaseException(1000, "The download Task can't start, because its status is not prepare:" + status));
        return false;
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x00f7: IF  (r4 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:89:0x0104, block:B:88:0x00f7 */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m() throws com.byazt.leu.st {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.zrc.l.m():void");
    }

    private void mp() throws BaseException {
        if (TextUtils.isEmpty(this.e.getSavePath())) {
            throw new BaseException(1028, "download savePath can not be empty");
        }
        if (TextUtils.isEmpty(this.e.getName())) {
            throw new BaseException(1029, "download name can not be empty");
        }
        File file = new File(this.e.getSavePath());
        if (file.exists()) {
            if (file.isDirectory()) {
                return;
            }
            if (!com.byazt.eox.k.ix(this.e)) {
                throw new BaseException(1031, "download savePath is not a directory:" + this.e.getSavePath());
            }
            file.delete();
            if (file.mkdirs() || file.exists()) {
                return;
            }
            throw new BaseException(1031, "download savePath is not directory:path=" + this.e.getSavePath());
        }
        boolean mkdirs = file.mkdirs();
        if (mkdirs || file.exists()) {
            return;
        }
        int i = 0;
        if (com.byazt.ytr.st.st(this.e.getId()).st("opt_mkdir_failed", 0) != 1) {
            throw new BaseException(1030, "download savePath directory can not created:" + this.e.getSavePath());
        }
        while (!mkdirs) {
            int i2 = i + 1;
            if (i >= 3) {
                break;
            }
            try {
                Thread.sleep(10L);
                mkdirs = file.mkdirs();
                i = i2;
            } catch (InterruptedException unused) {
            }
        }
        if (mkdirs || file.exists()) {
            return;
        }
        if (com.byazt.eox.re.k(this.e.getSavePath()) < 16384) {
            throw new BaseException(1006, "download savePath directory can not created:" + this.e.getSavePath());
        }
        throw new BaseException(1030, "download savePath directory can not created:" + this.e.getSavePath());
    }

    private boolean p() {
        if (this.ax == com.byazt.oqj.dm.RUN_STATUS_ERROR) {
            this.i.st(this.p);
        } else if (this.ax == com.byazt.oqj.dm.RUN_STATUS_CANCELED) {
            this.i.l();
        } else if (this.ax == com.byazt.oqj.dm.RUN_STATUS_PAUSE) {
            this.i.k();
        } else if (this.ax == com.byazt.oqj.dm.RUN_STATUS_END_RIGHT_NOW) {
            try {
                this.i.mi();
            } catch (BaseException e) {
                this.i.st(e);
            }
        } else if (this.ax == com.byazt.oqj.dm.RUN_STATUS_END_FOR_FILE_EXIST) {
            try {
                this.i.st(this.wy);
            } catch (BaseException e2) {
                this.i.st(e2);
            }
        } else {
            if (this.ax == com.byazt.oqj.dm.RUN_STATUS_ALL_CHUNK_RETRY_WITH_RESET) {
                this.i.st(this.p, false);
                return false;
            }
            if (this.ax == com.byazt.oqj.dm.RUN_STATUS_WAITING_ASYNC_HANDLER) {
                return true;
            }
            com.byazt.oqj.dm dmVar = this.ax;
            com.byazt.oqj.dm dmVar2 = com.byazt.oqj.dm.RUN_STATUS_RETRY_DELAY;
            if (dmVar == dmVar2 && !x()) {
                com.byazt.vej.st.ix(st, "doTaskStatusHandle retryDelay");
                dw();
                return this.ax == dmVar2;
            }
            try {
                if (!c()) {
                    return false;
                }
                this.i.re();
                com.byazt.stf.f.st().k();
            } catch (Throwable th) {
                ix(new BaseException(1008, com.byazt.eox.re.ix(th, "doTaskStatusHandle onComplete")));
            }
        }
        return true;
    }

    private void q() {
        iy();
        f();
    }

    private void qj() throws com.byazt.leu.lg, BaseException {
        com.byazt.stf.st ab;
        int id = this.e.getId();
        int st2 = com.byazt.juy.l.st(this.e);
        if (this.e.isDownloaded() && !this.e.isExpiredRedownload() && !this.mp) {
            throw new BaseException(1009, "file has downloaded");
        }
        DownloadInfo ix = this.ek.ix(st2);
        if (ix == null || (ab = com.byazt.juy.l.ab()) == null || ix.getId() == id || !ix.equalsTask(this.e)) {
            return;
        }
        if (ab.st(ix.getId())) {
            this.ek.re(id);
            throw new BaseException(1025, "another same task is downloading");
        }
        List<com.byazt.yon.ix> l = this.ek.l(st2);
        com.byazt.eox.re.st(this.e);
        this.ek.re(st2);
        if (ix.isBreakpointAvailable()) {
            this.e.copyFromCacheData(ix, false);
            this.ek.st(this.e);
            if (l != null) {
                for (com.byazt.yon.ix ixVar : l) {
                    ixVar.ix(id);
                    this.ek.st(ixVar);
                }
            }
            throw new com.byazt.leu.lg("retry task because id generator changed");
        }
    }

    private void sl() {
        boolean z;
        List<com.byazt.yon.ix> l;
        try {
            this.ax = com.byazt.oqj.dm.RUN_STATUS_NONE;
            this.e.updateStartDownloadTime();
            this.e.resetRealStartDownloadTime();
            long currentTimeMillis = System.currentTimeMillis();
            this.e.setFirstSpeedTime(-1L);
            int i = 0;
            try {
                m();
                z = false;
            } catch (com.byazt.leu.st e) {
                com.byazt.vej.st.ix(st, "file exist " + e.st());
                this.wy = e.st();
                z = true;
            }
            if (!this.z) {
                this.i.ix();
            }
            this.z = false;
            if (i()) {
                e();
                return;
            }
            if (!TextUtils.isEmpty(this.wy) && z) {
                if (this.e.isExpiredRedownload()) {
                    this.mp = com.byazt.eox.re.k(this.e);
                }
                if (!this.mp) {
                    t();
                    e();
                    return;
                }
            }
            while (!i()) {
                try {
                    try {
                        mp();
                        qj();
                        wy();
                        l = this.ek.l(this.e.getId());
                        y();
                    } catch (BaseException e2) {
                        com.byazt.vej.st.k(st, "downloadInner: baseException = " + e2);
                        if (this.ax != com.byazt.oqj.dm.RUN_STATUS_PAUSE) {
                            if (e2.getErrorCode() != 1025 && e2.getErrorCode() != 1009) {
                                if (st(e2)) {
                                    if (com.byazt.eox.re.st(e2)) {
                                        vr();
                                    }
                                    if (st(e2, 0L) == com.byazt.leu.dm.RETURN) {
                                        q();
                                        e();
                                        return;
                                    }
                                    q();
                                    i = 0;
                                } else {
                                    ix(e2);
                                }
                            }
                            this.ax = com.byazt.oqj.dm.RUN_STATUS_END_RIGHT_NOW;
                            q();
                            e();
                            return;
                        }
                    }
                } catch (com.byazt.leu.lg e3) {
                    try {
                        com.byazt.vej.st.k(st, "downloadInner: retry throwable for " + e3.st());
                        if (this.ax != com.byazt.oqj.dm.RUN_STATUS_PAUSE) {
                            AtomicInteger atomicInteger = this.eb;
                            if (atomicInteger != null && atomicInteger.get() > 0) {
                                this.e.updateCurRetryTime(this.eb.decrementAndGet());
                                this.e.setStatus(5);
                            } else if (this.eb == null) {
                                ix(new BaseException(1043, "retry for Throwable, but retain retry time is NULL, last error is" + e3.st()));
                            } else if (this.e.trySwitchToNextBackupUrl()) {
                                this.e.setStatus(5);
                                this.eb.set(this.e.getRetryCount());
                                this.e.updateCurRetryTime(this.eb.get());
                            } else {
                                ix(new BaseException(1018, String.format("retry for Throwable, but retry Time %s all used, last error is %s", String.valueOf(this.e.getRetryCount()), e3.st())));
                            }
                            q();
                            i = 0;
                        }
                    } finally {
                        q();
                    }
                } catch (com.byazt.leu.st unused) {
                    t();
                } catch (Throwable th) {
                    com.byazt.vej.st.k(st, "downloadInner: throwable =  " + th);
                    if (this.ax != com.byazt.oqj.dm.RUN_STATUS_PAUSE) {
                        ix(new BaseException(1045, th));
                    }
                }
                if (ax()) {
                    com.byazt.vej.st.l(st, "downloadSegments return");
                    q();
                    e();
                    return;
                }
                String connectionUrl = this.e.getConnectionUrl();
                if (i()) {
                    q();
                    e();
                    return;
                }
                long eb = this.lg ? com.byazt.eox.re.eb(this.e) : 0L;
                com.byazt.yon.ix st2 = st(this.e, eb);
                List<com.byazt.yon.l> st3 = st(st2);
                com.byazt.eox.re.st(st3, this.e);
                com.byazt.eox.re.ix(st3, this.e);
                this.e.setPreconnectLevel(i);
                long currentTimeMillis2 = System.currentTimeMillis();
                try {
                    st(connectionUrl, st3, eb);
                    this.e.increaseAllConnectTime(System.currentTimeMillis() - currentTimeMillis2);
                    if (i()) {
                        q();
                        e();
                        return;
                    }
                    long totalBytes = this.e.getTotalBytes();
                    st(totalBytes);
                    int st4 = st(totalBytes, l);
                    if (i()) {
                        q();
                        e();
                        return;
                    }
                    if (st4 <= 0) {
                        throw new BaseException(1032, "chunkCount is 0");
                    }
                    boolean z2 = st4 == 1;
                    this.dm = z2;
                    if (z2) {
                        if (this.x == null) {
                            try {
                                currentTimeMillis2 = System.currentTimeMillis();
                                st(connectionUrl, st3);
                                this.e.increaseAllConnectTime(System.currentTimeMillis() - currentTimeMillis2);
                            } finally {
                            }
                        }
                        if (i()) {
                            q();
                            e();
                            return;
                        } else {
                            this.e.setFirstSpeedTime(System.currentTimeMillis() - currentTimeMillis);
                            ek();
                            st(st2, connectionUrl, this.x);
                        }
                    } else {
                        if (!this.e.isNeedReuseFirstConnection()) {
                            f();
                        }
                        if (i()) {
                            q();
                            e();
                            return;
                        } else {
                            ek();
                            this.e.setFirstSpeedTime(System.currentTimeMillis() - currentTimeMillis);
                            if (this.lg) {
                                st(st4, l);
                            } else {
                                st(totalBytes, st4);
                            }
                        }
                    }
                    e();
                    return;
                } finally {
                }
            }
            e();
        } catch (Throwable th2) {
            e();
            throw th2;
        }
    }

    private void t() {
        com.byazt.vej.st.ix(st, "finishWithFileExist");
        if (com.byazt.ytr.st.l().ix("fix_end_for_file_exist_error", true)) {
            if (this.wy.equals(this.e.getName())) {
                this.ax = com.byazt.oqj.dm.RUN_STATUS_END_RIGHT_NOW;
                return;
            } else {
                this.ax = com.byazt.oqj.dm.RUN_STATUS_END_FOR_FILE_EXIST;
                return;
            }
        }
        if (this.wy.equals(this.e.getTargetFilePath())) {
            this.ax = com.byazt.oqj.dm.RUN_STATUS_END_RIGHT_NOW;
        } else {
            this.ax = com.byazt.oqj.dm.RUN_STATUS_END_FOR_FILE_EXIST;
        }
    }

    private void ut() {
        try {
            Iterator it = ((ArrayList) this.re.clone()).iterator();
            while (it.hasNext()) {
                ix ixVar = (ix) it.next();
                if (ixVar != null) {
                    ixVar.ix();
                }
            }
        } catch (Throwable th) {
            com.byazt.vej.st.l(st, "cancelAllChunkRunnable: " + th.toString());
        }
    }

    private void v() {
        Process.setThreadPriority(10);
        try {
            DownloadInfo downloadInfo = this.e;
            if (downloadInfo != null && this.vr > 0) {
                downloadInfo.increaseDownloadPrepareTime(System.currentTimeMillis() - this.vr);
            }
        } catch (Throwable unused) {
        }
        try {
            IDownloadInterceptor interceptor = this.l.getInterceptor();
            if (interceptor != null) {
                if (interceptor.intercepte()) {
                    this.i.eb();
                    return;
                }
            }
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
        if (!lg()) {
            x monitorDepend = this.l.getMonitorDepend();
            DownloadInfo downloadInfo2 = this.e;
            BaseException baseException = new BaseException(1003, "task status is invalid");
            DownloadInfo downloadInfo3 = this.e;
            com.byazt.eid.st.st(monitorDepend, downloadInfo2, baseException, downloadInfo3 != null ? downloadInfo3.getStatus() : 0);
            return;
        }
        while (true) {
            sl();
            if (!this.z) {
                return;
            }
            if (this.qj > 0) {
                this.qj--;
            } else {
                if (this.e.getCurBytes() != this.e.getTotalBytes()) {
                    com.byazt.vej.st.ix(st, this.e.getErrorBytesLog());
                    this.i.st(new com.byazt.leu.re(1027, "current bytes is not equals to total bytes, bytes invalid retry status is : " + this.e.getByteInvalidRetryStatus()));
                    return;
                }
                if (this.e.getCurBytes() <= 0) {
                    com.byazt.vej.st.ix(st, this.e.getErrorBytesLog());
                    this.i.st(new com.byazt.leu.re(1026, "curBytes is 0, bytes invalid retry status is : " + this.e.getByteInvalidRetryStatus()));
                    return;
                }
                if (this.e.getTotalBytes() <= 0) {
                    com.byazt.vej.st.ix(st, this.e.getErrorBytesLog());
                    this.i.st(new com.byazt.leu.re(1044, "TotalBytes is 0, bytes invalid retry status is : " + this.e.getByteInvalidRetryStatus()));
                    return;
                }
            }
        }
    }

    private void vr() {
        com.byazt.vej.st.k(st, "clearCurrentDownloadData::" + Log.getStackTraceString(new Throwable()));
        try {
            this.ek.k(this.e.getId());
            this.ek.t(this.e.getId());
            com.byazt.eox.re.st(this.e);
            this.lg = false;
            this.e.resetDataForEtagEndure("");
            this.ek.st(this.e);
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    private void wy() throws com.byazt.leu.re {
        if (this.e.isOnlyWifi() && !com.byazt.eox.re.st(com.byazt.juy.l.zw(), g.b)) {
            throw new com.byazt.leu.re(1019, String.format("download task need permission:%s", g.b));
        }
        if (!this.e.isDownloadWithWifiValid()) {
            throw new com.byazt.leu.l();
        }
        if (!this.e.isPauseReserveWithWifiValid()) {
            throw new com.byazt.leu.eb();
        }
    }

    private boolean x() {
        if (this.e.getChunkCount() <= 1) {
            return this.e.getCurBytes() > 0 && this.e.getCurBytes() == this.e.getTotalBytes();
        }
        List<com.byazt.yon.ix> l = this.ek.l(this.e.getId());
        if (l == null || l.size() <= 1) {
            return false;
        }
        for (com.byazt.yon.ix ixVar : l) {
            if (ixVar == null || !ixVar.lg()) {
                return false;
            }
        }
        return true;
    }

    private void y() {
        long re = com.byazt.eox.re.re(this.e);
        long curBytes = this.e.getCurBytes();
        if (re != curBytes) {
            com.byazt.vej.st.k(st, "checkTaskCanResume: offset = " + re + ", curBytes = " + curBytes);
        }
        this.e.setCurBytes(re);
        boolean z = re > 0;
        this.lg = z;
        if (z || this.mp) {
            return;
        }
        com.byazt.vej.st.l(st, "checkTaskCanResume: deleteAllDownloadFiles");
        this.ek.k(this.e.getId());
        this.ek.t(this.e.getId());
        com.byazt.eox.re.st(this.e);
    }

    private boolean z() {
        DownloadInfo downloadInfo = this.e;
        return (downloadInfo == null || downloadInfo.isExpiredRedownload() || (this.lg && this.e.getChunkCount() <= 1) || this.e.isChunkDowngradeRetryUsed() || !this.m || this.sl) ? false : true;
    }

    public int eb() {
        DownloadInfo downloadInfo = this.e;
        if (downloadInfo != null) {
            return downloadInfo.getId();
        }
        return 0;
    }

    public void ix() {
        com.byazt.oqj.dm dmVar = com.byazt.oqj.dm.RUN_STATUS_CANCELED;
        this.ax = dmVar;
        if (this.j != null) {
            this.j.st();
        }
        if (this.mi != null) {
            this.mi.l();
        }
        if (this.j == null && this.mi == null) {
            q();
            this.ax = dmVar;
            e();
        }
        ut();
    }

    public boolean k() {
        return this.t.get();
    }

    public DownloadTask l() {
        return this.l;
    }

    public Future mi() {
        return this.ix;
    }

    public void re() {
        this.vr = System.currentTimeMillis();
        this.i.st();
    }

    @Override // java.lang.Runnable
    public void run() {
        com.byazt.juy.l.st(this.l, 3);
        try {
            com.byazt.bk.ix.st().ix();
            v();
            com.byazt.bk.ix.st().l();
            com.byazt.juy.l.ix(this.l, 3);
        } catch (Throwable th) {
            com.byazt.bk.ix.st().l();
            throw th;
        }
    }

    private boolean k(BaseException baseException) {
        AtomicInteger atomicInteger = this.eb;
        boolean z = true;
        if (atomicInteger == null) {
            ix(new BaseException(1043, "retry for exception, but retain retry time is null, last error is :" + baseException.getErrorMessage()));
            return true;
        }
        if (atomicInteger.get() <= 0 || (baseException != null && baseException.getErrorCode() == 1070)) {
            if (this.e.trySwitchToNextBackupUrl()) {
                this.eb.set(this.e.getBackUpUrlRetryCount());
                this.e.updateCurRetryTime(this.eb.get());
            } else {
                if (baseException == null || ((baseException.getErrorCode() != 1011 && (baseException.getCause() == null || !(baseException.getCause() instanceof SSLHandshakeException))) || !this.e.canReplaceHttpForRetry())) {
                    ix(new BaseException(baseException.getErrorCode(), String.format("retry for exception, but current retry time : %s , retry Time %s all used, last error is %s", String.valueOf(this.eb), String.valueOf(this.e.getRetryCount()), baseException.getErrorMessage())));
                    return true;
                }
                this.eb.set(this.e.getRetryCount());
                this.e.updateCurRetryTime(this.eb.get());
                this.e.setHttpsToHttpRetryUsed(true);
            }
            z = false;
        }
        if (this.ax != com.byazt.oqj.dm.RUN_STATUS_RETRY_DELAY && z) {
            this.e.updateCurRetryTime(this.eb.decrementAndGet());
        }
        return false;
    }

    @Override // com.byazt.zrc.re
    public void l(BaseException baseException) {
        DownloadInfo downloadInfo = this.e;
        if (downloadInfo != null) {
            downloadInfo.setChunkDowngradeRetryUsed(true);
        }
        st(baseException, false);
    }

    public void st() {
        com.byazt.oqj.dm dmVar = com.byazt.oqj.dm.RUN_STATUS_PAUSE;
        this.ax = dmVar;
        if (this.j != null) {
            this.j.ix();
        }
        if (this.mi != null) {
            this.mi.ix();
        }
        if (this.j == null && this.mi == null) {
            q();
            this.ax = dmVar;
            e();
        }
        try {
            Iterator it = ((ArrayList) this.re.clone()).iterator();
            while (it.hasNext()) {
                ix ixVar = (ix) it.next();
                if (ixVar != null) {
                    ixVar.st();
                }
            }
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    private void ix(String str, List<com.byazt.yon.l> list, long j) throws BaseException, com.byazt.leu.lg {
        com.byazt.si.l st2;
        boolean z = true;
        if (this.e.getChunkCount() == 1 && (st2 = com.byazt.si.st.st().st(str, list)) != null) {
            this.c = st2;
            this.e.setPreconnectLevel(1);
        }
        if (this.c == null && !this.ab && this.e.isHeadConnectionAvailable()) {
            try {
                int ix = this.ut.ix("net_lib_strategy");
                if (this.ut.st("monitor_download_connect", 0) <= 0) {
                    z = false;
                }
                this.c = com.byazt.juy.l.st(str, list, ix, z, this.e);
            } catch (Throwable th) {
                this.e.setHeadConnectionException(com.byazt.eox.re.m(th));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x005a, code lost:
    
        if (r7 <= 0) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int st(long r5, java.util.List<com.byazt.yon.ix> r7) {
        /*
            r4 = this;
            boolean r0 = r4.z()
            if (r0 == 0) goto L5c
            boolean r0 = r4.lg
            if (r0 == 0) goto L18
            if (r7 == 0) goto L11
            int r7 = r7.size()
            goto L5a
        L11:
            com.byazt.yon.DownloadInfo r7 = r4.e
            int r7 = r7.getChunkCount()
            goto L5a
        L18:
            com.byazt.juy.dm r7 = r4.iy
            if (r7 == 0) goto L21
            int r7 = r7.st(r5)
            goto L27
        L21:
            com.byazt.juy.dm r7 = r4.f
            int r7 = r7.st(r5)
        L27:
            com.byazt.bk.v r0 = com.byazt.bk.v.st()
            com.byazt.bk.sl r0 = r0.ix()
            java.lang.String r1 = com.byazt.zrc.l.st
            java.lang.String r2 = r0.name()
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = "NetworkQuality is : %s"
            java.lang.String r2 = java.lang.String.format(r3, r2)
            com.byazt.vej.st.ix(r1, r2)
            com.byazt.yon.DownloadInfo r1 = r4.e
            java.lang.String r2 = r0.name()
            r1.setNetworkQuality(r2)
            com.byazt.juy.mi r1 = r4.q
            if (r1 == 0) goto L54
            int r7 = r1.st(r7, r0)
            goto L5a
        L54:
            com.byazt.juy.mi r1 = r4.g
            int r7 = r1.st(r7, r0)
        L5a:
            if (r7 > 0) goto L5d
        L5c:
            r7 = 1
        L5d:
            boolean r0 = com.byazt.vej.st.st()
            if (r0 == 0) goto L80
            java.lang.String r0 = com.byazt.zrc.l.st
            java.lang.String r1 = java.lang.String.valueOf(r7)
            com.byazt.yon.DownloadInfo r2 = r4.e
            java.lang.String r2 = r2.getName()
            java.lang.String r5 = java.lang.String.valueOf(r5)
            java.lang.Object[] r5 = new java.lang.Object[]{r1, r2, r5}
            java.lang.String r6 = "chunk count : %s for %s contentLen:%s"
            java.lang.String r5 = java.lang.String.format(r6, r5)
            com.byazt.vej.st.ix(r0, r5)
        L80:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.zrc.l.st(long, java.util.List):int");
    }

    @Override // com.byazt.zrc.re
    public boolean ix(long j) throws BaseException {
        if (this.y > 0 && this.e.getCurBytes() > this.y) {
            ab();
        }
        return this.i.st(j);
    }

    @Override // com.byazt.zrc.re
    public void ix(BaseException baseException) {
        com.byazt.vej.st.ix(st, "onError:" + baseException.getMessage());
        this.ax = com.byazt.oqj.dm.RUN_STATUS_ERROR;
        this.p = baseException;
        ut();
    }

    private void st(String str, List<com.byazt.yon.l> list, long j) throws BaseException, com.byazt.leu.lg {
        ix(str, list, j);
        com.byazt.bk.mi miVar = this.c;
        if (miVar != null) {
            try {
                st(str, miVar, j);
            } catch (Throwable unused) {
                this.ab = true;
            }
        }
        if (this.c == null || this.ab) {
            st(str, list);
            st(str, this.x, j);
        }
    }

    private void st(String str, List<com.byazt.yon.l> list) throws BaseException, com.byazt.leu.lg {
        lg lgVar;
        if (this.x != null) {
            return;
        }
        com.byazt.si.k ix = this.e.getChunkCount() == 1 ? com.byazt.si.st.st().ix(str, list) : null;
        try {
            if (ix != null) {
                st(this.x);
                this.e.setPreconnectLevel(2);
                this.x = ix;
            } else {
                try {
                    try {
                        lgVar = com.byazt.juy.l.st(this.e.isNeedDefaultHttpServiceBackUp(), this.e.getMaxBytes(), str, null, list, this.ut.ix("net_lib_strategy"), this.ut.st("monitor_download_connect", 0) > 0, this.e);
                        this.x = lgVar;
                    } catch (BaseException e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    if (this.e.isExpiredRedownload() && com.byazt.eox.re.mi(th) && com.byazt.eox.re.l(list)) {
                        com.byazt.vej.st.ix(st, "dcache=execepiton responseCode=304 lastModified not changed, use local file.. old cacheControl=" + this.e.getCacheControl());
                        long lg = com.byazt.eox.re.lg(this.e.getCacheControl());
                        if (lg <= 0) {
                            lg = com.byazt.ytr.st.st(this.e.getId()).st("default_304_max_age", 300);
                        }
                        this.e.setCacheExpiredTime(System.currentTimeMillis() + (lg * 1000));
                        throw new com.byazt.leu.st(this.wy);
                    }
                    if (com.byazt.eox.re.re(th)) {
                        st("", "http code 416");
                    } else if (com.byazt.eox.re.eb(th)) {
                        st("", "http code 412");
                    } else {
                        com.byazt.eox.re.st(th, "CreateFirstConnection");
                    }
                    lgVar = this.x;
                }
                st(lgVar);
            }
            if (this.x == null) {
                throw new BaseException(1022, new IOException("download can't continue, firstConnection is null"));
            }
        } catch (Throwable th2) {
            st(this.x);
            throw th2;
        }
    }

    public static com.byazt.yon.ix st(DownloadInfo downloadInfo, long j) {
        return new ix.st(downloadInfo.getId()).st(-1).st(0L).eb(j).ix(j).l(0L).k(downloadInfo.getTotalBytes() - j).st();
    }

    private List<com.byazt.yon.l> st(com.byazt.yon.ix ixVar) {
        List<com.byazt.yon.l> st2 = com.byazt.eox.re.st(this.e.getExtraHeaders(), this.e.geteTag(), ixVar);
        if (this.e.isExpiredRedownload() && this.mp && this.e.getLastModified() != null) {
            st2.add(new com.byazt.yon.l("if-modified-since", this.e.getLastModified()));
            st2.add(new com.byazt.yon.l("download-tc21-1-15", "download-tc21-1-15"));
            com.byazt.vej.st.ix(st, "dcache::add head IF_MODIFIED_SINCE=" + this.e.getLastModified());
        }
        return st2;
    }

    private void st(int i, List<com.byazt.yon.ix> list) throws BaseException {
        if (list.size() == i) {
            st(list, this.e.getTotalBytes());
            return;
        }
        throw new BaseException(1033, new IllegalArgumentException());
    }

    private void st(long j, int i) throws BaseException {
        long j2 = j / i;
        int id = this.e.getId();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        long j3 = 0;
        while (i2 < i) {
            com.byazt.yon.ix st2 = new ix.st(id).st(i2).st(j3).eb(j3).ix(j3).l(i2 == i + (-1) ? 0L : (j3 + j2) - 1).st();
            arrayList.add(st2);
            this.ek.st(st2);
            j3 += j2;
            i2++;
        }
        this.e.setChunkCount(i);
        this.ek.st(id, i);
        st(arrayList, j);
    }

    private void st(List<com.byazt.yon.ix> list, long j) throws BaseException {
        long e;
        for (com.byazt.yon.ix ixVar : list) {
            if (ixVar != null) {
                if (ixVar.e() == 0) {
                    e = j - ixVar.ax();
                } else {
                    e = (ixVar.e() - ixVar.ax()) + 1;
                }
                if (e > 0) {
                    ixVar.st(e);
                    if (this.e.isNeedReuseFirstConnection() && this.x != null && (!this.e.isHeadConnectionAvailable() || this.ab)) {
                        if (ixVar.q() == 0) {
                            this.re.add(new ix(ixVar, this.l, this.x, this));
                        } else if (ixVar.q() > 0) {
                            this.re.add(new ix(ixVar, this.l, this));
                        }
                    } else {
                        this.re.add(new ix(ixVar, this.l, this));
                    }
                }
            }
        }
        if (com.byazt.eox.st.st(64)) {
            ArrayList arrayList = new ArrayList(this.re.size());
            Iterator<ix> it = this.re.iterator();
            while (it.hasNext()) {
                ix next = it.next();
                if (this.ax == com.byazt.oqj.dm.RUN_STATUS_CANCELED) {
                    next.ix();
                } else if (this.ax == com.byazt.oqj.dm.RUN_STATUS_PAUSE) {
                    next.st();
                } else {
                    arrayList.add(next);
                }
            }
            try {
                List<Future> k = com.byazt.stf.eb.k(arrayList);
                for (Runnable runnable = (Runnable) arrayList.remove(0); runnable != null; runnable = com.byazt.stf.eb.eb(k)) {
                    if (i()) {
                        return;
                    }
                    try {
                        runnable.run();
                    } catch (Throwable th) {
                        com.byazt.hd.ax.st(th);
                    }
                }
                if (k == null || k.isEmpty()) {
                    return;
                }
                for (Future future : k) {
                    if (future != null && !future.isDone()) {
                        try {
                            future.get();
                        } catch (Throwable unused) {
                        }
                    }
                }
                return;
            } catch (Throwable unused2) {
                return;
            }
        }
        ArrayList arrayList2 = new ArrayList(this.re.size());
        Iterator<ix> it2 = this.re.iterator();
        while (it2.hasNext()) {
            ix next2 = it2.next();
            if (this.ax == com.byazt.oqj.dm.RUN_STATUS_CANCELED) {
                next2.ix();
            } else if (this.ax == com.byazt.oqj.dm.RUN_STATUS_PAUSE) {
                next2.st();
            } else {
                arrayList2.add(Executors.callable(next2));
            }
        }
        if (i()) {
            return;
        }
        try {
            com.byazt.stf.eb.l(arrayList2);
        } catch (InterruptedException e2) {
            throw new BaseException(1020, e2);
        }
    }

    private void st(com.byazt.yon.ix ixVar, String str, lg lgVar) throws BaseException {
        ixVar.st(this.e.getTotalBytes() - ixVar.ax());
        this.e.setChunkCount(1);
        this.ek.st(this.e.getId(), 1);
        this.mi = new com.byazt.juy.eb(this.e, str, lgVar, ixVar, this);
        g();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:6|7|8|(4:10|(1:12)|13|(2:15|(4:17|(2:19|(1:21)(2:56|57))(1:58)|22|(8:24|(1:26)|27|28|29|30|31|32))(2:59|(6:61|28|29|30|31|32)(4:62|(1:64)(1:67)|65|66))))(2:69|(4:71|(1:73)(1:76)|74|75)(2:77|(2:79|80)))|68|27|28|29|30|31|32) */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0168, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x016a, code lost:
    
        com.byazt.vej.st.eb(com.byazt.zrc.l.st, "checkSpaceOverflow: setLength1 e = " + r0 + ", mustSetLength = " + r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0189, code lost:
    
        if (r7 >= r24) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0195, code lost:
    
        r9.ix(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0199, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x019b, code lost:
    
        com.byazt.vej.st.eb(com.byazt.zrc.l.st, "checkSpaceOverflow: setLength2 ex = " + r0 + ", mustSetLength = " + r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01b4, code lost:
    
        if (r4 == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01bc, code lost:
    
        throw new com.byazt.leu.BaseException(com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader.KeyIsPreloadWaitListType, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01bd, code lost:
    
        if (r4 != false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01ce, code lost:
    
        throw new com.byazt.leu.BaseException(com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader.KeyIsPreloadWaitListType, r0);
     */
    @Override // com.byazt.zrc.re
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void st(long r24) throws com.byazt.leu.BaseException {
        /*
            Method dump skipped, instructions count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.zrc.l.st(long):void");
    }

    private boolean st(int i, String str, String str2) {
        if (i == 412) {
            return true;
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str.equals(str2) || !(this.v || this.m)) {
            return (i == 201 || i == 416) && this.e.getCurBytes() > 0;
        }
        return true;
    }

    private void st(String str, String str2) throws com.byazt.leu.lg {
        this.ek.k(this.e.getId());
        this.ek.t(this.e.getId());
        com.byazt.eox.re.st(this.e);
        this.lg = false;
        this.e.resetDataForEtagEndure(str);
        this.ek.st(this.e);
        throw new com.byazt.leu.lg(str2);
    }

    @Override // com.byazt.zrc.re
    public void st(String str, com.byazt.bk.mi miVar, long j) throws BaseException, com.byazt.leu.lg {
        com.byazt.bk.mi miVar2;
        String str2;
        long j2;
        if (miVar == null) {
            return;
        }
        try {
            com.byazt.yon.k kVar = new com.byazt.yon.k(str, miVar);
            int i = kVar.l;
            String k = kVar.k();
            if (TextUtils.isEmpty(this.e.getMimeType()) && !TextUtils.isEmpty(k)) {
                this.e.setMimeType(k);
            }
            boolean ix = kVar.ix();
            this.m = ix;
            this.e.setSupportPartial(ix);
            this.v = kVar.st();
            String str3 = this.e.geteTag();
            String l = kVar.l();
            String re = kVar.re();
            String mi = kVar.mi();
            String str4 = st;
            com.byazt.vej.st.ix(str4, "dcache=responseCode=" + i + " last_modified=" + re + " CACHE_CONTROL=" + mi + " max-age=" + kVar.v() + " isDeleteCacheIfCheckFailed=" + this.e.isDeleteCacheIfCheckFailed());
            StringBuilder sb = new StringBuilder("dcache=firstOffset=");
            sb.append(j);
            sb.append(" cur=");
            sb.append(re);
            sb.append(" before=");
            sb.append(this.e.getLastModified());
            sb.append(" cur=");
            String str5 = l;
            sb.append(kVar.m());
            sb.append(" before=");
            sb.append(this.e.getTotalBytes());
            com.byazt.vej.st.ix(str4, sb.toString());
            if (!TextUtils.isEmpty(mi)) {
                this.e.setCacheControl(mi);
                if (kVar.v() > 0) {
                    this.e.setCacheExpiredTime(System.currentTimeMillis() + (kVar.v() * 1000));
                }
            }
            if (this.e.isExpiredRedownload() && this.mp && !TextUtils.isEmpty(this.wy)) {
                if (i == 304 || ((!TextUtils.isEmpty(this.e.getLastModified()) || !this.e.isDeleteCacheIfCheckFailed()) && TextUtils.equals(re, this.e.getLastModified()))) {
                    com.byazt.vej.st.ix(str4, "dcache=responseCode=" + i + " lastModified not changed, use local file  " + re);
                    throw new com.byazt.leu.st(this.wy);
                }
                com.byazt.eox.re.st(this.e);
            }
            if (j > 0 && this.e.isExpiredRedownload() && !TextUtils.equals(re, this.e.getLastModified())) {
                com.byazt.vej.st.ix(str4, "dcache cdn file change, so retry");
                st("", "cdn file changed");
            }
            if (!TextUtils.isEmpty(re)) {
                this.e.setLastModified(re);
            }
            if (st(i, str3, str5)) {
                miVar2 = miVar;
                if (miVar2 instanceof lg) {
                    if (!TextUtils.isEmpty(str3) && str3.equals(str5)) {
                        str5 = "";
                    }
                    st(str5, "eTag of server file changed");
                } else {
                    throw new com.byazt.leu.ix(1002, i, "");
                }
            } else {
                miVar2 = miVar;
            }
            if (!this.m && !this.v) {
                if (i == 403) {
                    throw new BaseException(1047, "response code error : 403");
                }
                throw new com.byazt.leu.ix(1004, i, "response code error : " + i);
            }
            if (this.v && j > 0) {
                if (miVar2 instanceof lg) {
                    st("", "http head request not support");
                } else {
                    throw new BaseException(1004, "isResponseFromBegin but firstOffset > 0");
                }
            }
            long dm = kVar.dm();
            if (!(miVar2 instanceof lg) && dm < 0 && com.byazt.eox.k.st(this.e)) {
                throw new BaseException(1004, "");
            }
            if (!TextUtils.isEmpty(this.e.getName())) {
                str2 = "";
            } else {
                str2 = com.byazt.eox.re.st(miVar2, this.e.getUrl());
            }
            boolean lg = kVar.lg();
            this.sl = lg;
            if (!lg && dm == 0 && !(miVar2 instanceof lg)) {
                throw new BaseException(1004, "");
            }
            if (lg) {
                j2 = -1;
            } else {
                String ix2 = com.byazt.eox.re.ix(miVar2, HttpHeaders.CONTENT_RANGE);
                com.byazt.vej.st.l(str4, "firstConnection: contentRange = " + ix2);
                if (!TextUtils.isEmpty(ix2) && this.ut.ix("fix_get_total_bytes", true)) {
                    j2 = com.byazt.eox.re.ix(ix2);
                    com.byazt.vej.st.l(str4, "firstConnection: 1 totalLength = " + j2);
                } else {
                    long j3 = j + dm;
                    com.byazt.vej.st.eb(str4, "firstConnection: 2 totalLength = " + j3 + ", contentLength = " + dm);
                    j2 = j3;
                }
            }
            if (!TextUtils.isEmpty(this.e.getTaskKey()) && this.e.getTotalBytes() > 0 && j2 != this.e.getTotalBytes()) {
                if (miVar2 instanceof lg) {
                    st("", "file totalLength changed");
                } else {
                    throw new com.byazt.leu.ix(1002, i, "");
                }
            }
            if (i()) {
                return;
            }
            if (this.e.getExpectFileLength() > 0 && com.byazt.ytr.st.st(this.e.getId()).ix("force_check_file_length") == 1 && this.e.getExpectFileLength() != j2) {
                throw new BaseException(1070, "expectFileLength = " + this.e.getExpectFileLength() + " , totalLength = " + j2);
            }
            this.i.st(j2, str5, str2);
        } catch (BaseException e) {
            throw e;
        } catch (com.byazt.leu.lg e2) {
            throw e2;
        } catch (Throwable th) {
            com.byazt.eox.re.st(th, "HandleFirstConnection");
        }
    }

    @Override // com.byazt.zrc.re
    public void st(ix ixVar) {
        if (this.dm) {
            return;
        }
        synchronized (this) {
            this.re.remove(ixVar);
        }
    }

    @Override // com.byazt.zrc.re
    public boolean st(BaseException baseException) {
        if (this.j != null && com.byazt.eox.re.lg(baseException) && this.eb.get() < this.e.getRetryCount()) {
            return false;
        }
        if (com.byazt.eox.re.ix(baseException)) {
            if (this.dm && !this.k) {
                com.byazt.eox.re.st(this.e);
                this.k = true;
            }
            return true;
        }
        AtomicInteger atomicInteger = this.eb;
        return ((atomicInteger != null && atomicInteger.get() > 0) || this.e.hasNextBackupUrl() || (baseException != null && ((baseException.getErrorCode() == 1011 || (baseException.getCause() != null && (baseException.getCause() instanceof SSLHandshakeException))) && this.e.canReplaceHttpForRetry()))) && !(baseException instanceof com.byazt.leu.re);
    }

    @Override // com.byazt.zrc.re
    public void st(BaseException baseException, boolean z) {
        com.byazt.vej.st.ix(st, "onAllChunkRetryWithReset");
        this.ax = com.byazt.oqj.dm.RUN_STATUS_ALL_CHUNK_RETRY_WITH_RESET;
        this.p = baseException;
        ut();
        if (z ? k(baseException) : false) {
            return;
        }
        vr();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.e.setForbiddenBackupUrls(list, this.ax == com.byazt.oqj.dm.RUN_STATUS_WAITING_ASYNC_HANDLER);
        com.byazt.stf.st ab = com.byazt.juy.l.ab();
        if (ab != null) {
            ab.sl(this.e.getId());
        }
    }

    @Override // com.byazt.zrc.re
    public com.byazt.leu.dm st(com.byazt.yon.ix ixVar, BaseException baseException, long j) {
        if (jf()) {
            return com.byazt.leu.dm.RETURN;
        }
        if (baseException != null && (baseException.getErrorCode() == 1047 || com.byazt.eox.re.dm(baseException))) {
            return st(baseException, j);
        }
        this.p = baseException;
        this.e.increaseCurBytes(-j);
        this.ek.st(this.e);
        if (k(baseException)) {
            return com.byazt.leu.dm.RETURN;
        }
        com.byazt.juy.re reVar = this.i;
        com.byazt.oqj.dm dmVar = this.ax;
        com.byazt.oqj.dm dmVar2 = com.byazt.oqj.dm.RUN_STATUS_RETRY_DELAY;
        reVar.st(ixVar, baseException, dmVar == dmVar2);
        if (this.ax != dmVar2 && this.e.isNeedRetryDelay()) {
            long gi = gi();
            if (gi > 0) {
                com.byazt.vej.st.l(st, "onSingleChunkRetry with delay time " + gi);
                try {
                    Thread.sleep(gi);
                } catch (Throwable th) {
                    com.byazt.vej.st.k(st, "onSingleChunkRetry:" + th.getMessage());
                }
            }
        }
        return com.byazt.leu.dm.CONTINUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00fc  */
    @Override // com.byazt.zrc.re
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.byazt.leu.dm st(com.byazt.leu.BaseException r9, long r10) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.zrc.l.st(com.byazt.leu.BaseException, long):com.byazt.leu.dm");
    }

    @Override // com.byazt.zrc.re
    public synchronized com.byazt.yon.ix st(int i) {
        com.byazt.yon.ix st2;
        if (this.e.getChunkCount() < 2) {
            return null;
        }
        List<com.byazt.yon.ix> l = this.ek.l(this.e.getId());
        if (l != null && !l.isEmpty()) {
            for (int i2 = 0; i2 < l.size(); i2++) {
                com.byazt.yon.ix ixVar = l.get(i2);
                if (ixVar != null && (st2 = st(ixVar, i)) != null) {
                    return st2;
                }
            }
            return null;
        }
        return null;
    }

    @Override // com.byazt.zrc.re
    public void st(com.byazt.bk.mi miVar) {
        if (miVar != null) {
            try {
                int ix = miVar.ix();
                this.e.setHttpStatusCode(ix);
                this.e.setHttpStatusMessage(com.byazt.eox.ix.st(ix));
                return;
            } catch (Throwable th) {
                com.byazt.hd.ax.st(th);
            }
        }
        this.e.setHttpStatusCode(-1);
        this.e.setHttpStatusMessage("");
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0068, code lost:
    
        if (r9.re() != false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.byazt.yon.ix st(com.byazt.yon.ix r9, int r10) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.zrc.l.st(com.byazt.yon.ix, int):com.byazt.yon.ix");
    }

    private q st(DownloadTask downloadTask) {
        q retryDelayTimeCalculator = downloadTask.getRetryDelayTimeCalculator();
        if (retryDelayTimeCalculator != null) {
            return retryDelayTimeCalculator;
        }
        DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
        if (downloadInfo != null) {
            String retryDelayTimeArray = downloadInfo.getRetryDelayTimeArray();
            if (!TextUtils.isEmpty(retryDelayTimeArray)) {
                return new iy(retryDelayTimeArray);
            }
        }
        return com.byazt.juy.l.uh();
    }

    public void st(Future future) {
        this.ix = future;
    }
}
