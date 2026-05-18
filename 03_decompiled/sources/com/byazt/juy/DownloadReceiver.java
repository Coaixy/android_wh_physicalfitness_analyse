package com.byazt.juy;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.byazt.nmb.DownloadNotificationService;
import com.google.android.exoplayer2.ExoPlayer;
import com.igexin.sdk.PushConsts;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 40, 1051})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DownloadReceiver extends BroadcastReceiver {
    public static final String st = "DownloadReceiver";

    private void ix(final Context context, final String str) {
        l.st(new Runnable() { // from class: com.byazt.juy.DownloadReceiver.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Intent intent = new Intent(context, (Class<?>) DownloadNotificationService.class);
                    intent.setAction(str);
                    if (com.byazt.ytr.st.l().ix("enable_target_34") > 0) {
                        com.byazt.uw.st.st().st(intent);
                    } else {
                        context.startService(intent);
                    }
                } catch (Throwable th) {
                    com.byazt.hd.ax.st(th);
                }
            }
        });
    }

    private void st(final Context context, final String str) {
        if (l.vr()) {
            l.st(new Runnable() { // from class: com.byazt.juy.DownloadReceiver.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Intent intent = new Intent(context, (Class<?>) DownloadNotificationService.class);
                        intent.setAction(str);
                        if (com.byazt.ytr.st.l().ix("enable_target_34") > 0) {
                            com.byazt.uw.st.st().st(intent);
                        } else {
                            context.startService(intent);
                        }
                    } catch (Throwable th) {
                        com.byazt.hd.ax.st(th);
                    }
                }
            }, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, TimeUnit.MILLISECONDS);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return;
        }
        if (action.equals(PushConsts.ACTION_BROADCAST_NETWORK_CHANGE)) {
            if (com.byazt.vej.st.st()) {
                com.byazt.vej.st.st(st, "Received broadcast intent for android.net.conn.CONNECTIVITY_CHANGE");
            }
            st(context, action);
        } else if (action.equals("android.intent.action.MEDIA_UNMOUNTED") || action.equals("android.intent.action.MEDIA_REMOVED") || action.equals("android.intent.action.MEDIA_BAD_REMOVAL") || action.equals("android.intent.action.MEDIA_EJECT")) {
            ix(context, action);
        }
    }
}
