package com.byazt.zq;

import com.byazt.hv.jf;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 859, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public static String st = "com.bytedance.openadsdk";
    public static String ix = "content://" + st + ".TTMultiProvider";

    static {
        st();
    }

    public static void st() {
        if (jf.getContext() != null) {
            st = jf.getContext().getPackageName();
            ix = "content://" + st + ".TTMultiProvider";
        }
    }
}
