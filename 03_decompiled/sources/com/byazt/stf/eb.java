package com.byazt.stf;

import com.byazt.oqj.DownloadStatus;
import com.byazt.yon.DownloadInfo;
import com.byazt.yon.DownloadTask;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;

@com.byazt.od.st(st = {0, 1, 314, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb extends st {
    public static com.byazt.zrc.k ix;

    public eb() {
        ix = new com.byazt.zrc.k();
    }

    public static Runnable eb(List<Future> list) {
        BlockingQueue<Runnable> queue;
        Runnable runnable;
        if (list != null && !list.isEmpty()) {
            try {
                ExecutorService iy = com.byazt.juy.l.iy();
                if ((iy instanceof ThreadPoolExecutor) && (queue = ((ThreadPoolExecutor) iy).getQueue()) != null && !queue.isEmpty()) {
                    Iterator<Future> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            runnable = null;
                            break;
                        }
                        Future next = it.next();
                        if ((next instanceof Runnable) && queue.remove(next)) {
                            runnable = (Runnable) next;
                            break;
                        }
                    }
                    if (runnable != null) {
                        list.remove(runnable);
                        return runnable;
                    }
                }
            } catch (Throwable th) {
                com.byazt.vej.st.k("DefaultDownloadEngine", "getUnstartedTask() error: " + th.toString());
            }
        }
        return null;
    }

    public static List<Future> k(List<Runnable> list) {
        ExecutorService iy = com.byazt.juy.l.iy();
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<Runnable> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(iy.submit(it.next()));
        }
        return arrayList;
    }

    public static void l(List<Callable<Object>> list) throws InterruptedException {
        ExecutorService iy = com.byazt.juy.l.iy();
        if (iy != null) {
            iy.invokeAll(list);
        }
    }

    @Override // com.byazt.stf.st
    public void ix(int i) {
        com.byazt.zrc.k kVar = ix;
        if (kVar == null) {
            return;
        }
        kVar.l(i);
    }

    @Override // com.byazt.stf.st
    public boolean st(int i) {
        DownloadInfo k;
        com.byazt.zrc.k kVar = ix;
        if (kVar == null || !kVar.st(i) || (k = k(i)) == null) {
            return false;
        }
        if (DownloadStatus.isDownloading(k.getStatus())) {
            return true;
        }
        ix(i);
        return false;
    }

    @Override // com.byazt.stf.st
    public com.byazt.zrc.l l(int i) {
        com.byazt.zrc.k kVar = ix;
        if (kVar == null) {
            return null;
        }
        return kVar.ix(i);
    }

    @Override // com.byazt.stf.st
    public void st(com.byazt.zrc.l lVar) {
        com.byazt.zrc.k kVar = ix;
        if (kVar == null) {
            return;
        }
        kVar.ix(lVar);
    }

    @Override // com.byazt.stf.st
    public void st(int i, DownloadTask downloadTask) {
        if (downloadTask == null) {
            return;
        }
        com.byazt.vej.st.ix("DownloadTask", "start doDownload for task : ".concat(String.valueOf(i)));
        ix.st(new com.byazt.zrc.l(downloadTask, this.st));
    }

    @Override // com.byazt.stf.st
    public List<Integer> st() {
        return ix.st();
    }

    @Override // com.byazt.stf.st
    public void st(int i, long j) {
        com.byazt.zrc.k kVar = ix;
        if (kVar == null) {
            return;
        }
        kVar.st(i, j);
    }
}
