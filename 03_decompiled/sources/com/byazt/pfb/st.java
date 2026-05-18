package com.byazt.pfb;

import android.content.Context;
import android.content.IntentFilter;
import com.byazt.hd.ax;
import com.byazt.iv.uh;

@com.byazt.od.st(st = {0, 1, 1576, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static volatile st st;
    public String ix = "";

    private st() {
    }

    public static st st() {
        if (st == null) {
            synchronized (st.class) {
                try {
                    if (st == null) {
                        st = new st();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public String ix() {
        return this.ix;
    }

    public void registerReceiver(Context context) {
        MiniAppBroadcastReceiver miniAppBroadcastReceiver = new MiniAppBroadcastReceiver();
        IntentFilter intentFilter = new IntentFilter("com.byted.pma.PMA_DATA");
        intentFilter.addDataScheme("package");
        intentFilter.addDataAuthority(context.getPackageName(), null);
        try {
            context.registerReceiver(miniAppBroadcastReceiver, intentFilter, uh.qj(), null);
        } catch (Throwable th) {
            ax.k("MiniAppManager", "register BroadcastReceiver : " + th.getMessage());
        }
    }

    public void st(String str) {
        this.ix = str;
    }
}
