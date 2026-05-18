package com.byazt.fa;

import com.byazt.hd.ax;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 1205, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb {
    public static int ix = 4;
    public static boolean st = false;

    public static boolean st() {
        return st;
    }

    public static void st(String str, String str2) {
        if (st && str2 != null && ix <= 4) {
            ax.st(ax.k(str), str2);
        }
    }
}
