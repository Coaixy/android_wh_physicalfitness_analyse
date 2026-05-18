package com.byazt.mk;

import android.content.SharedPreferences;
import android.util.SparseArray;
import com.byazt.cvx.t;
import com.byazt.hd.ax;
import com.byazt.juy.Downloader;
import com.byazt.yon.DownloadInfo;
import com.byazt.yyx.sl;
import com.tencent.smtt.sdk.TbsListener;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 58, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public ExecutorService ix;
    public ExecutorService k;
    public ScheduledExecutorService l;
    public ExecutorService st;

    @com.byazt.od.st(st = {0, 1, 58, 163})
    public static class st {
        public static eb st = new eb();
    }

    public static eb st() {
        return st.st;
    }

    public ExecutorService eb() {
        if (this.k == null) {
            synchronized (eb.class) {
                try {
                    if (this.k == null) {
                        this.k = new com.byazt.yo.k(5, Integer.MAX_VALUE, 30L, TimeUnit.SECONDS, new SynchronousQueue(), new com.byazt.zrc.st(m.class.getName() + "-InstallFinishCheckCPUThreadPool"));
                    }
                } finally {
                }
            }
        }
        return this.k;
    }

    public void ix(Runnable runnable) {
        ix(runnable, false);
    }

    public ScheduledExecutorService k() {
        if (this.l == null) {
            synchronized (eb.class) {
                try {
                    if (this.l == null) {
                        this.l = new com.byazt.yo.eb(0, new com.byazt.zrc.st(m.class.getName() + "-ScheduledThreadPool"));
                    }
                } finally {
                }
            }
        }
        return this.l;
    }

    public void l(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        eb().execute(runnable);
    }

    public void re() {
        st(new Runnable() { // from class: com.byazt.mk.eb.1
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.juy.m c;
                synchronized (eb.class) {
                    try {
                        String[] strArr = {"sp_ad_download_event", "sp_download_finish_cache", "sp_delay_operation_info", "sp_ttdownloader_md5", "sp_name_installed_app", "misc_config", "sp_ad_install_back_dialog", "sp_ttdownloader_clean", "sp_order_download", "sp_a_b_c", "sp_ah_config", "sp_download_info", "sp_appdownloader"};
                        for (int i = 0; i < 13; i++) {
                            SharedPreferences st2 = com.byazt.zx.k.st(sl.getContext(), strArr[i], 0);
                            if (st2 != null) {
                                st2.edit().clear().apply();
                            }
                        }
                        c = com.byazt.juy.l.c();
                    } catch (Throwable unused) {
                    }
                    if (c instanceof com.byazt.stf.k) {
                        SparseArray<DownloadInfo> st3 = ((com.byazt.stf.k) c).st().st();
                        for (int size = st3.size() - 1; size >= 0; size--) {
                            DownloadInfo downloadInfo = st3.get(st3.keyAt(size));
                            if (downloadInfo != null) {
                                Downloader.getInstance(sl.getContext()).clearDownloadData(downloadInfo.getId());
                            }
                        }
                    }
                }
            }
        });
    }

    private eb() {
    }

    public void ix(Runnable runnable, boolean z) {
        if (runnable == null) {
            return;
        }
        if (!z || t.ix()) {
            l().execute(runnable);
        } else {
            runnable.run();
        }
    }

    public ExecutorService l() {
        if (this.ix == null) {
            synchronized (eb.class) {
                try {
                    if (this.ix == null) {
                        this.ix = new com.byazt.yo.k(0, Integer.MAX_VALUE, 30L, TimeUnit.SECONDS, new SynchronousQueue(), new com.byazt.zrc.st(m.class.getName() + "-IOThreadPool"));
                    }
                } finally {
                }
            }
        }
        return this.ix;
    }

    public void st(Runnable runnable) {
        st(runnable, false);
    }

    public void st(Runnable runnable, boolean z) {
        if (runnable == null) {
            return;
        }
        if (z && !t.ix()) {
            runnable.run();
        } else {
            ix().execute(runnable);
        }
    }

    public ExecutorService ix() {
        if (this.st == null) {
            synchronized (eb.class) {
                try {
                    if (this.st == null) {
                        this.st = new com.byazt.yo.k(0, Integer.MAX_VALUE, 30L, TimeUnit.SECONDS, new SynchronousQueue(), new com.byazt.zrc.st(m.class.getName() + "-CPUThreadPool"));
                    }
                } finally {
                }
            }
        }
        return this.st;
    }

    public void st(Runnable runnable, long j) {
        try {
            k().schedule(runnable, j, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            ax.st(th);
        }
    }
}
