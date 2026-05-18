package com.byazt.nmb;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import com.byazt.hd.ax;
import com.byazt.juy.Downloader;
import com.byazt.juy.l;
import com.byazt.juy.m;
import com.byazt.yon.DownloadInfo;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@com.byazt.od.st(st = {0, 1, 390, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static final Object eb = new Object();
    public static volatile ix l;
    public final long st = 1000;
    public final Map<Integer, Long> ix = new HashMap();
    public final Set<String> k = new HashSet();
    public final SparseArray<st> re = new SparseArray<>();

    private ix() {
    }

    public static boolean ix(int i) {
        return i == 1 || i == 3;
    }

    public static boolean l(DownloadInfo downloadInfo) {
        return downloadInfo.isDownloadOverStatus() && ix(downloadInfo.getNotificationVisibility());
    }

    public static ix st() {
        if (l == null) {
            synchronized (ix.class) {
                try {
                    if (l == null) {
                        l = new ix();
                    }
                } finally {
                }
            }
        }
        return l;
    }

    public st eb(int i) {
        st stVar;
        if (i == 0) {
            return null;
        }
        synchronized (this.re) {
            stVar = this.re.get(i);
        }
        return stVar;
    }

    public st k(int i) {
        st stVar;
        if (i == 0) {
            return null;
        }
        synchronized (this.re) {
            try {
                stVar = this.re.get(i);
                if (stVar != null) {
                    this.re.remove(i);
                    com.byazt.vej.st.st("removeNotificationId ".concat(String.valueOf(i)));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return stVar;
    }

    public void re(int i) {
        k(i);
        if (i != 0) {
            st().l(i);
        }
    }

    public void ix(DownloadInfo downloadInfo) {
        if (l(downloadInfo)) {
            re(downloadInfo.getId());
        }
    }

    public void l(int i) {
        Context zw = l.zw();
        if (zw == null || i == 0) {
            return;
        }
        Intent intent = new Intent(zw, (Class<?>) DownloadNotificationService.class);
        try {
            intent.setAction("android.ss.intent.action.DOWNLOAD_NOTIFICATION_CANCEL");
            intent.putExtra("DOWNLOAD_NOTIFICATION_BUNDLE_EXTRA_ID", i);
            if (com.byazt.ytr.st.l().ix("enable_target_34") > 0) {
                com.byazt.uw.st.st().st(intent);
            } else {
                zw.startService(intent);
            }
        } catch (Throwable th) {
            ax.st(th);
            if (com.byazt.ytr.st.l().ix("enable_target_34") > 0) {
                com.byazt.uw.st.st().st(intent);
            }
        }
    }

    public SparseArray<st> ix() {
        SparseArray<st> sparseArray;
        synchronized (this.re) {
            sparseArray = this.re;
        }
        return sparseArray;
    }

    public void st(int i) {
        DownloadInfo downloadInfo = Downloader.getInstance(l.zw()).getDownloadInfo(i);
        if (downloadInfo == null) {
            return;
        }
        st(downloadInfo);
        ix(downloadInfo);
    }

    public void st(DownloadInfo downloadInfo) {
        m c = l.c();
        if (c != null && downloadInfo.isDownloadOverStatus()) {
            downloadInfo.setNotificationVisibility(3);
            try {
                c.st(downloadInfo);
            } catch (SQLiteException e) {
                ax.st(e);
            }
        }
    }

    public void st(int i, int i2, Notification notification) {
        Context zw = l.zw();
        if (zw == null || i == 0 || notification == null) {
            return;
        }
        if (i2 == 4) {
            synchronized (this.ix) {
                try {
                    Long l2 = this.ix.get(Integer.valueOf(i));
                    long currentTimeMillis = System.currentTimeMillis();
                    if (l2 != null && Math.abs(currentTimeMillis - l2.longValue()) < 1000) {
                        return;
                    } else {
                        this.ix.put(Integer.valueOf(i), Long.valueOf(currentTimeMillis));
                    }
                } finally {
                }
            }
        }
        Intent intent = new Intent(zw, (Class<?>) DownloadNotificationService.class);
        try {
            intent.setAction("android.ss.intent.action.DOWNLOAD_NOTIFICATION_NOTIFY");
            intent.putExtra("DOWNLOAD_NOTIFICATION_EXTRA_STATUS", i2);
            intent.putExtra("DOWNLOAD_NOTIFICATION_BUNDLE_EXTRA_ID", i);
            intent.putExtra("DOWNLOAD_NOTIFICATION_BUNDLE_EXTRA", notification);
            if (com.byazt.ytr.st.l().ix("enable_target_34") > 0) {
                com.byazt.uw.st.st().st(intent);
            } else {
                zw.startService(intent);
            }
        } catch (Throwable th) {
            ax.st(th);
            if (com.byazt.ytr.st.l().ix("enable_target_34") > 0) {
                com.byazt.uw.st.st().st(intent);
            }
        }
    }

    public void st(st stVar) {
        if (stVar == null) {
            return;
        }
        synchronized (this.re) {
            this.re.put(stVar.st(), stVar);
        }
    }
}
