package com.byazt.sr;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.lang.ref.WeakReference;

@com.byazt.od.st(st = {0, 1, 2414, 2415})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ThemeStatusBroadcastReceiver extends BroadcastReceiver {
    public WeakReference<st> st;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        int intExtra = intent.getIntExtra("theme_status_change", 0);
        WeakReference<st> weakReference = this.st;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.st.get().b_(intExtra);
    }

    public void st(st stVar) {
        this.st = new WeakReference<>(stVar);
    }
}
