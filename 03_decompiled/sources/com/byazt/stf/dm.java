package com.byazt.stf;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import com.byazt.juy.CSJDownloadService;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 314, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm extends com.byazt.juy.st {
    public static final String eb = "dm";

    @Override // com.byazt.juy.st, com.byazt.juy.ek
    public void l() {
        if (com.byazt.eox.st.st(262144)) {
            this.ix = true;
            this.k = false;
            if (com.byazt.vej.st.st()) {
                com.byazt.vej.st.ix(eb, "onStartCommandOnMainThread");
            }
        }
    }

    @Override // com.byazt.juy.st, com.byazt.juy.ek
    public void st(Intent intent, int i, int i2) {
        if (com.byazt.vej.st.st()) {
            com.byazt.vej.st.ix(eb, "onStartCommand");
        }
        if (!com.byazt.eox.st.st(262144)) {
            this.ix = true;
        }
        eb();
    }

    @Override // com.byazt.juy.st
    public void startService(Context context, ServiceConnection serviceConnection) {
        try {
            context.startService(new Intent(context, (Class<?>) CSJDownloadService.class));
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    @Override // com.byazt.juy.st
    public void stopService(Context context, ServiceConnection serviceConnection) {
        context.stopService(new Intent(context, (Class<?>) CSJDownloadService.class));
        this.ix = false;
    }
}
