package com.kwad.sdk.core.download.b;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.RemoteViews;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.DownloadTask;
import com.kwad.sdk.api.push.KsNotificationCompat;
import com.kwad.sdk.core.download.DownloadParams;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.d;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.a.h;
import com.kwad.sdk.utils.av;
import com.kwad.sdk.utils.bc;
import com.kwad.sdk.utils.v;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a implements d {
    private static c aRy;
    private boolean aRA = false;
    private boolean aRB = false;
    private int aRC = 0;
    private static HashMap<String, WeakReference<Bitmap>> aRx = new HashMap<>();
    private static final Handler aRz = new HandlerC0787a();

    /* renamed from: com.kwad.sdk.core.download.b.a$a, reason: collision with other inner class name */
    public static class HandlerC0787a extends Handler {
        private final SparseArray<Long> aRD;

        public HandlerC0787a() {
            super(Looper.getMainLooper());
            this.aRD = new SparseArray<>();
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            boolean z = message.arg1 == 1;
            int i = message.arg2;
            boolean z2 = i == 1;
            boolean z3 = i == 2;
            Long l = this.aRD.get(message.what);
            NotificationManager notificationManager = (NotificationManager) com.kwad.sdk.c.Ex().getContext().getSystemService("notification");
            if (notificationManager == null) {
                return;
            }
            if (com.kwad.sdk.c.Ex().da(message.what) == null && !z3) {
                removeMessages(message.what);
                notificationManager.cancel(message.what);
            } else {
                if (!z && l != null && System.currentTimeMillis() - l.longValue() < 110) {
                    sendMessageDelayed(Message.obtain(message), (l.longValue() + 110) - System.currentTimeMillis());
                    return;
                }
                if (z2) {
                    notificationManager.cancel(message.what);
                }
                a.a(message.what, (Notification) message.obj);
                this.aRD.put(message.what, Long.valueOf(System.currentTimeMillis()));
            }
        }
    }

    public static class b {
        private static String aRE = "ksad_notification_default_icon";
        private String aRF;
        private String aRG;
        private String aRI;
        private String atV;
        private String name;
        private int progress;
        private File aRH = null;
        private boolean aRJ = false;

        private b() {
        }

        public static String Lz() {
            return aRE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b a(DownloadTask downloadTask, String str, String str2, boolean z, int i) {
            b bVar = new b();
            Object tag = downloadTask.getTag();
            if (tag instanceof DownloadParams) {
                DownloadParams downloadParams = (DownloadParams) tag;
                File cM = ((com.kwad.sdk.service.a.d) ServiceProvider.get(com.kwad.sdk.service.a.d.class)).cM(downloadParams.mAppIcon);
                if (cM != null && cM.exists()) {
                    bVar.aRH = cM;
                }
                bVar.name = downloadParams.mAppName;
            }
            bVar.aRJ = downloadTask.isPaused();
            bVar.atV = str;
            bVar.aRI = str2;
            bVar.aRG = a.M(downloadTask.getSmallFileTotalBytes());
            int a2 = v.a(downloadTask.getSmallFileSoFarBytes(), downloadTask.getSmallFileTotalBytes(), z, i);
            bVar.progress = a2;
            bVar.aRF = a.M((long) (downloadTask.getSmallFileTotalBytes() * ((a2 * 1.0d) / 100.0d))) + " / " + a.M(downloadTask.getSmallFileTotalBytes());
            return bVar;
        }

        public final String LA() {
            return this.aRF;
        }

        public final String LB() {
            return this.aRG;
        }

        public final String LC() {
            return this.atV;
        }

        public final File LD() {
            return this.aRH;
        }

        public final String LE() {
            return "正在下载 " + this.progress + "%";
        }

        public final String LF() {
            return this.aRI;
        }

        public final String getName() {
            String str = this.name;
            return str == null ? "" : str;
        }

        public final int getProgress() {
            return this.progress;
        }

        public final boolean isPaused() {
            return this.aRJ;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b a(DownloadParams downloadParams, String str, String str2) {
            File cM;
            b bVar = new b();
            bVar.name = downloadParams.mAppName;
            if (!TextUtils.isEmpty(downloadParams.mAppIcon) && (cM = ((com.kwad.sdk.service.a.d) ServiceProvider.get(com.kwad.sdk.service.a.d.class)).cM(downloadParams.mAppIcon)) != null && cM.exists()) {
                bVar.aRH = cM;
            }
            bVar.atV = str;
            bVar.aRG = a.M(downloadParams.mAppSize);
            bVar.aRI = str2;
            return bVar;
        }
    }

    public static class c extends BroadcastReceiver {
        private static void e(@NonNull Intent intent) {
            DownloadTask g = g(intent);
            if (g == null) {
                return;
            }
            com.kwad.sdk.c.Ex().dc(g.getId());
        }

        private static void f(@NonNull Intent intent) {
            DownloadTask g = g(intent);
            if (g == null) {
                return;
            }
            g.setNotificationRemoved(true);
        }

        @Nullable
        private static DownloadTask g(Intent intent) {
            int i = intent.getExtras().getInt("taskId", 0);
            if (i == 0) {
                return null;
            }
            return com.kwad.sdk.c.Ex().da(i);
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (intent == null || intent.getExtras() == null) {
                return;
            }
            String action = intent.getAction();
            if ("com.ksad.action.ACTION_NOTIFICATION_CLICK_CONTROL_BTN".equals(action)) {
                e(intent);
            } else if ("com.ksad.action.ACTION_NOTIFICATION_REMOVED".equals(action)) {
                f(intent);
            }
        }
    }

    private static Bitmap J(Context context, String str) {
        WeakReference<Bitmap> weakReference = aRx.get(str);
        Bitmap bitmap = weakReference != null ? weakReference.get() : null;
        if (bitmap != null && !bitmap.isRecycled()) {
            return bitmap;
        }
        Bitmap decodeResource = BitmapFactory.decodeResource(bc.dM(context), bc.aD(context, str));
        aRx.put(str, new WeakReference<>(decodeResource));
        return decodeResource;
    }

    private static void Ly() {
        if (aRy != null) {
            return;
        }
        aRy = new c();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.ksad.action.ACTION_NOTIFICATION_CLICK_CONTROL_BTN");
        intentFilter.addAction("com.ksad.action.ACTION_NOTIFICATION_REMOVED");
        if (Build.VERSION.SDK_INT >= 33) {
            ServiceProvider.TU().registerReceiver(aRy, intentFilter, 2);
        } else {
            ServiceProvider.TU().registerReceiver(aRy, intentFilter);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"DefaultLocale"})
    public static String M(long j) {
        return String.format("%.2fMB", Float.valueOf((j / 1000.0f) / 1000.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(int i, Notification notification) {
        Ly();
        NotificationManager notificationManager = (NotificationManager) ServiceProvider.TU().getSystemService("notification");
        try {
            NotificationChannel notificationChannel = new NotificationChannel("download_channel", "ksad", 3);
            notificationChannel.enableLights(false);
            notificationChannel.enableVibration(false);
            notificationChannel.setSound(null, null);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
            notificationManager.notify(i, notification);
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTrace(e);
        }
    }

    private static DownloadParams m(DownloadTask downloadTask) {
        if (downloadTask == null) {
            return null;
        }
        Object tag = downloadTask.getTag();
        DownloadParams downloadParams = tag instanceof DownloadParams ? (DownloadParams) tag : new DownloadParams();
        downloadParams.mAppSize = downloadTask.getSmallFileTotalBytes();
        downloadParams.mTaskId = downloadTask.getId();
        downloadParams.filePath = downloadTask.getTargetFilePath();
        return downloadParams;
    }

    private static Bitmap q(File file) {
        String absolutePath = file.getAbsolutePath();
        WeakReference<Bitmap> weakReference = aRx.get(absolutePath);
        Bitmap bitmap = weakReference != null ? weakReference.get() : null;
        if (bitmap != null && !bitmap.isRecycled()) {
            return bitmap;
        }
        Bitmap decodeFile = BitmapFactory.decodeFile(absolutePath);
        aRx.put(absolutePath, new WeakReference<>(decodeFile));
        return decodeFile;
    }

    @Override // com.kwad.sdk.d
    public final void cK(String str) {
        Context TU = ServiceProvider.TU();
        DownloadParams dQ = com.kwad.sdk.core.a.ID().dQ(str);
        com.kwad.sdk.core.a.ID().dR(str);
        if (TU == null || dQ == null) {
            return;
        }
        com.kwad.sdk.core.a.ID().dR(dQ.filePath);
        b a2 = b.a(dQ, "安装完成", "立刻打开");
        com.kwad.sdk.core.download.b.b bS = com.kwad.sdk.core.download.b.b.bS(TU);
        if (bS == null) {
            return;
        }
        a(TU, bS, a2);
        a(TU, bS.build(), false, false, av.d(TU, dQ.mPkgname, dQ.mTaskId), dQ.mTaskId, 1, 2);
    }

    @Override // com.kwad.sdk.d
    public final void dd(int i) {
        Context TU = ServiceProvider.TU();
        if (TU == null) {
            return;
        }
        ((NotificationManager) TU.getSystemService("notification")).cancel(i);
    }

    @Override // com.kwad.sdk.d
    public final void g(File file) {
        Context TU = ServiceProvider.TU();
        if (TU == null) {
            return;
        }
        DownloadParams dQ = com.kwad.sdk.core.a.ID().dQ(file.getAbsolutePath());
        com.kwad.sdk.core.a.ID().dR(file.getAbsolutePath());
        if (dQ == null) {
            return;
        }
        AdTemplate dS = com.kwad.sdk.core.a.ID().dS(dQ.mDownloadid);
        if (dS != null) {
            dS.installFrom = "recall";
        }
        b a2 = b.a(dQ, "下载完成", "立即安装");
        com.kwad.sdk.core.download.b.b bS = com.kwad.sdk.core.download.b.b.bS(TU);
        if (bS == null) {
            return;
        }
        a(TU, bS, a2);
        a(TU, bS.build(), false, false, av.a(TU, file, dQ.mTaskId, dQ.requestInstallPermission), dQ.mTaskId, 1, 2);
    }

    @Override // com.kwad.sdk.d
    public final void i(DownloadTask downloadTask) {
        Object tag = downloadTask.getTag();
        if (tag instanceof DownloadParams) {
            String str = ((DownloadParams) tag).mAppIcon;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            File cM = ((com.kwad.sdk.service.a.d) ServiceProvider.get(com.kwad.sdk.service.a.d.class)).cM(str);
            if (cM == null || !cM.exists()) {
                ((com.kwad.sdk.service.a.d) ServiceProvider.get(com.kwad.sdk.service.a.d.class)).a(true, str, "", "");
            }
        }
    }

    @Override // com.kwad.sdk.d
    public final void j(DownloadTask downloadTask) {
        Context TU = ServiceProvider.TU();
        if (TU == null || downloadTask.isNotificationRemoved()) {
            return;
        }
        String str = (downloadTask.getSmallFileSoFarBytes() <= 0 || downloadTask.getSmallFileTotalBytes() <= 0) ? "准备下载" : "正在下载";
        if (!this.aRA) {
            this.aRA = true;
            this.aRB = ((h) ServiceProvider.get(h.class)).Gh();
            this.aRC = ((h) ServiceProvider.get(h.class)).Gi();
        }
        com.kwad.sdk.core.d.c.d("AdDownloadNotificationPerformer", "DownloadProgressTransformUtil in notifyDownloadError");
        b a2 = b.a(downloadTask, str, null, this.aRB, this.aRC);
        com.kwad.sdk.core.download.b.c a3 = com.kwad.sdk.core.download.b.c.a(TU, downloadTask.getId(), downloadTask.downloadEnablePause);
        if (a3 == null) {
            return;
        }
        a(TU, a3, a2);
        a(TU, a3.build(), false, true, null, downloadTask.getId(), 1, downloadTask.isCompleted() ? 1 : 0);
    }

    @Override // com.kwad.sdk.d
    public final void k(DownloadTask downloadTask) {
        DownloadParams m;
        com.kwad.sdk.core.download.b.b bS;
        Context TU = ServiceProvider.TU();
        if (TU == null || (m = m(downloadTask)) == null || (bS = com.kwad.sdk.core.download.b.b.bS(TU)) == null) {
            return;
        }
        if (!this.aRA) {
            this.aRA = true;
            this.aRB = ((h) ServiceProvider.get(h.class)).Gh();
            this.aRC = ((h) ServiceProvider.get(h.class)).Gi();
        }
        com.kwad.sdk.core.d.c.d("AdDownloadNotificationPerformer", "DownloadProgressTransformUtil in notifyDownloadCompleted");
        a(TU, bS, b.a(downloadTask, "下载完成", "立即安装", this.aRB, this.aRC));
        com.kwad.sdk.core.a.ID().a(downloadTask.getTargetFilePath(), m);
        com.kwad.sdk.core.a.ID().a(m.mPkgname, m);
        a(TU, bS.build(), false, false, av.a(TU, new File(downloadTask.getTargetFilePath()), m.mTaskId, m.requestInstallPermission), downloadTask.getId(), 1, 1);
    }

    @Override // com.kwad.sdk.d
    public final void a(DownloadTask downloadTask, boolean z) {
        com.kwad.sdk.core.download.b.c a2;
        Context TU = ServiceProvider.TU();
        if (TU == null || downloadTask.isNotificationRemoved() || (a2 = com.kwad.sdk.core.download.b.c.a(TU, downloadTask.getId(), downloadTask.downloadEnablePause)) == null) {
            return;
        }
        if (!this.aRA) {
            this.aRA = true;
            this.aRB = ((h) ServiceProvider.get(h.class)).Gh();
            this.aRC = ((h) ServiceProvider.get(h.class)).Gi();
        }
        com.kwad.sdk.core.d.c.d("AdDownloadNotificationPerformer", "DownloadProgressTransformUtil in notifyDownloadProgress");
        a(TU, a2, b.a(downloadTask, "正在下载", null, this.aRB, this.aRC));
        a(TU, a2.build(), false, true, null, downloadTask.getId(), z ? 1 : 0, downloadTask.isCompleted() ? 1 : 0);
    }

    private boolean a(com.kwad.sdk.core.download.b.c cVar, File file) {
        try {
            cVar.setIcon(q(file));
            return true;
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTrace(e);
            com.kwad.sdk.service.d.gatherException(e);
            return false;
        }
    }

    private boolean a(Context context, com.kwad.sdk.core.download.b.c cVar, String str) {
        try {
            cVar.setIcon(J(context, str));
            return true;
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTrace(e);
            com.kwad.sdk.service.d.gatherException(e);
            return false;
        }
    }

    private boolean a(com.kwad.sdk.core.download.b.b bVar, File file) {
        try {
            bVar.setIcon(q(file));
            return true;
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTrace(e);
            com.kwad.sdk.service.d.gatherException(e);
            return false;
        }
    }

    private boolean a(Context context, com.kwad.sdk.core.download.b.b bVar, String str) {
        try {
            bVar.setIcon(J(context, str));
            return true;
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTrace(e);
            com.kwad.sdk.service.d.gatherException(e);
            return false;
        }
    }

    private void a(Context context, RemoteViews remoteViews, boolean z, boolean z2, @Nullable PendingIntent pendingIntent, int i, int i2, int i3) {
        KsNotificationCompat.Builder builder = new KsNotificationCompat.Builder(context, "download_channel");
        builder.setWhen(System.currentTimeMillis()).setOngoing(false).setAutoCancel(false).setOnlyAlertOnce(true).setPriority(-1).setContentIntent(pendingIntent).setSmallIcon(bc.getAppIconId(context));
        a(builder, remoteViews);
        if (z2) {
            Intent intent = new Intent("com.ksad.action.ACTION_NOTIFICATION_REMOVED");
            intent.putExtra("taskId", i);
            builder.setDeleteIntent(av.a(context, i, intent));
        }
        Handler handler = aRz;
        handler.removeMessages(i);
        handler.obtainMessage(i, i2, i3, builder.build()).sendToTarget();
    }

    private static void a(KsNotificationCompat.Builder builder, RemoteViews remoteViews) {
        try {
            builder.setDecoratedCustomStyle().setCustomBigContentView(remoteViews).setCustomContentView(remoteViews);
        } catch (Throwable unused) {
            builder.setContent(remoteViews);
        }
    }

    private void a(Context context, com.kwad.sdk.core.download.b.c cVar, b bVar) {
        cVar.setName(bVar.getName());
        File LD = bVar.LD();
        if (!((LD == null || !LD.exists()) ? false : a(cVar, LD))) {
            a(context, cVar, b.Lz());
        }
        cVar.setStatus(bVar.LC());
        cVar.setSize(bVar.LA());
        cVar.setPercentNum(bVar.LE());
        cVar.setProgress(100, bVar.getProgress(), false);
        cVar.setControlBtnPaused(bVar.isPaused());
    }

    private void a(Context context, com.kwad.sdk.core.download.b.b bVar, b bVar2) {
        bVar.setName(bVar2.getName());
        File LD = bVar2.LD();
        if (!((LD == null || !LD.exists()) ? false : a(bVar, LD))) {
            a(context, bVar, b.Lz());
        }
        bVar.setStatus(bVar2.LC());
        bVar.setSize(bVar2.LB());
        bVar.setInstallText(bVar2.LF());
    }
}
