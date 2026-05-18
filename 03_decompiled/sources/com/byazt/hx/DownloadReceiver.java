package com.byazt.hx;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.byazt.bgw.dw;
import com.byazt.hd.ax;
import com.byazt.juy.Downloader;
import com.byazt.leu.BaseException;
import com.byazt.wmm.AdBaseConstants;
import com.byazt.yon.DownloadInfo;
import com.google.android.exoplayer2.ExoPlayer;
import java.util.List;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 108, 1051})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DownloadReceiver extends BroadcastReceiver {
    public static final String st = "DownloadReceiver";
    public Handler ix = new Handler(Looper.getMainLooper());

    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, final Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return;
        }
        if (action.equals("android.intent.action.MEDIA_MOUNTED")) {
            if (com.byazt.vej.st.st()) {
                com.byazt.vej.st.st(st, "Received broadcast intent for android.intent.action.MEDIA_MOUNTED");
            }
            st(context, action);
        } else if (action.equals("android.intent.action.PACKAGE_ADDED") || action.equals("android.intent.action.PACKAGE_REPLACED")) {
            com.byazt.juy.l.sl().execute(new Runnable() { // from class: com.byazt.hx.DownloadReceiver.1
                @Override // java.lang.Runnable
                public void run() {
                    Uri data = intent.getData();
                    if (data == null) {
                        return;
                    }
                    String schemeSpecificPart = data.getSchemeSpecificPart();
                    com.byazt.gxl.eb l = k.v().l();
                    if (l != null) {
                        l.st(context, schemeSpecificPart);
                    }
                    List<DownloadInfo> successedDownloadInfosWithMimeType = Downloader.getInstance(context).getSuccessedDownloadInfosWithMimeType(AdBaseConstants.MIME_APK);
                    if (successedDownloadInfosWithMimeType != null) {
                        for (final DownloadInfo downloadInfo : successedDownloadInfosWithMimeType) {
                            if (downloadInfo != null && l.st(downloadInfo, schemeSpecificPart)) {
                                dw downloadNotificationEventListener = Downloader.getInstance(context).getDownloadNotificationEventListener(downloadInfo.getId());
                                if (downloadNotificationEventListener != null && com.byazt.eox.re.re(downloadNotificationEventListener.st())) {
                                    downloadNotificationEventListener.st(9, downloadInfo, schemeSpecificPart, "");
                                }
                                com.byazt.nmb.st eb = com.byazt.nmb.ix.st().eb(downloadInfo.getId());
                                if (eb != null) {
                                    eb.st((BaseException) null, false);
                                }
                                if (com.byazt.ytr.st.st(downloadInfo.getId()).st("install_queue_enable", 0) == 1) {
                                    dm.st().st(downloadInfo, schemeSpecificPart);
                                }
                                DownloadReceiver.this.ix.postDelayed(new Runnable() { // from class: com.byazt.hx.DownloadReceiver.1.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        com.byazt.juy.l.sl().execute(new Runnable() { // from class: com.byazt.hx.DownloadReceiver.1.1.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                try {
                                                    if (downloadInfo.isSavePathRedirected()) {
                                                        com.byazt.eox.re.ix(downloadInfo);
                                                    }
                                                } catch (Throwable th) {
                                                    ax.st(th);
                                                }
                                            }
                                        });
                                    }
                                }, 1000L);
                                return;
                            }
                        }
                    }
                }
            });
        }
    }

    private void st(final Context context, final String str) {
        if (com.byazt.juy.l.vr()) {
            com.byazt.juy.l.st(new Runnable() { // from class: com.byazt.hx.DownloadReceiver.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Intent intent = new Intent(context, (Class<?>) DownloadHandlerService.class);
                        intent.setAction(str);
                        context.startService(intent);
                    } catch (Throwable th) {
                        ax.st(th);
                    }
                }
            }, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, TimeUnit.MILLISECONDS);
        }
    }
}
