package com.yfanads.android.adx.download;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import androidx.core.content.FileProvider;
import com.byazt.wmm.AdBaseConstants;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.constant.ba;
import com.yfanads.android.adx.R;
import com.yfanads.android.adx.core.load.SPManager;
import com.yfanads.android.adx.download.DownloaderMgr;
import com.yfanads.android.adx.service.d;
import com.yfanads.android.adx.thirdpart.filedownload.BaseDownloadTask;
import com.yfanads.android.adx.thirdpart.filedownload.FileDownloadSampleListener;
import com.yfanads.android.adx.thirdpart.filedownload.FileDownloader;
import com.yfanads.android.adx.thirdpart.filedownload.util.FileDownloadUtils;
import com.yfanads.android.callback.BaseEnsureListener;
import com.yfanads.android.utils.YFUtil;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class DownloaderMgr implements com.yfanads.android.adx.download.infs.a {
    public static final ConcurrentHashMap b = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public NotificationManager f12481a;

    public static class MyBroadcastReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public final native void onReceive(Context context, Intent intent);
    }

    public class a extends FileDownloadSampleListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f12482a;

        public a(String str) {
            this.f12482a = str;
        }

        @Override // com.yfanads.android.adx.thirdpart.filedownload.FileDownloadSampleListener, com.yfanads.android.adx.thirdpart.filedownload.FileDownloadListener
        public final void completed(BaseDownloadTask baseDownloadTask) {
            super.completed(baseDownloadTask);
            DownloaderMgr downloaderMgr = DownloaderMgr.this;
            String str = this.f12482a;
            downloaderMgr.getClass();
            com.yfanads.android.adx.download.a aVar = (com.yfanads.android.adx.download.a) DownloaderMgr.b.get(str);
            if (aVar != null) {
                aVar.g = ba.ah;
                aVar.d.a();
                RemoteViews remoteViews = aVar.e;
                if (remoteViews == null) {
                    com.yfanads.android.adx.utils.a.b("onCompleted remoteViews is null, return.");
                    return;
                }
                remoteViews.setProgressBar(R.id.pb, 100, 100, false);
                remoteViews.setViewVisibility(R.id.tv_install, 0);
                remoteViews.setTextViewText(R.id.tv_message, "");
                remoteViews.setViewVisibility(R.id.im_download, 8);
                downloaderMgr.f12481a.notify(aVar.f12484a, aVar.f.build());
            }
        }

        @Override // com.yfanads.android.adx.thirdpart.filedownload.FileDownloadListener
        public final void connected(BaseDownloadTask baseDownloadTask, String str, boolean z, int i, int i2) {
            super.connected(baseDownloadTask, str, z, i, i2);
        }

        @Override // com.yfanads.android.adx.thirdpart.filedownload.FileDownloadSampleListener, com.yfanads.android.adx.thirdpart.filedownload.FileDownloadListener
        public final void error(BaseDownloadTask baseDownloadTask, Throwable th) {
            super.error(baseDownloadTask, th);
        }

        @Override // com.yfanads.android.adx.thirdpart.filedownload.FileDownloadSampleListener, com.yfanads.android.adx.thirdpart.filedownload.FileDownloadListener
        public final void paused(BaseDownloadTask baseDownloadTask, int i, int i2) {
            super.paused(baseDownloadTask, i, i2);
        }

        @Override // com.yfanads.android.adx.thirdpart.filedownload.FileDownloadSampleListener, com.yfanads.android.adx.thirdpart.filedownload.FileDownloadListener
        public final void pending(BaseDownloadTask baseDownloadTask, int i, int i2) {
            super.pending(baseDownloadTask, i, i2);
            com.yfanads.android.adx.download.a aVar = (com.yfanads.android.adx.download.a) DownloaderMgr.b.get(this.f12482a);
            if (aVar == null) {
                return;
            }
            long j = aVar.l;
            if (j > 0) {
                SPManager.saveLong(d.b, "downloadSize", j + SPManager.getLong(d.b, "downloadSize"));
            }
        }

        @Override // com.yfanads.android.adx.thirdpart.filedownload.FileDownloadSampleListener, com.yfanads.android.adx.thirdpart.filedownload.FileDownloadListener
        public final void progress(BaseDownloadTask baseDownloadTask, int i, int i2) {
            super.progress(baseDownloadTask, i, i2);
            DownloaderMgr downloaderMgr = DownloaderMgr.this;
            String str = this.f12482a;
            downloaderMgr.getClass();
            com.yfanads.android.adx.download.a aVar = (com.yfanads.android.adx.download.a) DownloaderMgr.b.get(str);
            if (aVar != null) {
                com.yfanads.android.adx.download.dialog.a aVar2 = aVar.d;
                if (aVar2 != null) {
                    aVar2.a(i, i2);
                }
                aVar.g = "downloading";
                int i3 = aVar.k;
                if (i3 > 0) {
                    aVar.k = i3 - 1;
                    return;
                }
                RemoteViews remoteViews = aVar.e;
                if (remoteViews == null) {
                    com.yfanads.android.adx.utils.a.b("remoteViews is null, return.");
                    return;
                }
                remoteViews.setProgressBar(R.id.pb, i2, i, false);
                aVar.k = 60;
                downloaderMgr.f12481a.notify(aVar.f12484a, aVar.f.build());
            }
        }

        @Override // com.yfanads.android.adx.thirdpart.filedownload.FileDownloadSampleListener, com.yfanads.android.adx.thirdpart.filedownload.FileDownloadListener
        public final void warn(BaseDownloadTask baseDownloadTask) {
            super.warn(baseDownloadTask);
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public static final DownloaderMgr f12483a = new DownloaderMgr();
    }

    public final com.yfanads.android.adx.download.a a(String str, String str2, String str3, long j, com.yfanads.android.adx.download.dialog.a aVar) {
        File[] listFiles;
        com.yfanads.android.adx.utils.a.a("start download");
        if (SPManager.getLong(d.b, "downloadSize") > 629145600) {
            StringBuilder sb = new StringBuilder();
            sb.append(FileDownloadUtils.getDefaultSaveRootPath());
            ThreadPoolExecutor threadPoolExecutor = com.yfanads.android.adx.utils.b.f12509a;
            sb.append("/com/yfanads/ads/channel/adx");
            File file = new File(sb.toString());
            if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
                try {
                    for (File file2 : listFiles) {
                        if (file2 != null && file2.exists()) {
                            file2.delete();
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        ConcurrentHashMap concurrentHashMap = b;
        com.yfanads.android.adx.download.a aVar2 = (com.yfanads.android.adx.download.a) concurrentHashMap.get(str);
        if (aVar2 == null) {
            String generateFileName = FileDownloadUtils.generateFileName(str);
            if (!TextUtils.isEmpty(generateFileName) && !generateFileName.endsWith(com.huawei.hms.ads.dynamicloader.b.b)) {
                generateFileName = generateFileName.concat(com.huawei.hms.ads.dynamicloader.b.b);
            }
            String defaultSaveRootPath = FileDownloadUtils.getDefaultSaveRootPath();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(defaultSaveRootPath);
            ThreadPoolExecutor threadPoolExecutor2 = com.yfanads.android.adx.utils.b.f12509a;
            sb2.append("/com/yfanads/ads/channel/adx");
            File file3 = new File(sb2.toString());
            if (file3.exists()) {
                defaultSaveRootPath = defaultSaveRootPath + "/com/yfanads/ads/channel/adx";
            } else if (file3.mkdirs()) {
                defaultSaveRootPath = defaultSaveRootPath + "/com/yfanads/ads/channel/adx";
            }
            aVar2 = new com.yfanads.android.adx.download.a(FileDownloadUtils.generateFilePath(defaultSaveRootPath, generateFileName), str);
            aVar2.h = str3;
            aVar2.l = j * 1024;
            aVar2.i = str2;
            concurrentHashMap.put(str, aVar2);
        }
        aVar2.d = aVar;
        try {
            com.yfanads.android.adx.download.a aVar3 = (com.yfanads.android.adx.download.a) concurrentHashMap.get(str);
            if (aVar3 != null) {
                String str4 = aVar3.h;
                String str5 = aVar3.i;
                Context context = d.b;
                this.f12481a = (NotificationManager) context.getSystemService(NotificationManager.class);
                NotificationCompat.Builder builder = aVar3.f;
                if (builder == null) {
                    builder = new NotificationCompat.Builder(context, "notification_channel");
                }
                RemoteViews remoteViews = aVar3.e;
                if (aVar3.f == null) {
                    remoteViews = new RemoteViews(context.getPackageName(), com.yfanads.android.adx.utils.b.a(context) ? R.layout.item_adx_notification_dark : R.layout.item_adx_notification_light);
                }
                d.e = this;
                Intent intent = new Intent(context, (Class<?>) MyBroadcastReceiver.class);
                intent.putExtra("url", str);
                intent.setAction("download");
                remoteViews.setOnClickPendingIntent(R.id.ll, PendingIntent.getBroadcast(context, 0, intent, 67108864));
                remoteViews.setTextViewText(R.id.tv_name, str4);
                remoteViews.setViewVisibility(R.id.tv_install, 4);
                remoteViews.setViewVisibility(R.id.im_download, 0);
                if (com.yfanads.android.adx.utils.b.a(context)) {
                    remoteViews.setImageViewResource(R.id.im_download, R.mipmap.adx_pause_dark);
                } else {
                    remoteViews.setImageViewResource(R.id.im_download, R.mipmap.adx_download_light);
                }
                Bitmap bitmap = aVar3.j;
                if (bitmap == null) {
                    b(str5, str, remoteViews);
                } else {
                    remoteViews.setImageViewBitmap(R.id.iv, bitmap);
                }
                builder.setChannelId(str);
                this.f12481a.createNotificationChannel(new NotificationChannel(str, str4, 3));
                builder.setContent(remoteViews);
                builder.setSmallIcon(R.mipmap.ad_log_yf);
                aVar3.e = remoteViews;
                aVar3.f = builder;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        int start = FileDownloader.getImpl().create(aVar2.c).setPath(aVar2.b, false).setCallbackProgressTimes(300).setMinIntervalUpdateSpeed(400).setListener(new a(str)).start();
        aVar2.f12484a = start;
        com.yfanads.android.adx.utils.a.a("downloadId==>" + start);
        return aVar2;
    }

    public final void b(final String str, final String str2, final RemoteViews remoteViews) {
        com.yfanads.android.adx.utils.b.f12509a.submit(new Runnable() { // from class: th
            @Override // java.lang.Runnable
            public final void run() {
                DownloaderMgr.this.a(str, str2, remoteViews);
            }
        });
    }

    public static void b(final String str, final RemoteViews remoteViews) {
        YFUtil.switchMainThread("updateRemoteView", new BaseEnsureListener() { // from class: uh
            @Override // com.yfanads.android.callback.BaseEnsureListener
            public final void ensure() {
                DownloaderMgr.a(str, remoteViews);
            }
        });
    }

    public final void a(int i, String str) {
        com.yfanads.android.adx.utils.a.a("download pause");
        Context context = d.b;
        com.yfanads.android.adx.download.a aVar = (com.yfanads.android.adx.download.a) b.get(str);
        if (aVar != null && aVar.e != null && aVar.f != null) {
            if (com.yfanads.android.adx.utils.b.a(context)) {
                aVar.e.setImageViewResource(R.id.im_download, R.mipmap.adx_download_dark);
            } else {
                aVar.e.setImageViewResource(R.id.im_download, R.mipmap.adx_download_light);
            }
            this.f12481a.notify(i, aVar.f.build());
        }
        FileDownloader.getImpl().pause(i);
    }

    public final void a(String str) {
        com.yfanads.android.adx.download.a aVar = (com.yfanads.android.adx.download.a) b.get(str);
        if (aVar == null) {
            return;
        }
        Context context = d.b;
        Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
        File file = new File(aVar.b);
        intent.setFlags(1);
        intent.setDataAndType(FileProvider.getUriForFile(context, context.getPackageName() + ".AdxFileProvider", file), AdBaseConstants.MIME_APK);
        intent.addFlags(268435456);
        context.startActivity(intent);
        try {
            Object systemService = context.getSystemService("statusbar");
            systemService.getClass().getMethod("collapsePanels", null).invoke(systemService, null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void a(String str, RemoteViews remoteViews) {
        Bitmap bitmap;
        com.yfanads.android.adx.download.a aVar = (com.yfanads.android.adx.download.a) b.get(str);
        if (remoteViews == null || aVar == null || (bitmap = aVar.j) == null) {
            return;
        }
        remoteViews.setImageViewBitmap(R.id.iv, bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
    
        r3.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
    
        if (r0 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x002c, code lost:
    
        if (r0 != null) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.lang.String r3, java.lang.String r4, android.widget.RemoteViews r5) {
        /*
            r2 = this;
            r0 = 0
            java.net.URL r1 = new java.net.URL     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L2a
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L2a
            java.net.URLConnection r3 = r1.openConnection()     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L2a
            java.net.HttpURLConnection r3 = (java.net.HttpURLConnection) r3     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L2a
            r1 = 1
            r3.setDoInput(r1)     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L2a
            r3.connect()     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L2a
            java.io.InputStream r0 = r3.getInputStream()     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L2a
            android.graphics.Bitmap r3 = android.graphics.BitmapFactory.decodeStream(r0)     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L2a
            java.util.concurrent.ConcurrentHashMap r1 = com.yfanads.android.adx.download.DownloaderMgr.b     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L2a
            java.lang.Object r1 = r1.get(r4)     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L2a
            com.yfanads.android.adx.download.a r1 = (com.yfanads.android.adx.download.a) r1     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L2a
            if (r1 == 0) goto L2c
            r1.j = r3     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L2a
            goto L2c
        L28:
            r3 = move-exception
            goto L40
        L2a:
            r3 = move-exception
            goto L2f
        L2c:
            if (r0 == 0) goto L3c
            goto L34
        L2f:
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L28
            if (r0 == 0) goto L3c
        L34:
            r0.close()     // Catch: java.io.IOException -> L38
            goto L3c
        L38:
            r3 = move-exception
            r3.printStackTrace()
        L3c:
            b(r4, r5)
            return
        L40:
            if (r0 == 0) goto L4a
            r0.close()     // Catch: java.io.IOException -> L46
            goto L4a
        L46:
            r4 = move-exception
            r4.printStackTrace()
        L4a:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yfanads.android.adx.download.DownloaderMgr.a(java.lang.String, java.lang.String, android.widget.RemoteViews):void");
    }
}
