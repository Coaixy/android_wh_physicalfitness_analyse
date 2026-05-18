package com.byazt.nmb;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.eox.re;
import com.byazt.hd.ax;
import com.byazt.juy.Downloader;
import com.byazt.juy.l;
import com.byazt.oqj.eb;
import com.byazt.yon.DownloadInfo;
import com.byazt.zrc.mi;
import com.igexin.sdk.PushConsts;
import com.kuaishou.weapon.p0.g;
import com.tencent.smtt.utils.TbsLog;
import com.umeng.socialize.common.SocializeConstants;
import java.util.ArrayList;

@com.byazt.od.st(st = {0, 1, 390, TbsLog.TBSLOG_CODE_SDK_LOAD_ERROR})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DownloadNotificationService extends Service {
    public static boolean dm = false;
    public static boolean eb = false;
    public static int ix = -1;
    public static boolean k = true;
    public static int l = -1;
    public static long lg = 900;
    public static volatile long mi = 0;
    public static volatile long re = 0;
    public static final String st = "DownloadNotificationService";
    public mi m;
    public final SparseArray<Notification> v = new SparseArray<>(2);

    @com.byazt.od.st(st = {0, 1, 390, 1997})
    /* renamed from: com.byazt.nmb.DownloadNotificationService$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public final /* synthetic */ String ix;
        public final /* synthetic */ Intent st;

        public AnonymousClass1(Intent intent, String str) {
            this.st = intent;
            this.ix = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            ConnectivityManager connectivityManager;
            NetworkInfo activeNetworkInfo;
            final NotificationManager notificationManager = (NotificationManager) DownloadNotificationService.this.getSystemService("notification");
            final int intExtra = this.st.getIntExtra("DOWNLOAD_NOTIFICATION_BUNDLE_EXTRA_ID", 0);
            if (!this.ix.equals("android.ss.intent.action.DOWNLOAD_NOTIFICATION_NOTIFY")) {
                if (this.ix.equals("android.ss.intent.action.DOWNLOAD_NOTIFICATION_CANCEL")) {
                    if (intExtra != 0) {
                        DownloadNotificationService.this.ix(notificationManager, intExtra);
                        return;
                    }
                    return;
                }
                if (!this.ix.equals(PushConsts.ACTION_BROADCAST_NETWORK_CHANGE)) {
                    if (this.ix.equals("android.intent.action.MEDIA_UNMOUNTED") || this.ix.equals("android.intent.action.MEDIA_REMOVED") || this.ix.equals("android.intent.action.MEDIA_BAD_REMOVAL") || this.ix.equals("android.intent.action.MEDIA_EJECT")) {
                        try {
                            Downloader.getInstance(DownloadNotificationService.this).pauseAll();
                            return;
                        } catch (Exception e) {
                            ax.st(e);
                            return;
                        }
                    }
                    return;
                }
                try {
                    if (re.st((Context) DownloadNotificationService.this, g.b) && (connectivityManager = (ConnectivityManager) DownloadNotificationService.this.getApplicationContext().getSystemService("connectivity")) != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected()) {
                        ArrayList arrayList = new ArrayList();
                        if (!TextUtils.isEmpty(eb.st)) {
                            arrayList.add(eb.st);
                        }
                        arrayList.add("mime_type_plg");
                        Context applicationContext = DownloadNotificationService.this.getApplicationContext();
                        if (applicationContext != null) {
                            Downloader.getInstance(applicationContext).restartAllFailedDownloadTasks(arrayList);
                            Downloader.getInstance(applicationContext).restartAllPauseReserveOnWifiDownloadTasks(arrayList);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ax.st(e2);
                    return;
                }
            }
            final Notification notification = (Notification) this.st.getParcelableExtra("DOWNLOAD_NOTIFICATION_BUNDLE_EXTRA");
            int intExtra2 = this.st.getIntExtra("DOWNLOAD_NOTIFICATION_EXTRA_STATUS", 0);
            if (intExtra == 0 || notification == null || notificationManager == null) {
                return;
            }
            if (intExtra2 != 4) {
                if (intExtra2 != -2 && intExtra2 != -3) {
                    if (DownloadNotificationService.dm) {
                        DownloadNotificationService.this.st(notificationManager, intExtra, notification);
                        return;
                    } else {
                        DownloadNotificationService.this.ix(notificationManager, intExtra, notification);
                        return;
                    }
                }
                if (DownloadNotificationService.dm) {
                    DownloadNotificationService.this.st(notificationManager, intExtra, notification);
                    return;
                } else {
                    if (DownloadNotificationService.this.m != null) {
                        DownloadNotificationService.this.m.st(new Runnable() { // from class: com.byazt.nmb.DownloadNotificationService.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                DownloadNotificationService.this.ix(notificationManager, intExtra, notification);
                            }
                        }, intExtra2 == -2 ? 50L : 200L);
                        return;
                    }
                    return;
                }
            }
            if (Downloader.getInstance(l.zw()).isDownloading(intExtra)) {
                DownloadInfo downloadInfo = Downloader.getInstance(l.zw()).getDownloadInfo(intExtra);
                if (!DownloadNotificationService.dm) {
                    if (downloadInfo == null || !downloadInfo.canNotifyProgress()) {
                        return;
                    }
                    DownloadNotificationService.this.ix(notificationManager, intExtra, notification);
                    downloadInfo.setLastNotifyProgressTime();
                    return;
                }
                if (downloadInfo == null || !downloadInfo.canNotifyProgress() || System.currentTimeMillis() - DownloadNotificationService.mi <= DownloadNotificationService.lg) {
                    return;
                }
                DownloadNotificationService.this.ix(notificationManager, intExtra, notification);
                downloadInfo.setLastNotifyProgressTime();
            }
        }
    }

    @com.byazt.od.st(st = {0, 1, 390, SocializeConstants.SERVER_RETURN_PARAMS_ILLEGAL})
    /* renamed from: com.byazt.nmb.DownloadNotificationService$2, reason: invalid class name */
    public class AnonymousClass2 implements Runnable {
        public final /* synthetic */ int ix;
        public final /* synthetic */ NotificationManager st;

        public AnonymousClass2(NotificationManager notificationManager, int i) {
            this.st = notificationManager;
            this.ix = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            DownloadNotificationService.this.st(this.st, this.ix);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native void ix(NotificationManager notificationManager, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public native void ix(NotificationManager notificationManager, int i, Notification notification);

    private native void k();

    /* JADX INFO: Access modifiers changed from: private */
    public native void st(NotificationManager notificationManager, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public native void st(NotificationManager notificationManager, int i, Notification notification);

    private native void st(Intent intent);

    private native boolean st(int i, Notification notification);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public native void onCreate();

    @Override // android.app.Service
    public native void onDestroy();

    @Override // android.app.Service
    public native int onStartCommand(Intent intent, int i, int i2);
}
