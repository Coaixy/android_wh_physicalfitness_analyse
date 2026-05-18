package com.kwad.framework.filedownloader.services;

import android.util.SparseArray;
import com.kwad.framework.filedownloader.download.DownloadLaunchRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class h {
    private ThreadPoolExecutor aCD;
    private int aCF;
    private SparseArray<DownloadLaunchRunnable> aCC = new SparseArray<>();
    private final String aCE = "Network";
    private int aCG = 0;

    public h(int i) {
        this.aCD = com.kwad.framework.filedownloader.f.b.v(i, "Network");
        this.aCF = i;
    }

    private synchronized void Dq() {
        try {
            SparseArray<DownloadLaunchRunnable> sparseArray = new SparseArray<>();
            int size = this.aCC.size();
            for (int i = 0; i < size; i++) {
                int keyAt = this.aCC.keyAt(i);
                DownloadLaunchRunnable downloadLaunchRunnable = this.aCC.get(keyAt);
                if (downloadLaunchRunnable.isAlive()) {
                    sparseArray.put(keyAt, downloadLaunchRunnable);
                }
            }
            this.aCC = sparseArray;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized int Dr() {
        Dq();
        return this.aCC.size();
    }

    public final synchronized List<Integer> Ds() {
        ArrayList arrayList;
        Dq();
        arrayList = new ArrayList();
        for (int i = 0; i < this.aCC.size(); i++) {
            SparseArray<DownloadLaunchRunnable> sparseArray = this.aCC;
            arrayList.add(Integer.valueOf(sparseArray.get(sparseArray.keyAt(i)).getId()));
        }
        return arrayList;
    }

    public final void a(DownloadLaunchRunnable downloadLaunchRunnable) {
        downloadLaunchRunnable.Cj();
        synchronized (this) {
            this.aCC.put(downloadLaunchRunnable.getId(), downloadLaunchRunnable);
        }
        this.aCD.execute(downloadLaunchRunnable);
        int i = this.aCG;
        if (i < 600) {
            this.aCG = i + 1;
        } else {
            Dq();
            this.aCG = 0;
        }
    }

    public final synchronized boolean cF(int i) {
        if (Dr() > 0) {
            com.kwad.framework.filedownloader.f.d.d(this, "Can't change the max network thread count, because the  network thread pool isn't in IDLE, please try again after all running tasks are completed or invoking FileDownloader#pauseAll directly.", new Object[0]);
            return false;
        }
        int cT = com.kwad.framework.filedownloader.f.e.cT(i);
        if (com.kwad.framework.filedownloader.f.d.aCM) {
            com.kwad.framework.filedownloader.f.d.c(this, "change the max network thread count, from %d to %d", Integer.valueOf(this.aCF), Integer.valueOf(cT));
        }
        List<Runnable> shutdownNow = this.aCD.shutdownNow();
        this.aCD = com.kwad.framework.filedownloader.f.b.v(cT, "Network");
        if (shutdownNow.size() > 0) {
            com.kwad.framework.filedownloader.f.d.d(this, "recreate the network thread pool and discard %d tasks", Integer.valueOf(shutdownNow.size()));
        }
        this.aCF = cT;
        return true;
    }

    public final boolean cS(int i) {
        DownloadLaunchRunnable downloadLaunchRunnable = this.aCC.get(i);
        return downloadLaunchRunnable != null && downloadLaunchRunnable.isAlive();
    }

    public final void cancel(int i) {
        Dq();
        synchronized (this) {
            try {
                DownloadLaunchRunnable downloadLaunchRunnable = this.aCC.get(i);
                if (downloadLaunchRunnable != null) {
                    downloadLaunchRunnable.pause();
                    boolean remove = this.aCD.remove(downloadLaunchRunnable);
                    if (com.kwad.framework.filedownloader.f.d.aCM) {
                        com.kwad.framework.filedownloader.f.d.c(this, "successful cancel %d %B", Integer.valueOf(i), Boolean.valueOf(remove));
                    }
                }
                this.aCC.remove(i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int p(String str, int i) {
        if (str == null) {
            return 0;
        }
        int size = this.aCC.size();
        for (int i2 = 0; i2 < size; i2++) {
            DownloadLaunchRunnable valueAt = this.aCC.valueAt(i2);
            if (valueAt != null && valueAt.isAlive() && valueAt.getId() != i && str.equals(valueAt.Co())) {
                return valueAt.getId();
            }
        }
        return 0;
    }
}
