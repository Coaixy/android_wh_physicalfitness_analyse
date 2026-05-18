package com.byazt.fq;

import android.os.Looper;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 268, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb {
    public static void ix(Runnable runnable) {
        if (!st() || Looper.myLooper() == com.byazt.hd.lg.l().getLooper()) {
            runnable.run();
        } else {
            com.byazt.hd.lg.l().post(runnable);
        }
    }

    public static boolean st() {
        return (com.byazt.eb.eb.st().sl() & 8) == 8;
    }

    public static void st(Runnable runnable) {
        if (!st()) {
            com.byazt.nf.mi.st(runnable);
        } else if (Looper.myLooper() == com.byazt.hd.lg.l().getLooper()) {
            runnable.run();
        } else {
            com.byazt.hd.lg.l().post(runnable);
        }
    }
}
