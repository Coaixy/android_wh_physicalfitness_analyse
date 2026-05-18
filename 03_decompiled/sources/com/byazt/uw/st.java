package com.byazt.uw;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.eox.re;
import com.byazt.hd.ax;
import com.byazt.juy.Downloader;
import com.byazt.juy.l;
import com.byazt.oqj.eb;
import com.byazt.yon.DownloadInfo;
import com.byazt.zrc.mi;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.igexin.sdk.PushConsts;
import com.kuaishou.weapon.p0.g;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, 802, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static volatile st mi;
    public volatile long ix;
    public volatile mi k;
    public volatile long st;
    public long l = 1000;
    public final SparseArray<Notification> eb = new SparseArray<>(2);
    public AtomicBoolean re = new AtomicBoolean(false);

    public void ix() {
        if (this.re.compareAndSet(false, true)) {
            this.k = new mi("DownloaderNotifyThread");
            this.k.st();
            long st = com.byazt.ytr.st.l().st("notification_time_window", 1000L);
            this.l = st;
            if (st < 0 || st > 1200) {
                this.l = 1000L;
            }
        }
    }

    public static st st() {
        if (mi == null) {
            synchronized (st.class) {
                try {
                    if (mi == null) {
                        mi = new st();
                    }
                } finally {
                }
            }
        }
        return mi;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(Intent intent) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        DownloadInfo downloadInfo;
        Context zw = l.zw();
        if (zw == null) {
            return;
        }
        String action = intent.getAction();
        NotificationManager notificationManager = (NotificationManager) zw.getSystemService("notification");
        int intExtra = intent.getIntExtra("DOWNLOAD_NOTIFICATION_BUNDLE_EXTRA_ID", 0);
        if ("android.ss.intent.action.DOWNLOAD_NOTIFICATION_NOTIFY".equals(action)) {
            Notification notification = (Notification) intent.getParcelableExtra("DOWNLOAD_NOTIFICATION_BUNDLE_EXTRA");
            int intExtra2 = intent.getIntExtra("DOWNLOAD_NOTIFICATION_EXTRA_STATUS", 0);
            if (intExtra == 0 || notification == null || notificationManager == null) {
                return;
            }
            if (intExtra2 != 4) {
                if (intExtra2 != -2 && intExtra2 != -3) {
                    st(notificationManager, intExtra, notification);
                    return;
                } else {
                    st(notificationManager, intExtra, notification);
                    return;
                }
            }
            if (Downloader.getInstance(l.zw()).isDownloading(intExtra) && (downloadInfo = Downloader.getInstance(l.zw()).getDownloadInfo(intExtra)) != null && downloadInfo.canNotifyProgress() && System.currentTimeMillis() - this.ix > this.l) {
                ix(notificationManager, intExtra, notification);
                downloadInfo.setLastNotifyProgressTime();
                return;
            }
            return;
        }
        if ("android.ss.intent.action.DOWNLOAD_NOTIFICATION_CANCEL".equals(action)) {
            if (intExtra != 0) {
                ix(notificationManager, intExtra);
                return;
            }
            return;
        }
        if (PushConsts.ACTION_BROADCAST_NETWORK_CHANGE.equals(action)) {
            try {
                if (re.st(zw, g.b) && (connectivityManager = (ConnectivityManager) zw.getSystemService("connectivity")) != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected()) {
                    ArrayList arrayList = new ArrayList();
                    if (!TextUtils.isEmpty(eb.st)) {
                        arrayList.add(eb.st);
                    }
                    arrayList.add("mime_type_plg");
                    Downloader.getInstance(zw).restartAllFailedDownloadTasks(arrayList);
                    Downloader.getInstance(zw).restartAllPauseReserveOnWifiDownloadTasks(arrayList);
                    return;
                }
                return;
            } catch (Exception e) {
                ax.st(e);
                return;
            }
        }
        if ("android.intent.action.MEDIA_UNMOUNTED".equals(action) || "android.intent.action.MEDIA_REMOVED".equals(action) || "android.intent.action.MEDIA_BAD_REMOVAL".equals(action) || "android.intent.action.MEDIA_EJECT".equals(action)) {
            try {
                Downloader.getInstance(l.zw()).pauseAll();
            } catch (Exception e2) {
                ax.st(e2);
            }
        }
    }

    public void st(final Intent intent) {
        if (intent == null || TextUtils.isEmpty(intent.getAction())) {
            return;
        }
        ix();
        if (this.k == null) {
            return;
        }
        this.k.st(new Runnable() { // from class: com.byazt.uw.st.1
            @Override // java.lang.Runnable
            public void run() {
                st.this.ix(intent);
            }
        });
    }

    private void st(final NotificationManager notificationManager, final int i, Notification notification) {
        synchronized (this.eb) {
            try {
                int indexOfKey = this.eb.indexOfKey(i);
                if (indexOfKey >= 0 && indexOfKey < this.eb.size()) {
                    this.eb.setValueAt(indexOfKey, notification);
                    return;
                }
                long currentTimeMillis = this.l - (System.currentTimeMillis() - this.st);
                if (currentTimeMillis <= 0) {
                    currentTimeMillis = 0;
                }
                if (currentTimeMillis > SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US) {
                    currentTimeMillis = 20000;
                }
                long currentTimeMillis2 = System.currentTimeMillis() + currentTimeMillis;
                this.ix = currentTimeMillis2;
                this.st = currentTimeMillis2;
                if (currentTimeMillis <= 0) {
                    ix(notificationManager, i, notification);
                } else if (this.k != null) {
                    synchronized (this.eb) {
                        this.eb.put(i, notification);
                    }
                    this.k.st(new Runnable() { // from class: com.byazt.uw.st.2
                        @Override // java.lang.Runnable
                        public void run() {
                            st.this.st(notificationManager, i);
                        }
                    }, currentTimeMillis);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(NotificationManager notificationManager, int i) {
        Notification notification;
        synchronized (this.eb) {
            notification = this.eb.get(i);
            this.eb.remove(i);
        }
        if (notification != null) {
            ix(notificationManager, i, notification);
        }
    }

    private void ix(NotificationManager notificationManager, int i, Notification notification) {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            if (this.st < currentTimeMillis) {
                this.st = currentTimeMillis;
            }
            notificationManager.notify(i, notification);
        } catch (Throwable unused) {
        }
    }

    private void ix(NotificationManager notificationManager, int i) {
        try {
            notificationManager.cancel(i);
        } catch (Throwable unused) {
        }
    }
}
