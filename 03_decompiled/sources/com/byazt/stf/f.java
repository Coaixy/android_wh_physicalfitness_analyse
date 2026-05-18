package com.byazt.stf;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.juy.Downloader;
import com.byazt.leu.BaseException;
import com.byazt.yah.st;
import com.byazt.yon.DownloadInfo;
import com.google.android.exoplayer2.ExoPlayer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 314, 107})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class f implements Handler.Callback, st.InterfaceC0315st {
    public static ix lg;
    public static volatile f st;
    public ConnectivityManager dm;
    public final boolean eb;
    public long re;
    public final Handler l = new Handler(Looper.getMainLooper(), this);
    public final SparseArray<st> k = new SparseArray<>();
    public int mi = 0;
    public final Context ix = com.byazt.juy.l.zw();

    public interface ix {
        void st(DownloadInfo downloadInfo, long j, boolean z, int i);
    }

    @com.byazt.od.st(st = {0, 1, 314, 1779})
    public static class st {
        public int dm;
        public final int eb;
        public final int ix;
        public final int k;
        public final int l;
        public int lg;
        public boolean m;
        public final int[] mi;
        public final boolean re;
        public boolean sl;
        public final int st;
        public long v;

        public st(int i, int i2, int i3, int i4, int i5, boolean z, int[] iArr) {
            i4 = i4 < 3000 ? 3000 : i4;
            i5 = i5 < 5000 ? 5000 : i5;
            this.st = i;
            this.ix = i2;
            this.l = i3;
            this.k = i4;
            this.eb = i5;
            this.re = z;
            this.mi = iArr;
            this.dm = i4;
        }

        public int k() {
            return this.dm;
        }

        public void l() {
            this.dm = this.k;
        }

        public synchronized void ix() {
            this.lg++;
        }

        public boolean st(long j, int i, int i2, boolean z) {
            if (!this.sl) {
                com.byazt.vej.st.l("RetryScheduler", "canRetry: mIsWaitingRetry is false, return false!!!");
                return false;
            }
            if (this.ix < i || this.lg >= this.l) {
                return false;
            }
            if (!this.m || i2 == 2) {
                return z || j - this.v >= ((long) this.k);
            }
            return false;
        }

        public synchronized void st() {
            this.dm += this.eb;
        }

        public synchronized void st(long j) {
            this.v = j;
        }
    }

    private f() {
        re();
        this.eb = com.byazt.eox.re.l();
        com.byazt.yah.st.st().st(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int mi() {
        try {
            if (this.dm == null) {
                this.dm = (ConnectivityManager) this.ix.getApplicationContext().getSystemService("connectivity");
            }
            NetworkInfo activeNetworkInfo = this.dm.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                return activeNetworkInfo.getType() == 1 ? 2 : 1;
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    private void re() {
        if (com.byazt.ytr.st.l().st("use_network_callback", 0) != 1) {
            return;
        }
        com.byazt.juy.l.sl().execute(new Runnable() { // from class: com.byazt.stf.f.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (f.this.ix != null) {
                        f fVar = f.this;
                        fVar.dm = (ConnectivityManager) fVar.ix.getApplicationContext().getSystemService("connectivity");
                        f.this.dm.registerNetworkCallback(new NetworkRequest.Builder().build(), new ConnectivityManager.NetworkCallback() { // from class: com.byazt.stf.f.1.1
                            @Override // android.net.ConnectivityManager.NetworkCallback
                            public void onAvailable(Network network) {
                                com.byazt.vej.st.ix("RetryScheduler", "network onAvailable: ");
                                f.this.st(1, true);
                            }
                        });
                    }
                } catch (Exception e) {
                    com.byazt.hd.ax.st(e);
                }
            }
        });
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            ix(message.arg1, message.arg2 == 1);
        } else {
            com.byazt.vej.st.l("RetryScheduler", "handleMessage, doSchedulerRetry, id = " + message.what);
            st(message.what);
        }
        return true;
    }

    private void ix(final int i, final boolean z) {
        com.byazt.juy.l.sl().execute(new Runnable() { // from class: com.byazt.stf.f.2
            @Override // java.lang.Runnable
            public void run() {
                int mi;
                try {
                    if (f.this.mi > 0 && (mi = f.this.mi()) != 0) {
                        com.byazt.vej.st.l("RetryScheduler", "doScheduleAllTaskRetry: mWaitingRetryTasksCount = " + f.this.mi);
                        long currentTimeMillis = System.currentTimeMillis();
                        ArrayList arrayList = new ArrayList();
                        synchronized (f.this.k) {
                            for (int i2 = 0; i2 < f.this.k.size(); i2++) {
                                try {
                                    st stVar = (st) f.this.k.valueAt(i2);
                                    if (stVar != null && stVar.st(currentTimeMillis, i, mi, z)) {
                                        if (z) {
                                            stVar.l();
                                        }
                                        arrayList.add(stVar);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        if (arrayList.size() > 0) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                f.this.st(((st) it.next()).st, mi, false);
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
        });
    }

    private st k(int i) {
        int[] iArr;
        int i2;
        int i3;
        boolean z;
        com.byazt.ytr.st st2 = com.byazt.ytr.st.st(i);
        boolean z2 = false;
        int st3 = st2.st("retry_schedule", 0);
        JSONObject k = st2.k("retry_schedule_config");
        int i4 = 60;
        if (k != null) {
            int optInt = k.optInt("max_count", 60);
            int optInt2 = k.optInt("interval_sec", 60);
            int optInt3 = k.optInt("interval_sec_acceleration", 60);
            if (lg != null && k.optInt("use_job_scheduler", 0) == 1) {
                z2 = true;
            }
            iArr = st(k.optString("allow_error_code"));
            i2 = optInt3;
            z = z2;
            i3 = optInt;
            i4 = optInt2;
        } else {
            iArr = null;
            i2 = 60;
            i3 = 60;
            z = false;
        }
        return new st(i, st3, i3, i4 * 1000, i2 * 1000, z, iArr);
    }

    private void l(int i) {
        synchronized (this.k) {
            this.k.remove(i);
        }
    }

    public void eb() {
        st(5, false);
    }

    private st ix(int i) {
        st stVar = this.k.get(i);
        if (stVar == null) {
            synchronized (this.k) {
                try {
                    stVar = this.k.get(i);
                    if (stVar == null) {
                        stVar = k(i);
                    }
                    this.k.put(i, stVar);
                } finally {
                }
            }
        }
        return stVar;
    }

    public static f st() {
        if (st == null) {
            synchronized (f.class) {
                try {
                    if (st == null) {
                        st = new f();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    @Override // com.byazt.yah.st.InterfaceC0315st
    public void l() {
        st(3, false);
    }

    @Override // com.byazt.yah.st.InterfaceC0315st
    public void ix() {
        st(4, false);
    }

    public static void st(ix ixVar) {
        lg = ixVar;
    }

    public void k() {
        st(2, true);
    }

    public void st(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return;
        }
        st(downloadInfo, downloadInfo.isOnlyWifi() || downloadInfo.isPauseReserveOnWifi(), mi());
    }

    private void st(DownloadInfo downloadInfo, boolean z, int i) {
        BaseException failedException = downloadInfo.getFailedException();
        if (failedException == null) {
            return;
        }
        st ix2 = ix(downloadInfo.getId());
        if (ix2.lg > ix2.l) {
            com.byazt.vej.st.k("RetryScheduler", "tryStartScheduleRetry, id = " + ix2.st + ", mRetryCount = " + ix2.lg + ", maxCount = " + ix2.l);
            return;
        }
        int errorCode = failedException.getErrorCode();
        if (!com.byazt.eox.re.dm(failedException) && !com.byazt.eox.re.lg(failedException) && (!downloadInfo.statusInPause() || !downloadInfo.isPauseReserveOnWifi())) {
            if (!st(ix2, errorCode)) {
                return;
            }
            com.byazt.vej.st.l("RetryScheduler", "allow error code, id = " + ix2.st + ", error code = " + errorCode);
        }
        ix2.m = z;
        synchronized (this.k) {
            try {
                if (!ix2.sl) {
                    ix2.sl = true;
                    this.mi++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int k = ix2.k();
        com.byazt.vej.st.l("RetryScheduler", "tryStartScheduleRetry: id = " + ix2.st + ", delayTimeMills = " + k + ", mWaitingRetryTasks = " + this.mi);
        if (!ix2.re) {
            if (z) {
                return;
            }
            this.l.removeMessages(downloadInfo.getId());
            this.l.sendEmptyMessageDelayed(downloadInfo.getId(), k);
            return;
        }
        if (i == 0) {
            ix2.l();
        }
        ix ixVar = lg;
        if (ixVar != null) {
            ixVar.st(downloadInfo, k, z, i);
        }
        if (this.eb) {
            ix2.st(System.currentTimeMillis());
            ix2.ix();
            ix2.st();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(int i, boolean z) {
        if (this.mi <= 0) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (this) {
            if (!z) {
                try {
                    if (currentTimeMillis - this.re < 10000) {
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.re = currentTimeMillis;
            com.byazt.vej.st.l("RetryScheduler", "scheduleAllTaskRetry, level = [" + i + "], force = [" + z + "]");
            if (z) {
                this.l.removeMessages(0);
            }
            Message obtain = Message.obtain();
            obtain.what = 0;
            obtain.arg1 = i;
            obtain.arg2 = z ? 1 : 0;
            this.l.sendMessageDelayed(obtain, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        }
    }

    public void st(final int i) {
        com.byazt.juy.l.sl().execute(new Runnable() { // from class: com.byazt.stf.f.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    f fVar = f.this;
                    fVar.st(i, fVar.mi(), true);
                } catch (Exception e) {
                    com.byazt.hd.ax.st(e);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(int i, int i2, boolean z) {
        com.byazt.juy.f reserveWifiStatusListener;
        boolean z2;
        Context context = this.ix;
        if (context == null) {
            return;
        }
        synchronized (this.k) {
            try {
                st stVar = this.k.get(i);
                if (stVar == null) {
                    return;
                }
                boolean z3 = true;
                if (stVar.sl) {
                    stVar.sl = false;
                    int i3 = this.mi - 1;
                    this.mi = i3;
                    if (i3 < 0) {
                        this.mi = 0;
                    }
                }
                com.byazt.vej.st.l("RetryScheduler", "doSchedulerRetryInSubThread: downloadId = " + i + ", retryCount = " + stVar.lg + ", mWaitingRetryTasksCount = " + this.mi);
                DownloadInfo downloadInfo = Downloader.getInstance(context).getDownloadInfo(i);
                if (downloadInfo == null) {
                    l(i);
                    return;
                }
                com.byazt.vej.st.eb("RetryScheduler", "doSchedulerRetryInSubThread，id:".concat(String.valueOf(i)));
                int realStatus = downloadInfo.getRealStatus();
                if (realStatus != -3 && realStatus != -4) {
                    if (realStatus == -5 || (realStatus == -2 && downloadInfo.isPauseReserveOnWifi())) {
                        if (realStatus == -2 && (reserveWifiStatusListener = Downloader.getInstance(com.byazt.juy.l.zw()).getReserveWifiStatusListener()) != null) {
                            reserveWifiStatusListener.st(downloadInfo, 4, 3);
                        }
                        com.byazt.juy.sl x = com.byazt.juy.l.x();
                        if (x != null) {
                            x.st(Collections.singletonList(downloadInfo), 3);
                        }
                        l(i);
                        return;
                    }
                    if (realStatus != -1) {
                        return;
                    }
                    if (i2 != 0) {
                        z2 = true;
                    } else if (!stVar.re) {
                        return;
                    } else {
                        z2 = false;
                    }
                    BaseException failedException = downloadInfo.getFailedException();
                    if (z2 && com.byazt.eox.re.dm(failedException)) {
                        z2 = st(downloadInfo, failedException);
                    }
                    stVar.ix();
                    if (z2) {
                        com.byazt.vej.st.l("RetryScheduler", "doSchedulerRetry: restart task, ****** id = " + stVar.st);
                        stVar.st(System.currentTimeMillis());
                        if (z) {
                            stVar.st();
                        }
                        downloadInfo.setRetryScheduleCount(stVar.lg);
                        if (downloadInfo.getStatus() == -1) {
                            Downloader.getInstance(context).restart(downloadInfo.getId());
                            return;
                        }
                        return;
                    }
                    if (z) {
                        stVar.st();
                    }
                    if (!downloadInfo.isOnlyWifi() && !downloadInfo.isPauseReserveOnWifi()) {
                        z3 = false;
                    }
                    st(downloadInfo, z3, i2);
                    return;
                }
                l(i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean st(st stVar, int i) {
        int[] iArr = stVar.mi;
        if (iArr != null && iArr.length != 0) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
        }
        return false;
    }

    private int[] st(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String[] split = str.split(",");
            if (split.length <= 0) {
                return null;
            }
            int[] iArr = new int[split.length];
            for (int i = 0; i < split.length; i++) {
                iArr[i] = Integer.parseInt(split[i]);
            }
            return iArr;
        } catch (Throwable unused) {
            return null;
        }
    }

    private boolean st(DownloadInfo downloadInfo, BaseException baseException) {
        long j;
        long totalBytes;
        try {
            j = com.byazt.eox.re.k(downloadInfo.getTempPath());
        } catch (BaseException e) {
            com.byazt.hd.ax.st(e);
            j = 0;
        }
        if (baseException instanceof com.byazt.leu.k) {
            totalBytes = ((com.byazt.leu.k) baseException).ix();
        } else {
            totalBytes = downloadInfo.getTotalBytes() - downloadInfo.getCurBytes();
        }
        if (j < totalBytes) {
            com.byazt.ytr.st st2 = com.byazt.ytr.st.st(downloadInfo.getId());
            if (st2.st("space_fill_part_download", 0) == 1) {
                if (j > 0) {
                    int st3 = st2.st("space_fill_min_keep_mb", 100);
                    if (st3 > 0) {
                        long j2 = j - (st3 * 1048576);
                        com.byazt.vej.st.l("RetryScheduler", "retry schedule: available = " + com.byazt.eox.re.st(j) + "MB, minKeep = " + st3 + "MB, canDownload = " + com.byazt.eox.re.st(j2) + "MB");
                        if (j2 <= 0) {
                            com.byazt.vej.st.k("RetryScheduler", "doSchedulerRetryInSubThread: canDownload <= 0 , canRetry = false !!!!");
                            return false;
                        }
                    }
                } else if (st2.st("download_when_space_negative", 0) != 1) {
                }
            }
            return false;
        }
        return true;
    }
}
