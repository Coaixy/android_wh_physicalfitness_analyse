package com.byazt.mmi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.byazt.flx.eb;

@com.byazt.od.st(st = {0, 1, 1052, 1545})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class BroadcastReceiverProxy extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, final Intent intent) {
        if (ix.st().st(hashCode())) {
            ix.st().st(context, intent);
        } else {
            eb.l(new Runnable() { // from class: com.byazt.mmi.BroadcastReceiverProxy.1
                @Override // java.lang.Runnable
                public void run() {
                    ix.st().st(context, intent);
                }
            });
        }
    }
}
