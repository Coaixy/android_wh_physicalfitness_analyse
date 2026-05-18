package com.byazt.zrc;

import android.util.SparseArray;
import com.byazt.hd.ax;
import com.byazt.leu.BaseException;
import com.byazt.yon.DownloadTask;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 52, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public static ExecutorService st = new com.byazt.yo.k(2, 2, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new st("Download_OP_Thread"));
    public int l = 0;
    public volatile SparseArray<l> ix = new SparseArray<>();

    private void ix() {
        try {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.ix.size(); i++) {
                int keyAt = this.ix.keyAt(i);
                if (!this.ix.get(keyAt).k()) {
                    arrayList.add(Integer.valueOf(keyAt));
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                try {
                    Integer num = (Integer) arrayList.get(i2);
                    if (num != null) {
                        this.ix.remove(num.intValue());
                    }
                } catch (Throwable th) {
                    ax.st(th);
                }
            }
        } catch (Throwable th2) {
            ax.st(th2);
        }
    }

    public static void st(Runnable runnable) {
        st.execute(runnable);
    }

    public void l(int i) {
        synchronized (k.class) {
            try {
                ix();
                l lVar = this.ix.get(i);
                if (lVar != null) {
                    lVar.st();
                    l(lVar);
                    this.ix.remove(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void st(l lVar) {
        lVar.re();
        synchronized (k.class) {
            try {
                int i = this.l;
                if (i >= 500) {
                    ix();
                    this.l = 0;
                } else {
                    this.l = i + 1;
                }
                this.ix.put(lVar.eb(), lVar);
            } finally {
            }
        }
        DownloadTask l = lVar.l();
        try {
            ExecutorService e = com.byazt.juy.l.e();
            if (l != null && l.getDownloadInfo() != null) {
                if ("mime_type_plg".equals(l.getDownloadInfo().getMimeType()) && com.byazt.ytr.st.l().st("divide_plugin", 1) == 1) {
                    l.getDownloadInfo().safePutToDBJsonData("executor_group", 3);
                }
                int executorGroup = l.getDownloadInfo().getExecutorGroup();
                if (executorGroup == 3) {
                    e = com.byazt.juy.l.ax();
                } else if (executorGroup == 4) {
                    e = com.byazt.juy.l.ek();
                }
            }
            if (e == null) {
                com.byazt.eid.st.st(l.getMonitorDepend(), l.getDownloadInfo(), new BaseException(1003, "execute failed cpu thread executor service is null"), l.getDownloadInfo() != null ? l.getDownloadInfo().getStatus() : 0);
            } else if (com.byazt.ytr.st.st(lVar.eb()).ix("pause_with_interrupt", false)) {
                lVar.st(e.submit(lVar));
            } else {
                e.execute(lVar);
            }
        } catch (Exception e2) {
            if (l != null) {
                com.byazt.eid.st.st(l.getMonitorDepend(), l.getDownloadInfo(), new BaseException(1003, com.byazt.eox.re.ix(e2, "DownloadThreadPoolExecute")), l.getDownloadInfo() != null ? l.getDownloadInfo().getStatus() : 0);
            }
            ax.st(e2);
        } catch (OutOfMemoryError e3) {
            if (l != null) {
                com.byazt.eid.st.st(l.getMonitorDepend(), l.getDownloadInfo(), new BaseException(1003, "execute OOM"), l.getDownloadInfo() != null ? l.getDownloadInfo().getStatus() : 0);
            }
            ax.st(e3);
        }
    }

    private void l(l lVar) {
        Future mi;
        if (lVar == null) {
            return;
        }
        try {
            ExecutorService e = com.byazt.juy.l.e();
            DownloadTask l = lVar.l();
            if (l != null && l.getDownloadInfo() != null) {
                int executorGroup = l.getDownloadInfo().getExecutorGroup();
                if (executorGroup == 3) {
                    e = com.byazt.juy.l.ax();
                } else if (executorGroup == 4) {
                    e = com.byazt.juy.l.ek();
                }
            }
            if (e == null || !(e instanceof ThreadPoolExecutor)) {
                return;
            }
            ((ThreadPoolExecutor) e).remove(lVar);
            if (!com.byazt.ytr.st.st(lVar.eb()).ix("pause_with_interrupt", false) || (mi = lVar.mi()) == null) {
                return;
            }
            mi.cancel(true);
        } catch (Exception e2) {
            ax.st(e2);
        }
    }

    public void ix(l lVar) {
        if (lVar == null) {
            return;
        }
        synchronized (k.class) {
            try {
                if (com.byazt.eox.st.st(524288)) {
                    int indexOfValue = this.ix.indexOfValue(lVar);
                    if (indexOfValue >= 0) {
                        this.ix.removeAt(indexOfValue);
                    }
                } else {
                    this.ix.remove(lVar.eb());
                }
            } finally {
            }
        }
    }

    public l ix(int i) {
        synchronized (k.class) {
            try {
                ix();
                l lVar = this.ix.get(i);
                if (lVar == null) {
                    return null;
                }
                lVar.ix();
                l(lVar);
                this.ix.remove(i);
                return lVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean st(int i) {
        synchronized (k.class) {
            try {
                boolean z = false;
                if (this.ix != null && this.ix.size() > 0) {
                    l lVar = this.ix.get(i);
                    if (lVar != null && lVar.k()) {
                        z = true;
                    }
                    return z;
                }
                return false;
            } finally {
            }
        }
    }

    public List<Integer> st() {
        ArrayList arrayList;
        synchronized (k.class) {
            try {
                ix();
                arrayList = new ArrayList();
                for (int i = 0; i < this.ix.size(); i++) {
                    l lVar = this.ix.get(this.ix.keyAt(i));
                    if (lVar != null) {
                        arrayList.add(Integer.valueOf(lVar.eb()));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public void st(int i, long j) {
        this.ix.get(i);
    }
}
