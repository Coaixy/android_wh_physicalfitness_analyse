package com.opos.mobad.cmn.service.pkginstall;

import android.content.BroadcastReceiver;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class SystemBR extends BroadcastReceiver {
    private static final long SEND_PACKAGE_ADDED_OR_REMOVED_MSG_DELAY_TIME = 500;
    private static final Handler SYSTEM_BR_HANDLER = new Handler(Looper.getMainLooper()) { // from class: com.opos.mobad.cmn.service.pkginstall.SystemBR.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message != null) {
                try {
                    int i = message.what;
                    if (i == 0 || 1 == i || 2 == i) {
                        d.a().a(message.what, (String) message.obj);
                    }
                } catch (Exception e) {
                    com.opos.cmn.an.f.a.a(SystemBR.TAG, "", (Throwable) e);
                }
            }
        }
    };
    private static final String TAG = "SystemBR";

    /* JADX WARN: Removed duplicated region for block: B:24:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00df A[Catch: Exception -> 0x004b, TRY_LEAVE, TryCatch #0 {Exception -> 0x004b, blocks: (B:4:0x0008, B:7:0x003e, B:9:0x0044, B:14:0x004e, B:28:0x0099, B:29:0x00af, B:31:0x00b3, B:33:0x00cf, B:34:0x00d2, B:36:0x00d8, B:37:0x00db, B:39:0x00df, B:40:0x0077, B:43:0x007f, B:46:0x0087), top: B:3:0x0008 }] */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onReceive(android.content.Context r13, android.content.Intent r14) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.cmn.service.pkginstall.SystemBR.onReceive(android.content.Context, android.content.Intent):void");
    }
}
