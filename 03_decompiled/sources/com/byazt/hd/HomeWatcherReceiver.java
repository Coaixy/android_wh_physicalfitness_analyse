package com.byazt.hd;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

@com.byazt.od.st(st = {0, 1, 874, 2131})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class HomeWatcherReceiver extends BroadcastReceiver {
    public st st;

    public interface st {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            String action = intent.getAction();
            ax.st("HomeReceiver", "onReceive: action: ".concat(String.valueOf(action)));
            if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(action)) {
                String stringExtra = intent.getStringExtra("reason");
                ax.st("HomeReceiver", "reason: ".concat(String.valueOf(stringExtra)));
                if ("homekey".equals(stringExtra)) {
                    ax.st("HomeReceiver", "homekey");
                } else if ("recentapps".equals(stringExtra)) {
                    ax.st("HomeReceiver", "long press home key or activity switch");
                } else if ("assist".equals(stringExtra)) {
                    ax.st("HomeReceiver", "assist");
                }
            }
        } catch (Throwable unused) {
            ax.k("HomeReceiver", "ACTION_CLOSE_SYSTEM_DIALOGS throw");
        }
    }
}
