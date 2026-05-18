package com.byazt.bv;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hv.jf;

@com.byazt.od.st(st = {0, 1, 478, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static volatile st st;

    private st() {
    }

    private void ix(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Intent intent = new Intent("com.bytedance.minigame.preload.action");
            k st2 = ix.st().st(context);
            intent.putExtra("key_preload_info", l.st(st2.ix, st2.st, str));
            intent.putExtra("key_preload_code", st2.l);
            context.sendBroadcast(intent);
            ax.k("onPreloadFinish", "tryPreload finish1");
        } catch (Exception unused) {
        }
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

    public void st(Context context, String str) {
        if (!jf.ix().l() || TextUtils.isEmpty(str)) {
            return;
        }
        st().ix(context, str);
    }
}
