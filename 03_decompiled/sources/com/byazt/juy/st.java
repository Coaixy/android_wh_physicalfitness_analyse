package com.byazt.juy;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.SparseArray;
import com.byazt.yon.DownloadTask;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 40, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st implements ek {
    public static final String eb = "st";
    public volatile boolean l;
    public WeakReference<Service> re;
    public final SparseArray<List<DownloadTask>> st = new SparseArray<>();
    public volatile boolean ix = false;
    public volatile boolean k = false;
    public Handler mi = new Handler(Looper.getMainLooper());
    public Runnable dm = new Runnable() { // from class: com.byazt.juy.st.1
        @Override // java.lang.Runnable
        public void run() {
            if (com.byazt.vej.st.st()) {
                com.byazt.vej.st.ix(st.eb, "tryDownload: 2 try");
            }
            if (st.this.ix) {
                return;
            }
            if (com.byazt.vej.st.st()) {
                com.byazt.vej.st.ix(st.eb, "tryDownload: 2 error");
            }
            st.this.startService(l.zw(), null);
        }
    };

    public void eb() {
        SparseArray<List<DownloadTask>> clone;
        synchronized (this.st) {
            com.byazt.vej.st.ix(eb, "resumePendingTask pendingTasks.size:" + this.st.size());
            clone = this.st.clone();
            this.st.clear();
        }
        com.byazt.stf.st ab = l.ab();
        if (ab != null) {
            for (int i = 0; i < clone.size(); i++) {
                List<DownloadTask> list = clone.get(clone.keyAt(i));
                if (list != null) {
                    for (DownloadTask downloadTask : list) {
                        com.byazt.vej.st.ix(eb, "resumePendingTask key:" + downloadTask.getDownloadId());
                        ab.st(downloadTask);
                    }
                }
            }
        }
    }

    @Override // com.byazt.juy.ek
    public boolean ix() {
        com.byazt.vej.st.l(eb, "isServiceForeground = " + this.l);
        return this.l;
    }

    @Override // com.byazt.juy.ek
    public void k() {
        this.ix = false;
    }

    @Override // com.byazt.juy.ek
    public void l() {
    }

    @Override // com.byazt.juy.ek
    public void st(Intent intent, int i, int i2) {
    }

    public void startService(Context context, ServiceConnection serviceConnection) {
    }

    public void stopService(Context context, ServiceConnection serviceConnection) {
    }

    @Override // com.byazt.juy.ek
    public void l(DownloadTask downloadTask) {
    }

    @Override // com.byazt.juy.ek
    public void st(ax axVar) {
    }

    @Override // com.byazt.juy.ek
    public void startService() {
        if (this.ix) {
            return;
        }
        if (com.byazt.vej.st.st()) {
            com.byazt.vej.st.ix(eb, "startService");
        }
        startService(l.zw(), null);
    }

    @Override // com.byazt.juy.ek
    public void ix(DownloadTask downloadTask) {
        if (downloadTask == null) {
            return;
        }
        if (!this.ix) {
            if (com.byazt.vej.st.st()) {
                com.byazt.vej.st.ix(eb, "tryDownload but service is not alive");
            }
            if (com.byazt.eox.st.st(262144)) {
                st(downloadTask);
                if (!this.k) {
                    if (com.byazt.vej.st.st()) {
                        com.byazt.vej.st.ix(eb, "tryDownload: 1");
                    }
                    startService(l.zw(), null);
                    this.k = true;
                    return;
                }
                this.mi.removeCallbacks(this.dm);
                this.mi.postDelayed(this.dm, 10L);
                return;
            }
            st(downloadTask);
            startService(l.zw(), null);
            return;
        }
        String str = eb;
        com.byazt.vej.st.ix(str, "tryDownload when isServiceAlive");
        eb();
        com.byazt.stf.st ab = l.ab();
        if (ab != null) {
            com.byazt.vej.st.ix(str, "tryDownload current task: " + downloadTask.getDownloadId());
            ab.st(downloadTask);
        }
    }

    @Override // com.byazt.juy.ek
    public void st(WeakReference weakReference) {
        this.re = weakReference;
    }

    @Override // com.byazt.juy.ek
    public boolean st() {
        return this.ix;
    }

    @Override // com.byazt.juy.ek
    public IBinder st(Intent intent) {
        com.byazt.vej.st.ix(eb, "onBind Abs");
        return new Binder();
    }

    @Override // com.byazt.juy.ek
    public void st(int i, Notification notification) {
        WeakReference<Service> weakReference = this.re;
        if (weakReference != null && weakReference.get() != null) {
            com.byazt.vej.st.l(eb, "startForeground  id = " + i + ", service = " + this.re.get() + ",  isServiceAlive = " + this.ix);
            try {
                this.re.get().startForeground(i, notification);
                this.l = true;
                return;
            } catch (Exception e) {
                com.byazt.hd.ax.st(e);
                return;
            }
        }
        com.byazt.vej.st.k(eb, "startForeground: downloadService is null, do nothing!");
    }

    @Override // com.byazt.juy.ek
    public void st(boolean z) {
        WeakReference<Service> weakReference = this.re;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        com.byazt.vej.st.l(eb, "stopForeground  service = " + this.re.get() + ",  isServiceAlive = " + this.ix);
        try {
            this.l = false;
            this.re.get().stopForeground(z);
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
    }

    public void st(DownloadTask downloadTask) {
        if (downloadTask == null) {
            return;
        }
        int downloadId = downloadTask.getDownloadId();
        synchronized (this.st) {
            try {
                String str = eb;
                com.byazt.vej.st.ix(str, "pendDownloadTask pendingTasks.size:" + this.st.size() + " downloadId:" + downloadId);
                List<DownloadTask> list = this.st.get(downloadId);
                if (list == null) {
                    list = new ArrayList<>();
                    this.st.put(downloadId, list);
                }
                com.byazt.vej.st.ix(str, "before pendDownloadTask taskArray.size:" + list.size());
                list.add(downloadTask);
                com.byazt.vej.st.ix(str, "after pendDownloadTask pendingTasks.size:" + this.st.size());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.byazt.juy.ek
    public void st(int i) {
        com.byazt.vej.st.st(i);
    }
}
